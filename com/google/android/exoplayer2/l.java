package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class l implements ka.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ka.s f6240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1 f6242c;
    public ka.m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6243e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6244f;

    public interface a {
    }

    public l(a aVar, ka.c cVar) {
        this.f6241b = aVar;
        this.f6240a = new ka.s(cVar);
    }

    @Override // ka.m
    public final y0 f() {
        ka.m mVar = this.d;
        return mVar != null ? mVar.f() : this.f6240a.f13445e;
    }

    @Override // ka.m
    public final void g(y0 y0Var) {
        ka.m mVar = this.d;
        if (mVar != null) {
            mVar.g(y0Var);
            y0Var = this.d.f();
        }
        this.f6240a.g(y0Var);
    }

    @Override // ka.m
    public final long n() {
        if (this.f6243e) {
            return this.f6240a.n();
        }
        ka.m mVar = this.d;
        mVar.getClass();
        return mVar.n();
    }
}
