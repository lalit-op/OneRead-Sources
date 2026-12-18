package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UV implements GV {
    public long A00;
    public long A01;
    public C0630Gb A02;
    public C0662Hj A03;
    public File A04;
    public FileOutputStream A05;
    public OutputStream A06;
    public final int A07;
    public final long A08;
    public final InterfaceC0650Gx A09;
    public final boolean A0A;

    public UV(InterfaceC0650Gx interfaceC0650Gx, long j10) {
        this(interfaceC0650Gx, j10, 20480, true);
    }

    public UV(InterfaceC0650Gx interfaceC0650Gx, long j10, int i10, boolean z10) {
        this.A09 = (InterfaceC0650Gx) HD.A01(interfaceC0650Gx);
        this.A08 = j10;
        this.A07 = i10;
        this.A0A = z10;
    }

    private void A00() throws IOException {
        OutputStream outputStream = this.A06;
        if (outputStream == null) {
            return;
        }
        boolean z10 = false;
        try {
            outputStream.flush();
            if (this.A0A) {
                this.A05.getFD().sync();
            }
            boolean z11 = true;
            byte b10 = b == true ? 1 : 0;
        } finally {
            C0671Hs.A0X(this.A06);
            this.A06 = null;
            File file = this.A04;
            this.A04 = null;
            if (z10) {
                this.A09.A47(file);
            } else {
                file.delete();
            }
        }
    }

    private void A01() throws IOException {
        long maxLength;
        if (this.A02.A02 == -1) {
            maxLength = this.A08;
        } else {
            maxLength = Math.min(this.A02.A02 - this.A00, this.A08);
        }
        this.A04 = this.A09.AFN(this.A02.A05, this.A00 + this.A02.A01, maxLength);
        this.A05 = new FileOutputStream(this.A04);
        int i10 = this.A07;
        if (i10 > 0) {
            C0662Hj c0662Hj = this.A03;
            if (c0662Hj == null) {
                this.A03 = new C0662Hj(this.A05, i10);
            } else {
                c0662Hj.A00(this.A05);
            }
            this.A06 = this.A03;
        } else {
            this.A06 = this.A05;
        }
        this.A01 = 0L;
    }

    @Override // com.facebook.ads.redexgen.X.GV
    public final void ADH(C0630Gb c0630Gb) throws IOException {
        if (c0630Gb.A02 == -1 && !c0630Gb.A02(2)) {
            this.A02 = null;
            return;
        }
        this.A02 = c0630Gb;
        this.A00 = 0L;
        try {
            A01();
        } catch (IOException e4) {
            throw new UW(e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GV
    public final void close() throws IOException {
        if (this.A02 == null) {
            return;
        }
        try {
            A00();
        } catch (IOException e4) {
            throw new UW(e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GV
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.A02 == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.A01 == this.A08) {
                    A00();
                    A01();
                }
                int bytesWritten = i11 - i12;
                int iMin = (int) Math.min(bytesWritten, this.A08 - this.A01);
                int bytesWritten2 = i10 + i12;
                this.A06.write(bArr, bytesWritten2, iMin);
                i12 += iMin;
                this.A01 += (long) iMin;
                this.A00 += (long) iMin;
            } catch (IOException e4) {
                throw new UW(e4);
            }
        }
    }
}
