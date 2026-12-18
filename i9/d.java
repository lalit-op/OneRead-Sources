package i9;

import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class d implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12462c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12463e;

    public d(b bVar, int i10, long j10, long j11) {
        this.f12460a = bVar;
        this.f12461b = i10;
        this.f12462c = j10;
        long j12 = (j11 - j10) / ((long) bVar.d);
        this.d = j12;
        this.f12463e = b(j12);
    }

    public final long b(long j10) {
        return z.E(j10 * ((long) this.f12461b), 1000000L, this.f12460a.f12456c);
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        b bVar = this.f12460a;
        long j11 = (((long) bVar.f12456c) * j10) / (((long) this.f12461b) * 1000000);
        long j12 = this.d;
        long jI = z.i(j11, 0L, j12 - 1);
        long j13 = ((long) bVar.d) * jI;
        long j14 = this.f12462c;
        long jB = b(jI);
        v vVar = new v(jB, j13 + j14);
        if (jB >= j10 || jI == j12 - 1) {
            return new u.a(vVar, vVar);
        }
        long j15 = jI + 1;
        return new u.a(vVar, new v(b(j15), (((long) bVar.d) * j15) + j14));
    }

    @Override // y8.u
    public final long i() {
        return this.f12463e;
    }
}
