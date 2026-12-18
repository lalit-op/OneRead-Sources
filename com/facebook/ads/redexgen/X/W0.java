package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W0 implements BV {
    public static byte[] A03;
    public static final BY A04;
    public BX A00;
    public CR A01;
    public boolean A02;

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{108, -121, -113, -110, -117, -118, Field.FORMTEXT, -102, -107, Field.FORMTEXT, -118, -117, -102, -117, -104, -109, -113, -108, -117, Field.FORMTEXT, -120, -113, -102, -103, -102, -104, -117, -121, -109, Field.FORMTEXT, -102, -97, -106, -117};
    }

    static {
        A02();
        A04 = new W1();
    }

    public static C0655Hc A00(C0655Hc c0655Hc) {
        c0655Hc.A0Y(0);
        return c0655Hc;
    }

    private boolean A03(BW bw) throws InterruptedException, IOException {
        CN cn = new CN();
        if (!cn.A03(bw, true) || (cn.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(cn.A00, 8);
        C0655Hc c0655Hc = new C0655Hc(length);
        bw.ADP(c0655Hc.A00, 0, length);
        if (W2.A04(A00(c0655Hc))) {
            this.A01 = new W2();
        } else if (C1028Vx.A06(A00(c0655Hc))) {
            this.A01 = new C1028Vx();
        } else {
            if (!C1030Vz.A04(A00(c0655Hc))) {
                return false;
            }
            this.A01 = new C1030Vz();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A00 = bx;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        if (this.A01 == null) {
            if (A03(bw)) {
                bw.AES();
            } else {
                throw new C9Y(A01(0, 34, 1));
            }
        }
        if (!this.A02) {
            InterfaceC0523Bh interfaceC0523BhAFc = this.A00.AFc(0, 1);
            this.A00.A5G();
            this.A01.A06(this.A00, interfaceC0523BhAFc);
            this.A02 = true;
        }
        return this.A01.A02(bw, c0518Bc);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        CR cr = this.A01;
        if (cr != null) {
            cr.A05(j10, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        try {
            return A03(bw);
        } catch (C9Y unused) {
            return false;
        }
    }
}
