package wa;

/* JADX INFO: loaded from: classes.dex */
public final class w3 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oa.c f17816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17817b;

    public w3(oa.c cVar, Object obj) {
        this.f17816a = cVar;
        this.f17817b = obj;
    }

    @Override // wa.d0
    public final void zzb(r2 r2Var) {
        oa.c cVar = this.f17816a;
        if (cVar != null) {
            cVar.onAdFailedToLoad(r2Var.t());
        }
    }

    @Override // wa.d0
    public final void zzc() {
        Object obj;
        oa.c cVar = this.f17816a;
        if (cVar == null || (obj = this.f17817b) == null) {
            return;
        }
        cVar.onAdLoaded(obj);
    }
}
