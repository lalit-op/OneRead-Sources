package y3;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ConstraintWidget> f18845a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18846b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f18847c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f18848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget.DimensionBehaviour f18849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18850c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f18851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f18852f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f18853g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f18854h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f18855i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f18856j;
    }

    /* JADX INFO: renamed from: y3.b$b, reason: collision with other inner class name */
    public interface InterfaceC0220b {
    }

    public b(androidx.constraintlayout.solver.widgets.d dVar) {
        this.f18847c = dVar;
    }

    public final boolean a(InterfaceC0220b interfaceC0220b, ConstraintWidget constraintWidget, boolean z10) {
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.J;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        a aVar = this.f18846b;
        aVar.f18848a = dimensionBehaviour;
        aVar.f18849b = dimensionBehaviourArr[1];
        aVar.f18850c = constraintWidget.o();
        aVar.d = constraintWidget.m();
        aVar.f18855i = false;
        aVar.f18856j = z10;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = aVar.f18848a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = dimensionBehaviour2 == dimensionBehaviour3;
        boolean z12 = aVar.f18849b == dimensionBehaviour3;
        boolean z13 = z11 && constraintWidget.N > 0.0f;
        boolean z14 = z12 && constraintWidget.N > 0.0f;
        int[] iArr = constraintWidget.f3195l;
        if (z13 && iArr[0] == 4) {
            aVar.f18848a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z14 && iArr[1] == 4) {
            aVar.f18849b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ((ConstraintLayout.c) interfaceC0220b).a(constraintWidget, aVar);
        constraintWidget.B(aVar.f18851e);
        constraintWidget.y(aVar.f18852f);
        constraintWidget.f3205w = aVar.f18854h;
        int i10 = aVar.f18853g;
        constraintWidget.R = i10;
        constraintWidget.f3205w = i10 > 0;
        aVar.f18856j = false;
        return aVar.f18855i;
    }

    public final void b(androidx.constraintlayout.solver.widgets.d dVar, int i10, int i11) {
        int i12 = dVar.S;
        int i13 = dVar.T;
        dVar.S = 0;
        dVar.T = 0;
        dVar.B(i10);
        dVar.y(i11);
        if (i12 < 0) {
            i12 = 0;
        }
        dVar.S = i12;
        if (i13 < 0) {
            i13 = 0;
        }
        dVar.T = i13;
        this.f18847c.E();
    }
}
