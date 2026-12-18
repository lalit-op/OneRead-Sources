package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC0560Dh implements InterfaceC1051Wu, InterfaceC04809n {
    public int A00;
    public int A01;
    public long A02;
    public C04819o A03;
    public InterfaceC0593Eo A04;
    public boolean A05 = true;
    public boolean A06;
    public Format[] A07;
    public final int A08;

    public AbstractC0560Dh(int i10) {
        this.A08 = i10;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<?> */
    public static boolean A0x(@Nullable BF<?> bf2, @Nullable DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (bf2 == null) {
            return false;
        }
        return bf2.A3y(drmInitData);
    }

    public final int A0y() {
        return this.A00;
    }

    public final int A0z(long j10) {
        return this.A04.AFI(j10 - this.A02);
    }

    public final int A10(C9S c9s, C1037Wg c1037Wg, boolean z10) {
        int iADs = this.A04.ADs(c9s, c1037Wg, z10);
        if (iADs == -4) {
            if (c1037Wg.A04()) {
                this.A05 = true;
                return this.A06 ? -4 : -3;
            }
            c1037Wg.A00 += this.A02;
        } else if (iADs == -5) {
            Format format = c9s.A00;
            if (format.A0G != Long.MAX_VALUE) {
                c9s.A00 = format.A0H(format.A0G + this.A02);
            }
        }
        return iADs;
    }

    public final C04819o A11() {
        return this.A03;
    }

    public void A12() {
    }

    public void A13() throws C9F {
    }

    public void A14() throws C9F {
    }

    public void A15(long j10, boolean z10) throws C9F {
    }

    public void A16(boolean z10) throws C9F {
    }

    public void A17(Format[] formatArr, long j10) throws C9F {
    }

    public final boolean A18() {
        return this.A05 ? this.A06 : this.A04.A8r();
    }

    public final Format[] A19() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void A4q() {
        HD.A04(this.A01 == 1);
        this.A01 = 0;
        this.A04 = null;
        this.A07 = null;
        this.A06 = false;
        A12();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void A5D(C04819o c04819o, Format[] formatArr, InterfaceC0593Eo interfaceC0593Eo, long j10, boolean z10, long j11) throws C9F {
        HD.A04(this.A01 == 0);
        this.A03 = c04819o;
        this.A01 = 1;
        A16(z10);
        AEJ(formatArr, interfaceC0593Eo, j11);
        A15(j10, z10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final InterfaceC04809n A61() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public HT A74() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final int A7i() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final InterfaceC0593Eo A7n() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu, com.facebook.ads.redexgen.X.InterfaceC04809n
    public final int A7u() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04779k
    public void A8C(int i10, Object obj) throws C9F {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8H() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final boolean A8e() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void A9m() throws IOException {
        this.A04.A9j();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AEJ(Format[] formatArr, InterfaceC0593Eo interfaceC0593Eo, long j10) throws C9F {
        HD.A04(!this.A06);
        this.A04 = interfaceC0593Eo;
        this.A05 = false;
        this.A07 = formatArr;
        this.A02 = j10;
        A17(formatArr, j10);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AET(long j10) throws C9F {
        this.A06 = false;
        this.A05 = false;
        A15(j10, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AEt() {
        this.A06 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void AEw(int i10) {
        this.A00 = i10;
    }

    public int AFa() throws C9F {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void start() throws C9F {
        HD.A04(this.A01 == 1);
        this.A01 = 2;
        A13();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1051Wu
    public final void stop() throws C9F {
        HD.A04(this.A01 == 2);
        this.A01 = 1;
        A14();
    }
}
