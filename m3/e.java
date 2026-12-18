package m3;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j2.d f14298b;

    public e(j2.d dVar) {
        this.f14298b = dVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        g2.d dVarK;
        while (!this.f14297a) {
            try {
                if (this.f14298b.o()) {
                    this.f14298b.i();
                    Thread.sleep(50L);
                } else {
                    Thread.sleep(1000L);
                }
            } catch (Throwable th2) {
                j2.d dVar = this.f14298b;
                if (dVar == null || (dVarK = ((j2.e) dVar).k()) == null || dVarK.getControl() == null || dVarK.getControl().c() == null) {
                    return;
                }
                dVarK.getControl().c().c().a(false, th2);
                return;
            }
        }
    }
}
