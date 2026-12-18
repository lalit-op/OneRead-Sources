package ia;

import android.util.Log;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ka.z;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ia.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ja.d f12464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f12467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f12470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f12471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImmutableList<C0132a> f12472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ka.c f12473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12476s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public w9.d f12477u;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    public static final class C0132a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12479b;

        public C0132a(long j10, long j11) {
            this.f12478a = j10;
            this.f12479b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0132a)) {
                return false;
            }
            C0132a c0132a = (C0132a) obj;
            return this.f12478a == c0132a.f12478a && this.f12479b == c0132a.f12479b;
        }

        public final int hashCode() {
            return (((int) this.f12478a) * 31) + ((int) this.f12479b);
        }
    }

    public static class b implements f.b {
    }

    public a(e0 e0Var, int[] iArr, int i10, ja.d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, ImmutableList immutableList, ka.c cVar) {
        long j13;
        super(e0Var, iArr);
        if (j12 < j10) {
            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f12464g = dVar;
        this.f12465h = j10 * 1000;
        this.f12466i = j11 * 1000;
        this.f12467j = j13 * 1000;
        this.f12468k = i11;
        this.f12469l = i12;
        this.f12470m = f10;
        this.f12471n = f11;
        this.f12472o = ImmutableList.copyOf((Collection) immutableList);
        this.f12473p = cVar;
        this.f12474q = 1.0f;
        this.f12476s = 0;
        this.t = -9223372036854775807L;
    }

    public static void u(ArrayList arrayList, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ImmutableList.a aVar = (ImmutableList.a) arrayList.get(i10);
            if (aVar != null) {
                aVar.c(new C0132a(j10, jArr[i10]));
            }
        }
    }

    public static long w(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        w9.d dVar = (w9.d) fd.b.D(list);
        long j10 = dVar.f17627g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = dVar.f17628h;
        if (j11 != -9223372036854775807L) {
            return j11 - j10;
        }
        return -9223372036854775807L;
    }

    @Override // ia.b, ia.f
    public final void d() {
        this.f12477u = null;
    }

    @Override // ia.f
    public final int e() {
        return this.f12475r;
    }

    @Override // ia.b, ia.f
    public final void i() {
        this.t = -9223372036854775807L;
        this.f12477u = null;
    }

    @Override // ia.b, ia.f
    public final int k(long j10, List<? extends w9.d> list) {
        int i10;
        int i11;
        long jA = this.f12473p.a();
        long j11 = this.t;
        if (!(j11 == -9223372036854775807L || jA - j11 >= 1000 || !(list.isEmpty() || ((w9.d) fd.b.D(list)).equals(this.f12477u)))) {
            return list.size();
        }
        this.t = jA;
        this.f12477u = list.isEmpty() ? null : (w9.d) fd.b.D(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jU = z.u(list.get(size - 1).f17627g - j10, this.f12474q);
        long j12 = this.f12467j;
        if (jU < j12) {
            return size;
        }
        j0 j0Var = this.d[v(jA, w(list))];
        for (int i12 = 0; i12 < size; i12++) {
            w9.d dVar = list.get(i12);
            j0 j0Var2 = dVar.d;
            if (z.u(dVar.f17627g - j10, this.f12474q) >= j12 && j0Var2.f6179h < j0Var.f6179h && (i10 = j0Var2.f6189r) != -1 && i10 <= this.f12469l && (i11 = j0Var2.f6188q) != -1 && i11 <= this.f12468k && i10 < j0Var.f6189r) {
                return i12;
            }
        }
        return size;
    }

    @Override // ia.f
    public final int n() {
        return this.f12476s;
    }

    @Override // ia.b, ia.f
    public final void o(float f10) {
        this.f12474q = f10;
    }

    @Override // ia.f
    public final Object p() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[EDGE_INSN: B:21:0x005a->B:29:0x0070 BREAK  A[LOOP:0: B:23:0x0064->B:28:0x006d]] */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[LOOP:0: B:23:0x0064->B:28:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0070 A[EDGE_INSN: B:56:0x0070->B:29:0x0070 BREAK  A[LOOP:0: B:23:0x0064->B:28:0x006d], SYNTHETIC] */
    @Override // ia.f
    public final void r(long j10, long j11, List list, w9.e[] eVarArr) {
        long jW;
        long jB;
        long jA;
        int i10;
        int i11;
        boolean zIsEmpty;
        j0[] j0VarArr;
        j0 j0Var;
        int iV;
        long jMin;
        int i12;
        int i13;
        long j12;
        long jA2 = this.f12473p.a();
        int i14 = this.f12475r;
        int i15 = 0;
        if (i14 >= eVarArr.length || !eVarArr[i14].next()) {
            int length = eVarArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    jW = w(list);
                    break;
                }
                w9.e eVar = eVarArr[i16];
                if (eVar.next()) {
                    jB = eVar.b();
                    jA = eVar.a();
                } else {
                    i16++;
                }
            }
            i10 = this.f12476s;
            if (i10 == 0) {
                this.f12476s = 1;
                this.f12475r = v(jA2, jW);
                return;
            }
            i11 = this.f12475r;
            zIsEmpty = list.isEmpty();
            j0VarArr = this.d;
            if (zIsEmpty) {
                j0Var = ((w9.d) fd.b.D(list)).d;
                while (true) {
                    if (i15 < this.f12481b) {
                        i15 = -1;
                        break;
                    } else if (j0VarArr[i15] == j0Var) {
                        break;
                    } else {
                        i15++;
                    }
                }
            } else {
                i15 = -1;
                break;
            }
            if (i15 != -1) {
                i10 = ((w9.d) fd.b.D(list)).f17625e;
                i11 = i15;
            }
            iV = v(jA2, jW);
            if (!g(i11, jA2)) {
                j0 j0Var2 = j0VarArr[i11];
                j0 j0Var3 = j0VarArr[iV];
                jMin = this.f12465h;
                if (j11 != -9223372036854775807L) {
                    if (jW != -9223372036854775807L) {
                        j12 = j11 - jW;
                    } else {
                        j12 = j11;
                    }
                    jMin = Math.min((long) (j12 * this.f12471n), jMin);
                }
                i12 = j0Var3.f6179h;
                i13 = j0Var2.f6179h;
                if ((i12 <= i13 && j10 < jMin) || (i12 < i13 && j10 >= this.f12466i)) {
                }
            }
            if (iV != i11) {
                i10 = 3;
            }
            this.f12476s = i10;
            this.f12475r = iV;
        }
        w9.e eVar2 = eVarArr[this.f12475r];
        jB = eVar2.b();
        jA = eVar2.a();
        jW = jB - jA;
        i10 = this.f12476s;
        if (i10 == 0) {
            this.f12476s = 1;
            this.f12475r = v(jA2, jW);
            return;
        }
        i11 = this.f12475r;
        zIsEmpty = list.isEmpty();
        j0VarArr = this.d;
        if (zIsEmpty) {
            j0Var = ((w9.d) fd.b.D(list)).d;
            while (true) {
                if (i15 < this.f12481b) {
                    i15 = -1;
                    break;
                } else {
                    if (j0VarArr[i15] == j0Var) {
                        break;
                        break;
                    }
                    i15++;
                }
            }
        } else {
            i15 = -1;
            break;
        }
        if (i15 != -1) {
            i10 = ((w9.d) fd.b.D(list)).f17625e;
            i11 = i15;
        }
        iV = v(jA2, jW);
        if (!g(i11, jA2)) {
            j0 j0Var4 = j0VarArr[i11];
            j0 j0Var5 = j0VarArr[iV];
            jMin = this.f12465h;
            if (j11 != -9223372036854775807L) {
                if (jW != -9223372036854775807L) {
                    j12 = j11 - jW;
                } else {
                    j12 = j11;
                }
                jMin = Math.min((long) (j12 * this.f12471n), jMin);
            }
            i12 = j0Var5.f6179h;
            i13 = j0Var4.f6179h;
            iV = i12 <= i13 ? i11 : i11;
        }
        if (iV != i11) {
            i10 = 3;
        }
        this.f12476s = i10;
        this.f12475r = iV;
    }

    public final int v(long j10, long j11) {
        ja.d dVar = this.f12464g;
        long jH = (long) (dVar.h() * this.f12470m);
        dVar.b();
        long j12 = (long) (jH / this.f12474q);
        ImmutableList<C0132a> immutableList = this.f12472o;
        if (!immutableList.isEmpty()) {
            int i10 = 1;
            while (i10 < immutableList.size() - 1 && immutableList.get(i10).f12478a < j12) {
                i10++;
            }
            C0132a c0132a = immutableList.get(i10 - 1);
            C0132a c0132a2 = immutableList.get(i10);
            long j13 = c0132a.f12478a;
            float f10 = (j12 - j13) / (c0132a2.f12478a - j13);
            long j14 = c0132a2.f12479b;
            long j15 = c0132a.f12479b;
            j12 = ((long) (f10 * (j14 - j15))) + j15;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f12481b; i12++) {
            if (j10 == Long.MIN_VALUE || !g(i12, j10)) {
                if (((long) this.d[i12].f6179h) <= j12) {
                    return i12;
                }
                i11 = i12;
            }
        }
        return i11;
    }
}
