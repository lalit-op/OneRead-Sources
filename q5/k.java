package q5;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ed.a f15436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.futures.a f15437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f15438c;

    public k(m mVar, androidx.work.impl.utils.futures.a aVar, androidx.work.impl.utils.futures.a aVar2) {
        this.f15438c = mVar;
        this.f15436a = aVar;
        this.f15437b = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.work.impl.utils.futures.a aVar = this.f15437b;
        m mVar = this.f15438c;
        try {
            this.f15436a.get();
            p5.h.c().a(m.t, String.format("Starting work for %s", mVar.f15445e.f18896c), new Throwable[0]);
            mVar.f15458r = mVar.f15446f.startWork();
            aVar.k(mVar.f15458r);
        } catch (Throwable th2) {
            aVar.j(th2);
        }
    }
}
