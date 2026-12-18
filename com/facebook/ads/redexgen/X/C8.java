package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8 {
    public static String[] A0A = {"VV6EzFzDFGyxh7278LhkWh1nAnO", "a", "RIeoUtwh2k0Lp", "KiUc8yTTjWF6Y9v", "6tIA8m5WM2YSgVpCAFtgKZOFEkm", "A00z45", "ej2X1eDppCFfwh6aI5B812e88v7VHLnd", "obdd9bh"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C2 A04;
    public CH A05;
    public final InterfaceC0523Bh A06;
    public final CJ A07 = new CJ();
    public final C0655Hc A09 = new C0655Hc(1);
    public final C0655Hc A08 = new C0655Hc();

    public C8(InterfaceC0523Bh interfaceC0523Bh) {
        this.A06 = interfaceC0523Bh;
    }

    private CI A00() {
        int i10 = this.A07.A07.A02;
        if (this.A07.A08 != null) {
            CJ cj = this.A07;
            if (A0A[2].length() == 16) {
                throw new RuntimeException();
            }
            A0A[2] = "yH";
            return cj.A08;
        }
        return this.A05.A00(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (!this.A07.A0A) {
            return;
        }
        C0655Hc c0655Hc = this.A07.A09;
        CI encryptionBox = A00();
        if (encryptionBox.A00 != 0) {
            c0655Hc.A0Z(encryptionBox.A00);
        }
        if (this.A07.A0H[this.A01]) {
            c0655Hc.A0Z(c0655Hc.A0I() * 6);
        }
    }

    public final int A03() {
        C0655Hc c0655Hc;
        int vectorSize;
        if (!this.A07.A0A) {
            return 0;
        }
        CI ciA00 = A00();
        if (A0A[5].length() != 6) {
            throw new RuntimeException();
        }
        A0A[1] = "c";
        if (ciA00.A00 != 0) {
            c0655Hc = this.A07.A09;
            vectorSize = ciA00.A00;
        } else {
            byte[] bArr = ciA00.A04;
            this.A08.A0b(bArr, bArr.length);
            c0655Hc = this.A08;
            vectorSize = bArr.length;
        }
        boolean subsampleEncryption = this.A07.A0H[this.A01];
        this.A09.A00[0] = (byte) ((subsampleEncryption ? 128 : 0) | vectorSize);
        this.A09.A0Y(0);
        this.A06.AEX(this.A09, 1);
        this.A06.AEX(c0655Hc, vectorSize);
        if (!subsampleEncryption) {
            return vectorSize + 1;
        }
        C0655Hc c0655Hc2 = this.A07.A09;
        int iA0I = c0655Hc2.A0I();
        c0655Hc2.A0Z(-2);
        int i10 = (iA0I * 6) + 2;
        this.A06.AEX(c0655Hc2, i10);
        return vectorSize + 1 + i10;
    }

    public final void A04() {
        this.A07.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A05(long j10) {
        long jA01 = AnonymousClass99.A01(j10);
        for (int i10 = this.A01; i10 < this.A07.A00 && this.A07.A00(i10) < jA01; i10++) {
            if (this.A07.A0I[i10]) {
                this.A03 = i10;
            }
        }
    }

    public final void A06(DrmInitData drmInitData) {
        CI encryptionBox = this.A05.A00(this.A07.A07.A02);
        this.A06.A5X(this.A05.A07.A0I(drmInitData.A02(encryptionBox != null ? encryptionBox.A02 : null)));
    }

    public final void A07(CH ch2, C2 c4) {
        this.A05 = (CH) HD.A01(ch2);
        this.A04 = (C2) HD.A01(c4);
        this.A06.A5X(ch2.A07);
        A04();
    }

    public final boolean A08() {
        this.A01++;
        this.A00++;
        int i10 = this.A00;
        int[] iArr = this.A07.A0E;
        int i11 = this.A02;
        if (i10 != iArr[i11]) {
            return true;
        }
        this.A02 = i11 + 1;
        this.A00 = 0;
        return false;
    }
}
