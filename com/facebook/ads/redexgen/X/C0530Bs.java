package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0530Bs {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05 = new byte[10];

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(BW bw, int i10, int i11) throws InterruptedException, IOException {
        if (!this.A04) {
            bw.ADP(this.A05, 0, 10);
            bw.AES();
            if (A3.A06(this.A05) == -1) {
                return;
            }
            this.A04 = true;
            this.A02 = 0;
        }
        if (this.A02 == 0) {
            this.A00 = i10;
            this.A01 = 0;
        }
        this.A01 += i11;
    }

    public final void A02(C0529Br c0529Br) {
        if (this.A04 && this.A02 > 0) {
            c0529Br.A0W.AEY(this.A03, this.A00, this.A01, 0, c0529Br.A0V);
            this.A02 = 0;
        }
    }

    public final void A03(C0529Br c0529Br, long j10) {
        if (!this.A04) {
            return;
        }
        int i10 = this.A02;
        this.A02 = i10 + 1;
        if (i10 == 0) {
            this.A03 = j10;
        }
        if (this.A02 < 16) {
            return;
        }
        c0529Br.A0W.AEY(this.A03, this.A00, this.A01, 0, c0529Br.A0V);
        this.A02 = 0;
    }
}
