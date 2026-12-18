package m3;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j2.c f14341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j2.f f14342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j2.g f14343c;
    public j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i2.f f14344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i2.g f14345f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f14348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f14349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q f14350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o f14351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o f14352m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14346g = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f14353n = new ArrayList();

    public r(j jVar) {
        this.d = jVar;
        j2.c cVar = new j2.c();
        this.f14341a = cVar;
        cVar.f12686a = (byte) 0;
        this.f14342b = new j2.f();
        this.f14343c = new j2.g();
        this.f14351l = new o();
        this.f14352m = new o();
    }

    public final void a(k kVar, l lVar, boolean z10) {
        if (lVar.getType() == 5) {
            b(kVar, lVar, z10);
            return;
        }
        if (lVar.getType() == 9) {
            for (j2.e eVarL = lVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
                for (j2.e eVarX = eVarL.x(); eVarX != null; eVarX = eVarX.l()) {
                    for (j2.e eVarX2 = eVarX.x(); eVarX2 != null; eVarX2 = eVarX2.l()) {
                        b(kVar, lVar, z10);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[PHI: r1
  0x0035: PHI (r1v4 java.lang.Object) = (r1v7 java.lang.Object), (r1v8 java.lang.Object) binds: [B:18:0x0033, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(k kVar, l lVar, boolean z10) {
        Object obj;
        for (j2.e eVarL = lVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
            for (j2.e eVarX = eVarL.x(); eVarX != null; eVarX = eVarX.l()) {
                short type = eVarX.getType();
                ArrayList arrayList = this.f14353n;
                if (type == 13) {
                    n nVar = (n) eVarX;
                    if (!nVar.f14332y) {
                        kVar.G(nVar);
                        obj = nVar;
                        if (z10) {
                            arrayList.add(obj);
                        }
                    }
                } else if (eVarX.getType() == 8) {
                    i iVar = (i) eVarX;
                    if (!iVar.f14319y) {
                        kVar.G(iVar);
                        obj = iVar;
                        if (z10) {
                            arrayList.add(obj);
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        this.f14341a.getClass();
        this.f14341a = null;
        this.f14342b.getClass();
        this.f14342b = null;
        this.f14343c.getClass();
        this.f14343c = null;
        this.d = null;
        this.f14344e = null;
        this.f14348i = null;
        this.f14349j = null;
        this.f14350k = null;
        this.f14351l = null;
        this.f14352m = null;
        this.f14353n.clear();
    }

    public final void d() {
        this.f14351l.a();
        i2.f document = this.d.getDocument();
        this.f14344e = document;
        i2.g gVarJ = document.j();
        this.f14345f = gVarJ;
        a.m.I(this.f14342b, ((i2.a) gVarJ).f12266c);
        k kVar = (k) a.m.y(this.d.getControl(), this.f14345f, null, 4);
        this.d.D(kVar);
        g(kVar);
        rb.a.P(this.d, 1.0f);
    }

    public final boolean e() {
        return this.f14347h >= this.f14344e.e() && this.f14348i == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [m3.l] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [j2.a, j2.e, m3.l] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r34v0, types: [m3.r] */
    /* JADX WARN: Type inference failed for: r6v11, types: [j2.a] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [j2.a, m3.q] */
    /* JADX WARN: Type inference failed for: r7v13, types: [i2.b] */
    public final q f(k kVar, boolean z10) {
        j2.a aVarY;
        int i10;
        ?? r10;
        int i11;
        ?? r3;
        int iQ;
        l lVar;
        long j10 = z10 ? 1152921504606846976L : 2305843009213693952L;
        i2.g gVarA = this.f14344e.a(j10);
        if (gVarA == null) {
            return null;
        }
        j2.f fVar = this.f14342b;
        float f10 = fVar.f12697l;
        fVar.f12697l = -1.0f;
        q qVar = (q) a.m.y(this.d.getControl(), gVarA, null, 12);
        qVar.f14340p = this.d;
        j2.f fVar2 = this.f14342b;
        int i12 = fVar2.f12690e;
        int i13 = fVar2.f12694i;
        qVar.f12660b = i12;
        qVar.f12661c = i13;
        long j11 = ((i2.a) gVarA).f12265b;
        int i14 = (fVar2.f12687a - i12) - fVar2.f12691f;
        int i15 = (((fVar2.f12688b - fVar2.f12689c) - fVar2.d) - 100) / 2;
        i2.g gVarI = this.f14344e.i(j10);
        short s10 = 9;
        if (((i2.b) ((i2.a) gVarI).f12266c).b((short) 4107, true) != Integer.MIN_VALUE) {
            gVarI = ((l3.e) this.f14344e).n(j10);
            aVarY = a.m.y(this.d.getControl(), gVarI, null, 9);
        } else {
            aVarY = a.m.y(this.d.getControl(), gVarI, null, 5);
        }
        l lVar2 = (l) aVarY;
        qVar.D(lVar2);
        lVar2.f12667j = j10;
        q qVar2 = qVar;
        lVar2.f12668k = ((i2.a) gVarI).f12265b;
        long j12 = j10;
        ?? r11 = lVar2;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1;
        boolean z11 = true;
        while (true) {
            if (i15 > 0 && j12 < j11 && i16 != 1) {
                r11.f12660b = 0;
                r11.f12661c = i17;
                if (r11.getType() == s10) {
                    i11 = i17;
                    i10 = i18;
                    r3 = 1;
                    iQ = this.f14352m.f(this.d.getControl(), this.f14344e, this.d, this.f14341a, this.f14342b, this.f14343c, (p) r11, j12, i14, i15, i19, this.f14348i != null);
                } else {
                    i11 = i17;
                    i10 = i18;
                    r3 = 1;
                    this.f14352m.a();
                    a.m.J(this.d.getControl(), this.f14343c, ((i2.a) gVarI).f12266c);
                    iQ = rb.a.Q(this.d.getControl(), this.f14344e, this.f14341a, this.f14342b, this.f14343c, r11, j12, i14, i15, i19);
                }
                int iA = r11.a(r3);
                if (!z11 && r11.f12670m == null) {
                    ?? r12 = qVar2;
                    r12.E(r11);
                    r10 = r12;
                    break;
                }
                q qVar3 = qVar2;
                i17 = i11 + iA;
                i18 = i10 + iA;
                long j13 = r11.f12668k;
                i15 -= iA;
                a(kVar, r11, r3);
                if (i15 > 0 && j13 < j11 && iQ != r3) {
                    i2.g gVarI2 = this.f14344e.i(j13);
                    if (((i2.b) ((i2.a) gVarI2).f12266c).b((short) 4107, r3) != Integer.MIN_VALUE) {
                        gVarI2 = ((l3.e) this.f14344e).n(j13);
                        lVar = (l) a.m.y(this.d.getControl(), gVarI2, null, 9);
                    } else {
                        lVar = (l) a.m.y(this.d.getControl(), gVarI2, null, 5);
                    }
                    lVar.f12667j = j13;
                    qVar3.D(lVar);
                    l lVar3 = lVar;
                    gVarI = gVarI2;
                    r11 = lVar3;
                }
                i19 &= ~((((~i19) >>> 0) | r3) << 0);
                i16 = iQ;
                qVar2 = qVar3;
                j12 = j13;
                f10 = f10;
                j11 = j11;
                s10 = 9;
                z11 = false;
                r11 = r11;
            } else {
                f10 = f10;
                i10 = i18;
                r10 = qVar2;
                break;
            }
        }
        r10.d = i14;
        int i20 = i10;
        r10.f12662e = i20;
        if (!z10) {
            j2.f fVar3 = this.f14342b;
            r10.f12661c = (fVar3.f12688b - i20) - fVar3.f12695j;
        }
        this.f14342b.f12697l = f10;
        return r10;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02d5  */
    public final void g(k kVar) {
        j2.a aVarY;
        short s10;
        int i10;
        l lVar;
        int i11 = this.f14346g;
        this.f14346g = i11 + 1;
        kVar.f14326q = i11;
        q qVar = this.f14349j;
        ArrayList<f> arrayList = this.f14353n;
        int i12 = 1;
        if (qVar == null) {
            q qVarF = f(kVar, true);
            this.f14349j = qVarF;
            if (qVarF != null) {
                int iA = qVarF.a((byte) 1);
                j2.f fVar = this.f14342b;
                int i13 = fVar.f12694i + iA;
                if (i13 > fVar.f12689c && i13 < fVar.f12688b) {
                    fVar.f12689c = i13;
                }
                this.f14349j.f12669l = kVar;
            }
        } else {
            for (f fVar2 : arrayList) {
                if ((fVar2.f12667j & (-1152921504606846976L)) == 1152921504606846976L) {
                    kVar.G(fVar2);
                }
            }
        }
        kVar.f14327r = this.f14349j;
        if (this.f14350k == null) {
            q qVarF2 = f(kVar, false);
            this.f14350k = qVarF2;
            if (qVarF2 != null) {
                int i14 = qVarF2.f12661c;
                j2.f fVar3 = this.f14342b;
                if (i14 > fVar3.f12689c) {
                    int i15 = fVar3.f12688b;
                    if (i14 < i15 - fVar3.d) {
                        fVar3.d = i15 - i14;
                    }
                }
                qVarF2.f12669l = kVar;
            }
        } else {
            for (f fVar4 : arrayList) {
                if ((fVar4.f12667j & (-1152921504606846976L)) == 2305843009213693952L) {
                    kVar.G(fVar4);
                }
            }
        }
        kVar.f14328s = this.f14350k;
        j2.f fVar5 = this.f14342b;
        int i16 = fVar5.f12687a;
        int i17 = fVar5.f12688b;
        kVar.d = i16;
        kVar.f12662e = i17;
        int i18 = fVar5.f12690e;
        int i19 = fVar5.f12689c;
        int i20 = fVar5.f12691f;
        int i21 = fVar5.d;
        kVar.f12665h = i18;
        kVar.f12663f = i19;
        kVar.f12666i = i20;
        kVar.f12664g = i21;
        kVar.f12667j = this.f14347h;
        int i22 = (i16 - i18) - i20;
        int i23 = (i17 - i19) - i21;
        long jE = this.f14344e.e();
        l lVar2 = this.f14348i;
        i2.g gVarI = lVar2 != null ? lVar2.f12659a : this.f14344e.i(this.f14347h);
        l lVar3 = this.f14348i;
        if (lVar3 == null) {
            if (((i2.b) ((i2.a) gVarI).f12266c).b((short) 4107, true) != Integer.MIN_VALUE) {
                gVarI = ((l3.e) this.f14344e).n(this.f14347h);
                aVarY = a.m.y(this.d.getControl(), gVarI, null, 9);
            } else {
                aVarY = a.m.y(this.d.getControl(), gVarI, null, 5);
            }
            lVar3 = (l) aVarY;
        } else if (lVar3.getType() == 9) {
            ((p) this.f14348i).getClass();
        }
        kVar.D(lVar3);
        lVar3.f12667j = this.f14347h;
        lVar3.f12668k = ((i2.a) gVarI).f12265b;
        int iQ = 0;
        int i24 = 1;
        boolean z10 = true;
        while (true) {
            if (i23 <= 0 || this.f14347h >= jE || iQ == i12 || iQ == 3) {
                s10 = 9;
                break;
            }
            lVar3.f12660b = i18;
            lVar3.f12661c = i19;
            if (lVar3.getType() == 9) {
                j2.e eVar = lVar3.f12671n;
                if (eVar != null && eVar.getElement() != gVarI) {
                    this.f14351l.a();
                }
                l lVar4 = lVar3;
                s10 = 9;
                i10 = i24;
                iQ = this.f14351l.f(this.d.getControl(), this.f14344e, this.d, this.f14341a, this.f14342b, this.f14343c, (p) lVar3, this.f14347h, i22, i23, i10, this.f14348i != null);
                lVar3 = lVar4;
            } else {
                i10 = i24;
                s10 = 9;
                this.f14351l.a();
                a.m.J(this.d.getControl(), this.f14343c, ((i2.a) gVarI).f12266c);
                iQ = rb.a.Q(this.d.getControl(), this.f14344e, this.f14341a, this.f14342b, this.f14343c, lVar3, this.f14347h, i22, i23, i10);
            }
            int iA2 = lVar3.a((byte) 1);
            if (!z10 && lVar3.f12670m == null && this.f14348i == null) {
                if (gVarI.getType() == 2) {
                    kVar.E(lVar3);
                    this.f14347h = ((i2.a) gVarI).f12265b;
                    break;
                } else {
                    gVarI = this.f14344e.i(this.f14347h - 1);
                    kVar.E(lVar3);
                    break;
                }
            }
            if (lVar3.getType() != s10) {
                this.d.t.a(lVar3);
            }
            a(kVar, lVar3, false);
            i19 += iA2;
            long j10 = lVar3.f12668k;
            this.f14347h = j10;
            i23 -= iA2;
            if (i23 > 0 && j10 < jE && iQ != 1 && iQ != 3) {
                gVarI = this.f14344e.i(j10);
                if (((i2.b) ((i2.a) gVarI).f12266c).b((short) 4107, true) != Integer.MIN_VALUE) {
                    if (gVarI != lVar3.f12659a) {
                        this.f14351l.a();
                    }
                    gVarI = ((l3.e) this.f14344e).n(this.f14347h);
                    lVar = (l) a.m.y(this.d.getControl(), gVarI, null, s10);
                } else {
                    lVar = (l) a.m.y(this.d.getControl(), gVarI, null, 5);
                }
                lVar.f12667j = this.f14347h;
                kVar.D(lVar);
                lVar3 = lVar;
            }
            int i25 = i10;
            int i26 = i25 & (~((((~i25) >>> 0) | 1) << 0));
            this.f14348i = null;
            i24 = i26;
            i18 = i18;
            i12 = 1;
            z10 = false;
        }
        if (lVar3.getType() == s10) {
            o oVar = this.f14351l;
            if (oVar.f14337e.size() > 0 || oVar.f14336c != null) {
                this.f14348i = (l) a.m.y(this.d.getControl(), gVarI, null, s10);
            } else if (gVarI != null && this.f14347h < ((i2.a) gVarI).f12265b) {
                this.f14348i = (l) a.m.y(this.d.getControl(), gVarI, null, 5);
            }
        } else if (gVarI != null) {
            this.f14348i = (l) a.m.y(this.d.getControl(), gVarI, null, 5);
        }
        kVar.f12668k = this.f14347h;
        j2.k kVar2 = this.d.t;
        synchronized (kVar2) {
            try {
                Collections.sort(kVar2.f12719a, new j2.j());
            } catch (Exception unused) {
            }
        }
        this.d.f14324u.add(kVar);
        int i27 = this.f14342b.f12696k;
    }
}
