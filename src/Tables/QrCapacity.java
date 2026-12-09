package Tables;
import Qr.DataGenerator.ErrorCorrectionLevel;
import Qr.DataGenerator.Mode;

// [version][ecLevel.ordinal()][mode.ordinal()] = byte capacity del qrCode
public final class QrCapacity {
    
    private static final int[][][] CAPACITY = new int[41][4][4];
    static {

        // Version 1
        CAPACITY[1][ErrorCorrectionLevel.L.ordinal()] = new int[]{41, 25, 17, 10};
        CAPACITY[1][ErrorCorrectionLevel.M.ordinal()] = new int[]{34, 20, 14, 8};
        CAPACITY[1][ErrorCorrectionLevel.Q.ordinal()] = new int[]{27, 16, 11, 7};
        CAPACITY[1][ErrorCorrectionLevel.H.ordinal()] = new int[]{17, 10, 7, 4};

        // Version 2
        CAPACITY[2][ErrorCorrectionLevel.L.ordinal()] = new int[]{77, 47, 32, 20};
        CAPACITY[2][ErrorCorrectionLevel.M.ordinal()] = new int[]{63, 38, 26, 16};
        CAPACITY[2][ErrorCorrectionLevel.Q.ordinal()] = new int[]{48, 29, 20, 12};
        CAPACITY[2][ErrorCorrectionLevel.H.ordinal()] = new int[]{34, 20, 14, 8};

        // Version 3
        CAPACITY[3][ErrorCorrectionLevel.L.ordinal()] = new int[]{127, 77, 53, 32};
        CAPACITY[3][ErrorCorrectionLevel.M.ordinal()] = new int[]{101, 61, 42, 26};
        CAPACITY[3][ErrorCorrectionLevel.Q.ordinal()] = new int[]{77, 47, 32, 20};
        CAPACITY[3][ErrorCorrectionLevel.H.ordinal()] = new int[]{58, 35, 24, 15};

        // Version 4
        CAPACITY[4][ErrorCorrectionLevel.L.ordinal()] = new int[]{187, 114, 78, 48};
        CAPACITY[4][ErrorCorrectionLevel.M.ordinal()] = new int[]{149, 90, 62, 38};
        CAPACITY[4][ErrorCorrectionLevel.Q.ordinal()] = new int[]{111, 67, 46, 28};
        CAPACITY[4][ErrorCorrectionLevel.H.ordinal()] = new int[]{82, 50, 34, 21};

        // Version 5
        CAPACITY[5][ErrorCorrectionLevel.L.ordinal()] = new int[]{255, 154, 106, 65};
        CAPACITY[5][ErrorCorrectionLevel.M.ordinal()] = new int[]{202, 122, 84, 52};
        CAPACITY[5][ErrorCorrectionLevel.Q.ordinal()] = new int[]{144, 87, 60, 37};
        CAPACITY[5][ErrorCorrectionLevel.H.ordinal()] = new int[]{106, 64, 44, 27};

        // Version 6
        CAPACITY[6][ErrorCorrectionLevel.L.ordinal()] = new int[]{322, 195, 134, 82};
        CAPACITY[6][ErrorCorrectionLevel.M.ordinal()] = new int[]{255, 154, 106, 65};
        CAPACITY[6][ErrorCorrectionLevel.Q.ordinal()] = new int[]{178, 108, 74, 45};
        CAPACITY[6][ErrorCorrectionLevel.H.ordinal()] = new int[]{139, 84, 58, 36};

        // Version 7
        CAPACITY[7][ErrorCorrectionLevel.L.ordinal()] = new int[]{370, 224, 154, 95};
        CAPACITY[7][ErrorCorrectionLevel.M.ordinal()] = new int[]{293, 178, 122, 75};
        CAPACITY[7][ErrorCorrectionLevel.Q.ordinal()] = new int[]{207, 125, 86, 53};
        CAPACITY[7][ErrorCorrectionLevel.H.ordinal()] = new int[]{154, 93, 64, 39};

        // Version 8
        CAPACITY[8][ErrorCorrectionLevel.L.ordinal()] = new int[]{461, 279, 192, 118};
        CAPACITY[8][ErrorCorrectionLevel.M.ordinal()] = new int[]{365, 221, 152, 93};
        CAPACITY[8][ErrorCorrectionLevel.Q.ordinal()] = new int[]{259, 157, 108, 66};
        CAPACITY[8][ErrorCorrectionLevel.H.ordinal()] = new int[]{202, 122, 84, 52};

        // Version 9
        CAPACITY[9][ErrorCorrectionLevel.L.ordinal()] = new int[]{552, 335, 230, 141};
        CAPACITY[9][ErrorCorrectionLevel.M.ordinal()] = new int[]{432, 262, 180, 111};
        CAPACITY[9][ErrorCorrectionLevel.Q.ordinal()] = new int[]{312, 189, 130, 80};
        CAPACITY[9][ErrorCorrectionLevel.H.ordinal()] = new int[]{235, 143, 98, 60};

        // Version 10
        CAPACITY[10][ErrorCorrectionLevel.L.ordinal()] = new int[]{652, 395, 271, 167};
        CAPACITY[10][ErrorCorrectionLevel.M.ordinal()] = new int[]{513, 311, 213, 131};
        CAPACITY[10][ErrorCorrectionLevel.Q.ordinal()] = new int[]{364, 221, 151, 93};
        CAPACITY[10][ErrorCorrectionLevel.H.ordinal()] = new int[]{288, 174, 119, 74};

        // Version 11
        CAPACITY[11][ErrorCorrectionLevel.L.ordinal()] = new int[]{772, 468, 321, 198};
        CAPACITY[11][ErrorCorrectionLevel.M.ordinal()] = new int[]{604, 366, 251, 155};
        CAPACITY[11][ErrorCorrectionLevel.Q.ordinal()] = new int[]{427, 259, 177, 109};
        CAPACITY[11][ErrorCorrectionLevel.H.ordinal()] = new int[]{331, 200, 137, 85};

        // Version 12
        CAPACITY[12][ErrorCorrectionLevel.L.ordinal()] = new int[]{883, 535, 367, 226};
        CAPACITY[12][ErrorCorrectionLevel.M.ordinal()] = new int[]{691, 419, 287, 177};
        CAPACITY[12][ErrorCorrectionLevel.Q.ordinal()] = new int[]{489, 296, 203, 125};
        CAPACITY[12][ErrorCorrectionLevel.H.ordinal()] = new int[]{374, 227, 155, 96};

        // Version 13
        CAPACITY[13][ErrorCorrectionLevel.L.ordinal()] = new int[]{1022, 619, 425, 262};
        CAPACITY[13][ErrorCorrectionLevel.M.ordinal()] = new int[]{796, 483, 331, 204};
        CAPACITY[13][ErrorCorrectionLevel.Q.ordinal()] = new int[]{580, 352, 241, 149};
        CAPACITY[13][ErrorCorrectionLevel.H.ordinal()] = new int[]{427, 259, 177, 109};

        // Version 14
        CAPACITY[14][ErrorCorrectionLevel.L.ordinal()] = new int[]{1101, 667, 458, 282};
        CAPACITY[14][ErrorCorrectionLevel.M.ordinal()] = new int[]{871, 528, 362, 223};
        CAPACITY[14][ErrorCorrectionLevel.Q.ordinal()] = new int[]{621, 376, 258, 159};
        CAPACITY[14][ErrorCorrectionLevel.H.ordinal()] = new int[]{468, 283, 194, 120};

        // Version 15
        CAPACITY[15][ErrorCorrectionLevel.L.ordinal()] = new int[]{1250, 758, 520, 320};
        CAPACITY[15][ErrorCorrectionLevel.M.ordinal()] = new int[]{991, 600, 412, 254};
        CAPACITY[15][ErrorCorrectionLevel.Q.ordinal()] = new int[]{703, 426, 292, 180};
        CAPACITY[15][ErrorCorrectionLevel.H.ordinal()] = new int[]{530, 321, 220, 136};

        // Version 16
        CAPACITY[16][ErrorCorrectionLevel.L.ordinal()] = new int[]{1408, 854, 586, 361};
        CAPACITY[16][ErrorCorrectionLevel.M.ordinal()] = new int[]{1082, 656, 450, 277};
        CAPACITY[16][ErrorCorrectionLevel.Q.ordinal()] = new int[]{775, 470, 322, 198};
        CAPACITY[16][ErrorCorrectionLevel.H.ordinal()] = new int[]{602, 365, 250, 154};

        // Version 17
        CAPACITY[17][ErrorCorrectionLevel.L.ordinal()] = new int[]{1548, 938, 644, 397};
        CAPACITY[17][ErrorCorrectionLevel.M.ordinal()] = new int[]{1212, 734, 504, 310};
        CAPACITY[17][ErrorCorrectionLevel.Q.ordinal()] = new int[]{876, 531, 364, 224};
        CAPACITY[17][ErrorCorrectionLevel.H.ordinal()] = new int[]{674, 408, 280, 173};

        // Version 18
        CAPACITY[18][ErrorCorrectionLevel.L.ordinal()] = new int[]{1725, 1046, 718, 442};
        CAPACITY[18][ErrorCorrectionLevel.M.ordinal()] = new int[]{1346, 816, 560, 345};
        CAPACITY[18][ErrorCorrectionLevel.Q.ordinal()] = new int[]{948, 574, 394, 243};
        CAPACITY[18][ErrorCorrectionLevel.H.ordinal()] = new int[]{746, 452, 310, 191};

        // Version 19
        CAPACITY[19][ErrorCorrectionLevel.L.ordinal()] = new int[]{1903, 1153, 792, 488};
        CAPACITY[19][ErrorCorrectionLevel.M.ordinal()] = new int[]{1500, 909, 624, 384};
        CAPACITY[19][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1063, 644, 442, 272};
        CAPACITY[19][ErrorCorrectionLevel.H.ordinal()] = new int[]{813, 493, 338, 208};

        // Version 20
        CAPACITY[20][ErrorCorrectionLevel.L.ordinal()] = new int[]{2061, 1249, 858, 528};
        CAPACITY[20][ErrorCorrectionLevel.M.ordinal()] = new int[]{1600, 970, 666, 410};
        CAPACITY[20][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1159, 702, 482, 297};
        CAPACITY[20][ErrorCorrectionLevel.H.ordinal()] = new int[]{919, 557, 382, 235};

        // Version 21
        CAPACITY[21][ErrorCorrectionLevel.L.ordinal()] = new int[]{2232, 1352, 929, 572};
        CAPACITY[21][ErrorCorrectionLevel.M.ordinal()] = new int[]{1708, 1035, 711, 438};
        CAPACITY[21][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1224, 742, 509, 314};
        CAPACITY[21][ErrorCorrectionLevel.H.ordinal()] = new int[]{969, 587, 403, 248};

        // Version 22
        CAPACITY[22][ErrorCorrectionLevel.L.ordinal()] = new int[]{2409, 1460, 1003, 618};
        CAPACITY[22][ErrorCorrectionLevel.M.ordinal()] = new int[]{1872, 1134, 779, 480};
        CAPACITY[22][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1358, 823, 565, 348};
        CAPACITY[22][ErrorCorrectionLevel.H.ordinal()] = new int[]{1056, 640, 439, 270};

        // Version 23
        CAPACITY[23][ErrorCorrectionLevel.L.ordinal()] = new int[]{2620, 1588, 1091, 672};
        CAPACITY[23][ErrorCorrectionLevel.M.ordinal()] = new int[]{2059, 1248, 857, 528};
        CAPACITY[23][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1468, 890, 611, 376};
        CAPACITY[23][ErrorCorrectionLevel.H.ordinal()] = new int[]{1108, 672, 461, 284};

        // Version 24
        CAPACITY[24][ErrorCorrectionLevel.L.ordinal()] = new int[]{2812, 1704, 1171, 721};
        CAPACITY[24][ErrorCorrectionLevel.M.ordinal()] = new int[]{2188, 1326, 911, 561};
        CAPACITY[24][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1588, 963, 661, 407};
        CAPACITY[24][ErrorCorrectionLevel.H.ordinal()] = new int[]{1228, 744, 511, 315};

        // Version 25
        CAPACITY[25][ErrorCorrectionLevel.L.ordinal()] = new int[]{3057, 1853, 1273, 784};
        CAPACITY[25][ErrorCorrectionLevel.M.ordinal()] = new int[]{2395, 1451, 997, 614};
        CAPACITY[25][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1718, 1041, 715, 440};
        CAPACITY[25][ErrorCorrectionLevel.H.ordinal()] = new int[]{1286, 779, 535, 330};

        // Version 26
        CAPACITY[26][ErrorCorrectionLevel.L.ordinal()] = new int[]{3283, 1990, 1367, 842};
        CAPACITY[26][ErrorCorrectionLevel.M.ordinal()] = new int[]{2544, 1542, 1059, 652};
        CAPACITY[26][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1804, 1094, 751, 462};
        CAPACITY[26][ErrorCorrectionLevel.H.ordinal()] = new int[]{1425, 864, 593, 365};

        // Version 27
        CAPACITY[27][ErrorCorrectionLevel.L.ordinal()] = new int[]{3517, 2132, 1465, 902};
        CAPACITY[27][ErrorCorrectionLevel.M.ordinal()] = new int[]{2701, 1637, 1125, 692};
        CAPACITY[27][ErrorCorrectionLevel.Q.ordinal()] = new int[]{1933, 1172, 805, 496};
        CAPACITY[27][ErrorCorrectionLevel.H.ordinal()] = new int[]{1501, 910, 625, 385};

        // Version 28
        CAPACITY[28][ErrorCorrectionLevel.L.ordinal()] = new int[]{3669, 2223, 1528, 940};
        CAPACITY[28][ErrorCorrectionLevel.M.ordinal()] = new int[]{2857, 1732, 1190, 732};
        CAPACITY[28][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2085, 1263, 868, 534};
        CAPACITY[28][ErrorCorrectionLevel.H.ordinal()] = new int[]{1581, 958, 658, 405};

        // Version 29
        CAPACITY[29][ErrorCorrectionLevel.L.ordinal()] = new int[]{3909, 2369, 1628, 1002};
        CAPACITY[29][ErrorCorrectionLevel.M.ordinal()] = new int[]{3035, 1839, 1264, 778};
        CAPACITY[29][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2181, 1322, 908, 559};
        CAPACITY[29][ErrorCorrectionLevel.H.ordinal()] = new int[]{1677, 1016, 698, 430};

        // Version 30
        CAPACITY[30][ErrorCorrectionLevel.L.ordinal()] = new int[]{4158, 2520, 1732, 1066};
        CAPACITY[30][ErrorCorrectionLevel.M.ordinal()] = new int[]{3289, 1994, 1370, 843};
        CAPACITY[30][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2358, 1429, 982, 604};
        CAPACITY[30][ErrorCorrectionLevel.H.ordinal()] = new int[]{1782, 1080, 742, 457};

        // Version 31
        CAPACITY[31][ErrorCorrectionLevel.L.ordinal()] = new int[]{4417, 2677, 1840, 1132};
        CAPACITY[31][ErrorCorrectionLevel.M.ordinal()] = new int[]{3486, 2113, 1452, 894};
        CAPACITY[31][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2473, 1499, 1030, 634};
        CAPACITY[31][ErrorCorrectionLevel.H.ordinal()] = new int[]{1897, 1150, 790, 486};

        // Version 32
        CAPACITY[32][ErrorCorrectionLevel.L.ordinal()] = new int[]{4686, 2840, 1952, 1201};
        CAPACITY[32][ErrorCorrectionLevel.M.ordinal()] = new int[]{3693, 2238, 1538, 947};
        CAPACITY[32][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2670, 1618, 1112, 684};
        CAPACITY[32][ErrorCorrectionLevel.H.ordinal()] = new int[]{2022, 1226, 842, 518};

        // Version 33
        CAPACITY[33][ErrorCorrectionLevel.L.ordinal()] = new int[]{4965, 3009, 2068, 1273};
        CAPACITY[33][ErrorCorrectionLevel.M.ordinal()] = new int[]{3909, 2369, 1628, 1002};
        CAPACITY[33][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2805, 1700, 1168, 719};
        CAPACITY[33][ErrorCorrectionLevel.H.ordinal()] = new int[]{2157, 1307, 898, 553};

        // Version 34
        CAPACITY[34][ErrorCorrectionLevel.L.ordinal()] = new int[]{5253, 3183, 2188, 1347};
        CAPACITY[34][ErrorCorrectionLevel.M.ordinal()] = new int[]{4134, 2506, 1722, 1060};
        CAPACITY[34][ErrorCorrectionLevel.Q.ordinal()] = new int[]{2949, 1787, 1228, 756};
        CAPACITY[34][ErrorCorrectionLevel.H.ordinal()] = new int[]{2301, 1394, 958, 590};

        // Version 35
        CAPACITY[35][ErrorCorrectionLevel.L.ordinal()] = new int[]{5529, 3351, 2303, 1417};
        CAPACITY[35][ErrorCorrectionLevel.M.ordinal()] = new int[]{4343, 2632, 1809, 1113};
        CAPACITY[35][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3081, 1867, 1283, 790};
        CAPACITY[35][ErrorCorrectionLevel.H.ordinal()] = new int[]{2361, 1431, 983, 605};

        // Version 36
        CAPACITY[36][ErrorCorrectionLevel.L.ordinal()] = new int[]{5836, 3537, 2431, 1496};
        CAPACITY[36][ErrorCorrectionLevel.M.ordinal()] = new int[]{4588, 2780, 1911, 1176};
        CAPACITY[36][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3244, 1966, 1351, 832};
        CAPACITY[36][ErrorCorrectionLevel.H.ordinal()] = new int[]{2524, 1530, 1051, 647};

        // Version 37
        CAPACITY[37][ErrorCorrectionLevel.L.ordinal()] = new int[]{6153, 3729, 2563, 1577};
        CAPACITY[37][ErrorCorrectionLevel.M.ordinal()] = new int[]{4775, 2894, 1989, 1224};
        CAPACITY[37][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3417, 2071, 1423, 876};
        CAPACITY[37][ErrorCorrectionLevel.H.ordinal()] = new int[]{2625, 1591, 1093, 673};

        // Version 38
        CAPACITY[38][ErrorCorrectionLevel.L.ordinal()] = new int[]{6479, 3927, 2699, 1661};
        CAPACITY[38][ErrorCorrectionLevel.M.ordinal()] = new int[]{5039, 3054, 2099, 1292};
        CAPACITY[38][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3599, 2181, 1499, 923};
        CAPACITY[38][ErrorCorrectionLevel.H.ordinal()] = new int[]{2735, 1658, 1139, 701};

        // Version 39
        CAPACITY[39][ErrorCorrectionLevel.L.ordinal()] = new int[]{6743, 4087, 2809, 1729};
        CAPACITY[39][ErrorCorrectionLevel.M.ordinal()] = new int[]{5313, 3220, 2213, 1362};
        CAPACITY[39][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3791, 2298, 1579, 972};
        CAPACITY[39][ErrorCorrectionLevel.H.ordinal()] = new int[]{2927, 1774, 1219, 750};

        // Version 40
        CAPACITY[40][ErrorCorrectionLevel.L.ordinal()] = new int[]{7089, 4296, 2953, 1817};
        CAPACITY[40][ErrorCorrectionLevel.M.ordinal()] = new int[]{5596, 3391, 2331, 1435};
        CAPACITY[40][ErrorCorrectionLevel.Q.ordinal()] = new int[]{3993, 2420, 1663, 1024};
        CAPACITY[40][ErrorCorrectionLevel.H.ordinal()] = new int[]{3057, 1852, 1273, 784};
    }

    public static int getCapacity(int version,
                                  ErrorCorrectionLevel ecLevel,
                                  Mode mode) {
        if (version < 1 || version > 20)
            throw new IllegalArgumentException("Version must be 1–20");

        return CAPACITY[version][ecLevel.ordinal()][mode.ordinal()];
    }

    // In base alla modalità, al livello di correzione d'errore e byte richiesti (lunghezza frase) calcola la versione richiesta 
    public static int findQrVersion(ErrorCorrectionLevel ecLevel, Mode mode,  int required){
        for(int i = 1; i <= 40; i++){
            if(CAPACITY[i][ecLevel.ordinal()][mode.ordinal()] >= required)
                return i;
        }
        throw new IllegalArgumentException("Qr cannot contain the string");
    }
}