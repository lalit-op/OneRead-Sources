package m3;

import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f14335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l3.c f14336c;
    public m d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j2.i f14338f = new j2.i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Vector<c> f14339g = new Vector<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f14337e = new LinkedHashMap();

    public static boolean c(m mVar) {
        for (j2.e eVarL = mVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
            if (eVarL.b() != ((i2.a) eVarL.getElement()).f12265b && eVarL.getWidth() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        this.f14335b = (short) 0;
        this.f14336c = null;
        this.f14337e.clear();
        this.d = null;
    }

    public final void b(i2.g gVar) {
        Vector vector = new Vector();
        LinkedHashMap linkedHashMap = this.f14337e;
        for (Integer num : linkedHashMap.keySet()) {
            l3.a aVar = ((b) linkedHashMap.get(num)).f14289a;
            i2.a aVar2 = (i2.a) gVar;
            if (aVar.f12264a >= aVar2.f12264a && aVar.f12265b <= aVar2.f12265b) {
                vector.add(num);
            }
        }
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            linkedHashMap.remove((Integer) it.next());
        }
    }

    public final void d(c cVar) {
        if (this.f14338f.d == 0) {
            return;
        }
        int iA = 0;
        for (j2.e eVarL = cVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
            iA += eVarL.a((byte) 1);
        }
        int iA2 = cVar.a((byte) 1) - iA;
        int iB = ((i2.b) ((i2.a) cVar.f12659a).f12266c).b((short) 12304, true);
        int i10 = iB != Integer.MIN_VALUE ? iB : 0;
        if (i10 == 1 || i10 == 2) {
            if (i10 == 1) {
                iA2 /= 2;
            }
            for (j2.e eVarL2 = cVar.f12670m; eVarL2 != null; eVarL2 = eVarL2.l()) {
                eVarL2.w(eVarL2.getY() + iA2);
            }
        }
    }

    public final void e(m mVar, l3.c cVar, boolean z10) {
        if (mVar == null) {
            return;
        }
        int iA = mVar.a((byte) 1) + mVar.f12661c;
        Vector<c> vector = this.f14339g;
        if (z10) {
            for (c cVar2 : vector) {
                j2.e eVar = cVar2.f12669l;
                if (eVar != null) {
                    cVar2.f12662e = iA - eVar.getY();
                    d(cVar2);
                }
            }
            vector.clear();
            return;
        }
        for (c cVar3 : vector) {
            iA = Math.max(iA, cVar3.a((byte) 1) + cVar3.f12669l.getY());
        }
        Vector<c> vector2 = new Vector();
        for (c cVar4 : vector) {
            i2.g gVarD = cVar.d.d(cVar4.f14293r);
            if (gVarD != null) {
                i2.a aVar = (i2.a) gVarD;
                int iB = ((i2.b) aVar.f12266c).b((short) 12303, true);
                boolean z11 = false;
                if (iB != Integer.MIN_VALUE && iB == 1) {
                    int iB2 = ((i2.b) aVar.f12266c).b((short) 12302, true);
                    if (iB2 != Integer.MIN_VALUE && iB2 == 1) {
                        z11 = true;
                    }
                    if (z11) {
                    }
                }
                if (cVar4.f12669l.getY() + cVar4.a((byte) 1) >= iA) {
                    mVar.f12662e = iA - mVar.f12661c;
                    j2.e eVar2 = mVar.f12670m;
                    while (true) {
                        c cVar5 = (c) eVar2;
                        if (cVar5 == null) {
                            break;
                        }
                        if (!cVar5.f14292q) {
                            int i10 = cVar5.f12662e;
                            int y7 = iA - cVar5.f12669l.getY();
                            cVar5.f12662e = y7;
                            if (i10 != y7) {
                                d(cVar5);
                            }
                        }
                        eVar2 = cVar5.f12672o;
                    }
                } else {
                    cVar4.f12662e = iA - cVar4.f12669l.getY();
                    d(cVar4);
                }
                vector2.add(cVar4);
            }
        }
        for (c cVar6 : vector2) {
            if (cVar6.a((byte) 1) + cVar6.f12669l.getY() > mVar.a((byte) 1) + mVar.f12661c) {
                cVar6.f12662e = (mVar.a((byte) 1) + mVar.f12661c) - cVar6.f12661c;
            }
            vector.remove(cVar6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x021f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int f(androidx.appcompat.widget.wps.system.g gVar, i2.f fVar, j2.d dVar, j2.c cVar, j2.f fVar2, j2.g gVar2, p pVar, long j10, int i10, int i11, int i12, boolean z10) {
        l3.c cVar2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        j2.i iVar;
        i2.g gVar3;
        boolean z12;
        long j11;
        i2.g gVarD;
        long j12;
        long j13;
        m mVar;
        boolean z13;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z14;
        int i24;
        l3.a aVar;
        m mVar2;
        c cVar3;
        long j14;
        int i25;
        i2.g gVar4;
        LinkedHashMap linkedHashMap;
        int i26;
        boolean z15;
        int i27;
        long j15;
        byte b10;
        byte b11;
        c cVar4;
        this = this;
        j2.a aVar2 = pVar;
        this.f14339g.clear();
        l3.d dVar2 = (l3.d) aVar2.f12659a;
        i2.e eVar = dVar2.f12266c;
        j2.i iVar2 = this.f14338f;
        a.m.K(iVar2, eVar);
        int i28 = i12 | (((i12 >>> 2) | 1) << 2);
        boolean z16 = false;
        boolean z17 = ((i28 >>> 0) & 1) == 1;
        long j16 = dVar2.f12265b;
        l3.c cVar5 = null;
        long j17 = j10;
        boolean z18 = z10;
        boolean z19 = z17;
        m mVar3 = null;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = i11;
        while (true) {
            if ((j17 >= j16 || i33 <= 0) && (this.f14336c == null || !z18)) {
                cVar2 = cVar5;
                i13 = Integer.MIN_VALUE;
                z11 = true;
                i14 = i30;
                i15 = i31;
            } else {
                this.f14334a = z16;
                i2.g gVarB = this.f14336c;
                if (gVarB == null || !z18) {
                    short s10 = this.f14335b;
                    this.f14335b = (short) (s10 + 1);
                    gVarB = dVar2.b(s10);
                } else {
                    this.f14336c = cVar5;
                }
                if (gVarB == null) {
                    cVar2 = null;
                    i13 = Integer.MIN_VALUE;
                    z11 = true;
                    i14 = i30;
                    i15 = i31;
                } else {
                    if (mVar3 != null) {
                        l3.c cVar6 = (l3.c) gVarB;
                        this.e(mVar3, cVar6, z16);
                        int iA = mVar3.a((byte) 1) + mVar3.f12661c;
                        int i34 = i11 - iA;
                        if (i34 <= 0) {
                            if (c(mVar3)) {
                                this.f14335b = (short) (this.f14335b - 1);
                                cVar6 = (l3.c) mVar3.f12659a;
                            }
                            this.f14336c = cVar6;
                            i29 = i29;
                            j17 = j17;
                            aVar2 = aVar2;
                            dVar2 = dVar2;
                            iVar2 = iVar2;
                            i14 = iA;
                            i15 = i31;
                            cVar2 = null;
                            i13 = Integer.MIN_VALUE;
                            z11 = true;
                        } else {
                            i18 = iA;
                            i17 = i18;
                            i19 = i34;
                        }
                    } else {
                        i17 = i30;
                        i18 = i32;
                        i19 = i33;
                    }
                    m mVar4 = (m) a.m.y(gVar, gVarB, null, 10);
                    aVar2.D(mVar4);
                    mVar4.f12667j = j17;
                    mVar4.f12660b = 0;
                    mVar4.f12661c = i18;
                    l3.c cVar7 = (l3.c) mVar4.f12659a;
                    dVar2 = dVar2;
                    iVar2 = iVar2;
                    long j18 = cVar7.f12265b;
                    int i35 = i29;
                    j17 = j17;
                    int iB = ((i2.b) cVar7.f12266c).b((short) 12296, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = 0;
                    }
                    o oVar = this;
                    int i36 = (int) (iB * x1.a.f18672h);
                    long j19 = j16;
                    long j20 = j17;
                    int i37 = 0;
                    int iQ = 0;
                    int i38 = 0;
                    int iMax = 0;
                    boolean z20 = true;
                    int i39 = 0;
                    while (true) {
                        i2.d dVar3 = cVar7.d;
                        int i40 = dVar3.f12275a;
                        l3.c cVar8 = cVar7;
                        iVar = oVar.f14338f;
                        if (i38 >= i40) {
                            z11 = true;
                            break;
                        }
                        LinkedHashMap linkedHashMap2 = oVar.f14337e;
                        if (!z18 || linkedHashMap2.size() <= 0) {
                            i2.g gVarD2 = dVar3.d(i38);
                            if (gVarD2 == null) {
                                z11 = true;
                                break;
                            }
                            i2.a aVar3 = (i2.a) gVarD2;
                            long j21 = aVar3.f12264a;
                            z12 = j21 == aVar3.f12265b;
                            if (z12 || (mVar = oVar.d) == null || !z18) {
                                j11 = j21;
                            } else {
                                j11 = j21;
                                short s11 = (short) i38;
                                c cVar9 = (c) mVar.f12670m;
                                int i41 = 0;
                                while (cVar9 != null && i41 != s11) {
                                    i41++;
                                    cVar9 = (c) cVar9.f12672o;
                                }
                                if (cVar9 != null) {
                                    z12 = cVar9.f12668k == aVar3.f12265b;
                                }
                            }
                            gVarD = gVarD2;
                            long j22 = j18;
                            j12 = j11;
                            j13 = j22;
                        } else if (linkedHashMap2.containsKey(Integer.valueOf(i38))) {
                            b bVar = (b) linkedHashMap2.remove(Integer.valueOf(i38));
                            l3.a aVar4 = bVar.f14289a;
                            j13 = j18;
                            z12 = false;
                            j12 = bVar.f14290b;
                            gVarD = aVar4;
                        } else {
                            gVarD = dVar3.d(i38);
                            j13 = j18;
                            j12 = j20;
                            z12 = true;
                        }
                        c cVar10 = (c) a.m.y(gVar, gVarD, null, 11);
                        mVar4.D(cVar10);
                        cVar10.f12667j = j12;
                        cVar10.f12660b = i37;
                        cVar10.f12661c = 0;
                        cVar10.f14293r = (short) i38;
                        if (z12) {
                            cVar10.f14291p = z18;
                            a.m.K(iVar, ((l3.a) cVar10.f12659a).f12266c);
                            int i42 = iVar.f12715a;
                            int i43 = iVar.f12716b;
                            cVar10.f12665h = i42;
                            cVar10.f12663f = 0;
                            cVar10.f12666i = i43;
                            cVar10.f12664g = 0;
                            cVar10.d = (iVar.f12717c - i42) - i43;
                            cVar10.f12662e = 0;
                            i21 = i35;
                            i22 = i36;
                            i23 = i37;
                            z14 = z18;
                            i20 = i38;
                            mVar2 = mVar4;
                            cVar4 = cVar10;
                            j14 = j17;
                            i25 = i39;
                            gVar4 = gVarB;
                            i26 = i18;
                            b10 = 0;
                            iQ = 0;
                            b11 = 1;
                        } else {
                            if (z18) {
                                z13 = true;
                            } else {
                                int iB2 = ((i2.b) ((i2.a) gVarD).f12266c).b((short) 12302, true);
                                if (iB2 != Integer.MIN_VALUE && iB2 == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            }
                            cVar10.f14291p = z13;
                            int iB3 = ((i2.b) ((i2.a) gVarD).f12266c).b((short) 12303, true);
                            cVar10.f14292q = iB3 != Integer.MIN_VALUE && iB3 == 1;
                            l3.a aVar5 = (l3.a) cVar10.f12659a;
                            a.m.K(iVar, aVar5.f12266c);
                            cVar10.f14294s = iVar.f12718e;
                            int i44 = iVar.f12715a;
                            int i45 = iVar.f12716b;
                            cVar10.f12665h = i44;
                            cVar10.f12663f = 0;
                            cVar10.f12666i = i45;
                            cVar10.f12664g = 0;
                            i20 = i38;
                            long j23 = aVar5.f12265b;
                            int i46 = (iVar.f12717c - i44) - i45;
                            int i47 = i28;
                            int i48 = i19 + 0 + 0;
                            int i49 = 0;
                            iQ = 0;
                            long j24 = j12;
                            int i50 = 0;
                            while (true) {
                                if (j24 >= j23 || i48 <= 0 || iQ == 1) {
                                    i21 = i35;
                                    i22 = i36;
                                    i23 = i37;
                                    z14 = z18;
                                    i24 = i46;
                                    aVar = aVar5;
                                    mVar2 = mVar4;
                                    cVar3 = cVar10;
                                    j14 = j17;
                                    i25 = i39;
                                    gVar4 = gVarB;
                                    linkedHashMap = linkedHashMap2;
                                    i26 = i18;
                                    z15 = true;
                                    break;
                                }
                                i2.g gVarI = fVar.i(j24);
                                l lVar = (l) a.m.y(gVar, gVarI, null, 5);
                                cVar10.D(lVar);
                                lVar.f12667j = j24;
                                lVar.f12660b = i44;
                                lVar.f12661c = i50;
                                a.m.J(cVar10.getControl(), gVar2, ((i2.a) gVarI).f12266c);
                                i21 = i35;
                                z14 = z18;
                                j14 = j17;
                                long j25 = j23;
                                i22 = i36;
                                i24 = i46;
                                i23 = i37;
                                i25 = i39;
                                linkedHashMap = linkedHashMap2;
                                int i51 = i44;
                                mVar2 = mVar4;
                                aVar = aVar5;
                                i26 = i18;
                                c cVar11 = cVar10;
                                gVar4 = gVarB;
                                z15 = true;
                                iQ = rb.a.Q(gVar, fVar, cVar, fVar2, gVar2, lVar, j24, i24, i48, i47);
                                int iA2 = lVar.a((byte) 1);
                                if (lVar.f12670m == null) {
                                    c cVar12 = cVar11;
                                    cVar12.E(lVar);
                                    cVar3 = cVar12;
                                    break;
                                }
                                if (dVar.j() != null) {
                                    dVar.j().a(lVar);
                                }
                                i50 += iA2;
                                int i52 = i49 + iA2;
                                i48 -= iA2;
                                long j26 = lVar.f12668k;
                                lVar.f12668k = j26;
                                int i53 = i47;
                                i47 = i53 & (~((((~i53) >>> 0) | 1) << 0));
                                gVar = gVar;
                                i39 = i25;
                                i37 = i23;
                                cVar10 = cVar11;
                                i49 = i52;
                                gVarB = gVar4;
                                i18 = i26;
                                i36 = i22;
                                i44 = i51;
                                z18 = z14;
                                aVar5 = aVar;
                                mVar4 = mVar2;
                                linkedHashMap2 = linkedHashMap;
                                j24 = j26;
                                j23 = j25;
                                j17 = j14;
                                i46 = i24;
                                i35 = i21;
                            }
                            if (j24 >= j23 || linkedHashMap.containsKey(Integer.valueOf(i20))) {
                                i27 = i24;
                            } else {
                                i27 = i24;
                                if (i27 > 0) {
                                    j15 = j24;
                                    linkedHashMap.put(Integer.valueOf(i20), new b(aVar, j15));
                                    this = this;
                                    this.f14334a = z15;
                                }
                                cVar3.f12668k = j15;
                                cVar3.d = i27;
                                cVar3.f12662e = i49;
                                oVar = this;
                                b10 = 0;
                                cVar4 = cVar3;
                                b11 = z15;
                            }
                            j15 = j24;
                            cVar3.f12668k = j15;
                            cVar3.d = i27;
                            cVar3.f12662e = i49;
                            oVar = this;
                            b10 = 0;
                            cVar4 = cVar3;
                            b11 = z15;
                        }
                        int iA3 = cVar4.a(b10);
                        int iA4 = cVar4.a(b11);
                        z20 = z20 && iA4 == 0;
                        int i54 = i23 + iA3;
                        int i55 = i25 + iA3;
                        int iMax2 = !cVar4.f14292q ? Math.max(i22, iA4) : i22;
                        if (cVar4.f14291p) {
                            oVar.f14339g.add(cVar4);
                        }
                        gVar = gVar;
                        iMax = Math.max(iMax, iA4);
                        i39 = i55;
                        i37 = i54;
                        i36 = iMax2;
                        j20 = cVar4.f12668k;
                        gVarB = gVar4;
                        i18 = i26;
                        cVar7 = cVar8;
                        j18 = j13;
                        i35 = i21;
                        j17 = j14;
                        mVar4 = mVar2;
                        i38 = i20 + 1;
                        z18 = z14;
                    }
                    j2.e eVar2 = mVar4.f12670m;
                    while (true) {
                        c cVar13 = (c) eVar2;
                        if (cVar13 == null) {
                            break;
                        }
                        if (!cVar13.f14292q && cVar13.a(z11 ? (byte) 1 : (byte) 0) < i36) {
                            cVar13.f12662e = (i36 - cVar13.f12663f) - cVar13.f12664g;
                            l3.a aVar6 = (l3.a) cVar13.f12659a;
                            if (aVar6 != null) {
                                int iB4 = ((i2.b) aVar6.f12266c).b((short) 12304, z11);
                                if (iB4 == Integer.MIN_VALUE) {
                                    iB4 = 0;
                                }
                                iVar.d = (byte) iB4;
                            }
                            oVar.d(cVar13);
                        }
                        eVar2 = cVar13.f12672o;
                    }
                    i13 = Integer.MIN_VALUE;
                    mVar4.f12668k = j18;
                    int i56 = z20 ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : i36;
                    mVar4.d = i39;
                    mVar4.f12662e = i56;
                    cVar2 = null;
                    oVar.d = null;
                    int iA5 = mVar4.a(z11 ? (byte) 1 : (byte) 0);
                    if ((iA5 == 0 || i19 - iA5 < 0) && !z19) {
                        mVar3 = (m) mVar4.f12671n;
                        if (mVar3 == null || !c(mVar3)) {
                            gVar3 = mVar4.f12659a;
                        } else {
                            this.f14335b = (short) (this.f14335b - (z11 ? 1 : 0));
                            gVar3 = mVar3.f12659a;
                        }
                        this.f14336c = (l3.c) gVar3;
                        this.b(gVarB);
                        aVar2 = pVar;
                        aVar2.E(mVar4);
                        i14 = i17;
                        i29 = i35;
                        i15 = 1;
                    } else {
                        if ((iQ == z11 && this.f14337e.size() > 0) || this.f14334a) {
                            this.f14336c = (l3.c) mVar4.f12659a;
                        }
                        int iMax3 = Math.max(i35, mVar4.a((byte) 0));
                        int i57 = i18 + iA5;
                        int i58 = i17 + iA5;
                        long j27 = mVar4.f12668k;
                        i31 = iQ;
                        i29 = iMax3;
                        aVar2 = pVar;
                        dVar2 = dVar2;
                        iVar2 = iVar2;
                        z19 = false;
                        cVar5 = null;
                        i32 = i57;
                        j16 = j19;
                        z18 = false;
                        mVar3 = mVar4;
                        i33 = i19;
                        z16 = false;
                        i30 = i58;
                        j17 = j27;
                    }
                }
            }
            this.e(mVar3, cVar2, z11);
            aVar2.f12668k = j17;
            aVar2.d = i29;
            aVar2.f12662e = i14;
            if (cVar.f12686a == 0) {
                l3.d dVar4 = dVar2;
                int iB5 = ((i2.b) dVar4.f12266c).b(DataFormatRecord.sid, z11);
                if (iB5 == i13) {
                    iB5 = 0;
                }
                byte b12 = (byte) iB5;
                int i59 = i10 - i29;
                if (b12 == z11 || b12 == 2) {
                    if (b12 == z11) {
                        i59 /= 2;
                    }
                    i16 = aVar2.f12660b + i59;
                } else {
                    int i60 = aVar2.f12660b - iVar2.f12715a;
                    int iB6 = ((i2.b) dVar4.f12266c).b(UnitsRecord.sid, z11);
                    if (iB6 == i13) {
                        iB6 = 0;
                    }
                    i16 = i60 + ((int) (iB6 * x1.a.f18672h));
                }
                aVar2.f12660b = i16;
            }
            this.d = mVar3;
            return i15;
        }
    }
}
