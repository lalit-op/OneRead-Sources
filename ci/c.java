package ci;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5153b = new byte[1];

    public c(b bVar) {
        this.f5152a = bVar;
    }

    public void a(PushbackInputStream pushbackInputStream) {
        this.f5152a.a(pushbackInputStream);
    }

    public void b(PushbackInputStream pushbackInputStream) {
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5152a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f5153b;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return this.f5152a.read(bArr, i10, i11);
    }
}
