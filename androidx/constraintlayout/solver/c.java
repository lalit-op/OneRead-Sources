package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;
import java.util.Arrays;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f3140o = 1000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f3141p = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f3143b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.constraintlayout.solver.b[] f3145e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f3151k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.constraintlayout.solver.b f3154n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3142a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3144c = 32;
    public int d = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3146f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f3147g = new boolean[32];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3148h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3149i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3150j = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SolverVariable[] f3152l = new SolverVariable[f3140o];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3153m = 0;

    public interface a {
        SolverVariable a(boolean[] zArr);
    }

    public class b extends androidx.constraintlayout.solver.b {
        public b(g gVar) {
            this.d = new e(this, gVar);
        }
    }

    public c() {
        this.f3145e = null;
        this.f3145e = new androidx.constraintlayout.solver.b[32];
        q();
        g gVar = new g(1);
        this.f3151k = gVar;
        this.f3143b = new d(gVar);
        this.f3154n = f3141p ? new b(gVar) : new androidx.constraintlayout.solver.b(gVar);
    }

    public static int n(ConstraintAnchor constraintAnchor) {
        SolverVariable solverVariable = constraintAnchor.f3176g;
        if (solverVariable != null) {
            return (int) (solverVariable.f3118e + 0.5f);
        }
        return 0;
    }

    public final SolverVariable a(SolverVariable.Type type) {
        SolverVariable solverVariable = (SolverVariable) ((w3.a) this.f3151k.f17523c).a();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type);
        } else {
            solverVariable.c();
        }
        solverVariable.f3122i = type;
        int i10 = this.f3153m;
        int i11 = f3140o;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f3140o = i12;
            this.f3152l = (SolverVariable[]) Arrays.copyOf(this.f3152l, i12);
        }
        SolverVariable[] solverVariableArr = this.f3152l;
        int i13 = this.f3153m;
        this.f3153m = i13 + 1;
        solverVariableArr[i13] = solverVariable;
        return solverVariable;
    }

    public final void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        int i13;
        float f11;
        androidx.constraintlayout.solver.b bVarL = l();
        if (solverVariable2 == solverVariable3) {
            bVarL.d.i(solverVariable, 1.0f);
            bVarL.d.i(solverVariable4, 1.0f);
            bVarL.d.i(solverVariable2, -2.0f);
        } else if (f10 == 0.5f) {
            bVarL.d.i(solverVariable, 1.0f);
            bVarL.d.i(solverVariable2, -1.0f);
            bVarL.d.i(solverVariable3, -1.0f);
            bVarL.d.i(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                i13 = (-i10) + i11;
                f11 = i13;
                bVarL.f3137b = f11;
            }
        } else if (f10 <= 0.0f) {
            bVarL.d.i(solverVariable, -1.0f);
            bVarL.d.i(solverVariable2, 1.0f);
            f11 = i10;
            bVarL.f3137b = f11;
        } else if (f10 >= 1.0f) {
            bVarL.d.i(solverVariable4, -1.0f);
            bVarL.d.i(solverVariable3, 1.0f);
            i13 = -i11;
            f11 = i13;
            bVarL.f3137b = f11;
        } else {
            float f12 = 1.0f - f10;
            bVarL.d.i(solverVariable, f12 * 1.0f);
            bVarL.d.i(solverVariable2, f12 * (-1.0f));
            bVarL.d.i(solverVariable3, (-1.0f) * f10);
            bVarL.d.i(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                bVarL.f3137b = (i11 * f10) + ((-i10) * f12);
            }
        }
        if (i12 != 8) {
            bVarL.b(this, i12);
        }
        c(bVarL);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    public final void c(androidx.constraintlayout.solver.b bVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        SolverVariable solverVariableE;
        ArrayList<SolverVariable> arrayList;
        boolean z13 = true;
        if (this.f3149i + 1 >= this.f3150j || this.f3148h + 1 >= this.d) {
            o();
        }
        if (bVar.f3139e) {
            z10 = false;
        } else {
            if (this.f3145e.length != 0) {
                boolean z14 = false;
                while (!z14) {
                    int iA = bVar.d.a();
                    int i10 = 0;
                    while (true) {
                        arrayList = bVar.f3138c;
                        if (i10 >= iA) {
                            break;
                        }
                        SolverVariable solverVariableB = bVar.d.b(i10);
                        if (solverVariableB.f3117c != -1 || solverVariableB.f3119f) {
                            arrayList.add(solverVariableB);
                        }
                        i10++;
                    }
                    if (arrayList.size() > 0) {
                        for (SolverVariable solverVariable : arrayList) {
                            if (solverVariable.f3119f) {
                                bVar.h(solverVariable, true);
                            } else {
                                bVar.i(this.f3145e[solverVariable.f3117c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z14 = true;
                    }
                }
            }
            if (bVar.f3136a == null && bVar.f3137b == 0.0f && bVar.d.a() == 0) {
                return;
            }
            float f10 = bVar.f3137b;
            if (f10 < 0.0f) {
                bVar.f3137b = f10 * (-1.0f);
                bVar.d.c();
            }
            int iA2 = bVar.d.a();
            SolverVariable solverVariable2 = null;
            SolverVariable solverVariable3 = null;
            float f11 = 0.0f;
            boolean z15 = false;
            float f12 = 0.0f;
            boolean z16 = false;
            for (int i11 = 0; i11 < iA2; i11++) {
                float fD = bVar.d.d(i11);
                SolverVariable solverVariableB2 = bVar.d.b(i11);
                if (solverVariableB2.f3122i == SolverVariable.Type.UNRESTRICTED) {
                    if (solverVariable2 == null) {
                        if (solverVariableB2.f3125l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        solverVariable2 = solverVariableB2;
                        f11 = fD;
                    } else if (f11 > fD) {
                        if (solverVariableB2.f3125l <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        solverVariable2 = solverVariableB2;
                        f11 = fD;
                    } else if (!z15) {
                        if (solverVariableB2.f3125l <= 1) {
                            solverVariable2 = solverVariableB2;
                            f11 = fD;
                            z15 = true;
                        }
                    }
                } else if (solverVariable2 == null && fD < 0.0f) {
                    if (solverVariable3 == null) {
                        if (solverVariableB2.f3125l <= 1) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        solverVariable3 = solverVariableB2;
                        f12 = fD;
                    } else if (f12 > fD) {
                        if (solverVariableB2.f3125l <= 1) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        solverVariable3 = solverVariableB2;
                        f12 = fD;
                    } else if (!z16) {
                        if (solverVariableB2.f3125l <= 1) {
                            solverVariable3 = solverVariableB2;
                            f12 = fD;
                            z16 = true;
                        }
                    }
                }
            }
            if (solverVariable2 == null) {
                solverVariable2 = solverVariable3;
            }
            if (solverVariable2 == null) {
                z11 = true;
            } else {
                bVar.f(solverVariable2);
                z11 = false;
            }
            if (bVar.d.a() == 0) {
                bVar.f3139e = true;
            }
            if (z11) {
                if (this.f3148h + 1 >= this.d) {
                    o();
                }
                SolverVariable solverVariableA = a(SolverVariable.Type.SLACK);
                int i12 = this.f3142a + 1;
                this.f3142a = i12;
                this.f3148h++;
                solverVariableA.f3116b = i12;
                ((SolverVariable[]) this.f3151k.d)[i12] = solverVariableA;
                bVar.f3136a = solverVariableA;
                i(bVar);
                androidx.constraintlayout.solver.b bVar2 = this.f3154n;
                bVar2.getClass();
                bVar2.f3136a = null;
                bVar2.d.clear();
                for (int i13 = 0; i13 < bVar.d.a(); i13++) {
                    bVar2.d.e(bVar.d.b(i13), bVar.d.d(i13), true);
                }
                p(this.f3154n);
                if (solverVariableA.f3117c == -1) {
                    if (bVar.f3136a == solverVariableA && (solverVariableE = bVar.e(null, solverVariableA)) != null) {
                        bVar.f(solverVariableE);
                    }
                    if (!bVar.f3139e) {
                        bVar.f3136a.d(bVar);
                    }
                    this.f3149i--;
                }
                z12 = true;
            } else {
                z12 = false;
            }
            SolverVariable solverVariable4 = bVar.f3136a;
            if (solverVariable4 == null || (solverVariable4.f3122i != SolverVariable.Type.UNRESTRICTED && bVar.f3137b < 0.0f)) {
                z13 = false;
            }
            if (!z13) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        i(bVar);
    }

    public final void d(SolverVariable solverVariable, int i10) {
        androidx.constraintlayout.solver.b bVarL;
        androidx.constraintlayout.solver.b.a aVar;
        float f10;
        int i11 = solverVariable.f3117c;
        if (i11 == -1) {
            solverVariable.f3118e = i10;
            solverVariable.f3119f = true;
            int i12 = solverVariable.f3124k;
            for (int i13 = 0; i13 < i12; i13++) {
                solverVariable.f3123j[i13].h(solverVariable, false);
            }
            solverVariable.f3124k = 0;
            return;
        }
        if (i11 != -1) {
            androidx.constraintlayout.solver.b bVar = this.f3145e[i11];
            if (!bVar.f3139e) {
                if (bVar.d.a() == 0) {
                    bVar.f3139e = true;
                } else {
                    bVarL = l();
                    if (i10 < 0) {
                        bVarL.f3137b = i10 * (-1);
                        aVar = bVarL.d;
                        f10 = 1.0f;
                    } else {
                        bVarL.f3137b = i10;
                        aVar = bVarL.d;
                        f10 = -1.0f;
                    }
                    aVar.i(solverVariable, f10);
                }
            }
            bVar.f3137b = i10;
            return;
        }
        bVarL = l();
        bVarL.f3136a = solverVariable;
        float f11 = i10;
        solverVariable.f3118e = f11;
        bVarL.f3137b = f11;
        bVarL.f3139e = true;
        c(bVarL);
    }

    public final void e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        boolean z10 = true;
        boolean z11 = false;
        if (i11 == 8 && solverVariable2.f3119f && solverVariable.f3117c == -1) {
            solverVariable.f3118e = solverVariable2.f3118e + i10;
            solverVariable.f3119f = true;
            int i12 = solverVariable.f3124k;
            for (int i13 = 0; i13 < i12; i13++) {
                solverVariable.f3123j[i13].h(solverVariable, false);
            }
            solverVariable.f3124k = 0;
            return;
        }
        androidx.constraintlayout.solver.b bVarL = l();
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
            } else {
                z10 = false;
            }
            bVarL.f3137b = i10;
            z11 = z10;
        }
        if (z11) {
            bVarL.d.i(solverVariable, 1.0f);
            bVarL.d.i(solverVariable2, -1.0f);
        } else {
            bVarL.d.i(solverVariable, -1.0f);
            bVarL.d.i(solverVariable2, 1.0f);
        }
        if (i11 != 8) {
            bVarL.b(this, i11);
        }
        c(bVarL);
    }

    public final void f(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.solver.b bVarL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.d = 0;
        bVarL.c(solverVariable, solverVariable2, solverVariableM, i10);
        if (i11 != 8) {
            bVarL.d.i(j(i11), (int) (bVarL.d.f(solverVariableM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.solver.b bVarL = l();
        SolverVariable solverVariableM = m();
        solverVariableM.d = 0;
        bVarL.d(solverVariable, solverVariable2, solverVariableM, i10);
        if (i11 != 8) {
            bVarL.d.i(j(i11), (int) (bVarL.d.f(solverVariableM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        androidx.constraintlayout.solver.b bVarL = l();
        bVarL.d.i(solverVariable, -1.0f);
        bVarL.d.i(solverVariable2, 1.0f);
        bVarL.d.i(solverVariable3, f10);
        bVarL.d.i(solverVariable4, -f10);
        c(bVarL);
    }

    public final void i(androidx.constraintlayout.solver.b bVar) {
        androidx.constraintlayout.solver.b bVar2;
        Object obj;
        boolean z10 = f3141p;
        g gVar = this.f3151k;
        if (z10) {
            bVar2 = this.f3145e[this.f3149i];
            if (bVar2 != null) {
                obj = gVar.f17521a;
                ((w3.a) obj).c(bVar2);
            }
        } else {
            bVar2 = this.f3145e[this.f3149i];
            if (bVar2 != null) {
                obj = gVar.f17522b;
                ((w3.a) obj).c(bVar2);
            }
        }
        androidx.constraintlayout.solver.b[] bVarArr = this.f3145e;
        int i10 = this.f3149i;
        bVarArr[i10] = bVar;
        SolverVariable solverVariable = bVar.f3136a;
        solverVariable.f3117c = i10;
        this.f3149i = i10 + 1;
        solverVariable.d(bVar);
    }

    public final SolverVariable j(int i10) {
        if (this.f3148h + 1 >= this.d) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.ERROR);
        int i11 = this.f3142a + 1;
        this.f3142a = i11;
        this.f3148h++;
        solverVariableA.f3116b = i11;
        solverVariableA.d = i10;
        ((SolverVariable[]) this.f3151k.d)[i11] = solverVariableA;
        d dVar = this.f3143b;
        dVar.f3158i.f3159a = solverVariableA;
        float[] fArr = solverVariableA.f3121h;
        Arrays.fill(fArr, 0.0f);
        fArr[solverVariableA.d] = 1.0f;
        dVar.j(solverVariableA);
        return solverVariableA;
    }

    public final SolverVariable k(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f3148h + 1 >= this.d) {
            o();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.f3176g;
            if (solverVariable == null) {
                constraintAnchor.i();
                solverVariable = constraintAnchor.f3176g;
            }
            int i10 = solverVariable.f3116b;
            g gVar = this.f3151k;
            if (i10 == -1 || i10 > this.f3142a || ((SolverVariable[]) gVar.d)[i10] == null) {
                if (i10 != -1) {
                    solverVariable.c();
                }
                int i11 = this.f3142a + 1;
                this.f3142a = i11;
                this.f3148h++;
                solverVariable.f3116b = i11;
                solverVariable.f3122i = SolverVariable.Type.UNRESTRICTED;
                ((SolverVariable[]) gVar.d)[i11] = solverVariable;
            }
        }
        return solverVariable;
    }

    public final androidx.constraintlayout.solver.b l() {
        androidx.constraintlayout.solver.b bVar;
        boolean z10 = f3141p;
        g gVar = this.f3151k;
        if (z10) {
            bVar = (androidx.constraintlayout.solver.b) ((w3.a) gVar.f17521a).a();
            if (bVar == null) {
                return new b(gVar);
            }
        } else {
            bVar = (androidx.constraintlayout.solver.b) ((w3.a) gVar.f17522b).a();
            if (bVar == null) {
                return new androidx.constraintlayout.solver.b(gVar);
            }
        }
        bVar.g();
        return bVar;
    }

    public final SolverVariable m() {
        if (this.f3148h + 1 >= this.d) {
            o();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK);
        int i10 = this.f3142a + 1;
        this.f3142a = i10;
        this.f3148h++;
        solverVariableA.f3116b = i10;
        ((SolverVariable[]) this.f3151k.d)[i10] = solverVariableA;
        return solverVariableA;
    }

    public final void o() {
        int i10 = this.f3144c * 2;
        this.f3144c = i10;
        this.f3145e = (androidx.constraintlayout.solver.b[]) Arrays.copyOf(this.f3145e, i10);
        g gVar = this.f3151k;
        gVar.d = (SolverVariable[]) Arrays.copyOf((SolverVariable[]) gVar.d, this.f3144c);
        int i11 = this.f3144c;
        this.f3147g = new boolean[i11];
        this.d = i11;
        this.f3150j = i11;
    }

    public final void p(androidx.constraintlayout.solver.b bVar) {
        for (int i10 = 0; i10 < this.f3148h; i10++) {
            this.f3147g[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f3148h * 2) {
                return;
            }
            SolverVariable solverVariable = bVar.f3136a;
            if (solverVariable != null) {
                this.f3147g[solverVariable.f3116b] = true;
            }
            SolverVariable solverVariableA = bVar.a(this.f3147g);
            if (solverVariableA != null) {
                boolean[] zArr = this.f3147g;
                int i12 = solverVariableA.f3116b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (solverVariableA != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f3149i; i14++) {
                    androidx.constraintlayout.solver.b bVar2 = this.f3145e[i14];
                    if (bVar2.f3136a.f3122i != SolverVariable.Type.UNRESTRICTED && !bVar2.f3139e && bVar2.d.g(solverVariableA)) {
                        float f11 = bVar2.d.f(solverVariableA);
                        if (f11 < 0.0f) {
                            float f12 = (-bVar2.f3137b) / f11;
                            if (f12 < f10) {
                                i13 = i14;
                                f10 = f12;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    androidx.constraintlayout.solver.b bVar3 = this.f3145e[i13];
                    bVar3.f3136a.f3117c = -1;
                    bVar3.f(solverVariableA);
                    SolverVariable solverVariable2 = bVar3.f3136a;
                    solverVariable2.f3117c = i13;
                    solverVariable2.d(bVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void q() {
        boolean z10 = f3141p;
        g gVar = this.f3151k;
        int i10 = 0;
        if (z10) {
            while (true) {
                androidx.constraintlayout.solver.b[] bVarArr = this.f3145e;
                if (i10 >= bVarArr.length) {
                    return;
                }
                androidx.constraintlayout.solver.b bVar = bVarArr[i10];
                if (bVar != null) {
                    ((w3.a) gVar.f17521a).c(bVar);
                }
                this.f3145e[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                androidx.constraintlayout.solver.b[] bVarArr2 = this.f3145e;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                androidx.constraintlayout.solver.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    ((w3.a) gVar.f17522b).c(bVar2);
                }
                this.f3145e[i10] = null;
                i10++;
            }
        }
    }

    public final void r() {
        g gVar;
        int i10 = 0;
        while (true) {
            gVar = this.f3151k;
            SolverVariable[] solverVariableArr = (SolverVariable[]) gVar.d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.c();
            }
            i10++;
        }
        w3.a aVar = (w3.a) gVar.f17523c;
        SolverVariable[] solverVariableArr2 = this.f3152l;
        int length = this.f3153m;
        aVar.getClass();
        if (length > solverVariableArr2.length) {
            length = solverVariableArr2.length;
        }
        for (int i11 = 0; i11 < length; i11++) {
            SolverVariable solverVariable2 = solverVariableArr2[i11];
            int i12 = aVar.f17495b;
            Object[] objArr = (Object[]) aVar.f17496c;
            if (i12 < objArr.length) {
                objArr[i12] = solverVariable2;
                aVar.f17495b = i12 + 1;
            }
        }
        this.f3153m = 0;
        Arrays.fill((SolverVariable[]) gVar.d, (Object) null);
        this.f3142a = 0;
        d dVar = this.f3143b;
        dVar.f3157h = 0;
        dVar.f3137b = 0.0f;
        this.f3148h = 1;
        for (int i13 = 0; i13 < this.f3149i; i13++) {
            this.f3145e[i13].getClass();
        }
        q();
        this.f3149i = 0;
        this.f3154n = f3141p ? new b(gVar) : new androidx.constraintlayout.solver.b(gVar);
    }
}
