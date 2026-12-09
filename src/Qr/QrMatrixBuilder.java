package Qr;

/* Gestiamo qui l'effettivo inserimento dei dati nella griglia del qrCode. Oltre ai dati bisogna inserire particolari strutture
utili al riconoscimento e alla lettura del qrcode, le Function Patterns. Abbiamo, in ordine:
- Finder patterns: posti agli angoli del qrCode (tranne quello in basso a destra)
- Separators: strisce di moduli bianchi che circondano i finder
- Alignement Pattern: 1 o più pattern (a seconda della versione) usati per l'allineamento in lettura
- Timing patterns: due linee puntinate che congiungono i finder
- Dark module: un singolo modulo nero posizionato vicino al finder in basso a sinistra

Poi bisogna riservare i bit per la Format Information Area e per la Version Information Area
Successivamente si inseriscono i databits e gli errorBits contenuti nel BitBuffer e infine si inseriscono davvero format e version

Si distinguono due tipi di moduli, per comodità: moduli per i dati e modulo per i function pattern. Una volta inseriti i function
pattern non devono essere modificati e quindi poniamo a 2 il valore nell'array. Quando invece inseriamo un modulo per dati,
questo sarà modificato più volte (mask per esempio) e quindi poniamo a 1 il valore.
0 = modulo bianco modificabile
1 = modulo nero modificabile
2 = modulo bianco fissato 
3 = modulo nero fissato 


Coordinate
Per come è fatto l'array bidimensionale, le coordinate sono "invertite", cioè partendo da in alto a sinistra abbiamo (0,0) e 
scendendo otteniamo (1,0), (2,0)... mentre andando a destra (0,1), (0,2) ...
Più che invertito va semplicemente visto per quello che è, non è piano cartesiano con coordinate row,col ma un array bidimensionale,
dove il primo valore definisce la riga in cui si trova e il secondo valore la colonna
*/
import Qr.DataGenerator.ErrorCorrectionLevel;
import Struct.BitBuffer;
import Struct.QrMask;
import Tables.VersionAndFormatTable;


public class QrMatrixBuilder {
    private final int version;
    private final int size;
    private final int ecLevel;
    private final byte[][] modules;
    private int mask;

    private BitBuffer bitBuffer;
    private int bufferPosition;

    public QrMatrixBuilder(int version, ErrorCorrectionLevel ecLevel, BitBuffer bitBuffer) {
        this.version = version;
        this.size = 21 + (version - 1) * 4;
        this.ecLevel = ecLevel.ordinal();
        this.modules = new byte[size][size];
        this.bitBuffer = bitBuffer;
        this.bufferPosition = 0;
    }
    
    // Inserisce i Function Patterns 
    public byte[][] createQr(){
        generateFinderPatterns();
        generateSeparators();
        generateAlignmentPatterns(); 
        generateTimingPatterns();  
        putFunctionModule((4 * version) + 9, 8, 1);  // Dark Module  

        reserveFormatAndVersionBits();

        placeDataBits();

        // Gestione maschere: ogni maschera viene valutata insieme alle relative format information
        mask = QrMask.selectBestMask(modules, this::placeFormatAndVersionBits);
        System.out.println("Maschera usata: " + mask);
        QrMask.applyMask(modules, mask);

        placeFormatAndVersionBits(mask);

        return modules;
    }


    // Genera un singolo finder Pattern avendo l'angolo in alto a sx
    private void generateOneFinderPattern(int row, int col){
        generateRow(row, col, new int[]{1,1,1,1,1,1,1});
        generateRow(row+1, col, new int[]{1,0,0,0,0,0,1});
        generateRow(row+2, col, new int[]{1,0,1,1,1,0,1});
        generateRow(row+3, col, new int[]{1,0,1,1,1,0,1});
        generateRow(row+4, col, new int[]{1,0,1,1,1,0,1});
        generateRow(row+5, col, new int[]{1,0,0,0,0,0,1});
        generateRow(row+6, col, new int[]{1,1,1,1,1,1,1});
    }
    // Genera tutti i finder patterns
    private void generateFinderPatterns(){
        generateOneFinderPattern(0, 0);
        generateOneFinderPattern(0, size - 7);
        generateOneFinderPattern(size - 7, 0);
    }
    

    // Genera i separators, quindi in particolare pone il loro valore a 2 (bianco fisso)
    private void generateSeparators(){
        generateColumn(0, 7, new int[]{0,0,0,0,0,0,0,0});
        generateRow(7, 0, new int[]{0,0,0,0,0,0,0,0});
        generateColumn(0, size - 8, new int[]{0,0,0,0,0,0,0,0});
        generateRow(7, size - 8, new int[]{0,0,0,0,0,0,0,0});        
        generateColumn(size - 8, 7, new int[]{0,0,0,0,0,0,0,0});
        generateRow(size - 8, 0, new int[]{0,0,0,0,0,0,0,0});
    }


    // Genera un singolo alignment pattern
    private void generateOneAlignmentPattern(int row, int col){
        generateRow(row, col, new int[]{1,1,1,1,1});
        generateRow(row+1, col, new int[]{1,0,0,0,1});
        generateRow(row+2, col, new int[]{1,0,1,0,1});
        generateRow(row+3, col, new int[]{1,0,0,0,1});
        generateRow(row+4, col, new int[]{1,1,1,1,1});
    }
    // Genera tutti gli Alignment patterns. Dato che la tabella contiene le coordinate del centro, devo fare -1 e -2 per passare
    // come parametro l'angolo in alto a sinistra
    private void generateAlignmentPatterns(){
        for (int row : Tables.AlignmentTable.ALIGNMENT_PATTERN_LOCATIONS[version]){
            for (int col : Tables.AlignmentTable.ALIGNMENT_PATTERN_LOCATIONS[version]){
                if (isSquareFree(row - 2, col - 2, 5)) generateOneAlignmentPattern(row - 2, col - 2);
            }
        }
    }


    // Genera i timing patterns
    private void generateTimingPatterns(){
        for (int i = 6; i < size - 6; i++){
            if (i%2 == 0){
                putFunctionModule(6, i, 1);
                putFunctionModule(i, 6, 1);
            }
            else{
                putFunctionModule(6, i, 0);
                putFunctionModule(i, 6, 0);
            }
        }
    }
    

    // Riserva i bit per i dati e per la versione
    private void reserveFormatAndVersionBits(){
        // Format
        generateRow(8, 0, new int[]{0,0,0,0,0,0});
        putFunctionModule(7, 8, 0);
        putFunctionModule(8, 7, 0);
        putFunctionModule(8, 8, 0);
        generateColumn(0, 8, new int[]{0,0,0,0,0,0});

        generateRow(8, size-8, new int[]{0,0,0,0,0,0,0,0});
        generateColumn(size-7, 8, new int[]{0,0,0,0,0,0,0});

        // Version
        if (version >= 7){
            generateRow(size-9, 0, new int[]{0,0,0,0,0,0});
            generateRow(size-10, 0, new int[]{0,0,0,0,0,0});
            generateRow(size-11, 0, new int[]{0,0,0,0,0,0});

            generateColumn(0, size-9, new int[]{0,0,0,0,0,0});
            generateColumn(0, size-10, new int[]{0,0,0,0,0,0});
            generateColumn(0, size-11, new int[]{0,0,0,0,0,0});
        }
    }
    
    // Prima li abbiamo riservati (posti uguali a 2 = modulo bianco riservato), ora li piazziamo veramente
    private void placeFormatAndVersionBits(int mask){
        // Format (fai riferimento a FormatAreaPosition.png)
        int format = VersionAndFormatTable.FORMAT_INFO[ecLevel][mask];
        BitBuffer formatBuffer = new BitBuffer(15);
        formatBuffer.appendBits(format, 15);
        generateRow(8, 0, formatBuffer.getBits(0, 6));
        putFunctionModule(8, 7, formatBuffer.getBit(6));
        putFunctionModule(8, 8, formatBuffer.getBit(7));
        putFunctionModule(7, 8, formatBuffer.getBit(8));
        generateColumn(0, 8, formatBuffer.getBitsReversed(9, 6));
        
        generateColumn(size-7, 8, formatBuffer.getBitsReversed(0, 7));
        generateRow(8, size-8, formatBuffer.getBits(7, 8));

        // Version: ci sono due rettangoli 3x6, a sx e dx. A sx si parte da in alto a sinistra e si va verso il basso,
        // poi si scorre alla colonna successiva e così via. I bit però sono inseriti a partire dal meno significativo.
        // Nel rettangolo di dx stessa cosa, ma si procede in orizzontale
        int v = VersionAndFormatTable.VERSION_INFO[version];
        BitBuffer versionBuffer = new BitBuffer(18);
        versionBuffer.appendBits(v, 18);
        if (version >= 7){
            // sx
            int col = 0;
            for (int i = 15; i >= 0; i -= 3){
                generateColumn(size-11, col, versionBuffer.getBitsReversed(i, 3));
                col++;
            }  
        
            // dx
            int row = 0;
            for (int i = 15; i >= 0; i -= 3){
                generateRow(row, size-11,  versionBuffer.getBitsReversed(i, 3));
                row++;
            } 
        }
    }
    
    
    // Posiziona i data bits e gli error bits contenuti nel BitBuffer
    private void placeDataBits(){
        // Partendo da in basso a destra, scorro ripetutamente verso l'alto e verso il basso
        for (int col = size -1; col > 9; col -= 4){
            goUp(col);
            goDown(col-2);
        }
        // Una volta arrivato al vertical timing pattern gestisco l'eccezione
        goUp(8);    // Salgo affiancando il vertical Timing pattern standogli a destra
        goDown(5);  // Finisco le ultime 3 colonne sulla sinistra
        goUp(3);
        goDown(1);
    }
    // Scala verso l'alto per l'inserimento di bit a partire dalla posizione (size, col)
    private void goUp(int col){
        for (int row = size - 1; row >= 0 ; row--){
            if(putModule(row, col, bitBuffer.getBit(bufferPosition))) bufferPosition++;
            col -= 1;
            if(putModule(row, col, bitBuffer.getBit(bufferPosition))) bufferPosition++;
            col += 1;
        }
    }
    private void goDown(int col){
        for (int row = 0; row < size ; row++){
            if(putModule(row, col, bitBuffer.getBit(bufferPosition))) bufferPosition++;
            col -= 1;
            if(putModule(row, col, bitBuffer.getBit(bufferPosition))) bufferPosition++;
            col += 1;
        }
    }


    // Genera una riga a partire dalle coordinate passate come parametro. USATA PER I FUNCTION PATTERNS
    private void generateRow(int row, int col, int[] bits){
        for (int i = 0; i < bits.length; i++){
            putFunctionModule(row, col + i, bits[i]);
        }
    }
    // Genera una colonna a partire dalle coordinate passate come parametro. USATA PER I FUNCTION PATTERNS
    private void generateColumn(int row, int col, int[] bits){
        for (int i = 0; i < bits.length; i++){
            putFunctionModule(row + i, col, bits[i]);
        }
    }
    // Inserimento modulo per Function Pattern, quindi impostiamo 2 o 3 (il param da passare è comunque 0/1) (guarda in cima)
    // Non vengono effettuati controlli: si assume che gli inserimenti avvengano senza sovrapposizioni
    private void putFunctionModule(int row, int col, int value){
        modules[row][col] = (byte)(value + 2);
    }
    // Inserimento modulo per dati, quindi impostiamo 0 o 1 solo se non ci sono già valori fissi(guarda in cima)
    private boolean putModule(int row, int col, int value){
        if (modules[row][col] < 1){
            modules[row][col] = (byte)(value);
            return true;
        }
        return false;
    }
    // Utility principalmente per gli Alignment pattern, controlla che una certa zona quadrata sia libera. Vuole il vertice
    // in alto a sinistra
    private boolean isSquareFree(int row, int col, int lato){
        for(int i = row; i < row + lato; i++){
            for (int j = col; j < col + lato; j++){
                if (modules[i][j] > 1) return false;
            }
        }
        return true;
    }


   
    // Serie di funzioni per il debug, stampano i bits (solo data bits) immagazzinati in modules seguendo l'ordine appropriato
    public void printDataBits() {

        StringBuilder bits = new StringBuilder();

        for (int col = size - 1; col > 9; col -= 4) {
            collectUp(col, bits);
            collectDown(col - 2, bits);
        }

        collectUp(8, bits);
        collectDown(5, bits);
        collectUp(3, bits);
        collectDown(1, bits);

        System.out.println(bits.toString());
    }
    private void collectUp(int col, StringBuilder bits) {
        for (int row = size - 1; row >= 0; row--) {

            int v1 = modules[row][col];
            if (v1 == 0 || v1 == 1) bits.append(v1);

            col -= 1;

            int v2 = modules[row][col];
            if (v2 == 0 || v2 == 1) bits.append(v2);

            col += 1;
        }
    }
    private void collectDown(int col, StringBuilder bits) {
        for (int row = 0; row < size; row++) {

            int v1 = modules[row][col];
            if (v1 == 0 || v1 == 1) bits.append(v1);

            col -= 1;

            int v2 = modules[row][col];
            if (v2 == 0 || v2 == 1) bits.append(v2);

            col += 1;
        }
    }

    public int getMask(){
        return mask;
    }
}
