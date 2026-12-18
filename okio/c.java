package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.b f15099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InputStream f15100b;

    public c(InputStream inputStream, a0.b bVar) {
        this.f15099a = bVar;
        this.f15100b = inputStream;
    }

    @Override // okio.i
    public final long K(a aVar, long j10) throws IOException {
        try {
            this.f15099a.u();
            g gVarG = aVar.G(1);
            int i10 = this.f15100b.read(gVarG.f15107a, gVarG.f15109c, (int) Math.min(8192L, 8192 - gVarG.f15109c));
            if (i10 == -1) {
                return -1L;
            }
            gVarG.f15109c += i10;
            long j11 = i10;
            aVar.f15098b += j11;
            return j11;
        } catch (AssertionError e4) {
            if ((e4.getCause() == null || e4.getMessage() == null || !e4.getMessage().contains("getsockname failed")) ? false : true) {
                throw new IOException(e4);
            }
            throw e4;
        }
    }

    @Override // okio.i, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        this.f15100b.close();
    }

    public final String toString() {
        return "source(" + this.f15100b + ")";
    }
}
