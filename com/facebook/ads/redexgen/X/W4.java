package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W4 implements CO {
    public static byte[] A0C;
    public static String[] A0D = {"qlUqm53dx2wRFYI19yFYkvkmPQFopPfK", "kfzPj4jiKhQrTstJ9wOtTomcMDMJFI2R", "tio4jxSpdKgrcMNksdh3F2ai0PxCizyi", "S5qskWqDqPkhPpuUuuvRcKySD9vc4n0H", "X67UodKHNvmZa3DnASt4fZlpL2cJMcNV", "01LnOYH7rGQp5f5o2UGBiyg7bnJQxBa8", "qDTiiMVukWANjWrPbJo4riKeblMOo1tu", "5dAWhKcmsHilqUXjq3PFXu2GkNxyPnDG"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final CN A0A = new CN();
    public final CR A0B;

    public static String A09(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0C = new byte[]{22, Field.IMPORT, 120, Field.IMPORT, Field.BARCODE, Field.BARCODE, 120, Field.DATA, Field.SYMBOL, Field.BARCODE, 61, 120, 59, Field.SYMBOL, Field.AUTONUM, 120, 58, 61, 120, Field.USERADDRESS, Field.IMPORT, Field.DDE, Field.AUTONUM, 60, 118};
    }

    static {
        A0A();
    }

    public W4(long j10, long j11, CR cr, int i10, long j12) {
        HD.A03(j10 >= 0 && j11 > j10);
        this.A0B = cr;
        this.A09 = j10;
        this.A08 = j11;
        if (i10 == j11 - j10) {
            this.A07 = j12;
            this.A00 = 3;
        } else {
            this.A00 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A00(long j10, long j11, long j12) {
        long j13 = this.A08;
        long j14 = this.A09;
        long j15 = j10 + ((((j13 - j14) * j11) / this.A07) - j12);
        if (j15 < j14) {
            j15 = this.A09;
        }
        long j16 = this.A08;
        if (j15 >= j16) {
            return j16 - 1;
        }
        return j15;
    }

    private final long A01(long j10, BW bw) throws InterruptedException, IOException {
        if (this.A04 == this.A01) {
            return -(this.A05 + 2);
        }
        long jA7P = bw.A7P();
        if (A0D(bw, this.A01)) {
            this.A0A.A03(bw, false);
            bw.AES();
            long j11 = j10 - this.A0A.A05;
            int i10 = this.A0A.A01 + this.A0A.A00;
            if (j11 < 0 || j11 > 72000) {
                if (j11 < 0) {
                    this.A01 = jA7P;
                    this.A02 = this.A0A.A05;
                } else {
                    long initialPosition = bw.A7P();
                    this.A04 = initialPosition + ((long) i10);
                    this.A05 = this.A0A.A05;
                    long initialPosition2 = this.A01;
                    if ((initialPosition2 - this.A04) + ((long) i10) < 100000) {
                        bw.AFJ(i10);
                        long initialPosition3 = this.A05;
                        return -(initialPosition3 + 2);
                    }
                }
                long initialPosition4 = this.A01;
                long j12 = this.A04;
                String[] strArr = A0D;
                if (strArr[4].charAt(12) == strArr[0].charAt(12)) {
                    throw new RuntimeException();
                }
                A0D[3] = "zvKF8WQUI0SajHpo4Xv9v8DHT9e2MTPL";
                if (initialPosition4 - j12 < 100000) {
                    this.A01 = j12;
                    return j12;
                }
                long j13 = i10;
                long j14 = j11 > 0 ? 1L : 2L;
                long jA7P2 = bw.A7P();
                long j15 = this.A01;
                long granuleDistance = this.A04;
                long initialPosition5 = this.A02;
                long nextPosition = (jA7P2 - (j13 * j14)) + (((j15 - granuleDistance) * j11) / (initialPosition5 - this.A05));
                return Math.min(Math.max(nextPosition, granuleDistance), this.A01 - 1);
            }
            bw.AFJ(i10);
            return -(this.A0A.A05 + 2);
        }
        long j16 = this.A04;
        if (j16 != jA7P) {
            return j16;
        }
        throw new IOException(A09(0, 25, 22));
    }

    private final long A02(BW bw) throws InterruptedException, IOException {
        A0C(bw);
        this.A0A.A02();
        while (true) {
            int i10 = this.A0A.A04;
            String[] strArr = A0D;
            if (strArr[4].charAt(12) == strArr[0].charAt(12)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "8L7HD1AI4we5ropKbStlQEIIPOmJrEUL";
            strArr2[2] = "xLnKc6RM4Edpr9DSdPLSxPAMnW98GKHb";
            if ((i10 & 4) != 4 && bw.A7P() < this.A08) {
                this.A0A.A03(bw, false);
                bw.AFJ(this.A0A.A01 + this.A0A.A00);
            } else {
                return this.A0A.A05;
            }
        }
    }

    private final long A03(BW bw, long j10, long j11) throws InterruptedException, IOException {
        this.A0A.A03(bw, false);
        while (this.A0A.A05 < j10) {
            bw.AFJ(this.A0A.A01 + this.A0A.A00);
            j11 = this.A0A.A05;
            this.A0A.A03(bw, false);
        }
        bw.AES();
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.CO
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final W5 A4V() {
        CL cl = null;
        if (this.A07 != 0) {
            return new W5(this);
        }
        return null;
    }

    private final void A0B() {
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0L;
        this.A02 = this.A07;
    }

    private final void A0C(BW bw) throws InterruptedException, IOException {
        if (A0D(bw, this.A08)) {
        } else {
            throw new EOFException();
        }
    }

    private final boolean A0D(BW bw, long j10) throws InterruptedException, IOException {
        long jMin = Math.min(3 + j10, this.A08);
        byte[] bArr = new byte[2048];
        int i10 = bArr.length;
        while (true) {
            if (bw.A7P() + ((long) i10) > jMin && (i10 = (int) (jMin - bw.A7P())) < 4) {
                return false;
            }
            bw.ADQ(bArr, 0, i10, false);
            for (int i11 = 0; i11 < i10 - 3; i11++) {
                int peekLength = bArr[i11];
                if (peekLength == 79 && bArr[i11 + 1] == 103 && bArr[i11 + 2] == 103) {
                    int peekLength2 = bArr[i11 + 3];
                    if (peekLength2 == 83) {
                        bw.AFJ(i11);
                        return true;
                    }
                }
            }
            bw.AFJ(i10 - 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long ADq(BW bw) throws InterruptedException, IOException {
        long currentGranule;
        int i10 = this.A00;
        if (i10 == 0) {
            this.A03 = bw.A7P();
            this.A00 = 1;
            long j10 = this.A08 - 65307;
            if (j10 > this.A03) {
                return j10;
            }
        } else if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            long currentGranule2 = this.A06;
            if (currentGranule2 == 0) {
                currentGranule = 0;
            } else {
                long position = A01(currentGranule2, bw);
                if (position >= 0) {
                    return position;
                }
                long j11 = this.A06;
                long j12 = -(position + 2);
                if (A0D[3].charAt(18) != 'v') {
                    throw new RuntimeException();
                }
                A0D[5] = "dlJMt4bYi9Wd99tok2AKRnDxWagHn2V7";
                currentGranule = A03(bw, j11, j12);
            }
            this.A00 = 3;
            return -(2 + currentGranule);
        }
        long lastPageSearchPosition = A02(bw);
        this.A07 = lastPageSearchPosition;
        this.A00 = 3;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long AFR(long j10) {
        int i10 = this.A00;
        HD.A03(i10 == 3 || i10 == 2);
        long jA04 = 0;
        if (j10 != 0) {
            jA04 = this.A0B.A04(j10);
        }
        this.A06 = jA04;
        this.A00 = 2;
        A0B();
        return this.A06;
    }
}
