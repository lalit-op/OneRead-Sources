package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class L5 {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{25, Field.SECTION, Field.SECTION, Field.SECTION};
    }

    public static String A01(String str) {
        if (str != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, A00(0, 1, 88), true);
            int i10 = 0;
            int maxLength = str.length();
            if (maxLength > 90) {
                int tokenLength = str.length();
                String strA00 = A00(1, 3, 14);
                if (tokenLength > 93 || !str.endsWith(strA00)) {
                    while (stringTokenizer.hasMoreTokens()) {
                        int length = stringTokenizer.nextToken().length();
                        int maxLength2 = i10 + length;
                        if (maxLength2 < 90) {
                            i10 += length;
                        }
                    }
                    if (i10 == 0) {
                        return str.substring(0, 90) + strA00;
                    }
                    return str.substring(0, i10) + strA00;
                }
                return str;
            }
            return str;
        }
        return str;
    }
}
