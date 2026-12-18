package y9;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f19088e;

    public d(e eVar) {
        this.f19088e = eVar;
    }

    @Override // w8.f
    public final void h() {
        e eVar = this.f19088e;
        synchronized (eVar.f17609b) {
            boolean z10 = false;
            this.f17580a = 0;
            this.f19091c = null;
            int i10 = eVar.f17614h;
            eVar.f17614h = i10 + 1;
            eVar.f17612f[i10] = this;
            if (!eVar.f17610c.isEmpty() && eVar.f17614h > 0) {
                z10 = true;
            }
            if (z10) {
                eVar.f17609b.notify();
            }
        }
    }
}
