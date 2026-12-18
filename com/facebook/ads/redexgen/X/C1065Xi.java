package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1065Xi extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C1064Xh A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{117, Field.CONTROL, Field.DOCPROPERTY, Field.GREETINGLINE, Field.FORMDROPDOWN, 22, 80, Field.CONTROL, Field.SHAPE, Field.LISTNUM, 24, 77, 111, 109, 102, 107, Field.DDEAUTO, 125, 123, 109, 109, 107, 125, 125, 32};
    }

    public C1065Xi(C1064Xh c1064Xh, AtomicBoolean atomicBoolean) {
        this.A00 = c1064Xh;
        this.A01 = atomicBoolean;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                this.A00.A02.A0I(EnumC0684Ih.A0H);
                C6P.A02(this.A00.A02.A04, this.A00.A01, C6P.A00, A00(11, 14, 17), this.A00.A02.A00);
                this.A00.A02.A0T();
                this.A00.A00.AAb();
                return;
            }
            this.A00.A02.A0I(EnumC0684Ih.A0G);
            C6P.A02(this.A00.A02.A04, this.A00.A01, C6P.A04, A00(0, 11, 41), this.A00.A02.A00);
            this.A00.A02.A0U();
            this.A00.A00.AAT();
        }
    }
}
