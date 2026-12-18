package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class V9 implements InterfaceC0523Bh {
    public static String[] A0F = {"J778k2tN1A71aNteuaiayf8W9Cwuw9", "SddvXAFvjaaaNZPS5hBFE72C4u8NAkzU", "DlS6L0Rs4yOHZbnixJzGuxf7gpgZ1", "jQlCDwUBXdtP", "ybgFHcAQFxf90xR6S9k4k72uXmSANsHZ", "TXMpPdQfareL1guTNfB0PsKfFvbJoTHv", "R2X9ywuliv1XsGmKXBlkokivcnsZ5nAf", "17XTwjN4yTPZEt52JUGlNgZMXTvW6CfX"};
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public C0591Em A04;
    public C0591Em A05;
    public C0591Em A06;
    public InterfaceC0592En A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final GP A0D;
    public final C0590El A0C = new C0590El();
    public final C0589Ek A0B = new C0589Ek();
    public final C0655Hc A0E = new C0655Hc(32);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void AEY(long j10, int i10, int i11, int i12, C0522Bg c0522Bg) {
        if (this.A08) {
            A5X(this.A03);
        }
        if (this.A09) {
            if ((i10 & 1) == 0 || !this.A0C.A0J(j10)) {
                return;
            } else {
                this.A09 = false;
            }
        }
        this.A0C.A0G(j10 + this.A00, i10, (this.A01 - ((long) i11)) - ((long) i12), i11, c0522Bg);
    }

    public V9(GP gp) {
        this.A0D = gp;
        this.A0A = gp.A6v();
        this.A04 = new C0591Em(0L, this.A0A);
        C0591Em c0591Em = this.A04;
        this.A05 = c0591Em;
        this.A06 = c0591Em;
    }

    private int A00(int i10) {
        if (!this.A06.A02) {
            this.A06.A02(this.A0D.A3M(), new C0591Em(this.A06.A03, this.A0A));
        }
        return Math.min(i10, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format format, long j10) {
        if (format == null) {
            return null;
        }
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[5] = "lOB1PW6jUN1Flr4ublIocLHYYSFUXZqB";
        if (j10 != 0 && format.A0G != Long.MAX_VALUE) {
            return format.A0H(format.A0G + j10);
        }
        return format;
    }

    private void A02(int i10) {
        this.A01 += (long) i10;
        if (this.A01 == this.A06.A03) {
            this.A06 = this.A06.A00;
        }
    }

    private void A03(long j10) {
        while (j10 >= this.A05.A03) {
            this.A05 = this.A05.A00;
        }
    }

    private void A04(long j10) {
        if (j10 == -1) {
            return;
        }
        while (j10 >= this.A04.A03) {
            this.A0D.AE5(this.A04.A01);
            this.A04 = this.A04.A01();
        }
        if (this.A05.A04 < this.A04.A04) {
            this.A05 = this.A04;
        }
    }

    private void A05(long j10, ByteBuffer byteBuffer, int i10) {
        A03(j10);
        while (i10 > 0) {
            int remaining = (int) (this.A05.A03 - j10);
            int iMin = Math.min(i10, remaining);
            byte[] bArr = this.A05.A01.A01;
            int remaining2 = this.A05.A00(j10);
            byteBuffer.put(bArr, remaining2, iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A06(long j10, byte[] bArr, int i10) {
        A03(j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (this.A05.A03 - j10));
            byte[] bArr2 = this.A05.A01.A01;
            int toCopy = this.A05.A00(j10);
            int remaining = i10 - i11;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A07(C1037Wg c1037Wg, C0589Ek c0589Ek) {
        int subsampleDataLength;
        long j10 = c0589Ek.A01;
        this.A0E.A0W(1);
        A06(j10, this.A0E.A00, 1);
        long j11 = j10 + 1;
        byte b10 = this.A0E.A00[0];
        byte signalByte = (b10 & 128) == 0 ? (byte) 0 : (byte) 1;
        int ivSize = b10 & 127;
        if (c1037Wg.A02.A04 == null) {
            c1037Wg.A02.A04 = new byte[16];
        }
        A06(j11, c1037Wg.A02.A04, ivSize);
        long j12 = j11 + ((long) ivSize);
        if (signalByte != 0) {
            this.A0E.A0W(2);
            A06(j12, this.A0E.A00, 2);
            j12 += 2;
            subsampleDataLength = this.A0E.A0I();
        } else {
            subsampleDataLength = 1;
        }
        int[] iArr = c1037Wg.A02.A06;
        if (iArr == null || iArr.length < subsampleDataLength) {
            iArr = new int[subsampleDataLength];
        }
        int[] iArr2 = c1037Wg.A02.A07;
        if (A0F[1].charAt(27) == 'T') {
            throw new RuntimeException();
        }
        A0F[3] = "l74rmj1cvzMl";
        if (iArr2 == null || iArr2.length < subsampleDataLength) {
            iArr2 = new int[subsampleDataLength];
            if (A0F[3].length() != 12) {
                A0F[5] = "mTjJh6O10GTQKtsNTzpZkGXCEgBidJyY";
            } else {
                String[] strArr = A0F;
                strArr[2] = "gGnYbSzqov18WRGS84osGLTli7oQ4";
                strArr[0] = "bcZjTvBd8pDqGicoFFRFmeT3NfcxuZ";
            }
        }
        if (signalByte != 0) {
            int i10 = subsampleDataLength * 6;
            this.A0E.A0W(i10);
            A06(j12, this.A0E.A00, i10);
            j12 += (long) i10;
            this.A0E.A0Y(0);
            for (int i11 = 0; i11 < subsampleDataLength; i11++) {
                iArr[i11] = this.A0E.A0I();
                iArr2[i11] = this.A0E.A0H();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c0589Ek.A00 - ((int) (j12 - c0589Ek.A01));
        }
        C0522Bg c0522Bg = c0589Ek.A02;
        c1037Wg.A02.A03(subsampleDataLength, iArr, iArr2, c0522Bg.A03, c1037Wg.A02.A04, c0522Bg.A01, c0522Bg.A02, c0522Bg.A00);
        int i12 = (int) (j12 - c0589Ek.A01);
        c0589Ek.A01 += (long) i12;
        c0589Ek.A00 -= i12;
    }

    private void A08(C0591Em c0591Em) {
        if (!c0591Em.A02) {
            return;
        }
        boolean z10 = this.A06.A02;
        int i10 = (z10 ? 1 : 0) + (((int) (this.A06.A04 - c0591Em.A04)) / this.A0A);
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[1] = "iejtrz5gn5ypfg4If5spWIciPKrb2ZMM";
        GO[] goArr = new GO[i10];
        for (int i11 = 0; i11 < goArr.length; i11++) {
            goArr[i11] = c0591Em.A01;
            c0591Em = c0591Em.A01();
        }
        this.A0D.AE6(goArr);
    }

    private final void A09(boolean z10) {
        this.A0C.A0H(z10);
        A08(this.A04);
        this.A04 = new C0591Em(0L, this.A0A);
        C0591Em c0591Em = this.A04;
        this.A05 = c0591Em;
        this.A06 = c0591Em;
        this.A01 = 0L;
        this.A0D.AFd();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long j10, boolean z10, boolean z11) {
        return this.A0C.A08(j10, z10, z11);
    }

    public final int A0E(C9S c9s, C1037Wg c1037Wg, boolean z10, boolean z11, long j10) {
        int iA09 = this.A0C.A09(c9s, c1037Wg, z10, z11, this.A02, this.A0B);
        if (iA09 == -5) {
            this.A02 = c9s.A00;
            return -5;
        }
        if (iA09 != -4) {
            if (iA09 == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        boolean zA04 = c1037Wg.A04();
        String[] strArr = A0F;
        String str = strArr[2];
        String str2 = strArr[0];
        int length = str.length();
        int result = str2.length();
        if (length == result) {
            throw new RuntimeException();
        }
        A0F[3] = "3oC8GcXqxYNt";
        if (!zA04) {
            if (c1037Wg.A00 < j10) {
                c1037Wg.A00(Integer.MIN_VALUE);
            }
            if (c1037Wg.A0A()) {
                A07(c1037Wg, this.A0B);
            }
            int result2 = this.A0B.A00;
            c1037Wg.A09(result2);
            long j11 = this.A0B.A01;
            ByteBuffer byteBuffer = c1037Wg.A01;
            int result3 = this.A0B.A00;
            A05(j11, byteBuffer, result3);
        }
        return -4;
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long j10, boolean z10, boolean z11) {
        A04(this.A0C.A0D(j10, z10, z11));
    }

    public final void A0L(InterfaceC0592En interfaceC0592En) {
        this.A07 = interfaceC0592En;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void A5X(Format format) {
        Format formatA01 = A01(format, this.A00);
        boolean formatChanged = this.A0C.A0K(formatA01);
        this.A03 = format;
        this.A08 = false;
        InterfaceC0592En interfaceC0592En = this.A07;
        if (interfaceC0592En != null && formatChanged) {
            interfaceC0592En.ACt(formatA01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final int AEW(BW bw, int i10, boolean z10) throws InterruptedException, IOException {
        int i11 = bw.read(this.A06.A01.A01, this.A06.A00(this.A01), A00(i10));
        if (i11 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        A02(i11);
        return i11;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0523Bh
    public final void AEX(C0655Hc c0655Hc, int i10) {
        while (i10 > 0) {
            int iA00 = A00(i10);
            byte[] bArr = this.A06.A01.A01;
            int bytesAppended = this.A06.A00(this.A01);
            c0655Hc.A0c(bArr, bytesAppended, iA00);
            i10 -= iA00;
            A02(iA00);
        }
    }
}
