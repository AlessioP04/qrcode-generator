package Tables;
import Qr.DataGenerator.ErrorCorrectionLevel;
/*
In base al tipo di codifica e alla versione saranno disponbili un certo numero di codewords per i dati e per l'error correction
In particolare si suddivide il qrcode in due gruppi, ognuno caratterizzato da un certo numero di blocchi (II e IV parametro)
e da un certo numero di Data Codewords per blocco. (III e V parametro) 
Gli error codewords per blocco sono uguali sia nel primo che nel secondo gruppo e vengono quindi
indicati una sola volta (I parametro)
Ovviamente il I parametro nell'array sarò in posizione [0]
*/
public final class EcTables {

    private static final int[][][] CAPACITY = new int[41][4][5];

    static {

        CAPACITY[1][ErrorCorrectionLevel.L.ordinal()] = new int[]{7,1,19,0,0};
        CAPACITY[1][ErrorCorrectionLevel.M.ordinal()] = new int[]{10,1,16,0,0};
        CAPACITY[1][ErrorCorrectionLevel.Q.ordinal()] = new int[]{13,1,13,0,0};
        CAPACITY[1][ErrorCorrectionLevel.H.ordinal()] = new int[]{17,1,9,0,0};

        CAPACITY[2][ErrorCorrectionLevel.L.ordinal()] = new int[]{10,1,34,0,0};
        CAPACITY[2][ErrorCorrectionLevel.M.ordinal()] = new int[]{16,1,28,0,0};
        CAPACITY[2][ErrorCorrectionLevel.Q.ordinal()] = new int[]{22,1,22,0,0};
        CAPACITY[2][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,1,16,0,0};

        CAPACITY[3][ErrorCorrectionLevel.L.ordinal()] = new int[]{15,1,55,0,0};
        CAPACITY[3][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,1,44,0,0};
        CAPACITY[3][ErrorCorrectionLevel.Q.ordinal()] = new int[]{18,2,17,0,0};
        CAPACITY[3][ErrorCorrectionLevel.H.ordinal()] = new int[]{22,2,13,0,0};

        CAPACITY[4][ErrorCorrectionLevel.L.ordinal()] = new int[]{20,1,80,0,0};
        CAPACITY[4][ErrorCorrectionLevel.M.ordinal()] = new int[]{18,2,32,0,0};
        CAPACITY[4][ErrorCorrectionLevel.Q.ordinal()] = new int[]{26,2,24,0,0};
        CAPACITY[4][ErrorCorrectionLevel.H.ordinal()] = new int[]{16,4,9,0,0};

        CAPACITY[5][ErrorCorrectionLevel.L.ordinal()] = new int[]{26,1,108,0,0};
        CAPACITY[5][ErrorCorrectionLevel.M.ordinal()] = new int[]{24,2,43,0,0};
        CAPACITY[5][ErrorCorrectionLevel.Q.ordinal()] = new int[]{18,2,15,2,16};
        CAPACITY[5][ErrorCorrectionLevel.H.ordinal()] = new int[]{22,2,11,2,12};

        CAPACITY[6][ErrorCorrectionLevel.L.ordinal()] = new int[]{18,2,68,0,0};
        CAPACITY[6][ErrorCorrectionLevel.M.ordinal()] = new int[]{16,4,27,0,0};
        CAPACITY[6][ErrorCorrectionLevel.Q.ordinal()] = new int[]{24,4,19,0,0};
        CAPACITY[6][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,4,15,0,0};

        CAPACITY[7][ErrorCorrectionLevel.L.ordinal()] = new int[]{20,2,78,0,0};
        CAPACITY[7][ErrorCorrectionLevel.M.ordinal()] = new int[]{18,4,31,0,0};
        CAPACITY[7][ErrorCorrectionLevel.Q.ordinal()] = new int[]{18,2,14,4,15};
        CAPACITY[7][ErrorCorrectionLevel.H.ordinal()] = new int[]{26,4,13,1,14};

        CAPACITY[8][ErrorCorrectionLevel.L.ordinal()] = new int[]{24,2,97,0,0};
        CAPACITY[8][ErrorCorrectionLevel.M.ordinal()] = new int[]{22,2,38,2,39};
        CAPACITY[8][ErrorCorrectionLevel.Q.ordinal()] = new int[]{22,4,18,2,19};
        CAPACITY[8][ErrorCorrectionLevel.H.ordinal()] = new int[]{26,4,14,2,15};

        CAPACITY[9][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,2,116,0,0};
        CAPACITY[9][ErrorCorrectionLevel.M.ordinal()] = new int[]{22,3,36,2,37};
        CAPACITY[9][ErrorCorrectionLevel.Q.ordinal()] = new int[]{20,4,16,4,17};
        CAPACITY[9][ErrorCorrectionLevel.H.ordinal()] = new int[]{24,4,12,4,13};

        CAPACITY[10][ErrorCorrectionLevel.L.ordinal()] = new int[]{18,2,68,2,69};
        CAPACITY[10][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,4,43,1,44};
        CAPACITY[10][ErrorCorrectionLevel.Q.ordinal()] = new int[]{24,6,19,2,20};
        CAPACITY[10][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,6,15,2,16};

        CAPACITY[11][ErrorCorrectionLevel.L.ordinal()] = new int[]{20,4,81,0,0};
        CAPACITY[11][ErrorCorrectionLevel.M.ordinal()] = new int[]{30,1,50,4,51};
        CAPACITY[11][ErrorCorrectionLevel.Q.ordinal()] = new int[]{28,4,22,4,23};
        CAPACITY[11][ErrorCorrectionLevel.H.ordinal()] = new int[]{24,3,12,8,13};

        CAPACITY[12][ErrorCorrectionLevel.L.ordinal()] = new int[]{24,2,92,2,93};
        CAPACITY[12][ErrorCorrectionLevel.M.ordinal()] = new int[]{22,6,36,2,37};
        CAPACITY[12][ErrorCorrectionLevel.Q.ordinal()] = new int[]{26,4,20,6,21};
        CAPACITY[12][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,7,14,4,15};

        CAPACITY[13][ErrorCorrectionLevel.L.ordinal()] = new int[]{26,4,107,0,0};
        CAPACITY[13][ErrorCorrectionLevel.M.ordinal()] = new int[]{22,8,37,1,38};
        CAPACITY[13][ErrorCorrectionLevel.Q.ordinal()] = new int[]{24,8,20,4,21};
        CAPACITY[13][ErrorCorrectionLevel.H.ordinal()] = new int[]{22,12,11,4,12};

        CAPACITY[14][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,3,115,1,116};
        CAPACITY[14][ErrorCorrectionLevel.M.ordinal()] = new int[]{24,4,40,5,41};
        CAPACITY[14][ErrorCorrectionLevel.Q.ordinal()] = new int[]{20,11,16,5,17};
        CAPACITY[14][ErrorCorrectionLevel.H.ordinal()] = new int[]{24,11,12,5,13};

        CAPACITY[15][ErrorCorrectionLevel.L.ordinal()] = new int[]{22,5,87,1,88};
        CAPACITY[15][ErrorCorrectionLevel.M.ordinal()] = new int[]{24,5,41,5,42};
        CAPACITY[15][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,5,24,7,25};
        CAPACITY[15][ErrorCorrectionLevel.H.ordinal()] = new int[]{24,11,12,7,13};

        CAPACITY[16][ErrorCorrectionLevel.L.ordinal()] = new int[]{24,5,98,1,99};
        CAPACITY[16][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,7,45,3,46};
        CAPACITY[16][ErrorCorrectionLevel.Q.ordinal()] = new int[]{24,15,19,2,20};
        CAPACITY[16][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,3,15,13,16};

        CAPACITY[17][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,1,107,5,108};
        CAPACITY[17][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,10,46,1,47};
        CAPACITY[17][ErrorCorrectionLevel.Q.ordinal()] = new int[]{28,1,22,15,23};
        CAPACITY[17][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,2,14,17,15};

        CAPACITY[18][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,5,120,1,121};
        CAPACITY[18][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,9,43,4,44};
        CAPACITY[18][ErrorCorrectionLevel.Q.ordinal()] = new int[]{28,17,22,1,23};
        CAPACITY[18][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,2,14,19,15};

        CAPACITY[19][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,3,113,4,114};
        CAPACITY[19][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,3,44,11,45};
        CAPACITY[19][ErrorCorrectionLevel.Q.ordinal()] = new int[]{26,17,21,4,22};
        CAPACITY[19][ErrorCorrectionLevel.H.ordinal()] = new int[]{26,9,13,16,14};

        CAPACITY[20][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,3,107,5,108};
        CAPACITY[20][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,3,41,13,42};
        CAPACITY[20][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,15,24,5,25};
        CAPACITY[20][ErrorCorrectionLevel.H.ordinal()] = new int[]{28,15,15,10,16};

        CAPACITY[21][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,4,116,4,117};
        CAPACITY[21][ErrorCorrectionLevel.M.ordinal()] = new int[]{26,17,42,0,0};
        CAPACITY[21][ErrorCorrectionLevel.Q.ordinal()] = new int[]{28,17,22,6,23};
        CAPACITY[21][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,19,16,6,17};

        CAPACITY[22][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,2,111,7,112};
        CAPACITY[22][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,17,46,0,0};
        CAPACITY[22][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,7,24,16,25};
        CAPACITY[22][ErrorCorrectionLevel.H.ordinal()] = new int[]{24,34,13,0,0};

        CAPACITY[23][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,4,121,5,122};
        CAPACITY[23][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,4,47,14,48};
        CAPACITY[23][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,11,24,14,25};
        CAPACITY[23][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,16,15,14,16};

        CAPACITY[24][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,6,117,4,118};
        CAPACITY[24][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,6,45,14,46};
        CAPACITY[24][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,11,24,16,25};
        CAPACITY[24][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,30,16,2,17};

        CAPACITY[25][ErrorCorrectionLevel.L.ordinal()] = new int[]{26,8,106,4,107};
        CAPACITY[25][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,8,47,13,48};
        CAPACITY[25][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,7,24,22,25};
        CAPACITY[25][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,22,15,13,16};

        CAPACITY[26][ErrorCorrectionLevel.L.ordinal()] = new int[]{28,10,114,2,115};
        CAPACITY[26][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,19,46,4,47};
        CAPACITY[26][ErrorCorrectionLevel.Q.ordinal()] = new int[]{28,28,22,6,23};
        CAPACITY[26][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,33,16,4,17};

        CAPACITY[27][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,8,122,4,123};
        CAPACITY[27][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,22,45,3,46};
        CAPACITY[27][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,8,23,26,24};
        CAPACITY[27][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,12,15,28,16};

        CAPACITY[28][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,3,117,10,118};
        CAPACITY[28][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,3,45,23,46};
        CAPACITY[28][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,4,24,31,25};
        CAPACITY[28][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,11,15,31,16};

        CAPACITY[29][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,7,116,7,117};
        CAPACITY[29][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,21,45,7,46};
        CAPACITY[29][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,1,23,37,24};
        CAPACITY[29][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,19,15,26,16};

        CAPACITY[30][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,5,115,10,116};
        CAPACITY[30][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,19,47,10,48};
        CAPACITY[30][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,15,24,25,25};
        CAPACITY[30][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,23,15,25,16};

        CAPACITY[31][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,13,115,3,116};
        CAPACITY[31][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,2,46,29,47};
        CAPACITY[31][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,42,24,1,25};
        CAPACITY[31][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,23,15,28,16};

        CAPACITY[32][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,17,115,0,0};
        CAPACITY[32][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,10,46,23,47};
        CAPACITY[32][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,10,24,35,25};
        CAPACITY[32][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,19,15,35,16};

        CAPACITY[33][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,17,115,1,116};
        CAPACITY[33][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,14,46,21,47};
        CAPACITY[33][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,29,24,19,25};
        CAPACITY[33][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,11,15,46,16};

        CAPACITY[34][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,13,115,6,116};
        CAPACITY[34][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,14,46,23,47};
        CAPACITY[34][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,44,24,7,25};
        CAPACITY[34][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,59,16,1,17};

        CAPACITY[35][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,12,121,7,122};
        CAPACITY[35][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,12,47,26,48};
        CAPACITY[35][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,39,24,14,25};
        CAPACITY[35][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,22,15,41,16};

        CAPACITY[36][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,6,121,14,122};
        CAPACITY[36][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,6,47,34,48};
        CAPACITY[36][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,46,24,10,25};
        CAPACITY[36][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,2,15,64,16};

        CAPACITY[37][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,17,122,4,123};
        CAPACITY[37][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,29,46,14,47};
        CAPACITY[37][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,49,24,10,25};
        CAPACITY[37][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,24,15,46,16};

        CAPACITY[38][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,4,122,18,123};
        CAPACITY[38][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,13,46,32,47};
        CAPACITY[38][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,48,24,14,25};
        CAPACITY[38][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,42,15,32,16};

        CAPACITY[39][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,20,117,4,118};
        CAPACITY[39][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,40,47,7,48};
        CAPACITY[39][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,43,24,22,25};
        CAPACITY[39][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,10,15,67,16};

        CAPACITY[40][ErrorCorrectionLevel.L.ordinal()] = new int[]{30,19,118,6,119};
        CAPACITY[40][ErrorCorrectionLevel.M.ordinal()] = new int[]{28,18,47,31,48};
        CAPACITY[40][ErrorCorrectionLevel.Q.ordinal()] = new int[]{30,34,24,34,25};
        CAPACITY[40][ErrorCorrectionLevel.H.ordinal()] = new int[]{30,20,15,61,16};
    }

    // Ritorna il numero totale di Data CodeWords, quindi la somma dei prodotti dei blocchi dei gruppi 1 e 2 con il rispettivo
    // numero di parole per blocco in quel gruppo ([1]*[2] + [3]*[4])
    public static int getTotalNumberDataCodewords(int version, ErrorCorrectionLevel ecLevel){
        return CAPACITY[version][ecLevel.ordinal()][1]*CAPACITY[version][ecLevel.ordinal()][2]+
                CAPACITY[version][ecLevel.ordinal()][3]*CAPACITY[version][ecLevel.ordinal()][4];
    }

    // Restituisce la colonna zero, numero di error codewords per ogni blocco
    public static int getNumberErrorCodewords(int version, ErrorCorrectionLevel ecLevel){
        return CAPACITY[version][ecLevel.ordinal()][0];
    }

    public static int[] getRow(int version, ErrorCorrectionLevel ecLevel){
        return CAPACITY[version][ecLevel.ordinal()];
    }
}