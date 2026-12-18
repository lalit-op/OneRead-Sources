package ea;

import java.util.Collections;
import java.util.List;
import ka.z;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y9.a[] f10764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f10765b;

    public b(y9.a[] aVarArr, long[] jArr) {
        this.f10764a = aVarArr;
        this.f10765b = jArr;
    }

    @Override // y9.f
    public final int a(long j10) {
        long[] jArr = this.f10765b;
        int iB = z.b(jArr, j10, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y9.f
    public final long b(int i10) {
        ka.a.c(i10 >= 0);
        long[] jArr = this.f10765b;
        ka.a.c(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // y9.f
    public final List<y9.a> c(long j10) {
        y9.a aVar;
        int iF = z.f(this.f10765b, j10, false);
        return (iF == -1 || (aVar = this.f10764a[iF]) == y9.a.f19047r) ? Collections.emptyList() : Collections.singletonList(aVar);
    }

    @Override // y9.f
    public final int d() {
        return this.f10765b.length;
    }
}
