package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC0859Pg {
    A04,
    A03,
    A06,
    A05;

    public static byte[] A00;
    public static String[] A01 = {"DteKWBudESjDtqSUyoTC5E", "I5FSM6v9D3qkRXnarws6dVsmQqtQoJdF", "2aIeIMdS22Kqsjw8nHnHH5KV6oj1373E", "g", "GOJ9oRRABJfcwjAA770tm42MgykplS5Q", "ccCRkU4tJU1cPhlyS12s2rOBaxNg0sA2", "PEuaDw0tTVC0zIT2D0mW6", "B"};

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {41, Field.ASK, 33, Field.PAGEREF, 41, 60, Field.DDE, 44, Field.DOCPROPERTY, Field.LISTNUM, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, Field.DOCPROPERTY, 64, Field.ADDRESSBLOCK, Field.LISTNUM, Field.FORMDROPDOWN, Field.FORMTEXT, Field.ADDIN, Field.SECTIONPAGES, Field.ADDIN, Field.FORMTEXT, Field.FORMCHECKBOX, Field.ADDIN, Field.MERGESEQ, Field.DOCPROPERTY, Field.LISTNUM, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, Field.DOCPROPERTY, 64, Field.ADDIN, 80, Field.ADDIN, Field.FORMTEXT, Field.DOCPROPERTY, Field.FORMTEXT, Field.ADDIN, 80, Field.FORMTEXT, Field.BIDIOUTLINE, Field.SECTIONPAGES, 77, 74, 78, Field.SECTIONPAGES, Field.CONTROL, 74, 77, Field.INCLUDETEXT};
        String[] strArr = A01;
        if (strArr[3].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[3] = "Z";
        strArr2[7] = "Z";
        A00 = bArr;
    }

    static {
        A01();
    }
}
