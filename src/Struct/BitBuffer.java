package Struct;
/*
Struttura che contiene esclusivamente i data bits e gli error bits, non contiene alcuna informazione riguardo i bit dei 
function patterns
 */
public class BitBuffer {
    private byte[] buffer;
    private int bitLength;

    // Costruttore di default, la capacity è uguale al numero di moduli nel qr code
    public BitBuffer(int capacityBytes){
        buffer = new byte[capacityBytes];
        bitLength = 0;
    }

    // Costruttore di utility, usato per i test: crea velocemente un buffer a partire da un array di int
    public BitBuffer(int[] data) {
        buffer = new byte[data.length*100];     // Capacità sovradimensionata, sufficiente per l'uso nei test
        bitLength = data.length*8;

        for (int i = 0; i < data.length; i++) {
            buffer[i] = (byte) data[i];
        }
    }

    public void appendBit(int bit){
        if (bit != 0 && bit != 1)
            throw new IllegalArgumentException();
        int byteIndex = bitLength / 8;
        int bitIndex = 7 - (bitLength % 8);

        if (bit == 1)
            buffer[byteIndex] |= (1 << bitIndex);

        bitLength++;
    }


    // Appende più bit: se vuoi appende il binario 1000, allora dovrai passare 8 con amount = 4. Se vuoi usare passare stringhe, usa getBytes()
    public void appendBits(int bits, int amount){
        for (int i = amount -1; i >= 0; i--){
            appendBit((bits >>> i) & 1); // Scala ogni bit in prima posizione e facendo l'and con 1 rimarrà proprio lui
        }
    }

    // Aggiunge zero di padding fino a completare l'ultimo ottetto
    public void padTo8(){
        if (bitLength%8 != 0){
            appendBits(0, 8 - bitLength%8);
        }
    }

    
    // Scandisce i vari blocchi del bitBuffer e genera per ciascuno di questi il rispettivo codice d'errore
    public void createErrorBlocks(int errorLen, int g1Blocks, int g1DataLen, int g2Blocks, int g2DataLen){
        Polynomial generator = new Polynomial(errorLen); // Lo genero prima tanto è sempre uguale
        for (int i1 = 0; i1 < g1Blocks; i1++){
            BitBuffer b = new BitBuffer(g1DataLen); // Creo un buffer temporaneo
            b.setBuffer(buffer, i1*g1DataLen, (i1+1)*g1DataLen);    // Inserisco gli elementi del blocco corrente
            Polynomial message = new Polynomial(b); 
            Polynomial errorCoef = message.divide(generator);
            for (int i = 0; i < errorLen; i++){
                appendBits(errorCoef.getCoef()[i], 8);
            }
        }
        int g2Offset = g1Blocks * g1DataLen;
        for (int i2 = 0; i2 < g2Blocks; i2++){
            BitBuffer b = new BitBuffer(g2DataLen);
            b.setBuffer(buffer, i2*g2DataLen + g2Offset, (i2+1)*g2DataLen + g2Offset);
            Polynomial message = new Polynomial(b);
            Polynomial errorCoef = message.divide(generator);
            for (int i = 0; i < errorLen; i++){
                appendBits(errorCoef.getCoef()[i], 8);
            }
        }
    }


    // Dopo l'aggiunta degli error codewords il bitBuffer ha bisogno di essere riarrangiato appropriatamente
    // La logica è: prendo la prima parola del primo blocco, la prima del secondo blocco... poi la seconda parola del primo blocco,
    // la seconda del secondo blocco ... E faccio tutto questo prima con le data codewords e poi con gli error codewords
    // Ricorda: Parola = byte
    public BitBuffer interleave(int errorLen, int g1Blocks, int g1DataLen, int g2Blocks, int g2DataLen){
        BitBuffer output = new BitBuffer(buffer.length);
        int g2Offset = g1Blocks*g1DataLen;    // Per comodità memorizzo l'offset del gruppo 2
        // Aggiungo prima tutte le data words
        for(int i = 0; i < g1DataLen; i++){
            for (int j = 0; j < g1Blocks; j++){
                output.appendBits(buffer[i + j*g1DataLen], 8);
            }
            for (int j = 0; j < g2Blocks; j++){
                output.appendBits(buffer[i + j*g2DataLen + g2Offset], 8);
            }
        }
        // Dato che i blocchi del gruppo 2 sono più lunghi di 1, aggiungo qui gli ultimi elementi
        for (int k = 0; k < g2Blocks; k++){
            output.appendBits(buffer[k*g2DataLen + (g2DataLen - 1) + g2Offset], 8);
        }
        // Aggiungo ora le error datawords
        int errorOffset = g1Blocks*g1DataLen + g2Blocks*g2DataLen;  // Calcolo l'offset del blocco dell'errore
        for(int ib = 0; ib < errorLen; ib++){
            for (int jb = 0; jb < g1Blocks + g2Blocks; jb++){
                output.appendBits(buffer[ib + jb*errorLen + errorOffset], 8);
            }
        }
        return output;
    }

    // Stampa del buffer
    public void printBuffer(){
        System.out.println("-------- Buffer ---------");
        for(int i = 0; i < bitLength/8; i++){
            for (int j = 7; j >= 0; j--){
                System.out.print((buffer[i] >> j ) & 1);
            }
            System.out.print(" ");
        }
        // Stampa gli ultimi bit anche se non fanno un ottetto
        for (int i = 7; i > 7-bitLength%8; i--){
            System.out.print((buffer[bitLength/8] >> i ) & 1);
        }
        System.out.println();
        System.out.println("------- Fine buffer -------");
    }

    // Copia una parte del buffer passato come parametro in questo buffer. Viene controllato solo il limite superiore di src
    public void setBuffer(byte[] src, int from, int to) {
        if (to > src.length)
            throw new IllegalArgumentException();
        for (int i = from; i < to; i++) {
            buffer[i-from] = src[i];
            bitLength+=8;
        }
    }

    public byte[] getBuffer(){
        return this.buffer;
    }

    public int getBitLength() {
        return bitLength;
    }

    // Ritorna il bit alla posizione position come intero 
    public int getBit(int position){
        int byteIndex = position / 8;
        int bitIndex = 7 - (position % 8);
        return buffer[byteIndex] >> bitIndex & 1;
    }

    // Ritorna quantity bit dalla posizione from in un array di interi contente come valori solo 0 o 1
    public int[] getBits(int from, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity deve essere maggiore di 0");
        }

        int[] bits = new int[quantity];

        for (int i = 0; i < quantity; i++) {
            int bitPos = from + i;
            int byteIndex = bitPos / 8;
            int bitIndex = 7 - (bitPos % 8); // MSB first
            bits[i] = (buffer[byteIndex] >> bitIndex) & 1;
        }

        return bits;
    }

    // Dal bit meno significativo (leftmost)
    public int[] getBitsReversed(int from, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity deve essere maggiore di 0");
        }

        int[] bits = new int[quantity];

        for (int i = 0; i < quantity; i++) {
            int bitPos = from + i;
            int byteIndex = bitPos / 8;
            int bitIndex = 7 - (bitPos % 8); // MSB first nel byte
            bits[quantity - 1 - i] = (buffer[byteIndex] >> bitIndex) & 1; // scrive invertito
        }

        return bits;
    }
}
