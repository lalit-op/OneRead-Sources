package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class D2 extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Field.DATA, Field.INCLUDEPICTURE, Field.MERGESEQ, 78, Field.FORMCHECKBOX, Field.FORMTEXT, 2, 86, Field.ADDIN, 2, Field.FORMDROPDOWN, Field.CONTROL, Field.FORMCHECKBOX, Field.ADVANCE, Field.HTMLCONTROL, 2, Field.CONTROL, 80, Field.FORMTEXT, Field.FORMCHECKBOX, Field.ADVANCE, 78, Field.HTMLCONTROL, Field.MERGESEQ, 80, Field.TOA, 2, Field.AUTOTEXT, Field.FORMCHECKBOX, Field.FORMTEXT, Field.MERGESEQ, Field.INCLUDEPICTURE, 2, Field.FILESIZE, Field.ADDIN, Field.FORMTEXT, Field.FORMCHECKBOX, Field.FILESIZE, Field.DOCPROPERTY};
    }

    public D2(Throwable th2) {
        super(A00(0, 39, ShapeTypes.ACCENT_BORDER_CALLOUT_3), th2);
    }
}
