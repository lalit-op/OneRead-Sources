package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class A9 extends AbstractC0795Mt {
    public static byte[] A01;
    public static String[] A02 = {"AyjpfVMH4abbuU", "C4f54F5689i8nguXYuZVyawidNrV99tP", "", "kvcj7JPhLleA0fC5", "qT9ER7mxQyIS", "DVCseFxiIzNfwa", "yADVvB6XdmuuqrvB", "b9AAn0hyeOBCYK5qzyR18"};
    public final /* synthetic */ C0955Sy A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[1].charAt(16) != 'Y') {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[7] = "MNhPeHQbaIIJpJ20hNozP";
            strArr[2] = "";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 60);
            i13++;
        }
    }

    public static void A01() {
        A01 = new byte[]{Field.QUOTE, 22, 17, 18, Field.NUMCHARS, -10, Field.NUMWORDS, 33, 18, 31, 32, 33, 22, 33, 14, 25, -14, Field.QUOTE, 18, Field.NUMWORDS, 33};
    }

    static {
        A01();
    }

    public A9(C0955Sy c0955Sy) {
        this.A00 = c0955Sy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(NC nc2) {
        this.A00.A06.A3u(A00(0, 21, ShapeTypes.BORDER_CALLOUT_3), nc2);
    }
}
