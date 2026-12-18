package ka;

import com.google.android.exoplayer2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13444c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f13445e = y0.d;

    public s(c cVar) {
        this.f13442a = cVar;
    }

    public final void a(long j10) {
        this.f13444c = j10;
        if (this.f13443b) {
            this.d = this.f13442a.a();
        }
    }

    @Override // ka.m
    public final y0 f() {
        return this.f13445e;
    }

    @Override // ka.m
    public final void g(y0 y0Var) {
        if (this.f13443b) {
            a(n());
        }
        this.f13445e = y0Var;
    }

    @Override // ka.m
    public final long n() {
        long j10 = this.f13444c;
        if (!this.f13443b) {
            return j10;
        }
        long jA = this.f13442a.a() - this.d;
        y0 y0Var = this.f13445e;
        return j10 + (y0Var.f6923a == 1.0f ? z.A(jA) : jA * ((long) y0Var.f6925c));
    }
}
