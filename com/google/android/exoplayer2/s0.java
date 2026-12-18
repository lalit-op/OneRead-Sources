package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1.b f6493a = new l1.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1.c f6494b = new l1.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u8.a f6495c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p0 f6499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p0 f6500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p0 f6501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f6503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6504m;

    public s0(u8.a aVar, Handler handler) {
        this.f6495c = aVar;
        this.d = handler;
    }

    public static u9.n.b l(l1 l1Var, Object obj, long j10, long j11, l1.c cVar, l1.b bVar) {
        l1Var.g(obj, bVar);
        l1Var.m(bVar.f6248c, cVar);
        int iB = l1Var.b(obj);
        Object obj2 = obj;
        while (bVar.d == 0) {
            v9.a aVar = bVar.f6251g;
            if (aVar.f17098b <= 0 || !bVar.f(aVar.f17100e) || bVar.c(0L) != -1) {
                break;
            }
            int i10 = iB + 1;
            if (iB >= cVar.f6268p) {
                break;
            }
            l1Var.f(i10, bVar, true);
            obj2 = bVar.f6247b;
            obj2.getClass();
            iB = i10;
        }
        l1Var.g(obj2, bVar);
        int iC = bVar.c(j10);
        return iC == -1 ? new u9.n.b(obj2, j11, bVar.b(j10)) : new u9.n.b(obj2, iC, bVar.e(iC), j11);
    }

    public final p0 a() {
        p0 p0Var = this.f6499h;
        if (p0Var == null) {
            return null;
        }
        if (p0Var == this.f6500i) {
            this.f6500i = p0Var.f6475l;
        }
        p0Var.f();
        int i10 = this.f6502k - 1;
        this.f6502k = i10;
        if (i10 == 0) {
            this.f6501j = null;
            p0 p0Var2 = this.f6499h;
            this.f6503l = p0Var2.f6466b;
            this.f6504m = p0Var2.f6469f.f6480a.d;
        }
        this.f6499h = this.f6499h.f6475l;
        j();
        return this.f6499h;
    }

    public final void b() {
        if (this.f6502k == 0) {
            return;
        }
        p0 p0Var = this.f6499h;
        ka.a.f(p0Var);
        this.f6503l = p0Var.f6466b;
        this.f6504m = p0Var.f6469f.f6480a.d;
        while (p0Var != null) {
            p0Var.f();
            p0Var = p0Var.f6475l;
        }
        this.f6499h = null;
        this.f6501j = null;
        this.f6500i = null;
        this.f6502k = 0;
        j();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    public final q0 c(l1 l1Var, p0 p0Var, long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        q0 q0Var = p0Var.f6469f;
        long j16 = (p0Var.f6478o + q0Var.f6483e) - j10;
        boolean z10 = q0Var.f6485g;
        l1.b bVar = this.f6493a;
        long jLongValue = q0Var.f6482c;
        u9.n.b bVar2 = q0Var.f6480a;
        if (!z10) {
            l1Var.g(bVar2.f16603a, bVar);
            boolean zA = bVar2.a();
            Object obj = bVar2.f16603a;
            if (!zA) {
                int i10 = bVar2.f16606e;
                int iE = bVar.e(i10);
                boolean z11 = bVar.f(i10) && bVar.d(i10, iE) == 3;
                if (iE != bVar.f6251g.a(i10).f17104b && !z11) {
                    return e(l1Var, bVar2.f16603a, bVar2.f16606e, iE, q0Var.f6483e, bVar2.d);
                }
                l1Var.g(obj, bVar);
                long j17 = bVar.f6251g.a(i10).f17103a;
                return f(l1Var, bVar2.f16603a, j17 == Long.MIN_VALUE ? bVar.d : j17 + bVar.f6251g.a(i10).f17107f, q0Var.f6483e, bVar2.d);
            }
            int i11 = bVar2.f16604b;
            int i12 = bVar.f6251g.a(i11).f17104b;
            if (i12 == -1) {
                return null;
            }
            int iA = bVar.f6251g.a(i11).a(bVar2.f16605c);
            if (iA < i12) {
                return e(l1Var, bVar2.f16603a, i11, iA, q0Var.f6482c, bVar2.d);
            }
            if (jLongValue == -9223372036854775807L) {
                Pair<Object, Long> pairJ = l1Var.j(this.f6494b, bVar, bVar.f6248c, -9223372036854775807L, Math.max(0L, j16));
                if (pairJ == null) {
                    return null;
                }
                jLongValue = ((Long) pairJ.second).longValue();
            }
            l1Var.g(obj, bVar);
            v9.a aVar = bVar.f6251g;
            int i13 = bVar2.f16604b;
            long j18 = aVar.a(i13).f17103a;
            return f(l1Var, bVar2.f16603a, Math.max(j18 == Long.MIN_VALUE ? bVar.d : bVar.f6251g.a(i13).f17107f + j18, jLongValue), q0Var.f6482c, bVar2.d);
        }
        int iD = l1Var.d(l1Var.b(bVar2.f16603a), this.f6493a, this.f6494b, this.f6497f, this.f6498g);
        if (iD == -1) {
            return null;
        }
        int i14 = l1Var.f(iD, bVar, true).f6248c;
        Object obj2 = bVar.f6247b;
        obj2.getClass();
        if (l1Var.m(i14, this.f6494b).f6267o == iD) {
            Pair<Object, Long> pairJ2 = l1Var.j(this.f6494b, this.f6493a, i14, -9223372036854775807L, Math.max(0L, j16));
            if (pairJ2 == null) {
                return null;
            }
            obj2 = pairJ2.first;
            long jLongValue2 = ((Long) pairJ2.second).longValue();
            p0 p0Var2 = p0Var.f6475l;
            if (p0Var2 == null || !p0Var2.f6466b.equals(obj2)) {
                j11 = this.f6496e;
                this.f6496e = 1 + j11;
            } else {
                j11 = p0Var2.f6469f.f6480a.d;
            }
            j12 = jLongValue2;
            j13 = -9223372036854775807L;
        } else {
            j11 = bVar2.d;
            j12 = 0;
            j13 = 0;
        }
        u9.n.b bVarL = l(l1Var, obj2, j12, j11, this.f6494b, this.f6493a);
        if (j13 == -9223372036854775807L || jLongValue == -9223372036854775807L) {
            j14 = j12;
            j15 = j13;
        } else {
            boolean z12 = l1Var.g(bVar2.f16603a, bVar).f6251g.f17098b > 0 && bVar.f(bVar.f6251g.f17100e);
            if (bVarL.a() && z12) {
                j15 = jLongValue;
                j14 = j12;
            } else {
                if (z12) {
                    j14 = jLongValue;
                } else {
                    j14 = j12;
                }
                j15 = j13;
            }
        }
        return d(l1Var, bVarL, j15, j14);
    }

    public final q0 d(l1 l1Var, u9.n.b bVar, long j10, long j11) {
        l1Var.g(bVar.f16603a, this.f6493a);
        boolean zA = bVar.a();
        Object obj = bVar.f16603a;
        return zA ? e(l1Var, obj, bVar.f16604b, bVar.f16605c, j10, bVar.d) : f(l1Var, obj, j11, j10, bVar.d);
    }

    public final q0 e(l1 l1Var, Object obj, int i10, int i11, long j10, long j11) {
        u9.n.b bVar = new u9.n.b(obj, i10, i11, j11);
        l1.b bVar2 = this.f6493a;
        long jA = l1Var.g(obj, bVar2).a(i10, i11);
        long j12 = i11 == bVar2.e(i10) ? bVar2.f6251g.f17099c : 0L;
        return new q0(bVar, (jA == -9223372036854775807L || j12 < jA) ? j12 : Math.max(0L, jA - 1), j10, -9223372036854775807L, jA, bVar2.f(i10), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    public final q0 f(l1 l1Var, Object obj, long j10, long j11, long j12) {
        boolean z10;
        boolean z11;
        long j13;
        long j14;
        long j15;
        long jMax = j10;
        l1.b bVar = this.f6493a;
        l1Var.g(obj, bVar);
        int iB = bVar.b(jMax);
        if (iB == -1) {
            v9.a aVar = bVar.f6251g;
            z11 = aVar.f17098b > 0 && bVar.f(aVar.f17100e);
        } else {
            if (bVar.f(iB) && bVar.f6251g.a(iB).f17103a == bVar.d) {
                v9.a.C0211a c0211aA = bVar.f6251g.a(iB);
                int i10 = c0211aA.f17104b;
                if (i10 == -1) {
                    z10 = true;
                    break;
                }
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        z10 = false;
                        break;
                    }
                    int i12 = c0211aA.d[i11];
                    if (i12 == 0 || i12 == 1) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                if (!z10) {
                    iB = -1;
                }
            }
        }
        u9.n.b bVar2 = new u9.n.b(obj, j12, iB);
        boolean z12 = !bVar2.a() && iB == -1;
        boolean zI = i(l1Var, bVar2);
        boolean zH = h(l1Var, bVar2, z12);
        boolean z13 = iB != -1 && bVar.f(iB);
        if (iB == -1) {
            if (z11) {
                j14 = bVar.d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j15 = bVar.d;
            } else {
                j15 = j13;
            }
            if (j15 != -9223372036854775807L && jMax >= j15) {
                jMax = Math.max(0L, j15 - 1);
            }
            return new q0(bVar2, jMax, j11, j13, j15, z13, z12, zI, zH);
        }
        j14 = bVar.f6251g.a(iB).f17103a;
        j13 = j14;
        if (j13 != -9223372036854775807L) {
            j15 = bVar.d;
        } else {
            j15 = bVar.d;
        }
        if (j15 != -9223372036854775807L) {
            jMax = Math.max(0L, j15 - 1);
        }
        return new q0(bVar2, jMax, j11, j13, j15, z13, z12, zI, zH);
    }

    public final q0 g(l1 l1Var, q0 q0Var) {
        long jA;
        boolean zF;
        u9.n.b bVar = q0Var.f6480a;
        boolean z10 = !bVar.a() && bVar.f16606e == -1;
        boolean zI = i(l1Var, bVar);
        boolean zH = h(l1Var, bVar, z10);
        Object obj = q0Var.f6480a.f16603a;
        l1.b bVar2 = this.f6493a;
        l1Var.g(obj, bVar2);
        boolean zA = bVar.a();
        int i10 = bVar.f16606e;
        long j10 = (zA || i10 == -1) ? -9223372036854775807L : bVar2.f6251g.a(i10).f17103a;
        boolean zA2 = bVar.a();
        int i11 = bVar.f16604b;
        if (zA2) {
            jA = bVar2.a(i11, bVar.f16605c);
        } else {
            jA = (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? bVar2.d : j10;
        }
        if (bVar.a()) {
            zF = bVar2.f(i11);
        } else {
            zF = i10 != -1 && bVar2.f(i10);
        }
        return new q0(bVar, q0Var.f6481b, q0Var.f6482c, j10, jA, zF, z10, zI, zH);
    }

    public final boolean h(l1 l1Var, u9.n.b bVar, boolean z10) {
        int iB = l1Var.b(bVar.f16603a);
        if (l1Var.m(l1Var.f(iB, this.f6493a, false).f6248c, this.f6494b).f6261i) {
            return false;
        }
        return (l1Var.d(iB, this.f6493a, this.f6494b, this.f6497f, this.f6498g) == -1) && z10;
    }

    public final boolean i(l1 l1Var, u9.n.b bVar) {
        if (!(!bVar.a() && bVar.f16606e == -1)) {
            return false;
        }
        Object obj = bVar.f16603a;
        return l1Var.m(l1Var.g(obj, this.f6493a).f6248c, this.f6494b).f6268p == l1Var.b(obj);
    }

    public final void j() {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (p0 p0Var = this.f6499h; p0Var != null; p0Var = p0Var.f6475l) {
            aVarBuilder.c(p0Var.f6469f.f6480a);
        }
        p0 p0Var2 = this.f6500i;
        final u9.n.b bVar = p0Var2 == null ? null : p0Var2.f6469f.f6480a;
        this.d.post(new Runnable() { // from class: com.google.android.exoplayer2.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6490a.f6495c.F(aVarBuilder.f(), bVar);
            }
        });
    }

    public final boolean k(p0 p0Var) {
        boolean z10 = false;
        ka.a.e(p0Var != null);
        if (p0Var.equals(this.f6501j)) {
            return false;
        }
        this.f6501j = p0Var;
        while (true) {
            p0Var = p0Var.f6475l;
            if (p0Var == null) {
                break;
            }
            if (p0Var == this.f6500i) {
                this.f6500i = this.f6499h;
                z10 = true;
            }
            p0Var.f();
            this.f6502k--;
        }
        p0 p0Var2 = this.f6501j;
        if (p0Var2.f6475l != null) {
            p0Var2.b();
            p0Var2.f6475l = null;
            p0Var2.c();
        }
        j();
        return z10;
    }

    public final u9.n.b m(l1 l1Var, Object obj, long j10) {
        long j11;
        int iB;
        Object obj2 = obj;
        l1.b bVar = this.f6493a;
        int i10 = l1Var.g(obj2, bVar).f6248c;
        Object obj3 = this.f6503l;
        if (obj3 == null || (iB = l1Var.b(obj3)) == -1 || l1Var.f(iB, bVar, false).f6248c != i10) {
            p0 p0Var = this.f6499h;
            while (true) {
                if (p0Var == null) {
                    p0Var = this.f6499h;
                    while (true) {
                        if (p0Var == null) {
                            j11 = this.f6496e;
                            this.f6496e = 1 + j11;
                            if (this.f6499h != null) {
                                break;
                            }
                            this.f6503l = obj2;
                            this.f6504m = j11;
                            break;
                        }
                        int iB2 = l1Var.b(p0Var.f6466b);
                        if (iB2 == -1 || l1Var.f(iB2, bVar, false).f6248c != i10) {
                            p0Var = p0Var.f6475l;
                        }
                    }
                } else if (!p0Var.f6466b.equals(obj2)) {
                    p0Var = p0Var.f6475l;
                }
                j11 = p0Var.f6469f.f6480a.d;
                break;
            }
        } else {
            j11 = this.f6504m;
        }
        long j12 = j11;
        l1Var.g(obj2, bVar);
        int i11 = bVar.f6248c;
        l1.c cVar = this.f6494b;
        l1Var.m(i11, cVar);
        boolean z10 = false;
        for (int iB3 = l1Var.b(obj); iB3 >= cVar.f6267o; iB3--) {
            l1Var.f(iB3, bVar, true);
            boolean z11 = bVar.f6251g.f17098b > 0;
            z10 |= z11;
            if (bVar.c(bVar.d) != -1) {
                obj2 = bVar.f6247b;
                obj2.getClass();
            }
            if (z10 && (!z11 || bVar.d != 0)) {
                break;
            }
        }
        return l(l1Var, obj2, j10, j12, this.f6494b, this.f6493a);
    }

    public final boolean n(l1 l1Var) {
        p0 p0Var;
        p0 p0Var2 = this.f6499h;
        if (p0Var2 == null) {
            return true;
        }
        int iB = l1Var.b(p0Var2.f6466b);
        while (true) {
            iB = l1Var.d(iB, this.f6493a, this.f6494b, this.f6497f, this.f6498g);
            while (true) {
                p0Var = p0Var2.f6475l;
                if (p0Var == null || p0Var2.f6469f.f6485g) {
                    break;
                }
                p0Var2 = p0Var;
            }
            if (iB == -1 || p0Var == null || l1Var.b(p0Var.f6466b) != iB) {
                break;
            }
            p0Var2 = p0Var;
        }
        boolean zK = k(p0Var2);
        p0Var2.f6469f = g(l1Var, p0Var2.f6469f);
        return !zK;
    }

    public final boolean o(l1 l1Var, long j10, long j11) {
        boolean zK;
        q0 q0VarG;
        p0 p0Var = this.f6499h;
        p0 p0Var2 = null;
        while (p0Var != null) {
            q0 q0Var = p0Var.f6469f;
            if (p0Var2 != null) {
                q0 q0VarC = c(l1Var, p0Var2, j10);
                if (q0VarC == null) {
                    zK = k(p0Var2);
                } else {
                    if (q0Var.f6481b == q0VarC.f6481b && q0Var.f6480a.equals(q0VarC.f6480a)) {
                        q0VarG = q0VarC;
                    } else {
                        zK = k(p0Var2);
                    }
                }
                return !zK;
            }
            q0VarG = g(l1Var, q0Var);
            p0Var.f6469f = q0VarG.a(q0Var.f6482c);
            long j12 = q0VarG.f6483e;
            long j13 = q0Var.f6483e;
            if (!(j13 == -9223372036854775807L || j13 == j12)) {
                p0Var.h();
                return (k(p0Var) || (p0Var == this.f6500i && !p0Var.f6469f.f6484f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : p0Var.f6478o + j12) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : p0Var.f6478o + j12) ? 0 : -1)) >= 0))) ? false : true;
            }
            p0Var2 = p0Var;
            p0Var = p0Var.f6475l;
        }
        return true;
    }
}
