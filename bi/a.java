package bi;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.lang.reflect.Array;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f4796g = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, Field.AUTOTEXTLIST, Field.FORMCHECKBOX, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, Field.ASK, Field.AUTONUM, Field.BARCODE, -9, -52, Field.AUTONUMOUT, -91, -27, -15, 113, -40, Field.EQ, 21, 4, -57, Field.QUOTE, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, Field.FILLIN, -78, 117, 9, -125, 44, 26, Field.NUMWORDS, 110, Field.LISTNUM, -96, 82, 59, -42, -77, 41, -29, Field.GLOSSARY, -124, Field.FORMDROPDOWN, -47, 0, -19, 32, -4, -79, Field.HTMLCONTROL, 106, -53, -66, Field.SYMBOL, 74, 76, Field.HYPERLINK, -49, -48, -17, -86, -5, Field.INCLUDEPICTURE, 77, Field.MACROBUTTON, -123, Field.FILESIZE, -7, 2, 127, 80, 60, -97, -88, Field.ADDIN, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, Field.SHAPE, -105, Field.INCLUDETEXT, 23, -60, -89, 126, 61, 100, Field.ADDRESSBLOCK, 25, 115, 96, -127, Field.AUTOTEXT, -36, 34, 42, -112, -120, Field.FORMTEXT, -18, -72, 20, -34, Field.GREETINGLINE, 11, -37, -32, Field.GOTOBUTTON, 58, 10, Field.TOA, 6, 36, Field.BIDIOUTLINE, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, Field.IMPORT, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, Field.PAGEREF, Field.DDEAUTO, Field.NUMCHARS, -90, -76, -58, -24, -35, 116, 31, Field.MERGESEQ, -67, -117, -118, 112, Field.USERADDRESS, -75, 102, Field.NOTEREF, 3, -10, 14, 97, Field.AUTONUMLGL, Field.CONTROL, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, Field.DOCPROPERTY, Field.DATA, -33, -116, -95, -119, 13, -65, -26, Field.SECTIONPAGES, 104, Field.SECTION, -103, Field.DDE, 15, -80, Field.ADVANCE, -69, 22};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4797h = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, ShapeTypes.ACTION_BUTTON_SOUND, 77, ShapeTypes.FLOW_CHART_MAGNETIC_TAPE, 47, 94, 188, 99, 198, ShapeTypes.FLOW_CHART_MERGE, 53, 106, 212, ShapeTypes.MATH_DIVIDE, ShapeTypes.ELLIPSE_RIBBON_2, 250, UnknownRecord.PHONETICPR_00EF, 197, ShapeTypes.FLOW_CHART_PUNCHED_TAPE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4798i = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][] f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4801c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4803f;

    public a(byte[] bArr) throws ZipException {
        this.f4800b = null;
        int length = bArr.length / 4;
        if ((length != 4 && length != 6 && length != 8) || length * 4 != bArr.length) {
            throw new ZipException("invalid key length (not 128/192/256)");
        }
        int i10 = length + 6;
        this.f4799a = i10;
        int i11 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10 + 1, 4);
        int i12 = 0;
        while (i11 < bArr.length) {
            iArr[i12 >> 2][i12 & 3] = (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | (bArr[i11 + 3] << 24);
            i11 += 4;
            i12++;
        }
        int i13 = (this.f4799a + 1) << 2;
        for (int i14 = length; i14 < i13; i14++) {
            int i15 = i14 - 1;
            int iB = iArr[i15 >> 2][i15 & 3];
            int i16 = i14 % length;
            if (i16 == 0) {
                iB = b((iB << (-8)) | (iB >>> 8)) ^ f4797h[(i14 / length) - 1];
            } else if (length > 6 && i16 == 4) {
                iB = b(iB);
            }
            int i17 = i14 - length;
            iArr[i14 >> 2][i14 & 3] = iB ^ iArr[i17 >> 2][i17 & 3];
        }
        this.f4800b = iArr;
    }

    public static int b(int i10) {
        byte[] bArr = f4796g;
        return (bArr[(i10 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC] << 24) | (bArr[i10 & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) | ((bArr[(i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 8) | ((bArr[(i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 16);
    }

    public final void a(byte[] bArr, byte[] bArr2) throws ZipException {
        int[][] iArr = this.f4800b;
        if (iArr == null) {
            throw new ZipException("AES engine not initialised");
        }
        if (16 > bArr.length) {
            throw new ZipException("input buffer too short");
        }
        if (16 > bArr2.length) {
            throw new ZipException("output buffer too short");
        }
        char c4 = 0;
        int i10 = 1;
        int i11 = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | (bArr[3] << 24);
        int i12 = (bArr[4] & 255) | ((bArr[5] & 255) << 8) | ((bArr[6] & 255) << 16) | (bArr[7] << 24);
        int i13 = ((bArr[10] & 255) << 16) | ((bArr[9] & 255) << 8) | (bArr[8] & 255) | (bArr[11] << 24);
        int i14 = (bArr[15] << 24) | ((bArr[14] & 255) << 16) | (bArr[12] & 255) | ((bArr[13] & 255) << 8);
        int[] iArr2 = iArr[0];
        this.f4801c = i11 ^ iArr2[0];
        this.d = iArr2[1] ^ i12;
        this.f4802e = iArr2[2] ^ i13;
        this.f4803f = i14 ^ iArr2[3];
        int i15 = 1;
        while (true) {
            int i16 = this.f4799a - i10;
            int[] iArr3 = f4798i;
            if (i15 >= i16) {
                int i17 = this.f4801c;
                int i18 = iArr3[i17 & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i19 = this.d;
                int i20 = iArr3[(i19 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i21 = i18 ^ ((i20 << (-24)) | (i20 >>> 24));
                int i22 = this.f4802e;
                int i23 = iArr3[(i22 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i24 = i21 ^ ((i23 << (-16)) | (i23 >>> 16));
                int i25 = this.f4803f;
                int i26 = iArr3[(i25 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i27 = i24 ^ ((i26 << (-8)) | (i26 >>> 8));
                int[] iArr4 = iArr[i15];
                int i28 = i27 ^ iArr4[0];
                int i29 = iArr3[i19 & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i30 = iArr3[(i22 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i31 = i29 ^ ((i30 << (-24)) | (i30 >>> 24));
                int i32 = iArr3[(i25 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i33 = i31 ^ ((i32 << (-16)) | (i32 >>> 16));
                int i34 = iArr3[(i17 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i35 = (i33 ^ ((i34 << (-8)) | (i34 >>> 8))) ^ iArr4[1];
                int i36 = iArr3[i22 & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i37 = iArr3[(i25 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i38 = i36 ^ ((i37 << (-24)) | (i37 >>> 24));
                int i39 = iArr3[(i17 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i40 = i38 ^ ((i39 << (-16)) | (i39 >>> 16));
                int i41 = iArr3[(i19 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i42 = (i40 ^ ((i41 << (-8)) | (i41 >>> 8))) ^ iArr4[2];
                int i43 = iArr3[i25 & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i44 = iArr3[(i17 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i45 = iArr3[(i19 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i46 = (((i44 << (-24)) | (i44 >>> 24)) ^ i43) ^ ((i45 << (-16)) | (i45 >>> 16));
                int i47 = iArr3[(i22 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
                int i48 = (i46 ^ ((i47 << (-8)) | (i47 >>> 8))) ^ iArr4[3];
                byte[] bArr3 = f4796g;
                int i49 = (((bArr3[i28 & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) ^ ((bArr3[(i35 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 8)) ^ ((bArr3[(i42 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 16)) ^ (bArr3[(i48 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC] << 24);
                int[] iArr5 = iArr[i15 + 1];
                int i50 = iArr5[0] ^ i49;
                this.f4801c = i50;
                int i51 = ((((bArr3[i35 & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) ^ ((bArr3[(i42 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 8)) ^ ((bArr3[(i48 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 16)) ^ (bArr3[(i28 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC] << 24)) ^ iArr5[1];
                this.d = i51;
                int i52 = ((((bArr3[i42 & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) ^ ((bArr3[(i48 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 8)) ^ ((bArr3[(i28 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 16)) ^ (bArr3[(i35 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC] << 24)) ^ iArr5[2];
                this.f4802e = i52;
                int i53 = iArr5[3] ^ ((((bArr3[i48 & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) ^ ((bArr3[(i28 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 8)) ^ ((bArr3[(i35 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC] & 255) << 16)) ^ (bArr3[(i42 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC] << 24));
                this.f4803f = i53;
                bArr2[0] = (byte) i50;
                bArr2[1] = (byte) (i50 >> 8);
                bArr2[2] = (byte) (i50 >> 16);
                bArr2[3] = (byte) (i50 >> 24);
                bArr2[4] = (byte) i51;
                bArr2[5] = (byte) (i51 >> 8);
                bArr2[6] = (byte) (i51 >> 16);
                bArr2[7] = (byte) (i51 >> 24);
                bArr2[8] = (byte) i52;
                bArr2[9] = (byte) (i52 >> 8);
                bArr2[10] = (byte) (i52 >> 16);
                bArr2[11] = (byte) (i52 >> 24);
                bArr2[12] = (byte) i53;
                bArr2[13] = (byte) (i53 >> 8);
                bArr2[14] = (byte) (i53 >> 16);
                bArr2[15] = (byte) (i53 >> 24);
                return;
            }
            int i54 = this.f4801c;
            int i55 = iArr3[i54 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i56 = this.d;
            int i57 = iArr3[(i56 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i58 = i55 ^ ((i57 << (-24)) | (i57 >>> 24));
            int i59 = this.f4802e;
            int i60 = iArr3[(i59 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i61 = i58 ^ ((i60 << (-16)) | (i60 >>> 16));
            int i62 = this.f4803f;
            int i63 = iArr3[(i62 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i64 = ((i63 << (-8)) | (i63 >>> 8)) ^ i61;
            int[] iArr6 = iArr[i15];
            int i65 = i64 ^ iArr6[c4];
            int i66 = iArr3[i56 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i67 = iArr3[(i59 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i68 = i66 ^ ((i67 << (-24)) | (i67 >>> 24));
            int i69 = iArr3[(i62 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i70 = i68 ^ ((i69 << (-16)) | (i69 >>> 16));
            int i71 = iArr3[(i54 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i72 = (i70 ^ ((i71 << (-8)) | (i71 >>> 8))) ^ iArr6[i10];
            int i73 = iArr3[i59 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i74 = iArr3[(i62 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i75 = i73 ^ ((i74 << (-24)) | (i74 >>> 24));
            int i76 = iArr3[(i54 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i77 = i75 ^ ((i76 << (-16)) | (i76 >>> 16));
            int i78 = iArr3[(i56 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i79 = (i77 ^ ((i78 << (-8)) | (i78 >>> 8))) ^ iArr6[2];
            int i80 = iArr3[i62 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i81 = iArr3[(i54 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i82 = ((i81 << (-24)) | (i81 >>> 24)) ^ i80;
            int i83 = iArr3[(i56 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i84 = i82 ^ ((i83 << (-16)) | (i83 >>> 16));
            int i85 = iArr3[(i59 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i86 = i15 + 1;
            int i87 = (i84 ^ ((i85 << (-8)) | (i85 >>> 8))) ^ iArr6[3];
            int i88 = iArr3[i65 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i89 = iArr3[(i72 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i90 = i88 ^ ((i89 << (-24)) | (i89 >>> 24));
            int i91 = iArr3[(i79 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i92 = i90 ^ ((i91 << (-16)) | (i91 >>> 16));
            int i93 = iArr3[(i87 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i94 = i92 ^ ((i93 << (-8)) | (i93 >>> 8));
            int[] iArr7 = iArr[i86];
            this.f4801c = i94 ^ iArr7[0];
            int i95 = iArr3[i72 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i96 = iArr3[(i79 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i97 = i95 ^ ((i96 << (-24)) | (i96 >>> 24));
            int i98 = iArr3[(i87 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i99 = i97 ^ ((i98 << (-16)) | (i98 >>> 16));
            int i100 = iArr3[(i65 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            this.d = (i99 ^ ((i100 << (-8)) | (i100 >>> 8))) ^ iArr7[1];
            int i101 = iArr3[i79 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i102 = iArr3[(i87 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i103 = i101 ^ ((i102 << (-24)) | (i102 >>> 24));
            int i104 = iArr3[(i65 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i105 = i103 ^ ((i104 << (-16)) | (i104 >>> 16));
            int i106 = iArr3[(i72 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            this.f4802e = (i105 ^ ((i106 << (-8)) | (i106 >>> 8))) ^ iArr7[2];
            int i107 = iArr3[i87 & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i108 = iArr3[(i65 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i109 = iArr3[(i72 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            int i110 = iArr3[(i79 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC];
            i15 = i86 + 1;
            this.f4803f = ((((i109 << (-16)) | (i109 >>> 16)) ^ (i107 ^ ((i108 << (-24)) | (i108 >>> 24)))) ^ ((i110 << (-8)) | (i110 >>> 8))) ^ iArr7[3];
            c4 = 0;
            i10 = 1;
        }
    }
}
