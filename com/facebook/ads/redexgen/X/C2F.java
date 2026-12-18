package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum C2F {
    A05(A00(22, 6, 6)),
    A03(A00(14, 4, ShapeTypes.ELLIPSE_RIBBON)),
    A04(A00(18, 4, 24));

    public static byte[] A01;
    public final String A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Field.SECTIONPAGES, Field.INCLUDEPICTURE, 78, Field.AUTOTEXT, 15, 14, 15, 4, Field.HTMLCONTROL, 76, Field.AUTOTEXTLIST, Field.FORMTEXT, Field.HTMLCONTROL, Field.ADDRESSBLOCK, 119, 118, 123, 122, 21, 20, 21, 30, 23, 0, 21, 10, 23, 17};
    }

    static {
        A01();
    }

    C2F(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }
}
