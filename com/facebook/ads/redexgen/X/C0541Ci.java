package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0541Ci {
    public int A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final InterfaceC0536Cb A05;
    public final C0654Hb A06 = new C0654Hb(new byte[64]);
    public final C0667Ho A07;

    public C0541Ci(InterfaceC0536Cb interfaceC0536Cb, C0667Ho c0667Ho) {
        this.A05 = interfaceC0536Cb;
        this.A07 = c0667Ho;
    }

    private void A00() {
        this.A06.A08(8);
        this.A03 = this.A06.A0F();
        this.A02 = this.A06.A0F();
        this.A06.A08(6);
        this.A00 = this.A06.A04(8);
    }

    private void A01() {
        this.A01 = 0L;
        if (this.A03) {
            this.A06.A08(4);
            long jA04 = ((long) this.A06.A04(3)) << 30;
            this.A06.A08(1);
            long pts = this.A06.A04(15) << 15;
            long j10 = jA04 | pts;
            this.A06.A08(1);
            long pts2 = this.A06.A04(15);
            long j11 = j10 | pts2;
            this.A06.A08(1);
            if (!this.A04 && this.A02) {
                this.A06.A08(4);
                long pts3 = this.A06.A04(3);
                this.A06.A08(1);
                long pts4 = (pts3 << 30) | ((long) (this.A06.A04(15) << 15));
                this.A06.A08(1);
                long pts5 = pts4 | ((long) this.A06.A04(15));
                this.A06.A08(1);
                this.A07.A07(pts5);
                this.A04 = true;
            }
            this.A01 = this.A07.A07(j11);
        }
    }

    public final void A02() {
        this.A04 = false;
        this.A05.AEb();
    }

    public final void A03(C0655Hc c0655Hc) throws C9Y {
        c0655Hc.A0c(this.A06.A00, 0, 3);
        this.A06.A07(0);
        A00();
        c0655Hc.A0c(this.A06.A00, 0, this.A00);
        this.A06.A07(0);
        A01();
        this.A05.ADN(this.A01, true);
        this.A05.A4B(c0655Hc);
        this.A05.ADM();
    }
}
