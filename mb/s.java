package mb;

/* JADX INFO: loaded from: classes.dex */
public final class s extends x0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t3.d<a<?>> f14542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f14543g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(f fVar, d dVar) {
        super(fVar);
        Object obj = lb.e.f13919c;
        this.f14542f = new t3.d<>();
        this.f14543g = dVar;
        fVar.f("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e() {
        if (this.f14542f.isEmpty()) {
            return;
        }
        this.f14543g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        this.f14556b = true;
        if (this.f14542f.isEmpty()) {
            return;
        }
        this.f14543g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        this.f14556b = false;
        d dVar = this.f14543g;
        dVar.getClass();
        synchronized (d.f14482r) {
            if (dVar.f14493k == this) {
                dVar.f14493k = null;
                dVar.f14494l.clear();
            }
        }
    }
}
