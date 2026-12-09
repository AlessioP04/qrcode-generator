package Tables;

import Qr.DataGenerator.Mode;
// [version][codifica] = bit per il charCountIndicator
public final class CharCountIndicator {
    public static final int[][] CHARCOUNT = new int[3][4];
    static{
        CHARCOUNT[0] = new int[]{10, 9, 8, 8};
        CHARCOUNT[1] = new int[]{12, 11, 16, 10};
        CHARCOUNT[2] = new int[]{14, 13, 16, 12};
    }

    public static int getCharCountIndicator(int version, Mode mode){
        if(version < 0 || version > 40)
            throw new IllegalArgumentException();
        int group;
        if (version <= 9) group = 0;
        else if (version>=10 && version <= 26) group = 1;
        else group = 2;
        return CHARCOUNT[group][mode.ordinal()];
    }
}
