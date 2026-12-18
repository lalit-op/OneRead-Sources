package f4;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f.c f11038b;

    public h(f.c cVar, int i10) {
        this.f11038b = cVar;
        this.f11037a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11038b.c(this.f11037a);
    }
}
