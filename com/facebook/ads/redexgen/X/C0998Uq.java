package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0998Uq implements GX {
    public static byte[] A06;
    public static String[] A07 = {"LZDHzUEPY8huLib8qPH1v7czaaxlCYVW", "Hfajs1uaSYD8XiY9EEWii1aSJKbCXH1k", "56ilEDtV1sbTjQDLh", "Yd2dmsZ5", "tr3yrs0rtPd5aa0L", "Zl3VJckSqinxve9JbD33GDfHo4YeuNba", "", ""};
    public long A00;
    public Uri A01;
    public InputStream A02;
    public boolean A03;
    public final AssetManager A04;

    @Nullable
    public final InterfaceC0646Gt<? super C0998Uq> A05;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A07[3] = "kcdTjQCUlglhSnU2yukjc";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 41);
            i13++;
        }
    }

    public static void A01() {
        A06 = new byte[]{100, 107, -99, -86, -96, -82, -85, -91, -96, -101, -99, -81, -81, -95, -80, 107};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0630Gb c0630Gb) throws GQ {
        try {
            this.A01 = c0630Gb.A04;
            String path = this.A01.getPath();
            if (path.startsWith(A00(1, 15, 19))) {
                path = path.substring(15);
            } else if (path.startsWith(A00(0, 1, 12))) {
                path = path.substring(1);
            }
            this.A02 = this.A04.open(path, 1);
            if (this.A02.skip(c0630Gb.A03) < c0630Gb.A03) {
                throw new EOFException();
            }
            if (c0630Gb.A02 != -1) {
                this.A00 = c0630Gb.A02;
            } else {
                this.A00 = this.A02.available();
                long j10 = this.A00;
                if (A07[4].length() == 18) {
                    throw new RuntimeException();
                }
                A07[2] = "Oz0AMtwZCktDi2SsP";
                if (j10 == 2147483647L) {
                    this.A00 = -1L;
                }
            }
            this.A03 = true;
            InterfaceC0646Gt<? super C0998Uq> interfaceC0646Gt = this.A05;
            if (interfaceC0646Gt != null) {
                interfaceC0646Gt.ACq(this, c0630Gb);
            }
            return this.A00;
        } catch (IOException e4) {
            throw new GQ(e4);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.AssetDataSource> */
    public C0998Uq(Context context, @Nullable InterfaceC0646Gt<? super C0998Uq> interfaceC0646Gt) {
        this.A04 = context.getAssets();
        this.A05 = interfaceC0646Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws GQ {
        this.A01 = null;
        try {
            try {
                if (this.A02 != null) {
                    this.A02.close();
                }
                this.A02 = null;
                if (this.A03) {
                    this.A03 = false;
                    InterfaceC0646Gt<? super C0998Uq> interfaceC0646Gt = this.A05;
                    if (interfaceC0646Gt != null) {
                        interfaceC0646Gt.ACp(this);
                    }
                }
            } catch (IOException e4) {
                throw new GQ(e4);
            }
        } catch (Throwable th2) {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                InterfaceC0646Gt<? super C0998Uq> interfaceC0646Gt2 = this.A05;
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
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e4) {
                throw new GQ(e4);
            }
        }
        int i12 = this.A02.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.A00 == -1) {
                return -1;
            }
            throw new GQ(new EOFException());
        }
        long j11 = this.A00;
        if (j11 != -1) {
            long j12 = i12;
            if (A07[3].length() == 13) {
                throw new RuntimeException();
            }
            A07[4] = "Doxe12teItAf98KBLMhQOs4gzgBHzz";
            this.A00 = j11 - j12;
        }
        InterfaceC0646Gt<? super C0998Uq> interfaceC0646Gt = this.A05;
        if (interfaceC0646Gt != null) {
            interfaceC0646Gt.AAS(this, i12);
        }
        return i12;
    }
}
