package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements y3.d {
    public final WidgetRun d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3219g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f3214a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3215b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3216c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f3217e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3220h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3221i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3222j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f3223k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3224l = new ArrayList();

    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.d = widgetRun;
    }

    @Override // y3.d
    public final void a(y3.d dVar) {
        ArrayList<DependencyNode> arrayList = this.f3224l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f3222j) {
                return;
            }
        }
        this.f3216c = true;
        WidgetRun widgetRun = this.f3214a;
        if (widgetRun != null) {
            widgetRun.a(this);
        }
        if (this.f3215b) {
            this.d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : arrayList) {
            if (!(dependencyNode2 instanceof a)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.f3222j) {
            a aVar = this.f3221i;
            if (aVar != null) {
                if (!aVar.f3222j) {
                    return;
                } else {
                    this.f3218f = this.f3220h * aVar.f3219g;
                }
            }
            d(dependencyNode.f3219g + this.f3218f);
        }
        WidgetRun widgetRun2 = this.f3214a;
        if (widgetRun2 != null) {
            widgetRun2.a(this);
        }
    }

    public final void b(y3.d dVar) {
        this.f3223k.add(dVar);
        if (this.f3222j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f3224l.clear();
        this.f3223k.clear();
        this.f3222j = false;
        this.f3219g = 0;
        this.f3216c = false;
        this.f3215b = false;
    }

    public void d(int i10) {
        if (this.f3222j) {
            return;
        }
        this.f3222j = true;
        this.f3219g = i10;
        for (y3.d dVar : this.f3223k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.d.f3227b.Y);
        sb2.append(":");
        sb2.append(this.f3217e);
        sb2.append("(");
        sb2.append(this.f3222j ? Integer.valueOf(this.f3219g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f3224l.size());
        sb2.append(":d=");
        sb2.append(this.f3223k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
