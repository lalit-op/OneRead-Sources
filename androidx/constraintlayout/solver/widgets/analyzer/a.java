package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: loaded from: classes.dex */
public class a extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3237m;

    public a(WidgetRun widgetRun) {
        super(widgetRun);
        this.f3217e = widgetRun instanceof c ? DependencyNode.Type.HORIZONTAL_DIMENSION : DependencyNode.Type.VERTICAL_DIMENSION;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public final void d(int i10) {
        if (this.f3222j) {
            return;
        }
        this.f3222j = true;
        this.f3219g = i10;
        for (y3.d dVar : this.f3223k) {
            dVar.a(dVar);
        }
    }
}
