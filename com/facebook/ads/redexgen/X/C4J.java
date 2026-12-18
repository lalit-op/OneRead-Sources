package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4J, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4J {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final C4Z A02;

    static {
        A04();
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{Field.ADVANCE, Field.FORMDROPDOWN, Field.MERGESEQ, Field.BIDIOUTLINE, Field.ADDIN, Field.ADVANCE, Field.AUTOTEXTLIST, 29, 82, Field.AUTOTEXT, Field.ADVANCE, Field.HYPERLINK, Field.FORMDROPDOWN, Field.TOA, Field.BIDIOUTLINE, Field.TOA, Field.ADVANCE, 82, Field.FORMDROPDOWN};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C(View view);

    public abstract int A0D(View view);

    public abstract int A0E(View view);

    public abstract int A0F(View view);

    public abstract int A0G(View view);

    public abstract int A0H(View view);

    public abstract void A0J(int i10);

    public C4J(C4Z c4z) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = c4z;
    }

    public /* synthetic */ C4J(C4Z c4z, C1085Yc c1085Yc) {
        this(c4z);
    }

    public static C4J A00(C4Z c4z) {
        return new C1085Yc(c4z);
    }

    public static C4J A01(C4Z c4z) {
        return new C1084Yb(c4z);
    }

    public static C4J A02(C4Z c4z, int i10) {
        if (i10 == 0) {
            return A00(c4z);
        }
        if (i10 == 1) {
            return A01(c4z);
        }
        throw new IllegalArgumentException(A03(0, 19, 11));
    }

    public final int A05() {
        if (Integer.MIN_VALUE == this.A00) {
            return 0;
        }
        return A0B() - this.A00;
    }

    public final void A0I() {
        this.A00 = A0B();
    }
}
