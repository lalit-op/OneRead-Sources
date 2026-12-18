package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends x3.b {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3211j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f3212k0 = true;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3213l0 = 0;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void d(androidx.constraintlayout.solver.c cVar) {
        boolean z10;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        int i10;
        int i11;
        ConstraintAnchor[] constraintAnchorArr = this.G;
        ConstraintAnchor constraintAnchor2 = this.f3206y;
        constraintAnchorArr[0] = constraintAnchor2;
        int i12 = 2;
        ConstraintAnchor constraintAnchor3 = this.f3207z;
        constraintAnchorArr[2] = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = this.A;
        constraintAnchorArr[1] = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = this.B;
        constraintAnchorArr[3] = constraintAnchor5;
        for (ConstraintAnchor constraintAnchor6 : constraintAnchorArr) {
            constraintAnchor6.f3176g = cVar.k(constraintAnchor6);
        }
        int i13 = this.f3211j0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor7 = constraintAnchorArr[i13];
        int i14 = 0;
        while (true) {
            if (i14 >= this.f18702i0) {
                z10 = false;
                break;
            }
            ConstraintWidget constraintWidget = this.f18701h0[i14];
            if ((this.f3212k0 || constraintWidget.e()) && ((((i11 = this.f3211j0) == 0 || i11 == 1) && constraintWidget.J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3206y.d != null && constraintWidget.A.d != null) || ((i11 == 2 || i11 == 3) && constraintWidget.J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3207z.d != null && constraintWidget.B.d != null))) {
                z10 = true;
                break;
            }
            i14++;
        }
        boolean z11 = constraintAnchor2.e() || constraintAnchor4.e();
        boolean z12 = constraintAnchor3.e() || constraintAnchor5.e();
        int i15 = !(!z10 && (((i10 = this.f3211j0) == 0 && z11) || ((i10 == 2 && z12) || ((i10 == 1 && z11) || (i10 == 3 && z12))))) ? 4 : 5;
        int i16 = 0;
        while (i16 < this.f18702i0) {
            ConstraintWidget constraintWidget2 = this.f18701h0[i16];
            if (this.f3212k0 || constraintWidget2.e()) {
                SolverVariable solverVariableK = cVar.k(constraintWidget2.G[this.f3211j0]);
                int i17 = this.f3211j0;
                ConstraintAnchor constraintAnchor8 = constraintWidget2.G[i17];
                constraintAnchor8.f3176g = solverVariableK;
                ConstraintAnchor constraintAnchor9 = constraintAnchor8.d;
                int i18 = (constraintAnchor9 == null || constraintAnchor9.f3172b != this) ? 0 : constraintAnchor8.f3174e + 0;
                if (i17 == 0 || i17 == i12) {
                    SolverVariable solverVariable2 = constraintAnchor7.f3176g;
                    int i19 = this.f3213l0 - i18;
                    androidx.constraintlayout.solver.b bVarL = cVar.l();
                    SolverVariable solverVariableM = cVar.m();
                    solverVariableM.d = 0;
                    bVarL.d(solverVariable2, solverVariableK, solverVariableM, i19);
                    cVar.c(bVarL);
                } else {
                    SolverVariable solverVariable3 = constraintAnchor7.f3176g;
                    int i20 = this.f3213l0 + i18;
                    androidx.constraintlayout.solver.b bVarL2 = cVar.l();
                    SolverVariable solverVariableM2 = cVar.m();
                    solverVariableM2.d = 0;
                    bVarL2.c(solverVariable3, solverVariableK, solverVariableM2, i20);
                    cVar.c(bVarL2);
                }
                cVar.e(constraintAnchor7.f3176g, solverVariableK, this.f3213l0 + i18, i15);
            }
            i16++;
            i12 = 2;
        }
        int i21 = this.f3211j0;
        if (i21 == 0) {
            cVar.e(constraintAnchor4.f3176g, constraintAnchor2.f3176g, 0, 8);
            cVar.e(constraintAnchor2.f3176g, this.K.A.f3176g, 0, 4);
            solverVariable = constraintAnchor2.f3176g;
            constraintAnchor = this.K.f3206y;
        } else if (i21 == 1) {
            cVar.e(constraintAnchor2.f3176g, constraintAnchor4.f3176g, 0, 8);
            cVar.e(constraintAnchor2.f3176g, this.K.f3206y.f3176g, 0, 4);
            solverVariable = constraintAnchor2.f3176g;
            constraintAnchor = this.K.A;
        } else if (i21 == 2) {
            cVar.e(constraintAnchor5.f3176g, constraintAnchor3.f3176g, 0, 8);
            cVar.e(constraintAnchor3.f3176g, this.K.B.f3176g, 0, 4);
            solverVariable = constraintAnchor3.f3176g;
            constraintAnchor = this.K.f3207z;
        } else {
            if (i21 != 3) {
                return;
            }
            cVar.e(constraintAnchor3.f3176g, constraintAnchor5.f3176g, 0, 8);
            cVar.e(constraintAnchor3.f3176g, this.K.f3207z.f3176g, 0, 4);
            solverVariable = constraintAnchor3.f3176g;
            constraintAnchor = this.K.B;
        }
        cVar.e(solverVariable, constraintAnchor.f3176g, 0, 0);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean e() {
        return true;
    }

    @Override // x3.b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void i(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.i(constraintWidget, map);
        a aVar = (a) constraintWidget;
        this.f3211j0 = aVar.f3211j0;
        this.f3212k0 = aVar.f3212k0;
        this.f3213l0 = aVar.f3213l0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final String toString() {
        String strE = alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("[Barrier] "), this.Y, " {");
        for (int i10 = 0; i10 < this.f18702i0; i10++) {
            ConstraintWidget constraintWidget = this.f18701h0[i10];
            if (i10 > 0) {
                strE = androidx.appcompat.widget.wps.fc.codec.a.h(strE, ", ");
            }
            StringBuilder sbH = a.a.h(strE);
            sbH.append(constraintWidget.Y);
            strE = sbH.toString();
        }
        return androidx.appcompat.widget.wps.fc.codec.a.h(strE, "}");
    }
}
