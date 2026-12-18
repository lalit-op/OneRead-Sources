package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ST extends K1 {
    public static byte[] A01;
    public static String[] A02 = {"tqjsEEcJIl5fnT50RexN0Ul8jJNRcJH3", "bcHaNcoWvApI2nKaudb7K7xtbFjWkSY2", "iyPpS1SdU0ZqVBkmFeVqNLta6ZFg9Iqa", "UBClilIqx1CzUaWBAcSFWImK7oEyUnNj", "3QGuHwFl80gr6moaepv76MMeXXWdVHzR", "LTxBQzMWcHhaEkgA4RYqwBVdVGvYrVKd", "khQutPcnm0RXwnjsvW5BsBwBtMJWmKup", "vMJICmQj5dYIJdPu1hKuz0wH7PDNWSqy"};
    public final /* synthetic */ C0805Nd A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 100);
            String[] strArr = A02;
            if (strArr[3].charAt(18) == strArr[1].charAt(18)) {
                throw new RuntimeException();
            }
            A02[6] = "0Kfb69VsCmdvaLaP4iTMNX4D6n507IHd";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{96, Field.SHAPE, 82, Field.FORMDROPDOWN, Field.AUTOTEXTLIST, 22, Field.SECTION, Field.CONTROL, Field.FILESIZE, 22, Field.HYPERLINK, Field.FORMDROPDOWN, 64, Field.FORMDROPDOWN, Field.INCLUDETEXT, 22, Field.FORMTEXT, Field.INCLUDETEXT, Field.FORMDROPDOWN, Field.FORMTEXT, Field.CONTROL, Field.INCLUDETEXT, Field.FORMDROPDOWN, 82};
    }

    static {
        A02();
    }

    public ST(C0805Nd c0805Nd) {
        this.A00 = c0805Nd;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A08) {
            this.A00.A0M.ACz(A00(0, 24, 82));
        }
    }
}
