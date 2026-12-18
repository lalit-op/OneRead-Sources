package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0658Hf extends IOException {
    public static byte[] A00;
    public static String[] A01 = {"9oUH6IggskzJ9KRnNq9fhlyXZqfLC7qm", "O", "6vBLsFlXvIsZh7TCn1R3IT4lCv45HTaK", "MDpcepjwzWMs517m4Ih6aUQSJk", "3hrQycwauA7dGDeH7qJo", "b1qkSdZDeqb", "rPde78X67wgfjzgLBIP3X6whAm", "c"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].length() != 20) {
                throw new RuntimeException();
            }
            A01[5] = "xrQk8FQC87O";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 60);
            i13++;
        }
    }

    public static void A01() {
        A00 = new byte[]{102, 106, 34, Field.QUOTE, Field.DDE, 34, Field.GLOSSARY, Field.SYMBOL, Field.USERADDRESS, 119, Field.MACROBUTTON, 17, 10, 12, 17, 10, 23, 26, Field.INCLUDEPICTURE, 23, 12, 12, Field.INCLUDEPICTURE, 15, 12, 20, Field.INCLUDEPICTURE, 56, 19, 17, 10, 12, 17, 10, 23, 26, Field.GREETINGLINE, Field.USERADDRESS};
    }

    static {
        A01();
    }

    public C0658Hf(int i10, int i11) {
        super(A00(10, 27, 95) + i10 + A00(0, 10, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT) + i11 + A00(37, 1, 95));
    }
}
