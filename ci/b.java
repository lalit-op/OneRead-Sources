package ci;

import ai.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T extends ai.c> extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f5148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5150c;
    public final byte[] d = new byte[1];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ei.g f5151e;

    public b(j jVar, ei.g gVar, char[] cArr, int i10) {
        this.f5148a = jVar;
        this.f5149b = (T) b(gVar, cArr);
        this.f5151e = gVar;
        if (rb.a.C(gVar).equals(CompressionMethod.DEFLATE)) {
            this.f5150c = new byte[i10];
        }
    }

    public void a(PushbackInputStream pushbackInputStream) {
    }

    public abstract T b(ei.g gVar, char[] cArr);

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f5148a.close();
    }

    public final void h(byte[] bArr) throws IOException {
        InputStream inputStream = this.f5148a.f5166a;
        int i10 = inputStream.read(bArr);
        if (i10 != bArr.length) {
            int length = bArr.length - i10;
            int i11 = 0;
            for (int i12 = 0; i10 < bArr.length && i11 != -1 && i12 < 15; i12++) {
                i11 += inputStream.read(bArr, i10, length);
                if (i11 > 0) {
                    i10 += i11;
                    length -= i11;
                }
            }
            if (i10 != bArr.length) {
                throw new IOException("Cannot read fully into byte buffer");
            }
        }
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.d;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iB0 = rb.a.b0(this.f5148a, bArr, i10, i11);
        if (iB0 > 0) {
            byte[] bArr2 = this.f5150c;
            if (bArr2 != null) {
                System.arraycopy(bArr, 0, bArr2, 0, iB0);
            }
            this.f5149b.a(i10, iB0, bArr);
        }
        return iB0;
    }
}
