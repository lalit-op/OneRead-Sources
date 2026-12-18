package ci;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f5166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5167b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5168c = new byte[1];
    public final long d;

    public j(PushbackInputStream pushbackInputStream, long j10) {
        this.f5166a = pushbackInputStream;
        this.d = j10;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5166a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f5168c;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.d;
        if (j10 != -1) {
            long j11 = this.f5167b;
            if (j11 >= j10) {
                return -1;
            }
            if (i11 > j10 - j11) {
                i11 = (int) (j10 - j11);
            }
        }
        int i12 = this.f5166a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f5167b += (long) i12;
        }
        return i12;
    }
}
