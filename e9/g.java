package e9;

import a.i;
import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10757c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f10759f;

    public g(long j10, int i10, long j11, long j12, long[] jArr) {
        this.f10755a = j10;
        this.f10756b = i10;
        this.f10757c = j11;
        this.f10759f = jArr;
        this.d = j12;
        this.f10758e = j12 != -1 ? j10 + j12 : -1L;
    }

    @Override // e9.e
    public final long a() {
        return this.f10758e;
    }

    @Override // y8.u
    public final boolean c() {
        return this.f10759f != null;
    }

    @Override // e9.e
    public final long d(long j10) {
        long j11 = j10 - this.f10755a;
        if (!c() || j11 <= this.f10756b) {
            return 0L;
        }
        long[] jArr = this.f10759f;
        ka.a.f(jArr);
        double d = (j11 * 256.0d) / this.d;
        int iF = z.f(jArr, (long) d, true);
        long j12 = this.f10757c;
        long j13 = (((long) iF) * j12) / 100;
        long j14 = jArr[iF];
        int i10 = iF + 1;
        long j15 = (j12 * ((long) i10)) / 100;
        long j16 = iF == 99 ? 256L : jArr[i10];
        return Math.round((j14 == j16 ? 0.0d : (d - j14) / (j16 - j14)) * (j15 - j13)) + j13;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        double d;
        double d10;
        boolean zC = c();
        int i10 = this.f10756b;
        long j11 = this.f10755a;
        if (!zC) {
            v vVar = new v(0L, j11 + ((long) i10));
            return new u.a(vVar, vVar);
        }
        long jI = z.i(j10, 0L, this.f10757c);
        double d11 = (jI * 100.0d) / this.f10757c;
        double dA = 0.0d;
        if (d11 <= 0.0d) {
            d = 256.0d;
            d10 = dA;
        } else if (d11 >= 100.0d) {
            d = 256.0d;
            d10 = 256.0d;
        } else {
            int i11 = (int) d11;
            long[] jArr = this.f10759f;
            ka.a.f(jArr);
            double d12 = jArr[i11];
            dA = i.a(i11 == 99 ? 256.0d : jArr[i11 + 1], d12, d11 - ((double) i11), d12);
            d = 256.0d;
            d10 = dA;
        }
        double d13 = d10 / d;
        long j12 = this.d;
        v vVar2 = new v(jI, j11 + z.i(Math.round(d13 * j12), i10, j12 - 1));
        return new u.a(vVar2, vVar2);
    }

    @Override // y8.u
    public final long i() {
        return this.f10757c;
    }
}
