package okio;

import java.io.EOFException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15104a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f15105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15106c;

    public f(c cVar) {
        this.f15105b = cVar;
    }

    @Override // okio.b
    public final boolean B(long j10) {
        a aVar;
        if (j10 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j10);
        }
        if (this.f15106c) {
            throw new IllegalStateException("closed");
        }
        do {
            aVar = this.f15104a;
            if (aVar.f15098b >= j10) {
                return true;
            }
        } while (this.f15105b.K(aVar, 8192L) != -1);
        return false;
    }

    @Override // okio.i
    public final long K(a aVar, long j10) {
        if (aVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (this.f15106c) {
            throw new IllegalStateException("closed");
        }
        a aVar2 = this.f15104a;
        if (aVar2.f15098b == 0 && this.f15105b.K(aVar2, 8192L) == -1) {
            return -1L;
        }
        return aVar2.K(aVar, Math.min(8192L, aVar2.f15098b));
    }

    @Override // okio.b
    public final int V(e eVar) throws EOFException {
        a aVar;
        if (this.f15106c) {
            throw new IllegalStateException("closed");
        }
        do {
            aVar = this.f15104a;
            int iU = aVar.u(eVar, true);
            if (iU == -1) {
                return -1;
            }
            if (iU != -2) {
                aVar.D(eVar.f15102a[iU].size());
                return iU;
            }
        } while (this.f15105b.K(aVar, 8192L) != -1);
        return -1;
    }

    @Override // okio.i, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f15106c) {
            return;
        }
        this.f15106c = true;
        this.f15105b.close();
        a aVar = this.f15104a;
        aVar.getClass();
        try {
            aVar.D(aVar.f15098b);
        } catch (EOFException e4) {
            throw new AssertionError(e4);
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f15106c;
    }

    @Override // okio.b
    public final long o(ByteString byteString) {
        if (this.f15106c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            a aVar = this.f15104a;
            long jB = aVar.b(byteString, jMax);
            if (jB != -1) {
                return jB;
            }
            long j10 = aVar.f15098b;
            if (this.f15105b.K(aVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j10);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        a aVar = this.f15104a;
        if (aVar.f15098b == 0 && this.f15105b.K(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f15105b + ")";
    }
}
