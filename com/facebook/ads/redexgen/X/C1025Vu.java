package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1025Vu implements InterfaceC0536Cb {
    public static String[] A0C = {"jvuSXyRxFwWN5M53JxqXTqjBlHPmO5yS", "Nx6fwt5mIYqSRgPxQoB61NXpIqViXreb", "NbRu72XFqCPxMxVeHFzrnyrjREaihhdr", "Z3KBXmMomO9rJfjLZz1JQz2Kw0Fx28Ab", "zLbRIBf4nYWkQfyOEtwQDAQMGMEl8", "zvpubyWaUoinARhzufpjCqD1DbWF7ekR", "kxIGpaDKqbCPDUN5La7nQCmFVSx", "CqFgkkKKOYx1Bj1EdbgCjsaN4ksOOdQn"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Format A05;
    public InterfaceC0523Bh A06;
    public String A07;
    public boolean A08;
    public final C0654Hb A09;
    public final C0655Hc A0A;
    public final String A0B;

    public C1025Vu() {
        this(null);
    }

    public C1025Vu(String str) {
        this.A09 = new C0654Hb(new byte[128]);
        this.A0A = new C0655Hc(this.A09.A00);
        this.A02 = 0;
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    private void A00() {
        this.A09.A07(0);
        A2 a2A09 = A3.A09(this.A09);
        if (this.A05 == null || a2A09.A00 != this.A05.A05) {
            this.A05 = Format.A07(this.A07, a2A09.A05, null, -1, -1, a2A09.A00, a2A09.A03, null, null, 0, this.A0B);
            this.A06.A5X(this.A05);
        } else {
            int i10 = a2A09.A03;
            int i11 = this.A05.A0C;
            if (A0C[6].length() != 27) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[2] = "rmTuGOWOeoxLIH1QLptnusvxizN1V0jV";
            strArr[5] = "2RMufqWRuZFq3WutxyrHt00cbPeHqbYj";
            if (i10 != i11 || a2A09.A05 != this.A05.A0O) {
                this.A05 = Format.A07(this.A07, a2A09.A05, null, -1, -1, a2A09.A00, a2A09.A03, null, null, 0, this.A0B);
                this.A06.A5X(this.A05);
            }
        }
        this.A01 = a2A09.A01;
        this.A03 = (((long) a2A09.A02) * 1000000) / ((long) this.A05.A0C);
    }

    private boolean A01(C0655Hc c0655Hc) {
        while (true) {
            if (c0655Hc.A04() <= 0) {
                return false;
            }
            if (!this.A08) {
                this.A08 = c0655Hc.A0E() == 11;
            } else {
                int iA0E = c0655Hc.A0E();
                if (iA0E == 119) {
                    this.A08 = false;
                    return true;
                }
                this.A08 = iA0E == 11;
            }
        }
    }

    private boolean A02(C0655Hc c0655Hc, byte[] bArr, int i10) {
        int iMin = Math.min(c0655Hc.A04(), i10 - this.A00);
        int bytesToRead = this.A00;
        c0655Hc.A0c(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4B(C0655Hc c0655Hc) {
        while (true) {
            int iA04 = c0655Hc.A04();
            if (A0C[3].charAt(28) != '2') {
                throw new RuntimeException();
            }
            A0C[6] = "j4ZJ9Sb1FxDogpbJuhr4W7MrwTg";
            if (iA04 > 0) {
                int i10 = this.A02;
                if (i10 == 0) {
                    boolean zA01 = A01(c0655Hc);
                    String[] strArr = A0C;
                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                        throw new RuntimeException();
                    }
                    A0C[1] = "NiiW4aHzTbHYGvCl9hvl0BCQG8aT05lW";
                    if (zA01) {
                        this.A02 = 1;
                        this.A0A.A00[0] = 11;
                        this.A0A.A00[1] = 119;
                        this.A00 = 2;
                    }
                } else if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(c0655Hc.A04(), this.A01 - this.A00);
                        this.A06.AEX(c0655Hc, iMin);
                        int bytesToRead = this.A00;
                        this.A00 = bytesToRead + iMin;
                        int bytesToRead2 = this.A00;
                        int i11 = this.A01;
                        if (bytesToRead2 == i11) {
                            this.A06.AEY(this.A04, 1, i11, 0, null);
                            this.A04 += this.A03;
                            this.A02 = 0;
                        }
                    }
                } else if (A02(c0655Hc, this.A0A.A00, 128)) {
                    A00();
                    this.A0A.A0Y(0);
                    InterfaceC0523Bh interfaceC0523Bh = this.A06;
                    C0655Hc c0655Hc2 = this.A0A;
                    String[] strArr2 = A0C;
                    if (strArr2[0].charAt(28) != strArr2[7].charAt(28)) {
                        interfaceC0523Bh.AEX(c0655Hc2, 128);
                        this.A02 = 2;
                    } else {
                        A0C[4] = "thGmrgzi8Rkjtt3yqKW2WPJBde0Fj";
                        interfaceC0523Bh.AEX(c0655Hc2, 128);
                        this.A02 = 2;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4Y(BX bx, C0547Cp c0547Cp) {
        c0547Cp.A05();
        this.A07 = c0547Cp.A04();
        this.A06 = bx.AFc(c0547Cp.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADN(long j10, boolean z10) {
        this.A04 = j10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void AEb() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
