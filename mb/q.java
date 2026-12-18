package mb;

/* JADX INFO: loaded from: classes.dex */
public final class q implements zb.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zb.h f14536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f14537b;

    public q(r rVar, zb.h hVar) {
        this.f14537b = rVar;
        this.f14536a = hVar;
    }

    @Override // zb.c
    public final void onComplete(zb.g gVar) {
        this.f14537b.f14539b.remove(this.f14536a);
    }
}
