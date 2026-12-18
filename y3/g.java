package y3;

import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetRun f18866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<WidgetRun> f18867b = new ArrayList<>();

    public g(WidgetRun widgetRun) {
        this.f18866a = null;
        this.f18866a = widgetRun;
    }

    public static long a(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.b) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f3223k;
        int size = arrayList.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.d != widgetRun) {
                    jMin = Math.min(jMin, a(dependencyNode2, ((long) dependencyNode2.f3218f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f3233i) {
            return jMin;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f3232h;
        long j12 = j10 - j11;
        return Math.min(Math.min(jMin, a(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f3218f));
    }

    public static long b(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.b) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f3223k;
        int size = arrayList.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dVar;
                if (dependencyNode2.d != widgetRun) {
                    jMax = Math.max(jMax, b(dependencyNode2, ((long) dependencyNode2.f3218f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f3232h) {
            return jMax;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f3233i;
        long j12 = j10 + j11;
        return Math.max(Math.max(jMax, b(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f3218f));
    }
}
