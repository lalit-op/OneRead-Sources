package u9;

import com.google.android.exoplayer2.h1;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l, l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.b f16579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ja.b f16581c;
    public n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f16582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l.a f16583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16584g = -9223372036854775807L;

    public i(n.b bVar, ja.b bVar2, long j10) {
        this.f16579a = bVar;
        this.f16581c = bVar2;
        this.f16580b = j10;
    }

    @Override // u9.l, u9.a0
    public final long a() {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.a();
    }

    @Override // u9.l, u9.a0
    public final boolean b(long j10) {
        l lVar = this.f16582e;
        return lVar != null && lVar.b(j10);
    }

    @Override // u9.l, u9.a0
    public final boolean c() {
        l lVar = this.f16582e;
        return lVar != null && lVar.c();
    }

    @Override // u9.l, u9.a0
    public final long d() {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.d();
    }

    @Override // u9.l, u9.a0
    public final void e(long j10) {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        lVar.e(j10);
    }

    public final void f(n.b bVar) {
        long j10 = this.f16584g;
        if (j10 == -9223372036854775807L) {
            j10 = this.f16580b;
        }
        n nVar = this.d;
        nVar.getClass();
        l lVarK = nVar.k(bVar, this.f16581c, j10);
        this.f16582e = lVarK;
        if (this.f16583f != null) {
            lVarK.l(this, j10);
        }
    }

    @Override // u9.l.a
    public final void g(l lVar) {
        l.a aVar = this.f16583f;
        int i10 = ka.z.f13456a;
        aVar.g(this);
    }

    @Override // u9.l
    public final void i() throws IOException {
        try {
            l lVar = this.f16582e;
            if (lVar != null) {
                lVar.i();
                return;
            }
            n nVar = this.d;
            if (nVar != null) {
                nVar.g();
            }
        } catch (IOException e4) {
            throw e4;
        }
    }

    @Override // u9.l
    public final long j(long j10) {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.j(j10);
    }

    @Override // u9.l
    public final long k(long j10, h1 h1Var) {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.k(j10, h1Var);
    }

    @Override // u9.l
    public final void l(l.a aVar, long j10) {
        this.f16583f = aVar;
        l lVar = this.f16582e;
        if (lVar != null) {
            long j11 = this.f16584g;
            if (j11 == -9223372036854775807L) {
                j11 = this.f16580b;
            }
            lVar.l(this, j11);
        }
    }

    @Override // u9.a0.a
    public final void m(a0 a0Var) {
        l.a aVar = this.f16583f;
        int i10 = ka.z.f13456a;
        aVar.m(this);
    }

    @Override // u9.l
    public final long n(ia.f[] fVarArr, boolean[] zArr, z[] zVarArr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.f16584g;
        if (j12 == -9223372036854775807L || j10 != this.f16580b) {
            j11 = j10;
        } else {
            this.f16584g = -9223372036854775807L;
            j11 = j12;
        }
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.n(fVarArr, zArr, zVarArr, zArr2, j11);
    }

    @Override // u9.l
    public final long o() {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.o();
    }

    @Override // u9.l
    public final f0 p() {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        return lVar.p();
    }

    @Override // u9.l
    public final void t(long j10, boolean z10) {
        l lVar = this.f16582e;
        int i10 = ka.z.f13456a;
        lVar.t(j10, z10);
    }
}
