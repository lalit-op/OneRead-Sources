package w7;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f17560c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f17561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f17562b;

    static {
        char[] cArr = j.f17576a;
        f17560c = new ArrayDeque(0);
    }

    public final void a() {
        this.f17562b = null;
        this.f17561a = null;
        ArrayDeque arrayDeque = f17560c;
        synchronized (arrayDeque) {
            arrayDeque.offer(this);
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f17561a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f17561a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f17561a.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f17561a.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f17561a.read();
        } catch (IOException e4) {
            this.f17562b = e4;
            throw e4;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f17561a.read(bArr);
        } catch (IOException e4) {
            this.f17562b = e4;
            throw e4;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f17561a.read(bArr, i10, i11);
        } catch (IOException e4) {
            this.f17562b = e4;
            throw e4;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f17561a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) throws IOException {
        try {
            return this.f17561a.skip(j10);
        } catch (IOException e4) {
            this.f17562b = e4;
            throw e4;
        }
    }
}
