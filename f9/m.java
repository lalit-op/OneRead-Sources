package f9;

import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f11238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f11240c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f11242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f11243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f11244h;

    public m(j jVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        ka.a.c(iArr.length == jArr2.length);
        ka.a.c(jArr.length == jArr2.length);
        ka.a.c(iArr2.length == jArr2.length);
        this.f11238a = jVar;
        this.f11240c = jArr;
        this.d = iArr;
        this.f11241e = i10;
        this.f11242f = jArr2;
        this.f11243g = iArr2;
        this.f11244h = j10;
        this.f11239b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j10) {
        long[] jArr = this.f11242f;
        for (int iB = z.b(jArr, j10, true); iB < jArr.length; iB++) {
            if ((this.f11243g[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
