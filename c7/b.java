package c7;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.engine.a f5013a;

    public b(com.bumptech.glide.load.engine.a aVar) {
        this.f5013a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.engine.a aVar = this.f5013a;
        aVar.getClass();
        while (true) {
            try {
                aVar.b((com.bumptech.glide.load.engine.a.C0049a) aVar.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
