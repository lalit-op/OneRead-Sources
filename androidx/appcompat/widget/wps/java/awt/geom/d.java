package androidx.appcompat.widget.wps.java.awt.geom;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2585a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g[] f2586b = new g[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.appcompat.widget.wps.java.awt.geom.e[] f2587c = new androidx.appcompat.widget.wps.java.awt.geom.e[2];

    public class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            androidx.appcompat.widget.wps.java.awt.geom.f fVar = ((i) obj).f2598a;
            androidx.appcompat.widget.wps.java.awt.geom.f fVar2 = ((i) obj2).f2598a;
            double dV = fVar.v();
            double dV2 = fVar2.v();
            if (dV == dV2) {
                dV = fVar.r();
                dV2 = fVar2.r();
                if (dV == dV2) {
                    return 0;
                }
            }
            return dV < dV2 ? -1 : 1;
        }
    }

    public static abstract class b extends d {
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f2589f;

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int c(i iVar) {
            if (iVar.f2599b == 0) {
                this.d = !this.d;
            } else {
                this.f2588e = !this.f2588e;
            }
            boolean zG = g(this.d, this.f2588e);
            if (this.f2589f == zG) {
                return 0;
            }
            this.f2589f = zG;
            return zG ? 1 : -1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int e() {
            return this.f2589f ? 1 : -1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final void f() {
            this.d = false;
            this.f2588e = false;
            this.f2589f = false;
        }

        public abstract boolean g(boolean z10, boolean z11);
    }

    public static class c extends d {
        public boolean d;

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int c(i iVar) {
            boolean z10 = !this.d;
            this.d = z10;
            return z10 ? 1 : -1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int e() {
            return this.d ? 1 : -1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final void f() {
            this.d = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.wps.java.awt.geom.d$d, reason: collision with other inner class name */
    public static class C0018d extends d {
        public int d;

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int c(i iVar) {
            int i10 = this.d;
            int i11 = i10 == 0 ? 1 : 0;
            int i12 = i10 + iVar.f2598a.f2593a;
            this.d = i12;
            if (i12 == 0) {
                return -1;
            }
            return i11;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final int e() {
            return this.d == 0 ? -1 : 1;
        }

        @Override // androidx.appcompat.widget.wps.java.awt.geom.d
        public final void f() {
            this.d = 0;
        }
    }

    public static class e extends b {
        @Override // androidx.appcompat.widget.wps.java.awt.geom.d.b
        public final boolean g(boolean z10, boolean z11) {
            return z10 && !z11;
        }
    }

    public static class f extends b {
        @Override // androidx.appcompat.widget.wps.java.awt.geom.d.b
        public final boolean g(boolean z10, boolean z11) {
            return z10 != z11;
        }
    }

    public static void a(Vector vector, Vector vector2, int i10) {
        Enumeration enumerationElements = vector2.elements();
        while (enumerationElements.hasMoreElements()) {
            androidx.appcompat.widget.wps.java.awt.geom.f fVar = (androidx.appcompat.widget.wps.java.awt.geom.f) enumerationElements.nextElement();
            if (fVar.j() > 0) {
                vector.add(new i(fVar, i10));
            }
        }
    }

    public static void d(Vector vector, Vector vector2) {
        int size = vector2.size();
        if (size == 0) {
            return;
        }
        if ((size & 1) != 0) {
            throw new InternalError("Odd number of chains!");
        }
        androidx.appcompat.widget.wps.java.awt.geom.e[] eVarArr = new androidx.appcompat.widget.wps.java.awt.geom.e[size];
        vector2.toArray(eVarArr);
        for (int i10 = 1; i10 < size; i10 += 2) {
            g gVarB = eVarArr[i10 - 1].b(eVarArr[i10]);
            if (gVarB != null) {
                vector.add(gVarB);
            }
        }
        vector2.clear();
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0397  */
    /* JADX WARN: Code duplicated, block: B:200:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:254:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[LOOP:7: B:36:0x00ae->B:66:0x012d, LOOP_END] */
    public final Vector b(Vector vector, Vector vector2) {
        boolean z10;
        g[] gVarArr;
        androidx.appcompat.widget.wps.java.awt.geom.e[] eVarArr;
        i[] iVarArr;
        int i10;
        double[] dArr;
        Vector vector3;
        int i11;
        androidx.appcompat.widget.wps.java.awt.geom.e eVar;
        int i12;
        Vector vector4;
        androidx.appcompat.widget.wps.java.awt.geom.e eVar2;
        boolean z11;
        Vector vector5;
        int iC;
        double d;
        int i13;
        int i14;
        int i15;
        int i16;
        int iE;
        char c4;
        int i17;
        Vector vector6 = new Vector();
        int i18 = 0;
        a(vector6, vector, 0);
        a(vector6, vector2, 1);
        int size = vector6.size();
        if (size >= 2) {
            i[] iVarArr2 = (i[]) vector6.toArray(new i[size]);
            Arrays.sort(iVarArr2, f2585a);
            double[] dArr2 = new double[2];
            Vector vector7 = new Vector();
            Vector vector8 = new Vector();
            Vector vector9 = new Vector();
            d dVar = this;
            int i19 = 0;
            int i20 = 0;
            while (i19 < size) {
                double dV = dArr2[i18];
                int i21 = i20 - 1;
                int i22 = i21;
                while (i21 >= i19) {
                    i iVar = iVarArr2[i21];
                    if (iVar.f2598a.u() > dV) {
                        if (i22 > i21) {
                            iVarArr2[i22] = iVar;
                        }
                        i22--;
                    }
                    i21--;
                }
                i19 = i22 + 1;
                if (i19 >= i20) {
                    if (i20 >= size) {
                        break;
                    }
                    dV = iVarArr2[i20].f2598a.v();
                    if (dV > dArr2[i18]) {
                        d(vector7, vector8);
                    }
                    dArr2[i18] = dV;
                }
                while (i20 < size && iVarArr2[i20].f2598a.v() <= dV) {
                    i20++;
                }
                dArr2[1] = iVarArr2[i19].f2598a.u();
                if (i20 < size) {
                    double dV2 = iVarArr2[i20].f2598a.v();
                    if (dArr2[1] > dV2) {
                        dArr2[1] = dV2;
                    }
                }
                int i23 = i19;
                int i24 = 1;
                while (i23 < i20) {
                    i iVar2 = iVarArr2[i23];
                    iVar2.f2601e = i18;
                    int i25 = i23;
                    while (true) {
                        if (i25 <= i19) {
                            i15 = i24;
                            break;
                        }
                        int i26 = i25 - 1;
                        i iVar3 = iVarArr2[i26];
                        if (iVar3 == iVar2.f2602f) {
                            double d10 = dArr2[i18];
                            i16 = i24;
                            double d11 = iVar2.f2604h;
                            if (d10 < d11) {
                                if (dArr2[1] > d11) {
                                    dArr2[1] = d11;
                                }
                                iE = iVar2.f2603g;
                            }
                            c4 = 1;
                            if (dArr2[c4] <= dArr2[0]) {
                                throw new InternalError("backstepping to " + dArr2[1] + " from " + dArr2[0]);
                            }
                            if (iE >= 0) {
                                if (iE != 0) {
                                    i15 = i16;
                                    break;
                                }
                                i17 = iVar3.f2601e;
                                if (i17 == 0) {
                                    int i27 = i16;
                                    iVar3.f2601e = i27;
                                    i15 = i16 + 1;
                                    i17 = i27;
                                } else {
                                    i15 = i16;
                                }
                                iVar2.f2601e = i17;
                                break;
                            }
                            iVarArr2[i25] = iVar3;
                            i25 = i26;
                            i24 = i16;
                            i18 = 0;
                        } else {
                            i16 = i24;
                        }
                        if (iVar2 == iVar3.f2602f) {
                            double d12 = dArr2[0];
                            double d13 = iVar3.f2604h;
                            if (d12 < d13) {
                                if (dArr2[1] > d13) {
                                    dArr2[1] = d13;
                                }
                                iE = 0 - iVar3.f2603g;
                                c4 = 1;
                            }
                            if (dArr2[c4] <= dArr2[0]) {
                                throw new InternalError("backstepping to " + dArr2[1] + " from " + dArr2[0]);
                            }
                            if (iE >= 0) {
                                if (iE != 0) {
                                    i15 = i16;
                                    break;
                                    break;
                                }
                                i17 = iVar3.f2601e;
                                if (i17 == 0) {
                                    int i28 = i16;
                                    iVar3.f2601e = i28;
                                    i15 = i16 + 1;
                                    i17 = i28;
                                } else {
                                    i15 = i16;
                                }
                                iVar2.f2601e = i17;
                                break;
                                break;
                            }
                            iVarArr2[i25] = iVar3;
                            i25 = i26;
                            i24 = i16;
                            i18 = 0;
                        }
                        iE = iVar2.f2598a.e(iVar3.f2598a, dArr2);
                        iVar2.f2602f = iVar3;
                        c4 = 1;
                        iVar2.f2604h = dArr2[1];
                        iVar2.f2603g = iE;
                        if (dArr2[c4] <= dArr2[0]) {
                            throw new InternalError("backstepping to " + dArr2[1] + " from " + dArr2[0]);
                        }
                        if (iE >= 0) {
                            if (iE != 0) {
                                i15 = i16;
                                break;
                                break;
                            }
                            i17 = iVar3.f2601e;
                            if (i17 == 0) {
                                int i29 = i16;
                                iVar3.f2601e = i29;
                                i15 = i16 + 1;
                                i17 = i29;
                            } else {
                                i15 = i16;
                            }
                            iVar2.f2601e = i17;
                            break;
                            break;
                        }
                        iVarArr2[i25] = iVar3;
                        i25 = i26;
                        i24 = i16;
                        i18 = 0;
                    }
                    i24 = i15;
                    iVarArr2[i25] = iVar2;
                    i23++;
                    i18 = 0;
                }
                f();
                double d14 = dArr2[0];
                double d15 = dArr2[1];
                int i30 = i19;
                while (i30 < i20) {
                    i iVar4 = iVarArr2[i30];
                    int i31 = iVar4.f2601e;
                    if (i31 != 0) {
                        int i32 = i30;
                        int iE2 = e();
                        int i33 = iE2 == 1 ? -1 : 1;
                        i iVar5 = iVar4;
                        double d16 = d15;
                        i iVar6 = null;
                        while (true) {
                            dVar.c(iVar4);
                            if (iVar6 == null) {
                                vector5 = vector8;
                                i13 = i33;
                                if (iVar4.f2600c == i33 && iVar4.d >= d14) {
                                    iVar6 = iVar4;
                                }
                            } else {
                                i13 = i33;
                                vector5 = vector8;
                            }
                            double dU = iVar4.f2598a.u();
                            if (dU > d16) {
                                iVar5 = iVar4;
                                d16 = dU;
                            }
                            i14 = i32 + 1;
                            if (i14 >= i20) {
                                break;
                            }
                            iVar4 = iVarArr2[i14];
                            if (iVar4.f2601e != i31) {
                                break;
                            }
                            i32 = i14;
                            i33 = i13;
                            vector8 = vector5;
                        }
                        int i34 = i14 - 1;
                        if (e() == iE2) {
                            i13 = 0;
                        } else {
                            if (iVar6 == null) {
                                iVar6 = iVar5;
                            }
                            iVar4 = iVar6;
                        }
                        i30 = i34;
                        iC = i13;
                    } else {
                        vector5 = vector8;
                        iC = dVar.c(iVar4);
                    }
                    if (iC != 0) {
                        iVar4.d = d15;
                        iVar4.f2600c = iC;
                        d = d15;
                        vector9.add(new g(iVar4.f2598a, d14, d, iC));
                    } else {
                        d = d15;
                    }
                    i30++;
                    vector7 = vector7;
                    vector8 = vector5;
                    d15 = d;
                }
                Vector vector10 = vector7;
                Vector vector11 = vector8;
                double d17 = d15;
                if (e() != -1) {
                    System.out.println("Still inside at end of active edge list!");
                    System.out.println("num curves = " + (i20 - i19));
                    System.out.println("num links = " + vector9.size());
                    System.out.println("y top = " + dArr2[0]);
                    System.out.println(i20 < size ? "y top of next curve = " + iVarArr2[i20].f2598a.v() : "no more curves");
                    for (int i35 = i19; i35 < i20; i35++) {
                        i iVar7 = iVarArr2[i35];
                        System.out.println(iVar7);
                        int i36 = iVar7.f2601e;
                        if (i36 != 0) {
                            System.out.println("  was equal to " + i36 + "...");
                        }
                    }
                }
                int size2 = vector9.size();
                if (size2 == 0) {
                    gVarArr = f2586b;
                } else {
                    if ((size2 & 1) != 0) {
                        throw new InternalError("Odd number of new curves!");
                    }
                    gVarArr = new g[size2 + 2];
                    vector9.toArray(gVarArr);
                }
                int size3 = vector11.size();
                if (size3 == 0) {
                    eVarArr = f2587c;
                    vector8 = vector11;
                } else {
                    if ((size3 & 1) != 0) {
                        throw new InternalError("Odd number of chains!");
                    }
                    eVarArr = new androidx.appcompat.widget.wps.java.awt.geom.e[size3 + 2];
                    vector8 = vector11;
                    vector8.toArray(eVarArr);
                }
                vector8.clear();
                androidx.appcompat.widget.wps.java.awt.geom.e eVar3 = eVarArr[0];
                androidx.appcompat.widget.wps.java.awt.geom.e eVar4 = eVarArr[1];
                androidx.appcompat.widget.wps.java.awt.geom.e eVar5 = eVar3;
                g gVar = gVarArr[0];
                d dVar2 = dVar;
                androidx.appcompat.widget.wps.java.awt.geom.e eVar6 = eVar4;
                int i37 = 0;
                g gVar2 = gVarArr[1];
                int i38 = 0;
                while (true) {
                    if (eVar5 == null && gVar == null) {
                        break;
                    }
                    boolean z12 = gVar == null;
                    boolean z13 = eVar5 == null;
                    if (z12 || z13) {
                        iVarArr = iVarArr2;
                        i10 = size;
                        dArr = dArr2;
                        vector3 = vector9;
                        i11 = i19;
                        eVar = eVar6;
                        i12 = i20;
                    } else {
                        int i39 = i37 & 1;
                        boolean z14 = i39 == 0 && eVar5.a() == eVar6.a();
                        int i40 = i38 & 1;
                        iVarArr = iVarArr2;
                        if (i40 == 0) {
                            i10 = size;
                            dArr = dArr2;
                            vector3 = vector9;
                            i11 = i19;
                            z11 = gVar.f2594a.c(gVar.f2595b) == gVar2.f2594a.c(gVar2.f2595b);
                            if (!z14 || z11) {
                                eVar = eVar6;
                                i12 = i20;
                                z12 = z14;
                                z13 = z11;
                            } else {
                                double dA = eVar5.a();
                                double dC = gVar.f2594a.c(gVar.f2595b);
                                androidx.appcompat.widget.wps.java.awt.geom.e eVar7 = eVar6;
                                if (eVar7 == null || dA >= dC) {
                                    z12 = false;
                                } else {
                                    double dA2 = eVar7.a();
                                    if (i39 != 0 ? dA2 < dC : dA2 <= dC) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                if (gVar2 == null || dC >= dA) {
                                    i12 = i20;
                                } else {
                                    i12 = i20;
                                    double dC2 = gVar2.f2594a.c(gVar2.f2595b);
                                    boolean z15 = i40 != 0 ? (dC2 > dA ? 1 : (dC2 == dA ? 0 : -1)) < 0 : (dC2 > dA ? 1 : (dC2 == dA ? 0 : -1)) <= 0;
                                    z13 = z15;
                                    eVar = eVar7;
                                }
                                z13 = z15;
                                eVar = eVar7;
                            }
                        } else {
                            i10 = size;
                            dArr = dArr2;
                            vector3 = vector9;
                            i11 = i19;
                        }
                        if (z14) {
                            eVar = eVar6;
                            i12 = i20;
                            z12 = z14;
                            z13 = z11;
                        } else {
                            eVar = eVar6;
                            i12 = i20;
                            z12 = z14;
                            z13 = z11;
                        }
                    }
                    if (z12) {
                        g gVarB = eVar5.b(eVar);
                        vector4 = vector10;
                        if (gVarB != null) {
                            vector4.add(gVarB);
                        }
                        i37 += 2;
                        eVar5 = eVarArr[i37];
                        eVar2 = eVarArr[i37 + 1];
                    } else {
                        vector4 = vector10;
                        eVar2 = eVar;
                    }
                    if (z13) {
                        androidx.appcompat.widget.wps.java.awt.geom.e eVar8 = new androidx.appcompat.widget.wps.java.awt.geom.e(gVar, null);
                        androidx.appcompat.widget.wps.java.awt.geom.e eVar9 = new androidx.appcompat.widget.wps.java.awt.geom.e(gVar2, eVar8);
                        eVar8.f2592c = eVar9;
                        vector8.add(eVar8);
                        vector8.add(eVar9);
                        i38 += 2;
                        gVar = gVarArr[i38];
                        gVar2 = gVarArr[i38 + 1];
                    }
                    if (!z12 && !z13) {
                        if (eVar5.d == 1) {
                            eVar5.f2591b.f2597e = gVar;
                            eVar5.f2591b = gVar;
                        } else {
                            gVar.f2597e = eVar5.f2590a;
                            eVar5.f2590a = gVar;
                        }
                        vector8.add(eVar5);
                        i37++;
                        i38++;
                        eVar5 = eVar2;
                        eVar2 = eVarArr[i37 + 1];
                        gVar = gVar2;
                        gVar2 = gVarArr[i38 + 1];
                    }
                    dVar2 = this;
                    vector10 = vector4;
                    i20 = i12;
                    size = i10;
                    dArr2 = dArr;
                    vector9 = vector3;
                    i19 = i11;
                    eVar6 = eVar2;
                    iVarArr2 = iVarArr;
                }
                if ((vector8.size() & 1) != 0) {
                    System.out.println("Odd number of chains!");
                }
                vector9.clear();
                dArr2[0] = d17;
                dVar = dVar2;
                vector7 = vector10;
                i18 = 0;
            }
            Vector vector12 = vector7;
            d(vector12, vector8);
            vector6 = new Vector();
            Enumeration enumerationElements = vector12.elements();
            while (enumerationElements.hasMoreElements()) {
                g gVar3 = (g) enumerationElements.nextElement();
                androidx.appcompat.widget.wps.java.awt.geom.f mVar = new m(gVar3.f2594a.c(gVar3.f2595b), gVar3.f2595b);
                while (true) {
                    vector6.add(mVar);
                    g gVar4 = gVar3;
                    while (true) {
                        gVar4 = gVar4.f2597e;
                        if (gVar4 != null) {
                            double d18 = gVar4.f2595b;
                            double d19 = gVar4.f2596c;
                            androidx.appcompat.widget.wps.java.awt.geom.f fVar = gVar3.f2594a;
                            androidx.appcompat.widget.wps.java.awt.geom.f fVar2 = gVar4.f2594a;
                            if (fVar != fVar2 || gVar3.d != gVar4.d || gVar3.f2596c < d18 || gVar3.f2595b > d19) {
                                z10 = false;
                            } else {
                                if (d18 < fVar2.v() || d19 > fVar2.u()) {
                                    throw new InternalError("bad curvelink [" + d18 + "=>" + d19 + "] for " + fVar2);
                                }
                                gVar3.f2595b = Math.min(gVar3.f2595b, d18);
                                gVar3.f2596c = Math.max(gVar3.f2596c, d19);
                                z10 = true;
                            }
                            if (!z10) {
                                mVar = gVar3.a();
                                gVar3 = gVar4;
                            }
                        }
                    }
                }
                vector6.add(gVar3.a());
            }
        }
        return vector6;
    }

    public abstract int c(i iVar);

    public abstract int e();

    public abstract void f();
}
