package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0604Fb {
    public static byte[] A00;
    public static String[] A01 = {"UAa0Z", "y84zlLC7EVblAi9s6IjzDwtWlv", "hWSmc3nAoC6lO20JdXQ8UQAJh4", "HAxIJdFwG2BHjJ6kBVBijNmfixc4v4eM", "sMFPtSIIwmEBUNkX5nfAspCddytOxG7k", "XuEZcwrwjFPAmN9wFCdffjeuCf3K5K0k", "0bJFkLVdjL4ExnLkyIfxNw93FYOhEgu9", "GtmYUKm65Uny9K5bn1TkELKUpeSnjSJ3"};
    public static final int A02;
    public static final int A03;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{56, 30, 26, Field.DDEAUTO, 15, 18, 23, Field.PAGEREF, Field.AUTONUMLGL, Field.ASK, 80, Field.DATA, Field.DDEAUTO, 86, Field.HTMLCONTROL, 108, Field.ADVANCE, 86, Field.AUTOTEXT, Field.AUTOTEXT, 86, Field.ADDIN, Field.HYPERLINK, 31, 77, Field.LISTNUM, 82, Field.GREETINGLINE, 86, Field.ADDIN, Field.HTMLCONTROL, Field.LISTNUM, 77, 31, 80, Field.AUTOTEXTLIST, 31, 82, Field.GREETINGLINE, Field.FORMDROPDOWN, Field.AUTOTEXTLIST, 80, 77, 82, Field.LISTNUM, Field.HTMLCONTROL, 31, 108, 122, 118, 31, 113, 126, 115, 31, 74, Field.ADDIN, 86, Field.MERGESEQ, 17};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A03(long j10, C0655Hc c0655Hc, InterfaceC0523Bh[] interfaceC0523BhArr) {
        while (c0655Hc.A04() > 1) {
            int iA00 = A00(c0655Hc);
            int iA01 = A00(c0655Hc);
            int iA06 = c0655Hc.A06();
            if (A01[3].charAt(16) != 'B') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "sJRWMhzWyXWsYNwcYdMxu9waYeZJW4nD";
            strArr[5] = "JDck5DNLGL8VXNpOftdo1S17ghv9bSuy";
            int iA07 = iA06 + iA01;
            if (iA01 == -1 || iA01 > c0655Hc.A04()) {
                Log.w(A01(0, 7, 76), A01(15, 45, 8));
                iA07 = c0655Hc.A07();
            } else if (iA00 == 4 && iA01 >= 8) {
                int iA0E = c0655Hc.A0E();
                int iA0I = c0655Hc.A0I();
                int iA08 = iA0I == 49 ? c0655Hc.A08() : 0;
                int iA0E2 = c0655Hc.A0E();
                if (iA0I == 47) {
                    c0655Hc.A0Z(1);
                }
                boolean z10 = iA0E == 181 && (iA0I == 49 || iA0I == 47) && iA0E2 == 3;
                if (iA0I == 49) {
                    z10 &= iA08 == A03 || iA08 == A02;
                }
                if (z10) {
                    int iA0E3 = c0655Hc.A0E() & 31;
                    c0655Hc.A0Z(1);
                    int i10 = iA0E3 * 3;
                    int iA09 = c0655Hc.A06();
                    for (InterfaceC0523Bh interfaceC0523Bh : interfaceC0523BhArr) {
                        c0655Hc.A0Y(iA09);
                        interfaceC0523Bh.AEX(c0655Hc, i10);
                        interfaceC0523Bh.AEY(j10, 1, i10, 0, null);
                    }
                }
            }
            c0655Hc.A0Y(iA07);
        }
    }

    static {
        A02();
        A03 = C0671Hs.A08(A01(11, 4, 88));
        A02 = C0671Hs.A08(A01(7, 4, 86));
    }

    public static int A00(C0655Hc c0655Hc) {
        int i10 = 0;
        while (value != 0) {
            int b10 = c0655Hc.A0E();
            i10 += b10;
            if (b10 != 255) {
                return i10;
            }
        }
        if (A01[0].length() != 5) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[2] = "XY7JbweA6fzPXsut6MPl2wkiFN";
        strArr[1] = "9Cope1RtGoIRUkWui2tRq11YR8";
        return -1;
    }
}
