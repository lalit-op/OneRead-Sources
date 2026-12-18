package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CY {
    public static byte[] A00;
    public static String[] A01 = {"7VlHbmI4sHauhoCWaFlUZM9mZRV70mzp", "LqGkn09UNvdqUAgssIpSCyoRJ1iI6QKK", "ZmFU8Mfu7g0bs6JKYNiQ5l9NQyV6", "IM1BduvbFOrOx4pkelis2wS2axXVXfJJ", "7P5Q", "68Q2Pgf", "FTYWHoYlDOl1N68V4e618z2hAoSaWMYg", "QxGNaBvq4MkZwy6AnQRq9NbnhINTK41p"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static CX A04(C0655Hc c0655Hc) throws C9Y {
        A0A(1, c0655Hc, false);
        long jA0K = c0655Hc.A0K();
        int iA0E = c0655Hc.A0E();
        long jA0K2 = c0655Hc.A0K();
        int iA0A = c0655Hc.A0A();
        int iA0A2 = c0655Hc.A0A();
        int iA0A3 = c0655Hc.A0A();
        int iA0E2 = c0655Hc.A0E();
        return new CX(jA0K, iA0E, jA0K2, iA0A, iA0A2, iA0A3, (int) Math.pow(2.0d, iA0E2 & 15), (int) Math.pow(2.0d, (iA0E2 & 240) >> 4), (c0655Hc.A0E() & 1) > 0, Arrays.copyOf(c0655Hc.A00, c0655Hc.A07()));
    }

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{116, 77, 80, 64, Field.MERGESEQ, Field.ADDIN, 119, 86, Field.MERGESEQ, 78, Field.NUMCHARS, 1, 9, Field.NUMCHARS, 26, 13, Field.NUMCHARS, 29, Field.AUTOTEXTLIST, 26, 17, 24, 11, 24, 26, 13, Field.NUMCHARS, 11, 10, Field.AUTOTEXTLIST, Field.GREETINGLINE, 15, 22, 11, Field.NUMWORDS, 16, 10, Field.GREETINGLINE, Field.CONTROL, 74, Field.SECTIONPAGES, Field.CONTROL, Field.ADDIN, Field.FORMTEXT, Field.CONTROL, 86, 18, Field.ADDIN, Field.ADDRESSBLOCK, 86, Field.CONTROL, 18, 80, Field.ADDRESSBLOCK, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, 18, Field.FORMTEXT, Field.ADDRESSBLOCK, 18, Field.SECTION, Field.FORMTEXT, Field.FORMDROPDOWN, 64, Field.FORMTEXT, 18, Field.FILESIZE, Field.HTMLCONTROL, Field.FORMTEXT, Field.LISTNUM, 18, 105, 2, 74, 7, 4, 30, 18, 2, 74, 6, 1, 30, 18, 2, 74, 6, 0, 111, 18, Field.FORMDROPDOWN, Field.FORMTEXT, 18, 78, Field.FORMDROPDOWN, Field.HTMLCONTROL, 78, Field.NOTEREF, Field.SHAPE, 78, Field.AUTOTEXT, 11, Field.INCLUDEPICTURE, 78, 74, Field.AUTOTEXT, 78, Field.AUTOTEXTLIST, 11, Field.SHAPE, 82, Field.HTMLCONTROL, 78, 11, Field.FORMTEXT, 76, Field.AUTOTEXT, Field.AUTOTEXT, 82, 0, Field.ADVANCE, Field.AUTOTEXTLIST, 80, Field.FILESIZE, 0, Field.FORMCHECKBOX, 82, Field.FILESIZE, Field.SECTION, Field.ADVANCE, Field.FILESIZE, 82, 0, Field.ADVANCE, Field.NOTEREF, Field.SECTION, 78, 0, 17, 0, 78, Field.AUTOTEXT, Field.ADVANCE, 0, Field.INCLUDETEXT, Field.FILESIZE, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.INCLUDETEXT, Field.SECTION, Field.SECTIONPAGES, 76, Field.FILESIZE, 26, 0, Field.EQ, Field.PAGEREF, Field.AUTONUM, 58, Field.USERADDRESS, Field.SYMBOL, 48, 119, Field.AUTONUMLGL, Field.USERADDRESS, Field.QUOTE, 119, Field.AUTONUM, Field.EQ, Field.QUOTE, Field.GOTOBUTTON, Field.PAGEREF, 119, 58, 56, Field.MACROBUTTON, Field.GOTOBUTTON, 36, 119, Field.SYMBOL, 56, Field.QUOTE, 119, 36, Field.GOTOBUTTON, Field.QUOTE, 119, Field.AUTONUM, 36, 119, Field.GOTOBUTTON, Field.GLOSSARY, Field.FILLIN, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.QUOTE, Field.GOTOBUTTON, Field.MACROBUTTON, 48, 36, Field.IMPORT, 59, Field.BARCODE, 56, Field.EQ, 118, Field.AUTONUMOUT, Field.BARCODE, 34, 118, Field.MACROBUTTON, Field.DDEAUTO, Field.ASK, Field.MACROBUTTON, Field.AUTONUMLGL, 34, Field.MACROBUTTON, Field.GOTOBUTTON, 118, 34, Field.SYMBOL, 118, Field.AUTONUMOUT, Field.MACROBUTTON, 118, Field.PAGEREF, Field.MACROBUTTON, 34, 16, 19, 19, 23, 9, 12, Field.BIDIOUTLINE, 8, 5, 12, 25, Field.BIDIOUTLINE, Field.NUMWORDS, 14, 25, 29, 8, 25, 14, Field.BIDIOUTLINE, 8, 20, 29, 18, Field.BIDIOUTLINE, 78, Field.BIDIOUTLINE, 18, 19, 8, Field.BIDIOUTLINE, 24, 25, 31, 19, 24, 29, 30, 16, 25, Field.FORMTEXT, Field.BIDIOUTLINE, 104, 100, 117, 117, 108, 107, 98, Field.PAGEREF, 113, 124, 117, 96, Field.PAGEREF, 106, 113, 109, 96, 119, Field.PAGEREF, 113, 109, 100, 107, Field.PAGEREF, Field.AUTONUMLGL, Field.PAGEREF, 107, 106, 113, Field.PAGEREF, 118, 112, 117, 117, 106, 119, 113, 96, 97, Field.BARCODE, Field.PAGEREF, Field.ADDRESSBLOCK, Field.SECTION, 76, 78, Field.NOTEREF, Field.FILESIZE, Field.SECTIONPAGES, Field.SECTION, Field.TOA, Field.NOTEREF, Field.SHAPE, 13, Field.SECTIONPAGES, Field.MERGESEQ, 13, Field.AUTOTEXTLIST, Field.INCLUDETEXT, 64, Field.NOTEREF, 13, Field.TOA, Field.SECTIONPAGES, 64, 76, Field.INCLUDETEXT, Field.INCLUDEPICTURE, 13, Field.AUTOTEXTLIST, Field.SHAPE, 76, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.MERGESEQ, Field.SECTIONPAGES, Field.SHAPE, 64, Field.GREETINGLINE, 13, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 13, Field.CONTROL, Field.NOTEREF, Field.SHAPE, Field.SECTIONPAGES, Field.NOTEREF, Field.TOA, 13, Field.SECTIONPAGES, Field.HYPERLINK, Field.AUTOTEXTLIST, 114, 101, 115, 105, 100, 117, 101, Field.ADVANCE, 121, 112, 101, 32, 103, 114, 101, 97, 116, 101, 114, 32, 116, 104, 97, 110, 32, Field.GOTOBUTTON, 32, 105, 115, 32, 110, 111, 116, 32, 100, 101, 99, 111, 100, 97, 98, 108, 101, 107, 112, Field.BARCODE, 109, 122, 108, 122, 109, 105, 122, 123, Field.BARCODE, 125, 118, 107, 108, Field.BARCODE, 114, 106, 108, 107, Field.BARCODE, 125, 122, Field.BARCODE, 101, 122, 109, 112, Field.BARCODE, 126, 121, 107, 122, 109, Field.BARCODE, 114, 126, 111, 111, 118, 113, 120, Field.BARCODE, 124, 112, 106, 111, 115, 118, 113, 120, Field.BARCODE, 108, 107, 122, 111, 108, 82, Field.TOA, Field.TOA, 6, Field.DOCPROPERTY, 78, Field.TOA, Field.ADVANCE, 82, 6, 78, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.ADVANCE, Field.NUMCHARS, 6};
        if (A01[2].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "mgdhOJqoKNbrHZTmAlzuBC741swozh2A";
        strArr[0] = "We2DdWBOrlseFOiGq0myNglhwb5nF2sN";
    }

    static {
        A06();
    }

    public static int A00(int i10) {
        int val = 0;
        while (i10 > 0) {
            val++;
            i10 >>>= 1;
        }
        return val;
    }

    public static long A01(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bf, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        if (r12 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r12 != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        r14.A03(32);
        r14.A03(32);
        r4 = r14.A02(4) + 1;
        r14.A03(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
    
        if (r12 != 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
    
        if (r9 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
    
        r0 = A01(r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        r0 = (int) (((long) r4) * r0);
        r14.A03(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
    
        return new com.facebook.ads.redexgen.X.CU(r9, r10, r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00eb, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        r0 = ((long) r10) * ((long) r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0114, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A05(228, 42, androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes.LEFT_RIGHT_RIBBON) + r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facebook.ads.redexgen.X.CU A02(com.facebook.ads.redexgen.X.CS r14) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.CY.A02(com.facebook.ads.redexgen.X.CS):com.facebook.ads.redexgen.X.CU");
    }

    public static CV A03(C0655Hc c0655Hc) throws C9Y {
        A0A(3, c0655Hc, false);
        int length = (int) c0655Hc.A0K();
        String strA0S = c0655Hc.A0S(length);
        int length2 = strA0S.length();
        int i10 = 7 + 4 + length2;
        long jA0K = c0655Hc.A0K();
        int length3 = (int) jA0K;
        String[] strArr = new String[length3];
        int i11 = i10 + 4;
        int i12 = 0;
        while (true) {
            long j10 = i12;
            if (A01[3].charAt(18) != 'i') {
                throw new RuntimeException();
            }
            A01[5] = "ziwCMa4";
            if (j10 < jA0K) {
                int length4 = (int) c0655Hc.A0K();
                strArr[i12] = c0655Hc.A0S(length4);
                int length5 = strArr[i12].length();
                i11 = i11 + 4 + length5;
                i12++;
            } else {
                int length6 = c0655Hc.A0E();
                if ((length6 & 1) != 0) {
                    return new CV(strA0S, strArr, i11 + 1);
                }
                String vendor = A05(198, 30, 84);
                throw new C9Y(vendor);
            }
        }
    }

    public static void A07(int i10, CS cs) throws C9Y {
        int j10;
        int iA02 = cs.A02(6) + 1;
        for (int i11 = 0; i11 < iA02; i11++) {
            int iA03 = cs.A02(16);
            if (iA03 != 0) {
                Log.e(A05(0, 10, 32), A05(270, 41, 7) + iA03);
            } else {
                if (cs.A04()) {
                    j10 = cs.A02(4) + 1;
                } else {
                    j10 = 1;
                }
                if (cs.A04()) {
                    int i12 = cs.A02(8);
                    int i13 = i12 + 1;
                    for (int i14 = 0; i14 < i13; i14++) {
                        int mappingsCount = i10 - 1;
                        cs.A03(A00(mappingsCount));
                        int mappingsCount2 = i10 - 1;
                        cs.A03(A00(mappingsCount2));
                    }
                }
                int mappingsCount3 = cs.A02(2);
                if (mappingsCount3 == 0) {
                    if (j10 > 1) {
                        for (int i15 = 0; i15 < i10; i15++) {
                            cs.A03(4);
                            String[] strArr = A01;
                            String str = strArr[6];
                            String str2 = strArr[0];
                            int iCharAt = str.charAt(31);
                            int mappingsCount4 = str2.charAt(31);
                            if (iCharAt == mappingsCount4) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A01;
                            strArr2[6] = "Wlyx46da0LhUJCMQF7d9pJYsMbXYpIdM";
                            strArr2[0] = "HglI0wxUFDuveiNJ2qiTiY5BYhneBiG1";
                        }
                    }
                    for (int mappingsCount5 = 0; mappingsCount5 < j10; mappingsCount5++) {
                        cs.A03(8);
                        cs.A03(8);
                        cs.A03(8);
                    }
                } else {
                    throw new C9Y(A05(406, 58, 29));
                }
            }
        }
    }

    public static void A08(CS cs) throws C9Y {
        int iA02 = cs.A02(6) + 1;
        for (int j10 = 0; j10 < iA02; j10++) {
            int iA03 = cs.A02(16);
            if (iA03 == 0) {
                cs.A03(8);
                cs.A03(16);
                cs.A03(16);
                cs.A03(6);
                cs.A03(8);
                int floorCount = cs.A02(4);
                int floorCount2 = floorCount + 1;
                for (int i10 = 0; i10 < floorCount2; i10++) {
                    cs.A03(8);
                }
            } else {
                if (iA03 != 1) {
                    throw new C9Y(A05(ShapeTypes.ACCENT_BORDER_CALLOUT_1, 41, 34) + iA03);
                }
                int j11 = cs.A02(5);
                int i11 = -1;
                int[] classDimensions = new int[j11];
                for (int floorCount3 = 0; floorCount3 < j11; floorCount3++) {
                    classDimensions[floorCount3] = cs.A02(4);
                    if (classDimensions[floorCount3] > i11) {
                        i11 = classDimensions[floorCount3];
                    }
                }
                int[] iArr = new int[i11 + 1];
                for (int partitions = 0; partitions < iArr.length; partitions++) {
                    iArr[partitions] = cs.A02(3) + 1;
                    int iA04 = cs.A02(2);
                    if (iA04 > 0) {
                        cs.A03(8);
                    }
                    for (int floorCount4 = 0; floorCount4 < (1 << iA04); floorCount4++) {
                        cs.A03(8);
                    }
                }
                cs.A03(2);
                int partitions2 = cs.A02(4);
                int i12 = 0;
                int floorCount5 = 0;
                for (int i13 = 0; i13 < j11; i13++) {
                    i12 += iArr[classDimensions[i13]];
                    while (floorCount5 < i12) {
                        cs.A03(partitions2);
                        floorCount5++;
                    }
                }
            }
        }
    }

    public static void A09(CS cs) throws C9Y {
        int iA02 = cs.A02(6) + 1;
        for (int i10 = 0; i10 < iA02; i10++) {
            int residueCount = cs.A02(16);
            if (residueCount <= 2) {
                cs.A03(24);
                cs.A03(24);
                cs.A03(24);
                int iA03 = cs.A02(6) + 1;
                cs.A03(8);
                int[] iArr = new int[iA03];
                for (int i11 = 0; i11 < iA03; i11++) {
                    int iA04 = 0;
                    int residueCount2 = cs.A02(3);
                    if (cs.A04()) {
                        iA04 = cs.A02(5);
                    }
                    iArr[i11] = (iA04 * 8) + residueCount2;
                }
                for (int i12 = 0; i12 < iA03; i12++) {
                    for (int i13 = 0; i13 < 8; i13++) {
                        int residueCount3 = iArr[i12];
                        if ((residueCount3 & (1 << i13)) != 0) {
                            cs.A03(8);
                        }
                    }
                }
            } else {
                throw new C9Y(A05(363, 43, 2));
            }
        }
    }

    public static boolean A0A(int i10, C0655Hc c0655Hc, boolean z10) throws C9Y {
        if (c0655Hc.A04() < 7) {
            if (z10) {
                return false;
            }
            throw new C9Y(A05(464, 18, 36) + c0655Hc.A04());
        }
        if (c0655Hc.A0E() != i10) {
            if (z10) {
                return false;
            }
            throw new C9Y(A05(93, 21, 41) + Integer.toHexString(i10));
        }
        if (c0655Hc.A0E() != 118 || c0655Hc.A0E() != 111 || c0655Hc.A0E() != 114 || c0655Hc.A0E() != 98 || c0655Hc.A0E() != 105 || c0655Hc.A0E() != 115) {
            if (z10) {
                return false;
            }
            throw new C9Y(A05(10, 28, ShapeTypes.RIBBON_2));
        }
        return true;
    }

    public static CW[] A0B(CS cs) {
        int iA02 = cs.A02(6) + 1;
        CW[] cwArr = new CW[iA02];
        for (int windowType = 0; windowType < iA02; windowType++) {
            boolean zA04 = cs.A04();
            int iA03 = cs.A02(16);
            int i10 = cs.A02(16);
            cwArr[windowType] = new CW(zA04, iA03, i10, cs.A02(8));
        }
        return cwArr;
    }

    public static CW[] A0C(C0655Hc c0655Hc, int i10) throws C9Y {
        A0A(5, c0655Hc, false);
        int iA0E = c0655Hc.A0E() + 1;
        CS cs = new CS(c0655Hc.A00);
        int numberOfBooks = c0655Hc.A06();
        cs.A03(numberOfBooks * 8);
        for (int numberOfBooks2 = 0; numberOfBooks2 < iA0E; numberOfBooks2++) {
            A02(cs);
        }
        int numberOfBooks3 = cs.A02(6);
        int timeCount = numberOfBooks3 + 1;
        for (int i11 = 0; i11 < timeCount; i11++) {
            int numberOfBooks4 = cs.A02(16);
            if (numberOfBooks4 != 0) {
                throw new C9Y(A05(311, 52, 47));
            }
        }
        A08(cs);
        A09(cs);
        A07(i10, cs);
        CW[] cwArrA0B = A0B(cs);
        if (cs.A04()) {
            return cwArrA0B;
        }
        throw new C9Y(A05(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 43, 85));
    }
}
