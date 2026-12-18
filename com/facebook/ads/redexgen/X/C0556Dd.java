package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0556Dd implements WG {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public C0556Dd(long j10, long j11, Bb bb2) {
        this.A04 = j11;
        this.A01 = bb2.A02;
        this.A00 = bb2.A00;
        if (j10 == -1) {
            this.A02 = -1L;
            this.A03 = -9223372036854775807L;
        } else {
            this.A02 = j10 - j11;
            this.A03 = A7q(j10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long j10) {
        long j11 = this.A02;
        if (j11 == -1) {
            return new C0519Bd(new C0521Bf(0L, this.A04));
        }
        long j12 = (((long) this.A00) * j10) / 8000000;
        int i10 = this.A01;
        long jA0E = C0671Hs.A0E((j12 / ((long) i10)) * ((long) i10), 0L, j11 - ((long) i10));
        long j13 = this.A04 + jA0E;
        long jA7q = A7q(j13);
        C0521Bf seekPoint = new C0521Bf(jA7q, j13);
        if (jA7q < j10) {
            long j14 = this.A02;
            int i11 = this.A01;
            if (jA0E != j14 - ((long) i11)) {
                long j15 = ((long) i11) + j13;
                return new C0519Bd(seekPoint, new C0521Bf(A7q(j15), j15));
            }
        }
        return new C0519Bd(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.WG
    public final long A7q(long j10) {
        return ((Math.max(0L, j10 - this.A04) * 1000000) * 8) / ((long) this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return this.A02 != -1;
    }
}
