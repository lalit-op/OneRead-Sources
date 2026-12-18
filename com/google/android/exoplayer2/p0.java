package com.google.android.exoplayer2;

import android.util.Pair;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u9.l f6465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u9.z[] f6467c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q0 f6469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f6471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e1[] f6472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ia.n f6473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v0 f6474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p0 f6475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u9.f0 f6476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ia.o f6477n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f6478o;

    public p0(e1[] e1VarArr, long j10, ia.n nVar, ja.b bVar, v0 v0Var, q0 q0Var, ia.o oVar) {
        this.f6472i = e1VarArr;
        this.f6478o = j10;
        this.f6473j = nVar;
        this.f6474k = v0Var;
        u9.n.b bVar2 = q0Var.f6480a;
        this.f6466b = bVar2.f16603a;
        this.f6469f = q0Var;
        this.f6476m = u9.f0.d;
        this.f6477n = oVar;
        this.f6467c = new u9.z[e1VarArr.length];
        this.f6471h = new boolean[e1VarArr.length];
        v0Var.getClass();
        int i10 = a.f5791e;
        Pair pair = (Pair) bVar2.f16603a;
        Object obj = pair.first;
        u9.n.b bVarB = bVar2.b(pair.second);
        v0.c cVar = (v0.c) v0Var.d.get(obj);
        cVar.getClass();
        v0Var.f6839i.add(cVar);
        v0.b bVar3 = v0Var.f6838h.get(cVar);
        if (bVar3 != null) {
            bVar3.f6846a.a(bVar3.f6847b);
        }
        cVar.f6851c.add(bVarB);
        u9.i iVarU = cVar.f6849a.k(bVarB, bVar, q0Var.f6481b);
        v0Var.f6834c.put(iVarU, cVar);
        v0Var.c();
        long j11 = q0Var.d;
        this.f6465a = j11 != -9223372036854775807L ? new u9.b(iVarU, j11) : iVarU;
    }

    public final long a(ia.o oVar, long j10, boolean z10, boolean[] zArr) {
        e1[] e1VarArr;
        u9.z[] zVarArr;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= oVar.f12600a) {
                break;
            }
            if (z10 || !oVar.a(this.f6477n, i10)) {
                z11 = false;
            }
            this.f6471h[i10] = z11;
            i10++;
        }
        int i11 = 0;
        while (true) {
            e1VarArr = this.f6472i;
            int length = e1VarArr.length;
            zVarArr = this.f6467c;
            if (i11 >= length) {
                break;
            }
            if (((f) e1VarArr[i11]).f6091a == -2) {
                zVarArr[i11] = null;
            }
            i11++;
        }
        b();
        this.f6477n = oVar;
        c();
        long jN = this.f6465a.n(oVar.f12602c, this.f6471h, this.f6467c, zArr, j10);
        for (int i12 = 0; i12 < e1VarArr.length; i12++) {
            if (((f) e1VarArr[i12]).f6091a == -2 && this.f6477n.b(i12)) {
                zVarArr[i12] = new a0.b();
            }
        }
        this.f6468e = false;
        for (int i13 = 0; i13 < zVarArr.length; i13++) {
            if (zVarArr[i13] != null) {
                ka.a.e(oVar.b(i13));
                if (((f) e1VarArr[i13]).f6091a != -2) {
                    this.f6468e = true;
                }
            } else {
                ka.a.e(oVar.f12602c[i13] == null);
            }
        }
        return jN;
    }

    public final void b() {
        int i10 = 0;
        if (!(this.f6475l == null)) {
            return;
        }
        while (true) {
            ia.o oVar = this.f6477n;
            if (i10 >= oVar.f12600a) {
                return;
            }
            boolean zB = oVar.b(i10);
            ia.f fVar = this.f6477n.f12602c[i10];
            if (zB && fVar != null) {
                fVar.d();
            }
            i10++;
        }
    }

    public final void c() {
        int i10 = 0;
        if (!(this.f6475l == null)) {
            return;
        }
        while (true) {
            ia.o oVar = this.f6477n;
            if (i10 >= oVar.f12600a) {
                return;
            }
            boolean zB = oVar.b(i10);
            ia.f fVar = this.f6477n.f12602c[i10];
            if (zB && fVar != null) {
                fVar.i();
            }
            i10++;
        }
    }

    public final long d() {
        if (!this.d) {
            return this.f6469f.f6481b;
        }
        long jD = this.f6468e ? this.f6465a.d() : Long.MIN_VALUE;
        return jD == Long.MIN_VALUE ? this.f6469f.f6483e : jD;
    }

    public final long e() {
        return this.f6469f.f6481b + this.f6478o;
    }

    public final void f() {
        b();
        v0 v0Var = this.f6474k;
        u9.l lVar = this.f6465a;
        try {
            if (lVar instanceof u9.b) {
                lVar = ((u9.b) lVar).f16528a;
            }
            IdentityHashMap<u9.l, v0.c> identityHashMap = v0Var.f6834c;
            v0.c cVarRemove = identityHashMap.remove(lVar);
            cVarRemove.getClass();
            cVarRemove.f6849a.f(lVar);
            cVarRemove.f6851c.remove(((u9.i) lVar).f16579a);
            if (!identityHashMap.isEmpty()) {
                v0Var.c();
            }
            v0Var.d(cVarRemove);
        } catch (RuntimeException e4) {
            ka.a.g("MediaPeriodHolder", "Period release failed.", e4);
        }
    }

    public final ia.o g(float f10, l1 l1Var) {
        u9.f0 f0Var = this.f6476m;
        u9.n.b bVar = this.f6469f.f6480a;
        ia.o oVarB = this.f6473j.b(this.f6472i, f0Var);
        for (ia.f fVar : oVarB.f12602c) {
            if (fVar != null) {
                fVar.o(f10);
            }
        }
        return oVarB;
    }

    public final void h() {
        u9.l lVar = this.f6465a;
        if (lVar instanceof u9.b) {
            long j10 = this.f6469f.d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            u9.b bVar = (u9.b) lVar;
            bVar.f16531e = 0L;
            bVar.f16532f = j10;
        }
    }
}
