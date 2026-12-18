package fi;

import i6.k;
import java.util.concurrent.ExecutorService;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProgressMonitor f11379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11380b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f11381c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ProgressMonitor f11382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ExecutorService f11383b;

        public a(ExecutorService executorService, ProgressMonitor progressMonitor) {
            this.f11383b = executorService;
            this.f11382a = progressMonitor;
        }
    }

    public g(a aVar) {
        this.f11379a = aVar.f11382a;
        this.f11381c = aVar.f11383b;
    }

    public abstract long a(k kVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(k kVar) throws ZipException {
        ProgressMonitor progressMonitor = this.f11379a;
        boolean z10 = this.f11380b;
        if (z10 && ProgressMonitor.State.BUSY.equals(progressMonitor.f14917a)) {
            throw new ZipException("invalid operation - Zip4j is in busy state");
        }
        ProgressMonitor.State state = ProgressMonitor.State.READY;
        progressMonitor.f14918b = 0L;
        progressMonitor.f14919c = 0L;
        progressMonitor.f14917a = ProgressMonitor.State.BUSY;
        d();
        if (z10) {
            progressMonitor.f14918b = a(kVar);
            this.f11381c.execute(new f(this, kVar));
            return;
        }
        try {
            c(kVar, progressMonitor);
            progressMonitor.f14917a = state;
        } catch (ZipException e4) {
            progressMonitor.f14917a = ProgressMonitor.State.READY;
            throw e4;
        } catch (Exception e10) {
            progressMonitor.f14917a = ProgressMonitor.State.READY;
            throw new ZipException(e10);
        }
    }

    public abstract void c(T t, ProgressMonitor progressMonitor);

    public abstract ProgressMonitor.Task d();

    public final void e() {
        this.f11379a.getClass();
    }
}
