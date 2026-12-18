package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0989Uh implements GX {
    public static byte[] A05;
    public static String[] A06 = {"2AQ", "PKEE8tvP1F9G5CS2asOfHv5i9NmL9OD8", "nghUlW0EKiCso94RSH6SGDaiGhOOZ9vR", "y3nJ4vSOM9HwnTFSw", "dDA", "lgpDjnw", "z3SCjqWwobuDiPiZI", "K1NyJtZzbkl5fIhEU"};
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;

    @Nullable
    public final InterfaceC0646Gt<? super C0989Uh> A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-23};
        if (A06[3].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[2] = "0CNdTW9yzTlkWk7IYlaLkwwChYLMq6mo";
        strArr[1] = "0Hm8psTbLgTGmvvfzx0WFuRjr22Bb9pe";
        A05 = bArr;
    }

    static {
        A01();
    }

    public C0989Uh() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C0989Uh(@Nullable InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt) {
        this.A04 = interfaceC0646Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws IOException {
        try {
            this.A01 = c0630Gb.A04;
            this.A02 = new RandomAccessFile(c0630Gb.A04.getPath(), A00(0, 1, 20));
            this.A02.seek(c0630Gb.A03);
            this.A00 = c0630Gb.A02 == -1 ? this.A02.length() - c0630Gb.A03 : c0630Gb.A02;
            if (this.A00 >= 0) {
                this.A03 = true;
                InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt = this.A04;
                if (interfaceC0646Gt != null) {
                    interfaceC0646Gt.ACq(this, c0630Gb);
                }
                long j10 = this.A00;
                String[] strArr = A06;
                if (strArr[2].charAt(7) == strArr[1].charAt(7)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "188hlIbKt9nIA1dvR5NGktGwzdp3IRsd";
                strArr2[1] = "QFvQNdwNF8vXzE7Cd6SWqbxvkW74QyIe";
                return j10;
            }
            throw new EOFException();
        } catch (IOException e4) {
            throw new C0632Ge(e4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws C0632Ge {
        this.A01 = null;
        try {
            try {
                if (this.A02 != null) {
                    this.A02.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt = this.A04;
                    if (interfaceC0646Gt != null) {
                        interfaceC0646Gt.ACp(this);
                    }
                }
            } catch (IOException e4) {
                throw new C0632Ge(e4);
            }
        } catch (Throwable th2) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt2 = this.A04;
                if (interfaceC0646Gt2 != null) {
                    interfaceC0646Gt2.ACp(this);
                }
            }
            throw th2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.A00;
        if (j10 == 0) {
            return -1;
        }
        try {
            int i12 = this.A02.read(bArr, i10, (int) Math.min(j10, i11));
            if (i12 > 0) {
                this.A00 -= (long) i12;
                InterfaceC0646Gt<? super C0989Uh> interfaceC0646Gt = this.A04;
                if (interfaceC0646Gt != null) {
                    interfaceC0646Gt.AAS(this, i12);
                }
            }
            return i12;
        } catch (IOException e4) {
            throw new C0632Ge(e4);
        }
    }
}
