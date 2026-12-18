package y3;

import a.i;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f18859a;
    public final androidx.constraintlayout.solver.widgets.d d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.InterfaceC0220b f18863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b.a f18864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<g> f18865h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18860b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18861c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<WidgetRun> f18862e = new ArrayList<>();

    public e(androidx.constraintlayout.solver.widgets.d dVar) {
        new ArrayList();
        this.f18863f = null;
        this.f18864g = new b.a();
        this.f18865h = new ArrayList<>();
        this.f18859a = dVar;
        this.d = dVar;
    }

    public final void a(DependencyNode dependencyNode, int i10, int i11, ArrayList arrayList, g gVar) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun.f3228c == null) {
            androidx.constraintlayout.solver.widgets.d dVar = this.f18859a;
            if (widgetRun == dVar.d || widgetRun == dVar.f3185e) {
                return;
            }
            if (gVar == null) {
                gVar = new g(widgetRun);
                arrayList.add(gVar);
            }
            widgetRun.f3228c = gVar;
            gVar.f18867b.add(widgetRun);
            DependencyNode dependencyNode2 = widgetRun.f3232h;
            for (d dVar2 : dependencyNode2.f3223k) {
                if (dVar2 instanceof DependencyNode) {
                    a((DependencyNode) dVar2, i10, 0, arrayList, gVar);
                }
            }
            DependencyNode dependencyNode3 = widgetRun.f3233i;
            for (d dVar3 : dependencyNode3.f3223k) {
                if (dVar3 instanceof DependencyNode) {
                    a((DependencyNode) dVar3, i10, 1, arrayList, gVar);
                }
            }
            if (i10 == 1 && (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.d)) {
                for (d dVar4 : ((androidx.constraintlayout.solver.widgets.analyzer.d) widgetRun).f3240k.f3223k) {
                    if (dVar4 instanceof DependencyNode) {
                        a((DependencyNode) dVar4, i10, 2, arrayList, gVar);
                    }
                }
            }
            Iterator it = dependencyNode2.f3224l.iterator();
            while (it.hasNext()) {
                a((DependencyNode) it.next(), i10, 0, arrayList, gVar);
            }
            Iterator it2 = dependencyNode3.f3224l.iterator();
            while (it2.hasNext()) {
                a((DependencyNode) it2.next(), i10, 1, arrayList, gVar);
            }
            if (i10 == 1 && (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.d)) {
                Iterator it3 = ((androidx.constraintlayout.solver.widgets.analyzer.d) widgetRun).f3240k.f3224l.iterator();
                while (it3.hasNext()) {
                    a((DependencyNode) it3.next(), i10, 2, arrayList, gVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    public final void b(androidx.constraintlayout.solver.widgets.d dVar) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int iM;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        int iO;
        int iM2;
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7;
        int iM3;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour8;
        int iO2;
        int iM4;
        int iM5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour9;
        int iO3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour10;
        Iterator<ConstraintWidget> it = dVar.f18703h0.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = next.J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = dimensionBehaviourArr2[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr2[1];
            if (next.X == 8) {
                next.f3179a = true;
            } else {
                float f10 = next.f3198o;
                if (f10 < 1.0f && dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3193j = 2;
                }
                float f11 = next.f3201r;
                if (f11 < 1.0f && dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f3194k = 2;
                }
                if (next.N > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour11 == dimensionBehaviour13 && (dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3193j = 3;
                    } else if (dimensionBehaviour12 == dimensionBehaviour13 && (dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f3194k = 3;
                    } else if (dimensionBehaviour11 == dimensionBehaviour13 && dimensionBehaviour12 == dimensionBehaviour13) {
                        if (next.f3193j == 0) {
                            next.f3193j = 3;
                        }
                        if (next.f3194k == 0) {
                            next.f3194k = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                ConstraintAnchor constraintAnchor = next.A;
                ConstraintAnchor constraintAnchor2 = next.f3206y;
                if (dimensionBehaviour11 == dimensionBehaviour14 && next.f3193j == 1 && (constraintAnchor2.d == null || constraintAnchor.d == null)) {
                    dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintAnchor constraintAnchor3 = next.B;
                ConstraintAnchor constraintAnchor4 = next.f3207z;
                if (dimensionBehaviour12 == dimensionBehaviour14 && next.f3194k == 1 && (constraintAnchor4.d == null || constraintAnchor3.d == null)) {
                    dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = dimensionBehaviour12;
                androidx.constraintlayout.solver.widgets.analyzer.c cVar = next.d;
                cVar.d = dimensionBehaviour11;
                int i10 = next.f3193j;
                cVar.f3226a = i10;
                androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = next.f3185e;
                dVar2.d = dimensionBehaviour15;
                int i11 = next.f3194k;
                dVar2.f3226a = i11;
                Iterator<ConstraintWidget> it2 = it;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = cVar.f3229e;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = dVar2.f3229e;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = aVar3;
                if ((dimensionBehaviour11 == dimensionBehaviour16 || dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour15 == dimensionBehaviour16 || dimensionBehaviour15 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    aVar = aVar5;
                    int iO4 = next.o();
                    if (dimensionBehaviour11 == dimensionBehaviour16) {
                        iO4 = (dVar.o() - constraintAnchor2.f3174e) - constraintAnchor.f3174e;
                        dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int i12 = iO4;
                    int iM6 = next.m();
                    if (dimensionBehaviour15 == dimensionBehaviour16) {
                        iM = (dVar.m() - constraintAnchor4.f3174e) - constraintAnchor3.f3174e;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        dimensionBehaviour = dimensionBehaviour15;
                        iM = iM6;
                    }
                    f(next, dimensionBehaviour11, i12, dimensionBehaviour, iM);
                } else {
                    ConstraintAnchor[] constraintAnchorArr = next.G;
                    if (dimensionBehaviour11 == dimensionBehaviour14 && (dimensionBehaviour15 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour15 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i10 == 3) {
                            if (dimensionBehaviour15 == dimensionBehaviour3) {
                                f(next, dimensionBehaviour3, 0, dimensionBehaviour3, 0);
                            }
                            iM4 = next.m();
                            iO2 = (int) ((iM4 * next.N) + 0.5f);
                            iM5 = iM4;
                            iO3 = iO2;
                            dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.FIXED;
                            dimensionBehaviour9 = dimensionBehaviour10;
                        } else {
                            aVar5 = aVar5;
                            if (i10 == 1) {
                                f(next, dimensionBehaviour3, 0, dimensionBehaviour15, 0);
                                iM3 = next.o();
                                aVar2 = aVar5;
                            } else {
                                dimensionBehaviour2 = dimensionBehaviour15;
                                if (i10 == 2) {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = dVar.J[0];
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    if (dimensionBehaviour17 == dimensionBehaviour18 || dimensionBehaviour17 == dimensionBehaviour16) {
                                        iO3 = (int) ((f10 * dVar.o()) + 0.5f);
                                        iM5 = next.m();
                                        dimensionBehaviour10 = dimensionBehaviour18;
                                        dimensionBehaviour9 = dimensionBehaviour2;
                                    }
                                    it = it2;
                                } else {
                                    if (constraintAnchorArr[0].d == null || constraintAnchorArr[1].d == null) {
                                        dimensionBehaviour11 = dimensionBehaviour3;
                                        dimensionBehaviour4 = dimensionBehaviour2;
                                        iO = 0;
                                        iM2 = 0;
                                        f(next, dimensionBehaviour11, iO, dimensionBehaviour4, iM2);
                                        aVar = aVar5;
                                    }
                                    it = it2;
                                }
                            }
                            aVar2.f3237m = iM3;
                            it = it2;
                        }
                        f(next, dimensionBehaviour10, iO3, dimensionBehaviour9, iM5);
                        aVar5.d(next.o());
                        aVar4.d(next.m());
                        next.f3179a = true;
                        it = it2;
                    } else {
                        dimensionBehaviour2 = dimensionBehaviour15;
                        aVar5 = aVar5;
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour14 && (dimensionBehaviour11 == (dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour11 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i11 == 3) {
                            if (dimensionBehaviour11 == dimensionBehaviour8) {
                                f(next, dimensionBehaviour8, 0, dimensionBehaviour8, 0);
                            }
                            iO2 = next.o();
                            float f12 = next.N;
                            if (next.O == -1) {
                                f12 = 1.0f / f12;
                            }
                            iM4 = (int) ((iO2 * f12) + 0.5f);
                            iM5 = iM4;
                            iO3 = iO2;
                            dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.FIXED;
                            dimensionBehaviour9 = dimensionBehaviour10;
                            f(next, dimensionBehaviour10, iO3, dimensionBehaviour9, iM5);
                            aVar5.d(next.o());
                            aVar4.d(next.m());
                            next.f3179a = true;
                        } else {
                            if (i11 == 1) {
                                f(next, dimensionBehaviour11, 0, dimensionBehaviour8, 0);
                            } else {
                                if (i11 == 2) {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = dVar.J[1];
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    if (dimensionBehaviour19 == dimensionBehaviour20 || dimensionBehaviour19 == dimensionBehaviour16) {
                                        iO = next.o();
                                        iM2 = (int) ((f11 * dVar.m()) + 0.5f);
                                        dimensionBehaviour4 = dimensionBehaviour20;
                                    }
                                    f(next, dimensionBehaviour11, iO, dimensionBehaviour4, iM2);
                                    aVar = aVar5;
                                } else if (constraintAnchorArr[2].d == null || constraintAnchorArr[3].d == null) {
                                    dimensionBehaviour3 = dimensionBehaviour8;
                                    dimensionBehaviour11 = dimensionBehaviour3;
                                    dimensionBehaviour4 = dimensionBehaviour2;
                                    iO = 0;
                                    iM2 = 0;
                                    f(next, dimensionBehaviour11, iO, dimensionBehaviour4, iM2);
                                    aVar = aVar5;
                                }
                                if (dimensionBehaviour11 == dimensionBehaviour14) {
                                    if (i10 != 1) {
                                    }
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour21 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                    f(next, dimensionBehaviour21, 0, dimensionBehaviour21, 0);
                                    aVar5.f3237m = next.o();
                                }
                            }
                            iM3 = next.m();
                            aVar2 = aVar4;
                            aVar2.f3237m = iM3;
                        }
                    } else if (dimensionBehaviour11 == dimensionBehaviour14 && dimensionBehaviour2 == dimensionBehaviour14) {
                        if (i10 != 1 || i11 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour22 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            f(next, dimensionBehaviour22, 0, dimensionBehaviour22, 0);
                            aVar5.f3237m = next.o();
                            iM3 = next.m();
                            aVar2 = aVar4;
                            aVar2.f3237m = iM3;
                        } else if (i11 == 2 && i10 == 2 && (((dimensionBehaviour5 = (dimensionBehaviourArr = dVar.J)[0]) == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED) || dimensionBehaviour5 == dimensionBehaviour6) && ((dimensionBehaviour7 = dimensionBehaviourArr[1]) == dimensionBehaviour6 || dimensionBehaviour7 == dimensionBehaviour6))) {
                            int iO5 = (int) ((f10 * dVar.o()) + 0.5f);
                            iM2 = (int) ((f11 * dVar.m()) + 0.5f);
                            iO = iO5;
                            dimensionBehaviour11 = dimensionBehaviour6;
                            dimensionBehaviour4 = dimensionBehaviour11;
                            f(next, dimensionBehaviour11, iO, dimensionBehaviour4, iM2);
                            aVar = aVar5;
                        }
                    }
                    it = it2;
                }
                aVar.d(next.o());
                aVar4.d(next.m());
                next.f3179a = true;
                it = it2;
            }
        }
    }

    public final void c() {
        WidgetRun fVar;
        ArrayList<WidgetRun> arrayList = this.f18862e;
        arrayList.clear();
        androidx.constraintlayout.solver.widgets.d dVar = this.d;
        dVar.d.f();
        androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = dVar.f3185e;
        dVar2.f();
        arrayList.add(dVar.d);
        arrayList.add(dVar2);
        HashSet hashSet = null;
        for (ConstraintWidget constraintWidget : dVar.f18703h0) {
            if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
                fVar = new f(constraintWidget);
            } else {
                if (constraintWidget.t()) {
                    if (constraintWidget.f3181b == null) {
                        constraintWidget.f3181b = new c(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3181b);
                } else {
                    arrayList.add(constraintWidget.d);
                }
                if (constraintWidget.u()) {
                    if (constraintWidget.f3183c == null) {
                        constraintWidget.f3183c = new c(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3183c);
                } else {
                    arrayList.add(constraintWidget.f3185e);
                }
                if (constraintWidget instanceof x3.b) {
                    fVar = new androidx.constraintlayout.solver.widgets.analyzer.b(constraintWidget);
                }
            }
            arrayList.add(fVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (WidgetRun widgetRun : arrayList) {
            if (widgetRun.f3227b != dVar) {
                widgetRun.d();
            }
        }
        ArrayList<g> arrayList2 = this.f18865h;
        arrayList2.clear();
        androidx.constraintlayout.solver.widgets.d dVar3 = this.f18859a;
        e(dVar3.d, 0, arrayList2);
        e(dVar3.f3185e, 1, arrayList2);
        this.f18860b = false;
    }

    public final int d(androidx.constraintlayout.solver.widgets.d dVar, int i10) {
        long j10;
        ArrayList<g> arrayList;
        int i11;
        long j11;
        long jB;
        float f10;
        long j12;
        ArrayList<g> arrayList2 = this.f18865h;
        int size = arrayList2.size();
        int i12 = 0;
        long jMax = 0;
        while (i12 < size) {
            WidgetRun widgetRun = arrayList2.get(i12).f18866a;
            if (!(widgetRun instanceof c) ? !(i10 != 0 ? (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.d) : (widgetRun instanceof androidx.constraintlayout.solver.widgets.analyzer.c)) : ((c) widgetRun).f3230f != i10) {
                DependencyNode dependencyNode = (i10 == 0 ? dVar.d : dVar.f3185e).f3232h;
                DependencyNode dependencyNode2 = (i10 == 0 ? dVar.d : dVar.f3185e).f3233i;
                boolean zContains = widgetRun.f3232h.f3224l.contains(dependencyNode);
                DependencyNode dependencyNode3 = widgetRun.f3233i;
                boolean zContains2 = dependencyNode3.f3224l.contains(dependencyNode2);
                long j13 = widgetRun.j();
                DependencyNode dependencyNode4 = widgetRun.f3232h;
                if (zContains && zContains2) {
                    long jB2 = g.b(dependencyNode4, 0L);
                    long jA = g.a(dependencyNode3, 0L);
                    long j14 = jB2 - j13;
                    int i13 = dependencyNode3.f3218f;
                    arrayList = arrayList2;
                    i11 = size;
                    if (j14 >= (-i13)) {
                        j14 += (long) i13;
                    }
                    long j15 = j14;
                    long j16 = (-jA) - j13;
                    long j17 = dependencyNode4.f3218f;
                    long j18 = j16 - j17;
                    if (j18 >= j17) {
                        j18 -= j17;
                    }
                    ConstraintWidget constraintWidget = widgetRun.f3227b;
                    if (i10 == 0) {
                        f10 = constraintWidget.U;
                    } else if (i10 == 1) {
                        f10 = constraintWidget.V;
                    } else {
                        constraintWidget.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j12 = (long) ((j15 / (1.0f - f10)) + (j18 / f10));
                    } else {
                        j12 = 0;
                    }
                    float f11 = j12;
                    j10 = (((long) dependencyNode4.f3218f) + ((((long) ((f11 * f10) + 0.5f)) + j13) + ((long) i.b(1.0f, f10, f11, 0.5f)))) - ((long) dependencyNode3.f3218f);
                } else {
                    arrayList = arrayList2;
                    i11 = size;
                    if (zContains) {
                        jB = g.b(dependencyNode4, dependencyNode4.f3218f);
                        j11 = ((long) dependencyNode4.f3218f) + j13;
                    } else if (zContains2) {
                        long jA2 = g.a(dependencyNode3, dependencyNode3.f3218f);
                        j11 = ((long) (-dependencyNode3.f3218f)) + j13;
                        jB = -jA2;
                    } else {
                        j10 = (widgetRun.j() + ((long) dependencyNode4.f3218f)) - ((long) dependencyNode3.f3218f);
                    }
                    j10 = Math.max(jB, j11);
                }
            } else {
                j10 = 0;
                arrayList = arrayList2;
                i11 = size;
            }
            jMax = Math.max(jMax, j10);
            i12++;
            arrayList2 = arrayList;
            size = i11;
        }
        return (int) jMax;
    }

    public final void e(WidgetRun widgetRun, int i10, ArrayList<g> arrayList) {
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        DependencyNode dependencyNode3;
        Iterator it = widgetRun.f3232h.f3223k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dependencyNode = widgetRun.f3233i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof DependencyNode) {
                dependencyNode3 = (DependencyNode) dVar;
            } else if (dVar instanceof WidgetRun) {
                dependencyNode3 = ((WidgetRun) dVar).f3232h;
            }
            a(dependencyNode3, i10, 0, arrayList, null);
        }
        for (d dVar2 : dependencyNode.f3223k) {
            if (dVar2 instanceof DependencyNode) {
                dependencyNode2 = (DependencyNode) dVar2;
            } else if (dVar2 instanceof WidgetRun) {
                dependencyNode2 = ((WidgetRun) dVar2).f3233i;
            }
            a(dependencyNode2, i10, 1, arrayList, null);
        }
        if (i10 == 1) {
            for (d dVar3 : ((androidx.constraintlayout.solver.widgets.analyzer.d) widgetRun).f3240k.f3223k) {
                if (dVar3 instanceof DependencyNode) {
                    a((DependencyNode) dVar3, i10, 2, arrayList, null);
                }
            }
        }
    }

    public final void f(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        b.a aVar = this.f18864g;
        aVar.f18848a = dimensionBehaviour;
        aVar.f18849b = dimensionBehaviour2;
        aVar.f18850c = i10;
        aVar.d = i11;
        ((ConstraintLayout.c) this.f18863f).a(constraintWidget, aVar);
        constraintWidget.B(aVar.f18851e);
        constraintWidget.y(aVar.f18852f);
        constraintWidget.f3205w = aVar.f18854h;
        int i12 = aVar.f18853g;
        constraintWidget.R = i12;
        constraintWidget.f3205w = i12 > 0;
    }

    public final void g() {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar;
        int iO;
        int iO2;
        a aVar2;
        for (ConstraintWidget constraintWidget : this.f18859a.f18703h0) {
            if (!constraintWidget.f3179a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.J;
                boolean z10 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i10 = constraintWidget.f3193j;
                int i11 = constraintWidget.f3194k;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                androidx.constraintlayout.solver.widgets.analyzer.c cVar = constraintWidget.d;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = cVar.f3229e;
                boolean z12 = aVar3.f3222j;
                androidx.constraintlayout.solver.widgets.analyzer.d dVar = constraintWidget.f3185e;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = dVar.f3229e;
                boolean z13 = aVar4.f3222j;
                if (z12 && z13) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    f(constraintWidget, dimensionBehaviour4, aVar3.f3219g, dimensionBehaviour4, aVar4.f3219g);
                } else {
                    if (z12 && z10) {
                        f(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, aVar3.f3219g, dimensionBehaviour3, aVar4.f3219g);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        aVar = dVar.f3229e;
                        if (dimensionBehaviour2 == dimensionBehaviour5) {
                            iO2 = constraintWidget.m();
                            aVar.f3237m = iO2;
                        } else {
                            iO = constraintWidget.m();
                            aVar.d(iO);
                        }
                    } else if (z13 && z11) {
                        f(constraintWidget, dimensionBehaviour3, aVar3.f3219g, ConstraintWidget.DimensionBehaviour.FIXED, aVar4.f3219g);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        aVar = cVar.f3229e;
                        if (dimensionBehaviour == dimensionBehaviour6) {
                            iO2 = constraintWidget.o();
                            aVar.f3237m = iO2;
                        } else {
                            iO = constraintWidget.o();
                            aVar.d(iO);
                        }
                    }
                    if (!constraintWidget.f3179a && (aVar2 = dVar.f3241l) != null) {
                        aVar2.d(constraintWidget.R);
                    }
                }
                constraintWidget.f3179a = true;
                if (!constraintWidget.f3179a) {
                }
            }
        }
    }
}
