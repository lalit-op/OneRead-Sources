package u9;

import android.net.Uri;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends l1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f16541o = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16543c;
    public final long d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f16546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f16548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f16549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f16550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f16551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n0 f16552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n0.e f16553n;

    static {
        n0.a aVar = new n0.a();
        aVar.f6349a = "SinglePeriodTimeline";
        aVar.f6350b = Uri.EMPTY;
        aVar.a();
    }

    public c0(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10, boolean z11, boolean z12, a.m mVar, n0 n0Var, n0.e eVar) {
        this.f16542b = j10;
        this.f16543c = j11;
        this.f16544e = j12;
        this.f16545f = j13;
        this.f16546g = j14;
        this.f16547h = j15;
        this.f16548i = z10;
        this.f16549j = z11;
        this.f16550k = z12;
        this.f16551l = mVar;
        n0Var.getClass();
        this.f16552m = n0Var;
        this.f16553n = eVar;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int b(Object obj) {
        return f16541o.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.l1
    public final l1.b f(int i10, l1.b bVar, boolean z10) {
        ka.a.d(i10, 1);
        Object obj = z10 ? f16541o : null;
        long j10 = this.f16544e;
        long j11 = -this.f16546g;
        bVar.getClass();
        bVar.h(null, obj, 0, j10, j11, v9.a.f17094g, false);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int h() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.l1
    public final Object l(int i10) {
        ka.a.d(i10, 1);
        return f16541o;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r1
  0x002c: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.l1
    public final l1.c n(int i10, l1.c cVar, long j10) {
        long j11;
        ka.a.d(i10, 1);
        boolean z10 = this.f16549j;
        long j12 = this.f16547h;
        if (!z10 || this.f16550k || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f16545f;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        cVar.c(l1.c.f6252r, this.f16552m, this.f16551l, this.f16542b, this.f16543c, this.d, this.f16548i, z10, this.f16553n, j11, this.f16545f, 0, 0, this.f16546g);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int o() {
        return 1;
    }
}
