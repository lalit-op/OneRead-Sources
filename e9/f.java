package e9;

import ka.z;
import y8.u;
import y8.v;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f10752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f10753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10754c;
    public final long d;

    public f(long[] jArr, long[] jArr2, long j10, long j11) {
        this.f10752a = jArr;
        this.f10753b = jArr2;
        this.f10754c = j10;
        this.d = j11;
    }

    @Override // e9.e
    public final long a() {
        return this.d;
    }

    @Override // y8.u
    public final boolean c() {
        return true;
    }

    @Override // e9.e
    public final long d(long j10) {
        return this.f10752a[z.f(this.f10753b, j10, true)];
    }

    @Override // y8.u
    public final u.a h(long j10) {
        long[] jArr = this.f10752a;
        int iF = z.f(jArr, j10, true);
        long j11 = jArr[iF];
        long[] jArr2 = this.f10753b;
        v vVar = new v(j11, jArr2[iF]);
        if (j11 >= j10 || iF == jArr.length - 1) {
            return new u.a(vVar, vVar);
        }
        int i10 = iF + 1;
        return new u.a(vVar, new v(jArr[i10], jArr2[i10]));
    }

    @Override // y8.u
    public final long i() {
        return this.f10754c;
    }
}
