package y8;

import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class o implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f19000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19001b;

    public o(p pVar, long j10) {
        this.f19000a = pVar;
        this.f19001b = j10;
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        p pVar = this.f19000a;
        ka.a.f(pVar.f19011k);
        p.a aVar = pVar.f19011k;
        long[] jArr = aVar.f19013a;
        int iF = z.f(jArr, z.i((((long) pVar.f19005e) * j10) / 1000000, 0L, pVar.f19010j - 1), false);
        long j11 = iF == -1 ? 0L : jArr[iF];
        long[] jArr2 = aVar.f19014b;
        long j12 = iF != -1 ? jArr2[iF] : 0L;
        int i10 = pVar.f19005e;
        long j13 = (j11 * 1000000) / ((long) i10);
        long j14 = this.f19001b;
        v vVar = new v(j13, j12 + j14);
        if (j13 == j10 || iF == jArr.length - 1) {
            return new u.a(vVar, vVar);
        }
        int i11 = iF + 1;
        return new u.a(vVar, new v((jArr[i11] * 1000000) / ((long) i10), j14 + jArr2[i11]));
    }

    @Override // y8.u
    public final long i() {
        return this.f19000a.b();
    }
}
