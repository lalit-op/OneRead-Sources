package e9;

import android.util.Pair;
import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f10730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f10731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10732c;

    public c(long[] jArr, long[] jArr2, long j10) {
        this.f10730a = jArr;
        this.f10731b = jArr2;
        this.f10732c = j10 == -9223372036854775807L ? z.A(jArr2[jArr2.length - 1]) : j10;
    }

    public static Pair<Long, Long> b(long j10, long[] jArr, long[] jArr2) {
        Long lValueOf;
        Long lValueOf2;
        int iF = z.f(jArr, j10, true);
        long j11 = jArr[iF];
        long j12 = jArr2[iF];
        int i10 = iF + 1;
        if (i10 == jArr.length) {
            lValueOf = Long.valueOf(j11);
            lValueOf2 = Long.valueOf(j12);
        } else {
            long j13 = jArr[i10];
            long j14 = jArr2[i10];
            double d = j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11);
            lValueOf = Long.valueOf(j10);
            lValueOf2 = Long.valueOf(((long) (d * (j14 - j12))) + j12);
        }
        return Pair.create(lValueOf, lValueOf2);
    }

    @Override // e9.e
    public final long a() {
        return -1L;
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // e9.e
    public final long d(long j10) {
        return z.A(((Long) b(j10, this.f10730a, this.f10731b).second).longValue());
    }

    @Override // y8.u
    public final u.a h(long j10) {
        Pair<Long, Long> pairB = b(z.H(z.i(j10, 0L, this.f10732c)), this.f10731b, this.f10730a);
        v vVar = new v(z.A(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue());
        return new u.a(vVar, vVar);
    }

    @Override // y8.u
    public final long i() {
        return this.f10732c;
    }
}
