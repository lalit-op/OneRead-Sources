package com.google.android.exoplayer2;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f5791e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u9.b0 f5793c;
    public final boolean d = false;

    public a(u9.b0 b0Var) {
        this.f5793c = b0Var;
        this.f5792b = b0Var.getLength();
    }

    @Override // com.google.android.exoplayer2.l1
    public final int a(boolean z10) {
        if (this.f5792b == 0) {
            return -1;
        }
        if (this.d) {
            z10 = false;
        }
        int iA = z10 ? this.f5793c.a() : 0;
        do {
            b1 b1Var = (b1) this;
            l1[] l1VarArr = b1Var.f5940j;
            if (!l1VarArr[iA].p()) {
                return l1VarArr[iA].a(z10) + b1Var.f5939i[iA];
            }
            iA = r(iA, z10);
        } while (iA != -1);
        return -1;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        b1 b1Var = (b1) this;
        Integer num = b1Var.f5942l.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == -1 || (iB = b1Var.f5940j[iIntValue].b(obj3)) == -1) {
            return -1;
        }
        return b1Var.f5938h[iIntValue] + iB;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int c(boolean z10) {
        int i10 = this.f5792b;
        if (i10 == 0) {
            return -1;
        }
        if (this.d) {
            z10 = false;
        }
        u9.b0 b0Var = this.f5793c;
        int iF = z10 ? b0Var.f() : i10 - 1;
        do {
            b1 b1Var = (b1) this;
            l1[] l1VarArr = b1Var.f5940j;
            if (!l1VarArr[iF].p()) {
                return l1VarArr[iF].c(z10) + b1Var.f5939i[iF];
            }
            if (z10) {
                iF = b0Var.c(iF);
            } else {
                iF = iF > 0 ? iF - 1 : -1;
            }
        } while (iF != -1);
        return -1;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int e(int i10, int i11, boolean z10) {
        if (this.d) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        b1 b1Var = (b1) this;
        int[] iArr = b1Var.f5939i;
        int iE = ka.z.e(iArr, i10 + 1);
        int i12 = iArr[iE];
        l1[] l1VarArr = b1Var.f5940j;
        int iE2 = l1VarArr[iE].e(i10 - i12, i11 != 2 ? i11 : 0, z10);
        if (iE2 != -1) {
            return i12 + iE2;
        }
        int iR = r(iE, z10);
        while (iR != -1 && l1VarArr[iR].p()) {
            iR = r(iR, z10);
        }
        if (iR != -1) {
            return l1VarArr[iR].a(z10) + iArr[iR];
        }
        if (i11 == 2) {
            return a(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.l1
    public final l1.b f(int i10, l1.b bVar, boolean z10) {
        b1 b1Var = (b1) this;
        int[] iArr = b1Var.f5938h;
        int iE = ka.z.e(iArr, i10 + 1);
        int i11 = b1Var.f5939i[iE];
        b1Var.f5940j[iE].f(i10 - iArr[iE], bVar, z10);
        bVar.f6248c += i11;
        if (z10) {
            Object obj = b1Var.f5941k[iE];
            Object obj2 = bVar.f6247b;
            obj2.getClass();
            bVar.f6247b = Pair.create(obj, obj2);
        }
        return bVar;
    }

    @Override // com.google.android.exoplayer2.l1
    public final l1.b g(Object obj, l1.b bVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        b1 b1Var = (b1) this;
        Integer num = b1Var.f5942l.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i10 = b1Var.f5939i[iIntValue];
        b1Var.f5940j[iIntValue].g(obj3, bVar);
        bVar.f6248c += i10;
        bVar.f6247b = obj;
        return bVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0042 -> B:18:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x0038
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.google.android.exoplayer2.l1
    public final int k(int r8, int r9, boolean r10) {
        /*
            r7 = this;
            boolean r0 = r7.d
            r1 = 0
            r2 = 2
            if (r0 == 0) goto Lb
            r10 = 1
            if (r9 != r10) goto La
            r9 = 2
        La:
            r10 = 0
        Lb:
            r0 = r7
            com.google.android.exoplayer2.b1 r0 = (com.google.android.exoplayer2.b1) r0
            int r3 = r8 + 1
            int[] r4 = r0.f5939i
            int r3 = ka.z.e(r4, r3)
            r5 = r4[r3]
            com.google.android.exoplayer2.l1[] r0 = r0.f5940j
            r6 = r0[r3]
            int r8 = r8 - r5
            if (r9 != r2) goto L20
            goto L21
        L20:
            r1 = r9
        L21:
            int r8 = r6.k(r8, r1, r10)
            r1 = -1
            if (r8 == r1) goto L2a
            int r5 = r5 + r8
            return r5
        L2a:
            u9.b0 r8 = r7.f5793c
            if (r10 == 0) goto L33
        L2e:
            int r3 = r8.c(r3)
            goto L38
        L33:
            if (r3 <= 0) goto L37
            int r3 = r3 + r1
            goto L38
        L37:
            r3 = -1
        L38:
            if (r3 == r1) goto L4a
            r5 = r0[r3]
            boolean r5 = r5.p()
            if (r5 == 0) goto L4a
            if (r10 == 0) goto L45
            goto L2e
        L45:
            if (r3 <= 0) goto L37
            int r3 = r3 + (-1)
            goto L38
        L4a:
            if (r3 == r1) goto L56
            r8 = r4[r3]
            r9 = r0[r3]
            int r9 = r9.c(r10)
            int r9 = r9 + r8
            return r9
        L56:
            if (r9 != r2) goto L5d
            int r8 = r7.c(r10)
            return r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.a.k(int, int, boolean):int");
    }

    @Override // com.google.android.exoplayer2.l1
    public final Object l(int i10) {
        b1 b1Var = (b1) this;
        int[] iArr = b1Var.f5938h;
        int iE = ka.z.e(iArr, i10 + 1);
        return Pair.create(b1Var.f5941k[iE], b1Var.f5940j[iE].l(i10 - iArr[iE]));
    }

    @Override // com.google.android.exoplayer2.l1
    public final l1.c n(int i10, l1.c cVar, long j10) {
        b1 b1Var = (b1) this;
        int[] iArr = b1Var.f5939i;
        int iE = ka.z.e(iArr, i10 + 1);
        int i11 = iArr[iE];
        int i12 = b1Var.f5938h[iE];
        b1Var.f5940j[iE].n(i10 - i11, cVar, j10);
        Object objCreate = b1Var.f5941k[iE];
        if (!l1.c.f6252r.equals(cVar.f6254a)) {
            objCreate = Pair.create(objCreate, cVar.f6254a);
        }
        cVar.f6254a = objCreate;
        cVar.f6267o += i12;
        cVar.f6268p += i12;
        return cVar;
    }

    public final int r(int i10, boolean z10) {
        if (z10) {
            return this.f5793c.d(i10);
        }
        if (i10 < this.f5792b - 1) {
            return i10 + 1;
        }
        return -1;
    }
}
