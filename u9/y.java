package u9;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.j0;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public class y implements y8.w {
    public j0 A;
    public j0 B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f16694a;
    public final com.google.android.exoplayer2.drm.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.c.a f16697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f16698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j0 f16699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DrmSession f16700h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16708p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16709q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16710r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16711s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f16714w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16716z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16695b = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16701i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f16702j = new int[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f16703k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long[] f16706n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f16705m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f16704l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public y8.w.a[] f16707o = new y8.w.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0<b> f16696c = new d0<>(new h8.b(10));
    public long t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f16712u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f16713v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16715y = true;
    public boolean x = true;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public y8.w.a f16719c;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j0 f16720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.exoplayer2.drm.d.b f16721b;

        public b(j0 j0Var, com.google.android.exoplayer2.drm.d.b bVar) {
            this.f16720a = j0Var;
            this.f16721b = bVar;
        }
    }

    public interface c {
        void s();
    }

    public y(ja.b bVar, com.google.android.exoplayer2.drm.d dVar, com.google.android.exoplayer2.drm.c.a aVar) {
        this.d = dVar;
        this.f16697e = aVar;
        this.f16694a = new x(bVar);
    }

    public final synchronized boolean A(long j10, boolean z10) {
        y();
        int iP = p(this.f16711s);
        int i10 = this.f16711s;
        int i11 = this.f16708p;
        if ((i10 != i11) && j10 >= this.f16706n[iP] && (j10 <= this.f16713v || z10)) {
            int iK = k(iP, i11 - i10, j10, true);
            if (iK == -1) {
                return false;
            }
            this.t = j10;
            this.f16711s += iK;
            return true;
        }
        return false;
    }

    @Override // y8.w
    public final int a(ja.f fVar, int i10, boolean z10) {
        return z(fVar, i10, z10);
    }

    @Override // y8.w
    public final void b(int i10, ka.q qVar) {
        e(qVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ea A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0110 A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124 A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137 A[Catch: all -> 0x01bc, TryCatch #0 {, blocks: (B:34:0x0072, B:36:0x0076, B:40:0x008c, B:41:0x008f, B:45:0x0097, B:51:0x00d1, B:74:0x0148, B:76:0x0151, B:53:0x00ea, B:55:0x00ee, B:57:0x00f9, B:59:0x0110, B:63:0x0119, B:64:0x011e, B:66:0x0124, B:70:0x0132, B:72:0x0137, B:73:0x0145, B:56:0x00f7), top: B:82:0x0072 }] */
    @Override // y8.w
    public void c(long j10, int i10, int i11, int i12, y8.w.a aVar) {
        com.google.android.exoplayer2.drm.d dVar;
        com.google.android.exoplayer2.drm.d.b bVarD;
        d0<b> d0Var;
        int i13;
        int i14;
        SparseArray<b> sparseArray;
        int iKeyAt;
        boolean z10;
        boolean z11;
        if (this.f16716z) {
            j0 j0Var = this.A;
            ka.a.f(j0Var);
            d(j0Var);
        }
        int i15 = i10 & 1;
        boolean z12 = i15 != 0;
        if (this.x) {
            if (!z12) {
                return;
            } else {
                this.x = false;
            }
        }
        long j11 = j10 + this.F;
        if (this.D) {
            if (j11 < this.t) {
                return;
            }
            if (i15 == 0) {
                if (!this.E) {
                    String strValueOf = String.valueOf(this.B);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50);
                    sb2.append("Overriding unexpected non-sync sample for format: ");
                    sb2.append(strValueOf);
                    Log.w("SampleQueue", sb2.toString());
                    this.E = true;
                }
                i10 |= 1;
            }
        }
        if (this.G) {
            if (!z12 || !f(j11)) {
                return;
            } else {
                this.G = false;
            }
        }
        long j12 = (this.f16694a.f16690g - ((long) i11)) - ((long) i12);
        synchronized (this) {
            int i16 = this.f16708p;
            if (i16 > 0) {
                int iP = p(i16 - 1);
                ka.a.c(this.f16703k[iP] + ((long) this.f16704l[iP]) <= j12);
            }
            this.f16714w = (536870912 & i10) != 0;
            this.f16713v = Math.max(this.f16713v, j11);
            int iP2 = p(this.f16708p);
            this.f16706n[iP2] = j11;
            this.f16703k[iP2] = j12;
            this.f16704l[iP2] = i11;
            this.f16705m[iP2] = i10;
            this.f16707o[iP2] = aVar;
            this.f16702j[iP2] = this.C;
            if (this.f16696c.f16564b.size() == 0) {
                dVar = this.d;
                if (dVar != null) {
                    bVarD = dVar.d(this.f16697e, this.B);
                } else {
                    bVarD = com.google.android.exoplayer2.drm.d.b.Q;
                }
                d0Var = this.f16696c;
                i13 = this.f16709q + this.f16708p;
                j0 j0Var2 = this.B;
                j0Var2.getClass();
                b bVar = new b(j0Var2, bVarD);
                i14 = d0Var.f16563a;
                sparseArray = d0Var.f16564b;
                if (i14 == -1) {
                    if (sparseArray.size() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    ka.a.e(z11);
                    d0Var.f16563a = 0;
                }
                if (sparseArray.size() > 0) {
                    iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                    if (i13 >= iKeyAt) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ka.a.c(z10);
                    if (iKeyAt == i13) {
                        d0Var.f16565c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                    }
                }
                sparseArray.append(i13, bVar);
            } else {
                SparseArray<b> sparseArray2 = this.f16696c.f16564b;
                if (!sparseArray2.valueAt(sparseArray2.size() - 1).f16720a.equals(this.B)) {
                    dVar = this.d;
                    if (dVar != null) {
                        bVarD = dVar.d(this.f16697e, this.B);
                    } else {
                        bVarD = com.google.android.exoplayer2.drm.d.b.Q;
                    }
                    d0Var = this.f16696c;
                    i13 = this.f16709q + this.f16708p;
                    j0 j0Var3 = this.B;
                    j0Var3.getClass();
                    b bVar2 = new b(j0Var3, bVarD);
                    i14 = d0Var.f16563a;
                    sparseArray = d0Var.f16564b;
                    if (i14 == -1) {
                        if (sparseArray.size() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        ka.a.e(z11);
                        d0Var.f16563a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i13 >= iKeyAt) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        ka.a.c(z10);
                        if (iKeyAt == i13) {
                            d0Var.f16565c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i13, bVar2);
                }
            }
            int i17 = this.f16708p + 1;
            this.f16708p = i17;
            int i18 = this.f16701i;
            if (i17 == i18) {
                int i19 = i18 + 1000;
                int[] iArr = new int[i19];
                long[] jArr = new long[i19];
                long[] jArr2 = new long[i19];
                int[] iArr2 = new int[i19];
                int[] iArr3 = new int[i19];
                y8.w.a[] aVarArr = new y8.w.a[i19];
                int i20 = this.f16710r;
                int i21 = i18 - i20;
                System.arraycopy(this.f16703k, i20, jArr, 0, i21);
                System.arraycopy(this.f16706n, this.f16710r, jArr2, 0, i21);
                System.arraycopy(this.f16705m, this.f16710r, iArr2, 0, i21);
                System.arraycopy(this.f16704l, this.f16710r, iArr3, 0, i21);
                System.arraycopy(this.f16707o, this.f16710r, aVarArr, 0, i21);
                System.arraycopy(this.f16702j, this.f16710r, iArr, 0, i21);
                int i22 = this.f16710r;
                System.arraycopy(this.f16703k, 0, jArr, i21, i22);
                System.arraycopy(this.f16706n, 0, jArr2, i21, i22);
                System.arraycopy(this.f16705m, 0, iArr2, i21, i22);
                System.arraycopy(this.f16704l, 0, iArr3, i21, i22);
                System.arraycopy(this.f16707o, 0, aVarArr, i21, i22);
                System.arraycopy(this.f16702j, 0, iArr, i21, i22);
                this.f16703k = jArr;
                this.f16706n = jArr2;
                this.f16705m = iArr2;
                this.f16704l = iArr3;
                this.f16707o = aVarArr;
                this.f16702j = iArr;
                this.f16710r = 0;
                this.f16701i = i19;
            }
        }
    }

    @Override // y8.w
    public final void d(j0 j0Var) {
        j0 j0VarL = l(j0Var);
        boolean z10 = false;
        this.f16716z = false;
        this.A = j0Var;
        synchronized (this) {
            this.f16715y = false;
            if (!ka.z.a(j0VarL, this.B)) {
                if (!(this.f16696c.f16564b.size() == 0)) {
                    SparseArray<b> sparseArray = this.f16696c.f16564b;
                    if (sparseArray.valueAt(sparseArray.size() - 1).f16720a.equals(j0VarL)) {
                        SparseArray<b> sparseArray2 = this.f16696c.f16564b;
                        j0VarL = sparseArray2.valueAt(sparseArray2.size() - 1).f16720a;
                    }
                }
                this.B = j0VarL;
                this.D = ka.n.a(j0VarL.f6183l, j0VarL.f6180i);
                this.E = false;
                z10 = true;
            }
        }
        c cVar = this.f16698f;
        if (cVar == null || !z10) {
            return;
        }
        cVar.s();
    }

    @Override // y8.w
    public final void e(ka.q qVar, int i10) {
        while (true) {
            x xVar = this.f16694a;
            if (i10 <= 0) {
                xVar.getClass();
                return;
            }
            int iC = xVar.c(i10);
            x.a aVar = xVar.f16689f;
            ja.a aVar2 = aVar.f16693c;
            qVar.b(((int) (xVar.f16690g - aVar.f16691a)) + aVar2.f13029b, iC, aVar2.f13028a);
            i10 -= iC;
            long j10 = xVar.f16690g + ((long) iC);
            xVar.f16690g = j10;
            x.a aVar3 = xVar.f16689f;
            if (j10 == aVar3.f16692b) {
                xVar.f16689f = aVar3.d;
            }
        }
    }

    public final synchronized boolean f(long j10) {
        if (this.f16708p == 0) {
            return j10 > this.f16712u;
        }
        if (n() >= j10) {
            return false;
        }
        int i10 = this.f16708p;
        int iP = p(i10 - 1);
        while (i10 > this.f16711s && this.f16706n[iP] >= j10) {
            i10--;
            iP--;
            if (iP == -1) {
                iP = this.f16701i - 1;
            }
        }
        j(this.f16709q + i10);
        return true;
    }

    public final long g(int i10) {
        this.f16712u = Math.max(this.f16712u, o(i10));
        this.f16708p -= i10;
        int i11 = this.f16709q + i10;
        this.f16709q = i11;
        int i12 = this.f16710r + i10;
        this.f16710r = i12;
        int i13 = this.f16701i;
        if (i12 >= i13) {
            this.f16710r = i12 - i13;
        }
        int i14 = this.f16711s - i10;
        this.f16711s = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f16711s = 0;
        }
        while (true) {
            d0<b> d0Var = this.f16696c;
            SparseArray<b> sparseArray = d0Var.f16564b;
            if (i15 >= sparseArray.size() - 1) {
                break;
            }
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            d0Var.f16565c.accept(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = d0Var.f16563a;
            if (i17 > 0) {
                d0Var.f16563a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f16708p != 0) {
            return this.f16703k[this.f16710r];
        }
        int i18 = this.f16710r;
        if (i18 == 0) {
            i18 = this.f16701i;
        }
        int i19 = i18 - 1;
        return this.f16703k[i19] + ((long) this.f16704l[i19]);
    }

    public final void h(long j10, boolean z10, boolean z11) {
        long jG;
        int i10;
        x xVar = this.f16694a;
        synchronized (this) {
            int i11 = this.f16708p;
            if (i11 != 0) {
                long[] jArr = this.f16706n;
                int i12 = this.f16710r;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f16711s) != i11) {
                        i11 = i10 + 1;
                    }
                    int iK = k(i12, i11, j10, z10);
                    if (iK != -1) {
                        jG = g(iK);
                    }
                }
                jG = -1;
            } else {
                jG = -1;
            }
        }
        xVar.b(jG);
    }

    public final void i() {
        long jG;
        x xVar = this.f16694a;
        synchronized (this) {
            int i10 = this.f16708p;
            jG = i10 == 0 ? -1L : g(i10);
        }
        xVar.b(jG);
    }

    public final long j(int i10) {
        int i11 = this.f16709q;
        int i12 = this.f16708p;
        int i13 = (i11 + i12) - i10;
        boolean z10 = false;
        ka.a.c(i13 >= 0 && i13 <= i12 - this.f16711s);
        int i14 = this.f16708p - i13;
        this.f16708p = i14;
        this.f16713v = Math.max(this.f16712u, o(i14));
        if (i13 == 0 && this.f16714w) {
            z10 = true;
        }
        this.f16714w = z10;
        d0<b> d0Var = this.f16696c;
        SparseArray<b> sparseArray = d0Var.f16564b;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            d0Var.f16565c.accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        d0Var.f16563a = sparseArray.size() > 0 ? Math.min(d0Var.f16563a, sparseArray.size() - 1) : -1;
        int i15 = this.f16708p;
        if (i15 == 0) {
            return 0L;
        }
        int iP = p(i15 - 1);
        return this.f16703k[iP] + ((long) this.f16704l[iP]);
    }

    public final int k(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f16706n[i10];
            if (j11 > j10) {
                return i12;
            }
            if (!z10 || (this.f16705m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f16701i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public j0 l(j0 j0Var) {
        if (this.F == 0 || j0Var.f6187p == Long.MAX_VALUE) {
            return j0Var;
        }
        j0.a aVarA = j0Var.a();
        aVarA.f6209o = j0Var.f6187p + this.F;
        return aVarA.a();
    }

    public final synchronized long m() {
        return this.f16713v;
    }

    public final synchronized long n() {
        return Math.max(this.f16712u, o(this.f16711s));
    }

    public final long o(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iP = p(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f16706n[iP]);
            if ((this.f16705m[iP] & 1) != 0) {
                break;
            }
            iP--;
            if (iP == -1) {
                iP = this.f16701i - 1;
            }
        }
        return jMax;
    }

    public final int p(int i10) {
        int i11 = this.f16710r + i10;
        int i12 = this.f16701i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public final synchronized int q(long j10, boolean z10) {
        int iP = p(this.f16711s);
        int i10 = this.f16711s;
        int i11 = this.f16708p;
        if ((i10 != i11) && j10 >= this.f16706n[iP]) {
            if (j10 > this.f16713v && z10) {
                return i11 - i10;
            }
            int iK = k(iP, i11 - i10, j10, true);
            if (iK == -1) {
                return 0;
            }
            return iK;
        }
        return 0;
    }

    public final synchronized j0 r() {
        return this.f16715y ? null : this.B;
    }

    public final synchronized boolean s(boolean z10) {
        j0 j0Var;
        int i10 = this.f16711s;
        boolean z11 = true;
        if (i10 != this.f16708p) {
            if (this.f16696c.a(this.f16709q + i10).f16720a != this.f16699g) {
                return true;
            }
            return t(p(this.f16711s));
        }
        if (!z10 && !this.f16714w && ((j0Var = this.B) == null || j0Var == this.f16699g)) {
            z11 = false;
        }
        return z11;
    }

    public final boolean t(int i10) {
        DrmSession drmSession = this.f16700h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f16705m[i10] & 1073741824) == 0 && this.f16700h.e());
    }

    public final void u(j0 j0Var, t1.b bVar) {
        j0 j0VarA;
        j0 j0Var2 = this.f16699g;
        boolean z10 = j0Var2 == null;
        com.google.android.exoplayer2.drm.b bVar2 = z10 ? null : j0Var2.f6186o;
        this.f16699g = j0Var;
        com.google.android.exoplayer2.drm.b bVar3 = j0Var.f6186o;
        com.google.android.exoplayer2.drm.d dVar = this.d;
        if (dVar != null) {
            int iB = dVar.b(j0Var);
            j0.a aVarA = j0Var.a();
            aVarA.D = iB;
            j0VarA = aVarA.a();
        } else {
            j0VarA = j0Var;
        }
        bVar.f16149c = j0VarA;
        bVar.f16148b = this.f16700h;
        if (dVar == null) {
            return;
        }
        if (z10 || !ka.z.a(bVar2, bVar3)) {
            DrmSession drmSession = this.f16700h;
            com.google.android.exoplayer2.drm.c.a aVar = this.f16697e;
            DrmSession drmSessionC = dVar.c(aVar, j0Var);
            this.f16700h = drmSessionC;
            bVar.f16148b = drmSessionC;
            if (drmSession != null) {
                drmSession.c(aVar);
            }
        }
    }

    public final synchronized int v() {
        return this.f16711s != this.f16708p ? this.f16702j[p(this.f16711s)] : this.C;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0081 A[Catch: all -> 0x00b6, PHI: r14
  0x0081: PHI (r14v18 com.google.android.exoplayer2.j0) = 
  (r14v4 com.google.android.exoplayer2.j0)
  (r14v4 com.google.android.exoplayer2.j0)
  (r14v20 com.google.android.exoplayer2.j0)
  (r14v20 com.google.android.exoplayer2.j0)
 binds: [B:26:0x003d, B:29:0x0043, B:20:0x0026, B:23:0x002c] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x000c, B:15:0x001d, B:18:0x0022, B:21:0x0028, B:41:0x0081, B:24:0x002d, B:25:0x0030, B:27:0x003f, B:30:0x0044, B:32:0x0050, B:35:0x0055, B:37:0x0067, B:38:0x006c), top: B:62:0x000c }] */
    public final int w(t1.b bVar, DecoderInputBuffer decoderInputBuffer, int i10, boolean z10) {
        j0 j0Var;
        int i11;
        boolean z11 = (i10 & 2) != 0;
        a aVar = this.f16695b;
        synchronized (this) {
            decoderInputBuffer.d = false;
            int i12 = this.f16711s;
            if (i12 != this.f16708p) {
                j0Var = this.f16696c.a(this.f16709q + i12).f16720a;
                if (z11 || j0Var != this.f16699g) {
                    u(j0Var, bVar);
                    i11 = -5;
                } else {
                    int iP = p(this.f16711s);
                    if (t(iP)) {
                        decoderInputBuffer.f17580a = this.f16705m[iP];
                        long j10 = this.f16706n[iP];
                        decoderInputBuffer.f5992e = j10;
                        if (j10 < this.t) {
                            decoderInputBuffer.e(Integer.MIN_VALUE);
                        }
                        aVar.f16717a = this.f16704l[iP];
                        aVar.f16718b = this.f16703k[iP];
                        aVar.f16719c = this.f16707o[iP];
                        i11 = -4;
                    } else {
                        decoderInputBuffer.d = true;
                        i11 = -3;
                    }
                }
            } else {
                if (!z10 && !this.f16714w) {
                    j0Var = this.B;
                    if (j0Var == null || (!z11 && j0Var == this.f16699g)) {
                        i11 = -3;
                    } else {
                        u(j0Var, bVar);
                        i11 = -5;
                    }
                }
                decoderInputBuffer.f17580a = 4;
                i11 = -4;
            }
        }
        if (i11 == -4 && !decoderInputBuffer.f(4)) {
            boolean z12 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                x xVar = this.f16694a;
                a aVar2 = this.f16695b;
                if (z12) {
                    x.f(xVar.f16688e, decoderInputBuffer, aVar2, xVar.f16687c);
                } else {
                    xVar.f16688e = x.f(xVar.f16688e, decoderInputBuffer, aVar2, xVar.f16687c);
                }
            }
            if (!z12) {
                this.f16711s++;
            }
        }
        return i11;
    }

    public final void x(boolean z10) {
        d0<b> d0Var;
        SparseArray<b> sparseArray;
        x xVar = this.f16694a;
        xVar.a(xVar.d);
        x.a aVar = xVar.d;
        int i10 = 0;
        ka.a.e(aVar.f16693c == null);
        aVar.f16691a = 0L;
        aVar.f16692b = ((long) xVar.f16686b) + 0;
        x.a aVar2 = xVar.d;
        xVar.f16688e = aVar2;
        xVar.f16689f = aVar2;
        xVar.f16690g = 0L;
        ((ja.k) xVar.f16685a).b();
        this.f16708p = 0;
        this.f16709q = 0;
        this.f16710r = 0;
        this.f16711s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.f16712u = Long.MIN_VALUE;
        this.f16713v = Long.MIN_VALUE;
        this.f16714w = false;
        while (true) {
            d0Var = this.f16696c;
            sparseArray = d0Var.f16564b;
            if (i10 >= sparseArray.size()) {
                break;
            }
            d0Var.f16565c.accept(sparseArray.valueAt(i10));
            i10++;
        }
        d0Var.f16563a = -1;
        sparseArray.clear();
        if (z10) {
            this.A = null;
            this.B = null;
            this.f16715y = true;
        }
    }

    public final synchronized void y() {
        this.f16711s = 0;
        x xVar = this.f16694a;
        xVar.f16688e = xVar.d;
    }

    public final int z(ja.f fVar, int i10, boolean z10) throws EOFException {
        x xVar = this.f16694a;
        int iC = xVar.c(i10);
        x.a aVar = xVar.f16689f;
        ja.a aVar2 = aVar.f16693c;
        int i11 = fVar.read(aVar2.f13028a, ((int) (xVar.f16690g - aVar.f16691a)) + aVar2.f13029b, iC);
        if (i11 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = xVar.f16690g + ((long) i11);
        xVar.f16690g = j10;
        x.a aVar3 = xVar.f16689f;
        if (j10 != aVar3.f16692b) {
            return i11;
        }
        xVar.f16689f = aVar3.d;
        return i11;
    }
}
