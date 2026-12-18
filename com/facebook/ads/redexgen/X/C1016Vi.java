package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1016Vi implements InterfaceC0536Cb {
    public static String[] A0C = {"M8nxhoQeDkjHEk3tjnypaUsJeky9pUPe", "22wDV1USJ2tZABUEWkFG7fElxPqoDepQ", "WSXmuBny7XXEQ4s813c9BSbsqOjqSskJ", "KVrLQEQFGtTXAXMopyF5dj", "jUO9kFQXOuNF5MkzWpfFf35Wzr3tp3jj", "UgJN", "fATsZHYNQKGGAXuN", "X77CUtb4yEwh8nH4MH"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC0523Bh A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final Bb A09;
    public final C0655Hc A0A;
    public final String A0B;

    public C1016Vi() {
        this(null);
    }

    public C1016Vi(String str) {
        this.A02 = 0;
        this.A0A = new C0655Hc(4);
        this.A0A.A00[0] = -1;
        this.A09 = new Bb();
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    private void A00(C0655Hc c0655Hc) {
        boolean z10;
        byte[] bArr = c0655Hc.A00;
        int iA07 = c0655Hc.A07();
        for (int iA06 = c0655Hc.A06(); iA06 < iA07; iA06++) {
            int startOffset = bArr[iA06];
            boolean z11 = (startOffset & FunctionEval.FunctionID.EXTERNAL_FUNC) == 255;
            if (this.A08) {
                int startOffset2 = bArr[iA06];
                if ((startOffset2 & 224) == 224) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            this.A08 = z11;
            if (z10) {
                c0655Hc.A0Y(iA06 + 1);
                this.A08 = false;
                this.A0A.A00[1] = bArr[iA06];
                this.A00 = 2;
                this.A02 = 1;
                return;
            }
        }
        c0655Hc.A0Y(iA07);
    }

    private void A01(C0655Hc c0655Hc) {
        int iMin = Math.min(c0655Hc.A04(), this.A01 - this.A00);
        this.A05.AEX(c0655Hc, iMin);
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + iMin;
        int bytesToRead2 = this.A00;
        int i10 = this.A01;
        if (bytesToRead2 < i10) {
            return;
        }
        InterfaceC0523Bh interfaceC0523Bh = this.A05;
        if (A0C[2].charAt(7) == 'H') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "Ix3a1KSHqy7cK1t6WtGmlZzK6PY1tVDv";
        strArr[1] = "TW6fubs4zpuEa3cAWqrpZRXJHWdUZhrV";
        interfaceC0523Bh.AEY(this.A04, 1, i10, 0, null);
        this.A04 += this.A03;
        this.A00 = 0;
        this.A02 = 0;
    }

    private void A02(C0655Hc c0655Hc) {
        int iMin = Math.min(c0655Hc.A04(), 4 - this.A00);
        c0655Hc.A0c(this.A0A.A00, this.A00, iMin);
        this.A00 += iMin;
        if (this.A00 < 4) {
            return;
        }
        this.A0A.A0Y(0);
        if (Bb.A04(this.A0A.A08(), this.A09)) {
            this.A01 = this.A09.A02;
            if (!this.A07) {
                this.A03 = (((long) this.A09.A04) * 1000000) / ((long) this.A09.A03);
                this.A05.A5X(Format.A07(this.A06, this.A09.A06, null, -1, 4096, this.A09.A01, this.A09.A03, null, null, 0, this.A0B));
                this.A07 = true;
            }
            this.A0A.A0Y(0);
            this.A05.AEX(this.A0A, 4);
            this.A02 = 2;
            return;
        }
        this.A00 = 0;
        this.A02 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4B(C0655Hc c0655Hc) {
        while (c0655Hc.A04() > 0) {
            int i10 = this.A02;
            if (i10 == 0) {
                A00(c0655Hc);
            } else if (i10 == 1) {
                A02(c0655Hc);
            } else if (i10 == 2) {
                A01(c0655Hc);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4Y(BX bx, C0547Cp c0547Cp) {
        c0547Cp.A05();
        this.A06 = c0547Cp.A04();
        this.A05 = bx.AFc(c0547Cp.A03(), 1);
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
