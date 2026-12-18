package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class W3 implements CO, InterfaceC0520Be {
    public static String[] A05 = {"RxrevBHwZunvWtoC5v6V", "BM7NoIYIDKALVkWYBFUm4mgKfD4surZT", "wT545zonAETVeqcNIpSLQKDSBA4psZtT", "O6YerNOVuBIV8g4cn8DH", "f7xxxnJira03VIlY2bxNtwSQeXyrwxct", "8kRv9b0m26r6Uh6XKMOB9WasCMU5o07v", "0W8GSaK37PxtOyOV4bIEUVoiYe2UqjRN", "TYUMHNguvpgJeUJ5Wme9D9z4"};
    public long A00 = -1;
    public long A01 = -1;
    public long[] A02;
    public long[] A03;
    public final /* synthetic */ W2 A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final C0519Bd A7a(long j10) {
        int iA0B = C0671Hs.A0B(this.A02, this.A04.A04(j10), true, true);
        long jA03 = this.A04.A03(this.A02[iA0B]);
        C0521Bf c0521Bf = new C0521Bf(jA03, this.A00 + this.A03[iA0B]);
        if (jA03 < j10) {
            long[] jArr = this.A02;
            if (iA0B != jArr.length - 1) {
                return new C0519Bd(c0521Bf, new C0521Bf(this.A04.A03(jArr[iA0B + 1]), this.A00 + this.A03[iA0B + 1]));
            }
        }
        return new C0519Bd(c0521Bf);
    }

    public W3(W2 w10) {
        this.A04 = w10;
    }

    public final void A00(long j10) {
        this.A00 = j10;
    }

    public final void A01(C0655Hc c0655Hc) {
        c0655Hc.A0Z(1);
        int length = c0655Hc.A0G();
        int i10 = length / 18;
        this.A02 = new long[i10];
        this.A03 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.A02[i11] = c0655Hc.A0L();
            this.A03[i11] = c0655Hc.A0L();
            c0655Hc.A0Z(2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final InterfaceC0520Be A4V() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final long A6Y() {
        return this.A04.A01.A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0520Be
    public final boolean A8v() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long ADq(BW bw) throws InterruptedException, IOException {
        long j10 = this.A01;
        if (j10 < 0) {
            return -1L;
        }
        long j11 = -(j10 + 2);
        this.A01 = -1L;
        if (A05[5].charAt(9) != '6') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[0] = "MeEp95NFLxRX8bxkfA2m";
        strArr[3] = "RwTpOb1Sie1PnKrI5U9E";
        return j11;
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long AFR(long j10) {
        long jA04 = this.A04.A04(j10);
        long granule = this.A02[C0671Hs.A0B(this.A02, jA04, true, true)];
        this.A01 = granule;
        return jA04;
    }
}
