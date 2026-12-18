package c6;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f4974c;

    public l(k kVar, int i10, int i11) {
        this.f4974c = kVar;
        this.f4972a = i10;
        this.f4973b = i11;
    }

    @Override // c6.k.n
    public final void run() {
        k kVar = this.f4974c;
        e eVar = kVar.f4932b;
        int i10 = this.f4972a;
        int i11 = this.f4973b;
        if (eVar == null) {
            kVar.f4936g.add(new l(kVar, i10, i11));
        } else {
            kVar.f4933c.h(i10, i11 + 0.99f);
        }
    }
}
