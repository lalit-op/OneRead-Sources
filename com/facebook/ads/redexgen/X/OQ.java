package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class OQ extends InputStream {
    public int A00;
    public long A01;
    public GX A02;
    public final Uri A03;
    public final C1058Xb A04;
    public final GW A05;

    @Nullable
    public final String A06;

    public OQ(C1058Xb c1058Xb, Uri uri, GW gw) throws IOException {
        this.A04 = c1058Xb;
        this.A05 = gw;
        this.A03 = uri;
        this.A06 = C0877Py.A08(this.A04, this.A03);
        A00(0);
    }

    private void A00(int i10) throws IOException {
        GX gx = this.A02;
        if (gx != null) {
            gx.close();
        }
        this.A02 = this.A05.A4H();
        this.A01 = (int) this.A02.ADF(new C0630Gb(this.A03, i10, -1L, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b10 = new byte[1];
        return read(b10);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.A02.read(bArr, i10, i11);
        int read = this.A00;
        this.A00 = read + i12;
        return i12;
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        long j11 = this.A01 - ((long) this.A00);
        if (j11 <= 0) {
            return 0L;
        }
        if (j10 > j11) {
            j10 = j11;
        }
        this.A00 = (int) (((long) this.A00) + j10);
        A00(this.A00);
        return j10;
    }
}
