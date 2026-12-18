package ia;

import android.os.SystemClock;
import com.google.android.exoplayer2.j0;
import java.util.Arrays;
import java.util.List;
import ka.z;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f12480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f12482c;
    public final j0[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f12483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12484f;

    public b(e0 e0Var, int[] iArr) {
        int i10 = 0;
        int i11 = 1;
        ka.a.e(iArr.length > 0);
        e0Var.getClass();
        this.f12480a = e0Var;
        int length = iArr.length;
        this.f12481b = length;
        this.d = new j0[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.d[i12] = e0Var.f16569c[iArr[i12]];
        }
        Arrays.sort(this.d, new z9.b(i11));
        this.f12482c = new int[this.f12481b];
        while (true) {
            int i13 = this.f12481b;
            if (i10 >= i13) {
                this.f12483e = new long[i13];
                return;
            } else {
                this.f12482c[i10] = e0Var.a(this.d[i10]);
                i10++;
            }
        }
    }

    @Override // ia.f
    public final /* synthetic */ void a() {
    }

    @Override // ia.f
    public final /* synthetic */ void b() {
    }

    @Override // ia.i
    public final e0 c() {
        return this.f12480a;
    }

    @Override // ia.f
    public void d() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12480a == bVar.f12480a && Arrays.equals(this.f12482c, bVar.f12482c);
    }

    @Override // ia.f
    public final boolean f(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zG = g(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f12481b && !zG) {
            zG = (i11 == i10 || g(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zG) {
            return false;
        }
        long[] jArr = this.f12483e;
        long j11 = jArr[i10];
        int i12 = z.f13456a;
        long j12 = jElapsedRealtime + j10;
        if (((j10 ^ j12) & (jElapsedRealtime ^ j12)) < 0) {
            j12 = Long.MAX_VALUE;
        }
        jArr[i10] = Math.max(j11, j12);
        return true;
    }

    @Override // ia.f
    public final boolean g(int i10, long j10) {
        return this.f12483e[i10] > j10;
    }

    @Override // ia.i
    public final j0 h(int i10) {
        return this.d[i10];
    }

    public final int hashCode() {
        if (this.f12484f == 0) {
            this.f12484f = Arrays.hashCode(this.f12482c) + (System.identityHashCode(this.f12480a) * 31);
        }
        return this.f12484f;
    }

    @Override // ia.f
    public void i() {
    }

    @Override // ia.i
    public final int j(int i10) {
        return this.f12482c[i10];
    }

    @Override // ia.f
    public int k(long j10, List<? extends w9.d> list) {
        return list.size();
    }

    @Override // ia.f
    public final int l() {
        return this.f12482c[e()];
    }

    @Override // ia.i
    public final int length() {
        return this.f12482c.length;
    }

    @Override // ia.f
    public final j0 m() {
        return this.d[e()];
    }

    @Override // ia.f
    public void o(float f10) {
    }

    @Override // ia.f
    public final /* synthetic */ void q() {
    }

    @Override // ia.f
    public final /* synthetic */ void s() {
    }

    @Override // ia.i
    public final int t(int i10) {
        for (int i11 = 0; i11 < this.f12481b; i11++) {
            if (this.f12482c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }
}
