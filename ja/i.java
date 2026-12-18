package ja;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f13044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f13045b;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13047e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13046c = new byte[1];

    public i(h hVar, j jVar) {
        this.f13044a = hVar;
        this.f13045b = jVar;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.f13044a.m(this.f13045b);
        this.d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f13047e) {
            return;
        }
        this.f13044a.close();
        this.f13047e = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f13046c;
        if (read(bArr) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        ka.a.e(!this.f13047e);
        a();
        int i12 = this.f13044a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        return i12;
    }
}
