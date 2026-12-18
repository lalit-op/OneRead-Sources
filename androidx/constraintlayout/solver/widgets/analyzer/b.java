package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends WidgetRun {
    public b(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, y3.d
    public final void a(y3.d dVar) {
        androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) this.f3227b;
        int i10 = aVar.f3211j0;
        DependencyNode dependencyNode = this.f3232h;
        Iterator it = dependencyNode.f3224l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((DependencyNode) it.next()).f3219g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            dependencyNode.d(i12 + aVar.f3213l0);
        } else {
            dependencyNode.d(i11 + aVar.f3213l0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        WidgetRun widgetRun;
        ConstraintWidget constraintWidget = this.f3227b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            DependencyNode dependencyNode = this.f3232h;
            dependencyNode.f3215b = true;
            androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) constraintWidget;
            int i10 = aVar.f3211j0;
            boolean z10 = aVar.f3212k0;
            ArrayList arrayList = dependencyNode.f3224l;
            int i11 = 0;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        dependencyNode.f3217e = DependencyNode.Type.TOP;
                        while (i11 < aVar.f18702i0) {
                            ConstraintWidget constraintWidget2 = aVar.f18701h0[i11];
                            if (z10 || constraintWidget2.X != 8) {
                                DependencyNode dependencyNode2 = constraintWidget2.f3185e.f3232h;
                                dependencyNode2.f3223k.add(dependencyNode);
                                arrayList.add(dependencyNode2);
                            }
                            i11++;
                        }
                    } else {
                        if (i10 != 3) {
                            return;
                        }
                        dependencyNode.f3217e = DependencyNode.Type.BOTTOM;
                        while (i11 < aVar.f18702i0) {
                            ConstraintWidget constraintWidget3 = aVar.f18701h0[i11];
                            if (z10 || constraintWidget3.X != 8) {
                                DependencyNode dependencyNode3 = constraintWidget3.f3185e.f3233i;
                                dependencyNode3.f3223k.add(dependencyNode);
                                arrayList.add(dependencyNode3);
                            }
                            i11++;
                        }
                    }
                    m(this.f3227b.f3185e.f3232h);
                    widgetRun = this.f3227b.f3185e;
                } else {
                    dependencyNode.f3217e = DependencyNode.Type.RIGHT;
                    while (i11 < aVar.f18702i0) {
                        ConstraintWidget constraintWidget4 = aVar.f18701h0[i11];
                        if (z10 || constraintWidget4.X != 8) {
                            DependencyNode dependencyNode4 = constraintWidget4.d.f3233i;
                            dependencyNode4.f3223k.add(dependencyNode);
                            arrayList.add(dependencyNode4);
                        }
                        i11++;
                    }
                }
                m(widgetRun.f3233i);
            }
            dependencyNode.f3217e = DependencyNode.Type.LEFT;
            while (i11 < aVar.f18702i0) {
                ConstraintWidget constraintWidget5 = aVar.f18701h0[i11];
                if (z10 || constraintWidget5.X != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.d.f3232h;
                    dependencyNode5.f3223k.add(dependencyNode);
                    arrayList.add(dependencyNode5);
                }
                i11++;
            }
            m(this.f3227b.d.f3232h);
            widgetRun = this.f3227b.d;
            m(widgetRun.f3233i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f3227b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            int i10 = ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f3211j0;
            DependencyNode dependencyNode = this.f3232h;
            if (i10 == 0 || i10 == 1) {
                constraintWidget.P = dependencyNode.f3219g;
            } else {
                constraintWidget.Q = dependencyNode.f3219g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f3228c = null;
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
