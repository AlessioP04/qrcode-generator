package Tables;

/* Ultima serie di bit (0) aggiunta in determinate versioni per riempire completamente lo spazio disponibile */
public final class QrRemainderBits {

    private static final int[] REMAINDER_BITS = new int[41];

    static {
        REMAINDER_BITS[1]  = 0;
        REMAINDER_BITS[2]  = 7;
        REMAINDER_BITS[3]  = 7;
        REMAINDER_BITS[4]  = 7;
        REMAINDER_BITS[5]  = 7;
        REMAINDER_BITS[6]  = 7;
        REMAINDER_BITS[7]  = 0;
        REMAINDER_BITS[8]  = 0;
        REMAINDER_BITS[9]  = 0;
        REMAINDER_BITS[10] = 0;
        REMAINDER_BITS[11] = 0;
        REMAINDER_BITS[12] = 0;
        REMAINDER_BITS[13] = 0;
        REMAINDER_BITS[14] = 3;
        REMAINDER_BITS[15] = 3;
        REMAINDER_BITS[16] = 3;
        REMAINDER_BITS[17] = 3;
        REMAINDER_BITS[18] = 3;
        REMAINDER_BITS[19] = 3;
        REMAINDER_BITS[20] = 3;
        REMAINDER_BITS[21] = 4;
        REMAINDER_BITS[22] = 4;
        REMAINDER_BITS[23] = 4;
        REMAINDER_BITS[24] = 4;
        REMAINDER_BITS[25] = 4;
        REMAINDER_BITS[26] = 4;
        REMAINDER_BITS[27] = 4;
        REMAINDER_BITS[28] = 3;
        REMAINDER_BITS[29] = 3;
        REMAINDER_BITS[30] = 3;
        REMAINDER_BITS[31] = 3;
        REMAINDER_BITS[32] = 3;
        REMAINDER_BITS[33] = 3;
        REMAINDER_BITS[34] = 3;
        REMAINDER_BITS[35] = 0;
        REMAINDER_BITS[36] = 0;
        REMAINDER_BITS[37] = 0;
        REMAINDER_BITS[38] = 0;
        REMAINDER_BITS[39] = 0;
        REMAINDER_BITS[40] = 0;
    }

    public static int get(int version) {
        return REMAINDER_BITS[version];
    }
}