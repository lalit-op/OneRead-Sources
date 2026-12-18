package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DependencyNode f3240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y3.a f3241l;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3242a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3242a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3242a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3242a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f3240k = dependencyNode;
        this.f3241l = null;
        this.f3232h.f3217e = DependencyNode.Type.TOP;
        this.f3233i.f3217e = DependencyNode.Type.BOTTOM;
        dependencyNode.f3217e = DependencyNode.Type.BASELINE;
        this.f3230f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, y3.d
    public final void a(y3.d dVar) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f3242a[this.f3234j.ordinal()] == 3) {
            ConstraintWidget constraintWidget = this.f3227b;
            l(constraintWidget.f3207z, constraintWidget.B, 1);
            return;
        }
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f3229e;
        if (aVar.f3216c && !aVar.f3222j && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f3227b;
            int i11 = constraintWidget2.f3194k;
            if (i11 == 2) {
                ConstraintWidget constraintWidget3 = constraintWidget2.K;
                if (constraintWidget3 != null) {
                    androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = constraintWidget3.f3185e.f3229e;
                    if (aVar2.f3222j) {
                        f10 = constraintWidget2.f3201r;
                        f11 = aVar2.f3219g;
                        f12 = f11 * f10;
                        i10 = (int) (f12 + 0.5f);
                        aVar.d(i10);
                    }
                }
            } else if (i11 == 3) {
                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = constraintWidget2.d.f3229e;
                if (aVar3.f3222j) {
                    int i12 = constraintWidget2.O;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f11 = aVar3.f3219g;
                            f10 = constraintWidget2.N;
                            f12 = f11 * f10;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i12 != 1) {
                            i10 = 0;
                        }
                        aVar.d(i10);
                    }
                    f12 = aVar3.f3219g / constraintWidget2.N;
                    i10 = (int) (f12 + 0.5f);
                    aVar.d(i10);
                }
            }
        }
        DependencyNode dependencyNode = this.f3232h;
        if (dependencyNode.f3216c) {
            DependencyNode dependencyNode2 = this.f3233i;
            if (dependencyNode2.f3216c) {
                if (dependencyNode.f3222j && dependencyNode2.f3222j && aVar.f3222j) {
                    return;
                }
                boolean z10 = aVar.f3222j;
                ArrayList arrayList = dependencyNode.f3224l;
                ArrayList arrayList2 = dependencyNode2.f3224l;
                if (!z10 && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget4 = this.f3227b;
                    if (constraintWidget4.f3193j == 0 && !constraintWidget4.u()) {
                        DependencyNode dependencyNode3 = (DependencyNode) arrayList.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) arrayList2.get(0);
                        int i13 = dependencyNode3.f3219g + dependencyNode.f3218f;
                        int i14 = dependencyNode4.f3219g + dependencyNode2.f3218f;
                        dependencyNode.d(i13);
                        dependencyNode2.d(i14);
                        aVar.d(i14 - i13);
                        return;
                    }
                }
                if (!aVar.f3222j && this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3226a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    DependencyNode dependencyNode5 = (DependencyNode) arrayList.get(0);
                    int i15 = (((DependencyNode) arrayList2.get(0)).f3219g + dependencyNode2.f3218f) - (dependencyNode5.f3219g + dependencyNode.f3218f);
                    int i16 = aVar.f3237m;
                    if (i15 < i16) {
                        aVar.d(i15);
                    } else {
                        aVar.d(i16);
                    }
                }
                if (aVar.f3222j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) arrayList.get(0);
                    DependencyNode dependencyNode7 = (DependencyNode) arrayList2.get(0);
                    int i17 = dependencyNode6.f3219g;
                    int i18 = dependencyNode.f3218f + i17;
                    int i19 = dependencyNode7.f3219g;
                    int i20 = dependencyNode2.f3218f + i19;
                    float f13 = this.f3227b.V;
                    if (dependencyNode6 == dependencyNode7) {
                        f13 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    dependencyNode.d((int) ((((i19 - i17) - aVar.f3219g) * f13) + i17 + 0.5f));
                    dependencyNode2.d(dependencyNode.f3219g + aVar.f3219g);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x0317 A[PHI: r0
  0x0317: PHI (r0v21 androidx.constraintlayout.solver.widgets.analyzer.c) = 
  (r0v14 androidx.constraintlayout.solver.widgets.analyzer.c)
  (r0v32 androidx.constraintlayout.solver.widgets.analyzer.c)
 binds: [B:149:0x0315, B:123:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        c cVar;
        WidgetRun widgetRun;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5;
        ConstraintWidget constraintWidget6 = this.f3227b;
        boolean z10 = constraintWidget6.f3179a;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f3229e;
        if (z10) {
            aVar.d(constraintWidget6.m());
        }
        boolean z11 = aVar.f3222j;
        DependencyNode dependencyNode = this.f3233i;
        DependencyNode dependencyNode2 = this.f3232h;
        if (!z11) {
            ConstraintWidget constraintWidget7 = this.f3227b;
            this.d = constraintWidget7.J[1];
            if (constraintWidget7.f3205w) {
                this.f3241l = new y3.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget5 = this.f3227b.K) != null && constraintWidget5.J[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iM = (constraintWidget5.m() - this.f3227b.f3207z.c()) - this.f3227b.B.c();
                    d dVar = constraintWidget5.f3185e;
                    WidgetRun.b(dependencyNode2, dVar.f3232h, this.f3227b.f3207z.c());
                    WidgetRun.b(dependencyNode, dVar.f3233i, -this.f3227b.B.c());
                    aVar.d(iM);
                    return;
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED) {
                    aVar.d(this.f3227b.m());
                }
            }
        } else if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget2 = (constraintWidget = this.f3227b).K) != null && constraintWidget2.J[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            d dVar2 = constraintWidget2.f3185e;
            WidgetRun.b(dependencyNode2, dVar2.f3232h, constraintWidget.f3207z.c());
            WidgetRun.b(dependencyNode, dVar2.f3233i, -this.f3227b.B.c());
            return;
        }
        boolean z12 = aVar.f3222j;
        DependencyNode dependencyNode3 = this.f3240k;
        if (z12) {
            ConstraintWidget constraintWidget8 = this.f3227b;
            if (constraintWidget8.f3179a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget8.G;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.d;
                if (constraintAnchor2 != null && constraintAnchorArr[3].d != null) {
                    if (constraintWidget8.u()) {
                        dependencyNode2.f3218f = this.f3227b.G[2].c();
                        dependencyNode.f3218f = -this.f3227b.G[3].c();
                    } else {
                        DependencyNode dependencyNodeH = WidgetRun.h(this.f3227b.G[2]);
                        if (dependencyNodeH != null) {
                            WidgetRun.b(dependencyNode2, dependencyNodeH, this.f3227b.G[2].c());
                        }
                        DependencyNode dependencyNodeH2 = WidgetRun.h(this.f3227b.G[3]);
                        if (dependencyNodeH2 != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH2, -this.f3227b.G[3].c());
                        }
                        dependencyNode2.f3215b = true;
                        dependencyNode.f3215b = true;
                    }
                    constraintWidget4 = this.f3227b;
                    if (!constraintWidget4.f3205w) {
                        return;
                    }
                } else if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH3 == null) {
                        return;
                    }
                    WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f3227b.G[2].c());
                    WidgetRun.b(dependencyNode, dependencyNode2, aVar.f3219g);
                    constraintWidget4 = this.f3227b;
                    if (!constraintWidget4.f3205w) {
                        return;
                    }
                } else {
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                    if (constraintAnchor3.d != null) {
                        DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor3);
                        if (dependencyNodeH4 != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f3227b.G[3].c());
                            WidgetRun.b(dependencyNode2, dependencyNode, -aVar.f3219g);
                        }
                        constraintWidget4 = this.f3227b;
                        if (!constraintWidget4.f3205w) {
                            return;
                        }
                    } else {
                        ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                        if (constraintAnchor4.d != null) {
                            DependencyNode dependencyNodeH5 = WidgetRun.h(constraintAnchor4);
                            if (dependencyNodeH5 != null) {
                                WidgetRun.b(dependencyNode3, dependencyNodeH5, 0);
                                WidgetRun.b(dependencyNode2, dependencyNode3, -this.f3227b.R);
                                WidgetRun.b(dependencyNode, dependencyNode2, aVar.f3219g);
                                return;
                            }
                            return;
                        }
                        if ((constraintWidget8 instanceof x3.a) || constraintWidget8.K == null || constraintWidget8.k(ConstraintAnchor.Type.CENTER).d != null) {
                            return;
                        }
                        ConstraintWidget constraintWidget9 = this.f3227b;
                        WidgetRun.b(dependencyNode2, constraintWidget9.K.f3185e.f3232h, constraintWidget9.q());
                        WidgetRun.b(dependencyNode, dependencyNode2, aVar.f3219g);
                        constraintWidget4 = this.f3227b;
                        if (!constraintWidget4.f3205w) {
                            return;
                        }
                    }
                }
                WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget4.R);
                return;
            }
        }
        ArrayList arrayList = aVar.f3224l;
        if (z12 || this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            aVar.b(this);
        } else {
            ConstraintWidget constraintWidget10 = this.f3227b;
            int i10 = constraintWidget10.f3194k;
            if (i10 == 2) {
                ConstraintWidget constraintWidget11 = constraintWidget10.K;
                if (constraintWidget11 != null) {
                    widgetRun = constraintWidget11.f3185e;
                    androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = widgetRun.f3229e;
                    arrayList.add(aVar2);
                    aVar2.f3223k.add(aVar);
                    aVar.f3215b = true;
                    ArrayList arrayList2 = aVar.f3223k;
                    arrayList2.add(dependencyNode2);
                    arrayList2.add(dependencyNode);
                }
            } else if (i10 == 3 && !constraintWidget10.u()) {
                ConstraintWidget constraintWidget12 = this.f3227b;
                if (constraintWidget12.f3193j != 3) {
                    widgetRun = constraintWidget12.d;
                    androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = widgetRun.f3229e;
                    arrayList.add(aVar3);
                    aVar3.f3223k.add(aVar);
                    aVar.f3215b = true;
                    ArrayList arrayList3 = aVar.f3223k;
                    arrayList3.add(dependencyNode2);
                    arrayList3.add(dependencyNode);
                }
            }
        }
        ConstraintWidget constraintWidget13 = this.f3227b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget13.G;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.d;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].d != null) {
            if (constraintWidget13.u()) {
                dependencyNode2.f3218f = this.f3227b.G[2].c();
                dependencyNode.f3218f = -this.f3227b.G[3].c();
            } else {
                DependencyNode dependencyNodeH6 = WidgetRun.h(this.f3227b.G[2]);
                DependencyNode dependencyNodeH7 = WidgetRun.h(this.f3227b.G[3]);
                dependencyNodeH6.b(this);
                dependencyNodeH7.b(this);
                this.f3234j = WidgetRun.RunType.CENTER;
            }
            if (this.f3227b.f3205w) {
                c(dependencyNode3, dependencyNode2, 1, this.f3241l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeH8 = WidgetRun.h(constraintAnchor5);
            if (dependencyNodeH8 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeH8, this.f3227b.G[2].c());
                c(dependencyNode, dependencyNode2, 1, aVar);
                if (this.f3227b.f3205w) {
                    c(dependencyNode3, dependencyNode2, 1, this.f3241l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    ConstraintWidget constraintWidget14 = this.f3227b;
                    if (constraintWidget14.N > 0.0f) {
                        cVar = constraintWidget14.d;
                        if (cVar.d == dimensionBehaviour3) {
                            cVar.f3229e.f3223k.add(aVar);
                            arrayList.add(this.f3227b.d.f3229e);
                            aVar.f3214a = this;
                        }
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.d != null) {
                DependencyNode dependencyNodeH9 = WidgetRun.h(constraintAnchor7);
                if (dependencyNodeH9 != null) {
                    WidgetRun.b(dependencyNode, dependencyNodeH9, -this.f3227b.G[3].c());
                    c(dependencyNode2, dependencyNode, -1, aVar);
                    if (this.f3227b.f3205w) {
                        c(dependencyNode3, dependencyNode2, 1, this.f3241l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.d != null) {
                    DependencyNode dependencyNodeH10 = WidgetRun.h(constraintAnchor8);
                    if (dependencyNodeH10 != null) {
                        WidgetRun.b(dependencyNode3, dependencyNodeH10, 0);
                        c(dependencyNode2, dependencyNode3, -1, this.f3241l);
                        c(dependencyNode, dependencyNode2, 1, aVar);
                    }
                } else if (!(constraintWidget13 instanceof x3.a) && (constraintWidget3 = constraintWidget13.K) != null) {
                    WidgetRun.b(dependencyNode2, constraintWidget3.f3185e.f3232h, constraintWidget13.q());
                    c(dependencyNode, dependencyNode2, 1, aVar);
                    if (this.f3227b.f3205w) {
                        c(dependencyNode3, dependencyNode2, 1, this.f3241l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5) {
                        ConstraintWidget constraintWidget15 = this.f3227b;
                        if (constraintWidget15.N > 0.0f) {
                            cVar = constraintWidget15.d;
                            if (cVar.d == dimensionBehaviour5) {
                                cVar.f3229e.f3223k.add(aVar);
                                arrayList.add(this.f3227b.d.f3229e);
                                aVar.f3214a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            aVar.f3216c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f3232h;
        if (dependencyNode.f3222j) {
            this.f3227b.Q = dependencyNode.f3219g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f3228c = null;
        this.f3232h.c();
        this.f3233i.c();
        this.f3240k.c();
        this.f3229e.c();
        this.f3231g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3227b.f3194k == 0;
    }

    public final void m() {
        this.f3231g = false;
        DependencyNode dependencyNode = this.f3232h;
        dependencyNode.c();
        dependencyNode.f3222j = false;
        DependencyNode dependencyNode2 = this.f3233i;
        dependencyNode2.c();
        dependencyNode2.f3222j = false;
        DependencyNode dependencyNode3 = this.f3240k;
        dependencyNode3.c();
        dependencyNode3.f3222j = false;
        this.f3229e.f3222j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f3227b.Y;
    }
}
