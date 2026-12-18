package fi;

import i6.k;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f11378b;

    public f(g gVar, k kVar) {
        this.f11378b = gVar;
        this.f11377a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f11378b;
        try {
            try {
                Object obj = this.f11377a;
                ProgressMonitor progressMonitor = gVar.f11379a;
                try {
                    gVar.c(obj, progressMonitor);
                    progressMonitor.getClass();
                    progressMonitor.f14917a = ProgressMonitor.State.READY;
                } catch (ZipException e4) {
                    progressMonitor.f14917a = ProgressMonitor.State.READY;
                    throw e4;
                } catch (Exception e10) {
                    progressMonitor.f14917a = ProgressMonitor.State.READY;
                    throw new ZipException(e10);
                }
            } catch (ZipException unused) {
            }
            gVar.f11381c.shutdown();
        } catch (Throwable th2) {
            gVar.f11381c.shutdown();
            throw th2;
        }
    }
}
