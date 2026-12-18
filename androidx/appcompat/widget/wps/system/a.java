package androidx.appcompat.widget.wps.system;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f2762a;

    public a(g gVar) {
        this.f2762a = gVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        g gVar = this.f2762a;
        if (gVar == null || gVar.c() == null || this.f2762a.c().c() == null) {
            return;
        }
        this.f2762a.c().c().a(false, th2);
    }
}
