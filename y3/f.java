package y3;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;

/* JADX INFO: loaded from: classes.dex */
public final class f extends WidgetRun {
    public f(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.d.f();
        constraintWidget.f3185e.f();
        this.f3230f = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f3296l0;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, y3.d
    public final void a(d dVar) {
        DependencyNode dependencyNode = this.f3232h;
        if (dependencyNode.f3216c && !dependencyNode.f3222j) {
            dependencyNode.d((int) ((((DependencyNode) dependencyNode.f3224l.get(0)).f3219g * ((androidx.constraintlayout.solver.widgets.f) this.f3227b).f3292h0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        WidgetRun widgetRun;
        ConstraintWidget constraintWidget = this.f3227b;
        androidx.constraintlayout.solver.widgets.f fVar = (androidx.constraintlayout.solver.widgets.f) constraintWidget;
        int i10 = fVar.f3293i0;
        int i11 = fVar.f3294j0;
        int i12 = fVar.f3296l0;
        DependencyNode dependencyNode = this.f3232h;
        if (i12 == 1) {
            if (i10 != -1) {
                dependencyNode.f3224l.add(constraintWidget.K.d.f3232h);
                this.f3227b.K.d.f3232h.f3223k.add(dependencyNode);
                dependencyNode.f3218f = i10;
            } else if (i11 != -1) {
                dependencyNode.f3224l.add(constraintWidget.K.d.f3233i);
                this.f3227b.K.d.f3233i.f3223k.add(dependencyNode);
                dependencyNode.f3218f = -i11;
            } else {
                dependencyNode.f3215b = true;
                dependencyNode.f3224l.add(constraintWidget.K.d.f3233i);
                this.f3227b.K.d.f3233i.f3223k.add(dependencyNode);
            }
            m(this.f3227b.d.f3232h);
            widgetRun = this.f3227b.d;
        } else {
            if (i10 != -1) {
                dependencyNode.f3224l.add(constraintWidget.K.f3185e.f3232h);
                this.f3227b.K.f3185e.f3232h.f3223k.add(dependencyNode);
                dependencyNode.f3218f = i10;
            } else if (i11 != -1) {
                dependencyNode.f3224l.add(constraintWidget.K.f3185e.f3233i);
                this.f3227b.K.f3185e.f3233i.f3223k.add(dependencyNode);
                dependencyNode.f3218f = -i11;
            } else {
                dependencyNode.f3215b = true;
                dependencyNode.f3224l.add(constraintWidget.K.f3185e.f3233i);
                this.f3227b.K.f3185e.f3233i.f3223k.add(dependencyNode);
            }
            m(this.f3227b.f3185e.f3232h);
            widgetRun = this.f3227b.f3185e;
        }
        m(widgetRun.f3233i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f3227b;
        int i10 = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f3296l0;
        DependencyNode dependencyNode = this.f3232h;
        if (i10 == 1) {
            constraintWidget.P = dependencyNode.f3219g;
        } else {
            constraintWidget.Q = dependencyNode.f3219g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f3232h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return false;
    }

    public final void m(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.f3232h;
        dependencyNode2.f3223k.add(dependencyNode);
        dependencyNode.f3224l.add(dependencyNode2);
    }
}
