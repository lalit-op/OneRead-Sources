package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BS implements VA, VB {
    public static String[] A06 = {"ZtwyXb21lqsDJdKT2ajh9JxAXgW69QuB", "FrcJuXyaSLrnc8pAXv2TAxnFyZgF4qHK", "0iGJizGlWH9", "qhteMkWWDojgH5n0mIn7zojGTGtfRfRL", "S4vRLIoihFPQ", "xoDrhUfozcoi1lbYtymgci4hovtTAG3t", "yhmtadr4WKeMx7Xbvtz69UkymvwaYHjB", "iiLQKF6aVsd0mv8Gzt0Boeru5TAZQ446"};
    public long A00;
    public long A01;
    public long A02;
    public VB A03;
    public VG[] A04 = new VG[0];
    public final VA A05;

    public BS(VA va2, boolean z10, long j10, long j11) {
        this.A05 = va2;
        this.A02 = z10 ? j10 : -9223372036854775807L;
        this.A01 = j10;
        this.A00 = j11;
    }

    private C04839q A00(long j10, C04839q c04839q) {
        long toleranceBeforeUs = C0671Hs.A0E(c04839q.A01, 0L, j10 - this.A01);
        long j11 = c04839q.A00;
        long j12 = this.A00;
        long jA0E = C0671Hs.A0E(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        if (toleranceBeforeUs == c04839q.A01 && jA0E == c04839q.A00) {
            return c04839q;
        }
        return new C04839q(toleranceBeforeUs, jA0E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0594Ep
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void AAc(VA va2) {
        this.A03.AAc(this);
    }

    public static boolean A02(long j10, GJ[] gjArr) {
        if (j10 != 0) {
            for (GJ gj : gjArr) {
                if (gj != null && !HV.A09(gj.A7b().A0O)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final boolean A4D(long j10) {
        return this.A05.A4D(j10);
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final void A4s(long j10, boolean z10) {
        this.A05.A4s(j10, z10);
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final long A5g(long j10, C04839q c04839q) {
        long j11 = this.A01;
        if (j10 == j11) {
            return j11;
        }
        return this.A05.A5g(j10, A00(j10, c04839q));
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final long A5w() {
        long jA5w = this.A05.A5w();
        if (jA5w != Long.MIN_VALUE) {
            long j10 = this.A00;
            if (j10 != Long.MIN_VALUE) {
                if (A06[2].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "DtDan6JMsc2D9dL8KrRs9GVt0cLu7T4O";
                if (jA5w >= j10) {
                }
            }
            return jA5w;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final long A7B() {
        long jA7B = this.A05.A7B();
        if (jA7B != Long.MIN_VALUE) {
            long j10 = this.A00;
            if (j10 == Long.MIN_VALUE || jA7B < j10) {
                return jA7B;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final TrackGroupArray A7t() {
        return this.A05.A7t();
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final void A9k() throws IOException {
        this.A05.A9k();
    }

    @Override // com.facebook.ads.redexgen.X.VB
    public final void AC9(VA va2) {
        this.A03.AC9(this);
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final void ADY(VB vb2, long j10) {
        this.A03 = vb2;
        this.A05.ADY(this, j10);
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final long ADt() {
        if (A03()) {
            long childDiscontinuityUs = this.A02;
            if (A06[4].length() != 12) {
                throw new RuntimeException();
            }
            A06[6] = "LhyfL76jA11YYofpKqTom8Rw5oMGbfG9";
            this.A02 = -9223372036854775807L;
            long initialDiscontinuityUs = ADt();
            return initialDiscontinuityUs != -9223372036854775807L ? initialDiscontinuityUs : childDiscontinuityUs;
        }
        long jADt = this.A05.ADt();
        if (jADt == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z10 = true;
        HD.A04(jADt >= this.A01);
        long discontinuityUs = this.A00;
        if (discontinuityUs != Long.MIN_VALUE && jADt > discontinuityUs) {
            z10 = false;
        }
        HD.A04(z10);
        return jADt;
    }

    @Override // com.facebook.ads.redexgen.X.VA
    public final void AE0(long j10) {
        this.A05.AE0(j10);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // com.facebook.ads.redexgen.X.VA
    public final long AEg(long j10) {
        this.A02 = -9223372036854775807L;
        boolean z10 = false;
        for (VG vg : this.A04) {
            if (vg != null) {
                vg.A00();
            }
        }
        long jAEg = this.A05.AEg(j10);
        if (jAEg == j10) {
            z10 = true;
        } else if (jAEg >= this.A01) {
            long j11 = this.A00;
            if (j11 == Long.MIN_VALUE) {
                z10 = true;
            } else {
                if (A06[0].charAt(28) != '9') {
                    throw new RuntimeException();
                }
                A06[2] = "Q";
                if (jAEg <= j11) {
                    z10 = true;
                }
            }
        }
        HD.A04(z10);
        return jAEg;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    @Override // com.facebook.ads.redexgen.X.VA
    public final long AEh(GJ[] gjArr, boolean[] zArr, InterfaceC0593Eo[] interfaceC0593EoArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.A04 = new VG[interfaceC0593EoArr.length];
        InterfaceC0593Eo[] interfaceC0593EoArr2 = new InterfaceC0593Eo[interfaceC0593EoArr.length];
        int i10 = 0;
        while (true) {
            InterfaceC0593Eo interfaceC0593Eo = null;
            if (i10 >= interfaceC0593EoArr.length) {
                break;
            }
            VG[] vgArr = this.A04;
            vgArr[i10] = (VG) interfaceC0593EoArr[i10];
            if (vgArr[i10] != null) {
                interfaceC0593Eo = vgArr[i10].A01;
            }
            interfaceC0593EoArr2[i10] = interfaceC0593Eo;
            i10++;
        }
        long jAEh = this.A05.AEh(gjArr, zArr, interfaceC0593EoArr2, zArr2, j10);
        if (A03()) {
            long j12 = this.A01;
            if (j10 == j12 && A02(j12, gjArr)) {
                j11 = jAEh;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.A02 = j11;
        if (jAEh != j10) {
            if (jAEh >= this.A01) {
                long enablePositionUs = this.A00;
                z10 = enablePositionUs == Long.MIN_VALUE || jAEh <= enablePositionUs;
            }
        }
        HD.A04(z10);
        for (int i11 = 0; i11 < interfaceC0593EoArr.length; i11++) {
            if (interfaceC0593EoArr2[i11] == null) {
                InterfaceC0593Eo[] childStreams = this.A04;
                childStreams[i11] = null;
            } else if (interfaceC0593EoArr[i11] == null || this.A04[i11].A01 != interfaceC0593EoArr2[i11]) {
                this.A04[i11] = new VG(this, interfaceC0593EoArr2[i11]);
            }
            InterfaceC0593Eo[] childStreams2 = this.A04;
            interfaceC0593EoArr[i11] = childStreams2[i11];
        }
        return jAEh;
    }
}
