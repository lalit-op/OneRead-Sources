package di;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends OutputStream implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OutputStream f10417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10418b = 0;

    public d(h hVar) {
        this.f10417a = hVar;
    }

    @Override // di.g
    public final int a() {
        if (h()) {
            return ((h) this.f10417a).d;
        }
        return 0;
    }

    @Override // di.g
    public final long b() {
        OutputStream outputStream = this.f10417a;
        return outputStream instanceof h ? ((h) outputStream).b() : this.f10418b;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f10417a.close();
    }

    public final boolean h() {
        OutputStream outputStream = this.f10417a;
        if (outputStream instanceof h) {
            return (((h) outputStream).f10422b > (-1L) ? 1 : (((h) outputStream).f10422b == (-1L) ? 0 : -1)) != 0;
        }
        return false;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f10417a.write(bArr, i10, i11);
        this.f10418b += (long) i11;
    }
}
