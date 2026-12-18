package e9;

import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d9.e f10728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d9.e f10729c;
    public long d;

    public b(long j10, long j11, long j12) {
        this.d = j10;
        this.f10727a = j12;
        d9.e eVar = new d9.e(2);
        this.f10728b = eVar;
        d9.e eVar2 = new d9.e(2);
        this.f10729c = eVar2;
        eVar.a(0L);
        eVar2.a(j11);
    }

    @Override // e9.e
    public final long a() {
        return this.f10727a;
    }

    public final boolean b(long j10) {
        d9.e eVar = this.f10728b;
        return j10 - eVar.b(eVar.f10318a - 1) < 100000;
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // e9.e
    public final long d(long j10) {
        return this.f10728b.b(z.c(this.f10729c, j10));
    }

    @Override // y8.u
    public final u.a h(long j10) {
        d9.e eVar = this.f10728b;
        int iC = z.c(eVar, j10);
        long jB = eVar.b(iC);
        d9.e eVar2 = this.f10729c;
        v vVar = new v(jB, eVar2.b(iC));
        if (jB == j10 || iC == eVar.f10318a - 1) {
            return new u.a(vVar, vVar);
        }
        int i10 = iC + 1;
        return new u.a(vVar, new v(eVar.b(i10), eVar2.b(i10)));
    }

    @Override // y8.u
    public final long i() {
        return this.d;
    }
}
