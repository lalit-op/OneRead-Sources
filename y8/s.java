package y8;

import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class s implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f19019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f19020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19021c;
    public final boolean d;

    public s(long[] jArr, long[] jArr2, long j10) {
        ka.a.c(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f19019a = jArr;
            this.f19020b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f19019a = jArr3;
            long[] jArr4 = new long[i10];
            this.f19020b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f19021c = j10;
    }

    @Override // y8.u
    public final boolean c() {
        return this.d;
    }

    @Override // y8.u
    public final u.a h(long j10) {
        if (!this.d) {
            v vVar = v.f19027c;
            return new u.a(vVar, vVar);
        }
        long[] jArr = this.f19020b;
        int iF = z.f(jArr, j10, true);
        long j11 = jArr[iF];
        long[] jArr2 = this.f19019a;
        v vVar2 = new v(j11, jArr2[iF]);
        if (j11 == j10 || iF == jArr.length - 1) {
            return new u.a(vVar2, vVar2);
        }
        int i10 = iF + 1;
        return new u.a(vVar2, new v(jArr[i10], jArr2[i10]));
    }

    @Override // y8.u
    public final long i() {
        return this.f19021c;
    }
}
