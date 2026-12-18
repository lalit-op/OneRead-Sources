package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ConstraintWidget {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f3292h0 = -1.0f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f3293i0 = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3294j0 = -1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ConstraintAnchor f3295k0 = this.f3207z;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f3296l0 = 0;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3297a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f3297a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3297a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3297a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3297a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3297a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3297a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3297a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3297a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3297a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.H.clear();
        this.H.add(this.f3295k0);
        int length = this.G.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.G[i10] = this.f3295k0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void D(androidx.constraintlayout.solver.c cVar) {
        if (this.K == null) {
            return;
        }
        ConstraintAnchor constraintAnchor = this.f3295k0;
        cVar.getClass();
        int iN = androidx.constraintlayout.solver.c.n(constraintAnchor);
        if (this.f3296l0 == 1) {
            this.P = iN;
            this.Q = 0;
            y(this.K.m());
            B(0);
            return;
        }
        this.P = 0;
        this.Q = iN;
        B(this.K.o());
        y(0);
    }

    public final void E(int i10) {
        if (this.f3296l0 == i10) {
            return;
        }
        this.f3296l0 = i10;
        ArrayList<ConstraintAnchor> arrayList = this.H;
        arrayList.clear();
        this.f3295k0 = this.f3296l0 == 1 ? this.f3206y : this.f3207z;
        arrayList.add(this.f3295k0);
        ConstraintAnchor[] constraintAnchorArr = this.G;
        int length = constraintAnchorArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            constraintAnchorArr[i11] = this.f3295k0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void d(androidx.constraintlayout.solver.c cVar) {
        d dVar = (d) this.K;
        if (dVar == null) {
            return;
        }
        ConstraintAnchor constraintAnchorK = dVar.k(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorK2 = dVar.k(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.K;
        boolean z10 = constraintWidget != null && constraintWidget.J[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f3296l0 == 0) {
            constraintAnchorK = dVar.k(ConstraintAnchor.Type.TOP);
            constraintAnchorK2 = dVar.k(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.K;
            z10 = constraintWidget2 != null && constraintWidget2.J[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f3293i0 != -1) {
            SolverVariable solverVariableK = cVar.k(this.f3295k0);
            cVar.e(solverVariableK, cVar.k(constraintAnchorK), this.f3293i0, 8);
            if (z10) {
                cVar.f(cVar.k(constraintAnchorK2), solverVariableK, 0, 5);
                return;
            }
            return;
        }
        if (this.f3294j0 != -1) {
            SolverVariable solverVariableK2 = cVar.k(this.f3295k0);
            SolverVariable solverVariableK3 = cVar.k(constraintAnchorK2);
            cVar.e(solverVariableK2, solverVariableK3, -this.f3294j0, 8);
            if (z10) {
                cVar.f(solverVariableK2, cVar.k(constraintAnchorK), 0, 5);
                cVar.f(solverVariableK3, solverVariableK2, 0, 5);
                return;
            }
            return;
        }
        if (this.f3292h0 != -1.0f) {
            SolverVariable solverVariableK4 = cVar.k(this.f3295k0);
            SolverVariable solverVariableK5 = cVar.k(constraintAnchorK2);
            float f10 = this.f3292h0;
            androidx.constraintlayout.solver.b bVarL = cVar.l();
            bVarL.d.i(solverVariableK4, -1.0f);
            bVarL.d.i(solverVariableK5, f10);
            cVar.c(bVarL);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean e() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void i(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.i(constraintWidget, map);
        f fVar = (f) constraintWidget;
        this.f3292h0 = fVar.f3292h0;
        this.f3293i0 = fVar.f3293i0;
        this.f3294j0 = fVar.f3294j0;
        E(fVar.f3296l0);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final ConstraintAnchor k(ConstraintAnchor.Type type) {
        switch (a.f3297a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.f3296l0 == 1) {
                    return this.f3295k0;
                }
                break;
            case 3:
            case 4:
                if (this.f3296l0 == 0) {
                    return this.f3295k0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }
}
