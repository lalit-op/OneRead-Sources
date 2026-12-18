package h9;

import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j0 f12131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ka.w f12132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y8.w f12133c;

    public s(String str) {
        j0.a aVar = new j0.a();
        aVar.f6205k = str;
        this.f12131a = new j0(aVar);
    }

    @Override // h9.x
    public final void b(ka.w wVar, y8.j jVar, d0.d dVar) {
        this.f12132b = wVar;
        dVar.a();
        dVar.b();
        y8.w wVarR = jVar.r(dVar.d, 5);
        this.f12133c = wVarR;
        wVarR.d(this.f12131a);
    }

    @Override // h9.x
    public final void c(ka.q qVar) {
        long jC;
        ka.a.f(this.f12132b);
        int i10 = ka.z.f13456a;
        ka.w wVar = this.f12132b;
        synchronized (wVar) {
            long j10 = wVar.f13454c;
            jC = j10 != -9223372036854775807L ? j10 + wVar.f13453b : wVar.c();
        }
        long jD = this.f12132b.d();
        if (jC == -9223372036854775807L || jD == -9223372036854775807L) {
            return;
        }
        j0 j0Var = this.f12131a;
        if (jD != j0Var.f6187p) {
            j0.a aVar = new j0.a(j0Var);
            aVar.f6209o = jD;
            j0 j0Var2 = new j0(aVar);
            this.f12131a = j0Var2;
            this.f12133c.d(j0Var2);
        }
        int i11 = qVar.f13438c - qVar.f13437b;
        this.f12133c.b(i11, qVar);
        this.f12133c.c(jC, 1, i11, 0, null);
    }
}
