package Struct;

// Tutta una branca dell'algebra mi permette di associare le potenze di 2 in maniera biunivoca a numeri da 0 a 255 tramite operazioni
// bizzarre che usano il modulo e lo xor. Questo torna particolarmente utile nella divisione tra polinomi.
/*
EXP contiene i valori degli esponenti: EXP[2] significa chiedere il valore di 2^2 quindi 4.
Il LOG contiene i valori degli interi: LOG[2] significa chiedere il valore dell'esponente associato a 2, cioè 1 (2^1)
L'andamento non è lineare: LOG[3] è 25 per esempio. Obv EXP[25] = 3, cioè 2^25 = 3
*/ 
public final class GaloisField {

    public static final int[] EXP = new int[256];
    public static final int[] LOG = new int[256];

    static {
        EXP[0] = 1;

        for (int i = 1; i < 256; i++) {
            int value = EXP[i - 1] << 1;

            if (value >= 256) {
                value ^= 0x11D;   // polinomio primitivo usato nei QR
            }

            EXP[i] = value;
        }

        // Dagli exp è semplice riempire il log
        for (int i = 0; i < 255; i++) {
            LOG[EXP[i]] = i;
        }
    }

    // Moltiplicare, per esempio, 16 e 32 diventa fare 2^(4+5) (sommare gli esponenti, LOG) e poi tornare indietro, eventualmente 
    // calcolando il modulo 255 dell'exp se questo dovesse eccedere i 255 (obv, piuttosto che fare il controllo noi calcoliamo
    // sempre il modulo)
    public static int multiply(int a, int b) {
        if (a == 0 || b == 0) return 0;

        int logSum = LOG[a] + LOG[b];
        return EXP[logSum % 255];
    }

    public static int sum (int a, int b){
        return a ^ b;
    }
}