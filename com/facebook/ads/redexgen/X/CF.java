package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CF {
    public static byte[] A00;
    public static String[] A01 = {"bdaFL9zMZ", "I63pCoSBBbO7fDlHhIa7BrZ6Ava1cIF3", "x5nJfB3W8HSDeHix", "yyLZDQNtNFC811gZWNvs8tiPSoT", "kE4kWLsRx96QKHczqOKboI9lp", "rJUZcTDeN", "z735Hr0viTdtcy9jRTmcNapxWooAX9zU", "rl5X7GmnpjWHRCYLou0FtooQfFV"};
    public static final int[] A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[0].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[3] = "MWn";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 122);
            if (A01[7].length() == 12) {
                throw new RuntimeException();
            }
            A01[7] = "KMAr4";
            i13++;
        }
    }

    public static void A01() {
        A00 = new byte[]{-44, 8, -45, 2, 25, 77, 24, Field.NOTEREF, -8, 44, 42, -5, 22, 74, 74, 25, -49, 3, 12, -20, 32, 43, -17, 14, Field.SECTIONPAGES, 78, 17, -42, -67, -54, -87, Field.BARCODE, Field.ASK, Field.NOTEREF, 18, Field.BARCODE, Field.ASK, Field.NOTEREF, Field.SECTIONPAGES, -41, -35, -40, -32, 4, 25, 6, -44, 19, -31, Field.QUOTE, -51, Field.NUMWORDS, 24, 41, -28, 12, 26, 7, -43, 23, 33, 29, -32, Field.IMPORT, Field.SECTION, 61, 1, Field.USERADDRESS, Field.NOTEREF, Field.INCLUDETEXT, 9, -9, 1, -3, -61, 9, 19, 15, -42, Field.DATA, Field.GOTOBUTTON, Field.DDEAUTO, 44, 14, 7, 7, 12, 24, Field.NUMWORDS, -33, -36, 97, 100, Field.DATA, Field.ASK, -10, -7, -91, -91};
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A05(BW bw, boolean z10) throws InterruptedException, IOException {
        int i10;
        int i11;
        int i12;
        long jA70 = bw.A70();
        long j10 = 4096;
        long j11 = -1;
        if (jA70 != -1 && jA70 <= 4096) {
            j10 = jA70;
        }
        int i13 = (int) j10;
        C0655Hc c0655Hc = new C0655Hc(64);
        int i14 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i14 < i13) {
            int i15 = 8;
            c0655Hc.A0W(8);
            bw.ADP(c0655Hc.A00, 0, 8);
            long jA0M = c0655Hc.A0M();
            int iA08 = c0655Hc.A08();
            if (jA0M == 1) {
                i15 = 16;
                bw.ADP(c0655Hc.A00, 8, 8);
                if (A01[3].length() == 21) {
                    throw new RuntimeException();
                }
                A01[3] = "x";
                c0655Hc.A0X(16);
                jA0M = c0655Hc.A0N();
            } else if (jA0M == 0) {
                long jA71 = bw.A70();
                if (jA71 != j11) {
                    jA0M = (jA71 - bw.A7P()) + ((long) 8);
                }
            }
            if (jA0M < i15) {
                if (A01[6].length() != 14) {
                    A01[6] = "xNdZT7PF3cfE5U51qI7qEUy5Bn2I1n4";
                    return false;
                }
                A01[6] = "uC";
                return false;
            }
            i14 += i15;
            if (iA08 == AbstractC0532Bw.A0k) {
                j11 = -1;
            } else {
                if (iA08 == AbstractC0532Bw.A0j || iA08 == AbstractC0532Bw.A0n) {
                    z12 = true;
                    break;
                }
                long j12 = i14;
                if (A01[3].length() != 21) {
                    A01[3] = "g";
                    if ((j12 + jA0M) - ((long) i15) >= i13) {
                        break;
                    }
                    i10 = (int) (jA0M - ((long) i15));
                    i14 += i10;
                    if (iA08 == AbstractC0532Bw.A0V) {
                        if (i10 < 8) {
                            return false;
                        }
                        c0655Hc.A0W(i10);
                        bw.ADP(c0655Hc.A00, 0, i10);
                        i11 = i10 / 4;
                        for (i12 = 0; i12 < i11; i12++) {
                            if (i12 == 1) {
                                if (A02(c0655Hc.A08())) {
                                    z11 = true;
                                    break;
                                }
                            } else {
                                c0655Hc.A0Z(4);
                            }
                        }
                        if (!z11) {
                            return false;
                        }
                    } else if (i10 != 0) {
                        bw.A3L(i10);
                    }
                    j11 = -1;
                } else {
                    if ((j12 + jA0M) - ((long) i15) >= i13) {
                        break;
                    }
                    i10 = (int) (jA0M - ((long) i15));
                    i14 += i10;
                    if (iA08 == AbstractC0532Bw.A0V) {
                        if (i10 < 8) {
                            return false;
                        }
                        c0655Hc.A0W(i10);
                        bw.ADP(c0655Hc.A00, 0, i10);
                        i11 = i10 / 4;
                        while (i12 < i11) {
                            if (i12 == 1) {
                                if (A02(c0655Hc.A08())) {
                                    z11 = true;
                                    break;
                                }
                            } else {
                                c0655Hc.A0Z(4);
                            }
                        }
                        if (!z11) {
                            return false;
                        }
                    } else if (i10 != 0) {
                        bw.A3L(i10);
                    }
                    j11 = -1;
                }
            }
        }
        return z11 && z10 == z12;
    }

    static {
        A01();
        A02 = new int[]{C0671Hs.A08(A00(79, 4, 69)), C0671Hs.A08(A00(59, 4, 52)), C0671Hs.A08(A00(63, 4, 84)), C0671Hs.A08(A00(67, 4, 91)), C0671Hs.A08(A00(71, 4, 20)), C0671Hs.A08(A00(75, 4, 38)), C0671Hs.A08(A00(43, 4, 41)), C0671Hs.A08(A00(55, 4, 42)), C0671Hs.A08(A00(51, 4, 57)), C0671Hs.A08(A00(87, 4, 49)), C0671Hs.A08(A00(91, 4, ShapeTypes.RIBBON)), C0671Hs.A08(A00(0, 4, 39)), C0671Hs.A08(A00(4, 4, 108)), C0671Hs.A08(A00(19, 4, 63)), C0671Hs.A08(A00(23, 4, 97)), C0671Hs.A08(A00(8, 4, 75)), C0671Hs.A08(A00(12, 4, 105)), C0671Hs.A08(A00(31, 4, ShapeTypes.CLOUD_CALLOUT)), C0671Hs.A08(A00(27, 4, 15)), C0671Hs.A08(A00(47, 4, 51)), C0671Hs.A08(A00(83, 4, 41)), C0671Hs.A08(A00(35, 4, ShapeTypes.CLOUD_CALLOUT)), C0671Hs.A08(A00(95, 4, 11)), C0671Hs.A08(A00(39, 4, 16))};
    }

    public static boolean A02(int i10) {
        if ((i10 >>> 8) == C0671Hs.A08(A00(16, 3, 34))) {
            return true;
        }
        for (int i11 : A02) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean A03(BW bw) throws InterruptedException, IOException {
        return A05(bw, true);
    }

    public static boolean A04(BW bw) throws InterruptedException, IOException {
        return A05(bw, false);
    }
}
