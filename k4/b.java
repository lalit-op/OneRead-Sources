package k4;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0.a f13220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13221b;

    public b(a0.a aVar, int i10) {
        this.f13220a = aVar;
        this.f13221b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f4.f.c cVar = ((g4.d.a) this.f13220a).I0;
        if (cVar != null) {
            cVar.c(this.f13221b);
        }
    }
}
