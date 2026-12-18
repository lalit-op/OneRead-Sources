package androidx.constraintlayout.solver;

import java.util.ArrayList;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public class b implements c.a {
    public a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SolverVariable f3136a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3137b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<SolverVariable> f3138c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3139e = false;

    public interface a {
        int a();

        SolverVariable b(int i10);

        void c();

        void clear();

        float d(int i10);

        void e(SolverVariable solverVariable, float f10, boolean z10);

        float f(SolverVariable solverVariable);

        boolean g(SolverVariable solverVariable);

        float h(b bVar, boolean z10);

        void i(SolverVariable solverVariable, float f10);

        float j(SolverVariable solverVariable, boolean z10);

        void k(float f10);
    }

    public b() {
    }

    public b(g gVar) {
        this.d = new androidx.constraintlayout.solver.a(this, gVar);
    }

    @Override // androidx.constraintlayout.solver.c.a
    public SolverVariable a(boolean[] zArr) {
        return e(zArr, null);
    }

    public final void b(c cVar, int i10) {
        this.d.i(cVar.j(i10), 1.0f);
        this.d.i(cVar.j(i10), -1.0f);
    }

    public final void c(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f3137b = i10;
        }
        if (z10) {
            this.d.i(solverVariable, 1.0f);
            this.d.i(solverVariable2, -1.0f);
            this.d.i(solverVariable3, -1.0f);
        } else {
            this.d.i(solverVariable, -1.0f);
            this.d.i(solverVariable2, 1.0f);
            this.d.i(solverVariable3, 1.0f);
        }
    }

    public final void d(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f3137b = i10;
        }
        if (z10) {
            this.d.i(solverVariable, 1.0f);
            this.d.i(solverVariable2, -1.0f);
            this.d.i(solverVariable3, 1.0f);
        } else {
            this.d.i(solverVariable, -1.0f);
            this.d.i(solverVariable2, 1.0f);
            this.d.i(solverVariable3, -1.0f);
        }
    }

    public final SolverVariable e(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iA = this.d.a();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iA; i10++) {
            float fD = this.d.d(i10);
            if (fD < 0.0f) {
                SolverVariable solverVariableB = this.d.b(i10);
                if ((zArr == null || !zArr[solverVariableB.f3116b]) && solverVariableB != solverVariable && (((type = solverVariableB.f3122i) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fD < f10)) {
                    f10 = fD;
                    solverVariable2 = solverVariableB;
                }
            }
        }
        return solverVariable2;
    }

    public final void f(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f3136a;
        if (solverVariable2 != null) {
            this.d.i(solverVariable2, -1.0f);
            this.f3136a = null;
        }
        float fJ = this.d.j(solverVariable, true) * (-1.0f);
        this.f3136a = solverVariable;
        if (fJ == 1.0f) {
            return;
        }
        this.f3137b /= fJ;
        this.d.k(fJ);
    }

    public final void g() {
        this.f3136a = null;
        this.d.clear();
        this.f3137b = 0.0f;
        this.f3139e = false;
    }

    public final void h(SolverVariable solverVariable, boolean z10) {
        if (solverVariable.f3119f) {
            float f10 = this.d.f(solverVariable);
            this.f3137b = (solverVariable.f3118e * f10) + this.f3137b;
            this.d.j(solverVariable, z10);
            if (z10) {
                solverVariable.b(this);
            }
        }
    }

    public void i(b bVar, boolean z10) {
        float fH = this.d.h(bVar, z10);
        this.f3137b = (bVar.f3137b * fH) + this.f3137b;
        if (z10) {
            bVar.f3136a.b(this);
        }
    }

    public String toString() {
        boolean z10;
        StringBuilder sbH;
        String str;
        StringBuilder sb2;
        String strH = androidx.appcompat.widget.wps.fc.codec.a.h(this.f3136a == null ? "0" : "" + this.f3136a, " = ");
        if (this.f3137b != 0.0f) {
            StringBuilder sbH2 = a.a.h(strH);
            sbH2.append(this.f3137b);
            strH = sbH2.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iA = this.d.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = this.d.b(i10);
            if (solverVariableB != null) {
                float fD = this.d.d(i10);
                if (fD != 0.0f) {
                    String string = solverVariableB.toString();
                    if (z10) {
                        sbH = a.a.h(strH);
                        if (fD > 0.0f) {
                            sbH.append(" + ");
                            strH = sbH.toString();
                        } else {
                            str = " - ";
                            sbH.append(str);
                            strH = sbH.toString();
                            fD *= -1.0f;
                        }
                    } else if (fD < 0.0f) {
                        sbH = a.a.h(strH);
                        str = "- ";
                        sbH.append(str);
                        strH = sbH.toString();
                        fD *= -1.0f;
                    }
                    if (fD == 1.0f) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(strH);
                        sb2.append(fD);
                        strH = " ";
                    }
                    strH = alldocumentreader.office.viewer.filereader.utils.d.e(sb2, strH, string);
                    z10 = true;
                }
            }
        }
        return !z10 ? androidx.appcompat.widget.wps.fc.codec.a.h(strH, "0.0") : strH;
    }
}
