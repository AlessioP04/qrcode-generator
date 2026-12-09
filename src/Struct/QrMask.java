package Struct;

import java.util.function.IntConsumer;

/*
Questa classe gestisce l'inserimento e la selezione della miglior maschera. All'interno di un metodo statico riceve come parametro
la matrice dei moduli del qrcode e su questa applica le giuste maschere effettuando opportune valutazioni.
Al termine dei controlli, ritorna il numero della maschera da applicare. Spetta alla classe chiamante applicare l'opportuna maschera
 */
public final class QrMask {

    private QrMask() {}   // impedisce l'istanziazione
    static final int MASCHERE = 8;

    // placeFormatBits inserisce nella matrice le format information relative alla maschera indicata: lo standard prevede
    // che la penalità venga calcolata sul simbolo completo, format information incluse
    public static int selectBestMask(byte[][] modules, IntConsumer placeFormatBits) {

        int bestMask = 0;
        int minPenalty = Integer.MAX_VALUE;
        for (int mask = 0; mask < MASCHERE; mask++) {

            applyMask(modules, mask);
            placeFormatBits.accept(mask);
            byte[][] denormalize = normalizeBits(modules);  // Porti i bit a 0/1 per calcolare in maniera efficiente la penalità
            int penalty = calculatePenalty(modules);
            denormalizeBits(modules, denormalize);  // Ritorno alla matrice originale 
            // Se ho ottenuto una penalità migliore, seleziono la relativa nuova maschera
            if (penalty < minPenalty) {
                minPenalty = penalty;
                bestMask = mask;
            }

            // rimuove la mask appena testata
            applyMask(modules, mask);
        }
        return bestMask;
    }


    
    // Applicazione maschera
    public static void applyMask(byte[][] modules, int mask) {

        int size = modules.length;

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {

                if (modules[y][x] > 1)
                    continue;

                if (maskCondition(mask, x, y)) {
                    modules[y][x] ^= 1;     // XOR (or esclusivo)
                }
            }
        }
    }


    
    // Verifica delle condizioni della maschera
    private static boolean maskCondition(int mask, int x, int y) {

        switch (mask) {

            case 0: return (x + y) % 2 == 0;

            case 1: return y % 2 == 0;

            case 2: return x % 3 == 0;

            case 3: return (x + y) % 3 == 0;

            case 4: return (y / 2 + x / 3) % 2 == 0;

            case 5: return (x * y % 2 + x * y % 3) == 0;

            case 6: return ((x * y % 2 + x * y % 3) % 2) == 0;

            case 7: return ((x + y) % 2 + (x * y) % 3) % 2 == 0;

            default: throw new IllegalArgumentException("Invalid mask");
        }
    }

    // Calcolo della penalità
    public static int calculatePenalty(byte[][] modules) {

        int penalty = 0;

        penalty += penaltyRule1(modules);
        penalty += penaltyRule2(modules);
        penalty += penaltyRule3(modules);
        penalty += penaltyRule4(modules);

        return penalty;
    }


    
    // 4 Algoritmi per il calcolo della penalità

    // 5 o più moduli dello stesso colore in fila o in colonna
    private static int penaltyRule1(byte[][] modules) {
        int size = modules.length;
        int penalty = 0;

        // Controllo orizzontale
        for (int row = 0; row < size; row++) {
            int count = 1;
            int prev = modules[row][0];

            for (int col = 1; col < size; col++) {
                int current = modules[row][col];

                if (current == prev) {
                    count++;
                    if (count == 5) penalty += 3;
                    else if (count > 5) penalty += 1;
                } else {
                    prev = current;
                    count = 1;
                }
            }
        }
        // Controllo verticale
        for (int col = 0; col < size; col++) {
            int count = 1;
            int prev = modules[0][col];

            for (int row = 1; row < size; row++) {
                int current = modules[row][col];

                if (current == prev) {
                    count++;
                    if (count == 5) penalty += 3;
                    else if (count > 5) penalty += 1;
                } else {
                    prev = current;
                    count = 1;
                }
            }
        }

        return penalty;
    }

    // Quadrati 2x2 
    private static int penaltyRule2(byte[][] modules) {
        int size = modules.length;
        int penalty = 0;
        int bit = 3;
        for (int row = 0; row < size - 1; row++){
            for (int col = 0; col < size - 1; col++){
                bit = modules[row][col];
                if (modules[row+1][col] == bit && modules[row][col+1] == bit && modules[row+1][col+1] == bit){
                    penalty+=3;
                }
            }
        }
        
        return penalty;
    }

    // Pattern particolare 1,0,1,1,1,0,1 seguito da quattro 0. Molto fastidioso perchè simile al finder
    private static int penaltyRule3(byte[][] modules) {
        int size = modules.length;
        int penalty = 0;

        for (int row = 0; row < size; row++) {
            for (int col = 0; col <= size - 11; col++) {

                if (modules[row][col]     == 1 && modules[row][col+1]   == 0 && modules[row][col+2]   == 1 &&
                    modules[row][col+3]   == 1 && modules[row][col+4]   == 1 && modules[row][col+5]   == 0 &&
                    modules[row][col+6]   == 1 && modules[row][col+7]   == 0 && modules[row][col+8]   == 0 &&
                    modules[row][col+9]   == 0 && modules[row][col+10]  == 0) {
                    penalty += 40;
                }

                if (modules[row][col]     == 0 && modules[row][col+1]   == 0 && modules[row][col+2]   == 0 &&
                    modules[row][col+3]   == 0 && modules[row][col+4]   == 1 && modules[row][col+5]   == 0 &&
                    modules[row][col+6]   == 1 && modules[row][col+7]   == 1 && modules[row][col+8]   == 1 &&
                    modules[row][col+9]   == 0 && modules[row][col+10]  == 1) {
                    penalty += 40;
                }
            }
        }

        for (int col = 0; col < size; col++) {
            for (int row = 0; row <= size - 11; row++) {

                if (modules[row]   [col]  == 1 && modules[row+1] [col]  == 0 && modules[row+2] [col]  == 1 &&
                    modules[row+3] [col]  == 1 && modules[row+4] [col]  == 1 && modules[row+5] [col]  == 0 &&
                    modules[row+6] [col]  == 1 && modules[row+7] [col]  == 0 && modules[row+8] [col]  == 0 &&
                    modules[row+9] [col]  == 0 && modules[row+10][col]  == 0) {
                    penalty += 40;
                }

                if (modules[row]   [col]  == 0 && modules[row+1] [col]  == 0 && modules[row+2] [col]  == 0 &&
                    modules[row+3] [col]  == 0 && modules[row+4] [col]  == 1 && modules[row+5] [col]  == 0 &&
                    modules[row+6] [col]  == 1 && modules[row+7] [col]  == 1 && modules[row+8] [col]  == 1 &&
                    modules[row+9] [col]  == 0 && modules[row+10][col]  == 1) {
                    penalty += 40;
                }
            }
        }
        
        return penalty;
    }

    // Percentuale di neri rispetto al totale. Poco rilevante.
    private static int penaltyRule4(byte[][] modules) {
        int size = modules.length;
        int penalty = 0;
        int blackCount = 0;
        int totalCount = size*size;
        for (int row = 0; row < size; row++){
            for (int col = 0; col < size; col++){
                if (modules[row][col] == 1) blackCount++;
            }
        }
        float blackPercentage = (float)blackCount/totalCount*100;
        int prevMultiple = 0;
        int nextMultiple = 0;
        for (int i = 5; i < 100; i +=5){
            if (i/blackPercentage >= 1){
                prevMultiple = i - 5;
                nextMultiple = i;
                break;
            }
        }
        prevMultiple -= 50;
        nextMultiple -= 50;
        penalty = Math.min(Math.abs(prevMultiple)/5, Math.abs(nextMultiple)/5) * 10;
        
        return penalty;
    }


    // Normalizzo tutti i bit della griglia portando i valori a 0/1. Memorizzo in un altro array tali valori per poterli riaggiungere dopo
    private static byte[][] normalizeBits(byte[][] modules){
        int size = modules.length;
        byte[][] toAdd = new byte[size][size];  // Bit da riaggiungere successivamente
        for (int x = 0; x < size; x++){
            for (int y = 0; y < size; y++){
                if (modules[x][y] > 1) {
                    toAdd[x][y] = 2;
                    modules[x][y] -= 2;
                }
            }
        }
        return toAdd;
    }

    // Riaggiunge i bit rimossi precendetemente così da permette l'applicazione della maschera successiva
    private static void denormalizeBits(byte[][] modules, byte[][] toAdd){
        int size = modules.length;
        for (int x = 0; x < size; x++){
            for (int y = 0; y < size; y++){
                    modules[x][y] += toAdd[x][y];
            }
        }
    }
}