package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f3238k = new int[2];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3239a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3239a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3239a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3239a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public c(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3232h.f3217e = DependencyNode.Type.LEFT;
        this.f3233i.f3217e = DependencyNode.Type.RIGHT;
        this.f3230f = 0;
    }

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0226, code lost:
    
        if (r15 != 1) goto L128;
     */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, y3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(y3.d r23) {
        /*
            Method dump skipped, instruction units count: 859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.c.a(y3.d):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:104:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:69:0x0187  */
    /* JADX WARN: Code duplicated, block: B:71:0x0192  */
    /* JADX WARN: Code duplicated, block: B:74:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x020c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0215  */
    /* JADX WARN: Code duplicated, block: B:85:0x0248  */
    /* JADX WARN: Code duplicated, block: B:88:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b2  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintAnchor[] constraintAnchorArr;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintWidget constraintWidget4;
        DependencyNode dependencyNodeH;
        DependencyNode dependencyNodeH2;
        ConstraintAnchor constraintAnchor4;
        ConstraintWidget constraintWidget5;
        int i10;
        ArrayList arrayList;
        ArrayList arrayList2;
        ConstraintWidget constraintWidget6;
        int i11;
        d dVar;
        ArrayList arrayList3;
        ConstraintWidget constraintWidget7;
        ConstraintWidget constraintWidget8 = this.f3227b;
        boolean z10 = constraintWidget8.f3179a;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f3229e;
        if (z10) {
            aVar.d(constraintWidget8.o());
        }
        boolean z11 = aVar.f3222j;
        DependencyNode dependencyNode = this.f3233i;
        DependencyNode dependencyNode2 = this.f3232h;
        if (z11) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (((constraintWidget2 = (constraintWidget = this.f3227b).K) != null && constraintWidget2.J[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget2.J[0] == dimensionBehaviour2)) {
                WidgetRun.b(dependencyNode2, constraintWidget2.d.f3232h, constraintWidget.f3206y.c());
                WidgetRun.b(dependencyNode, constraintWidget2.d.f3233i, -this.f3227b.A.c());
                return;
            }
        } else {
            ConstraintWidget constraintWidget9 = this.f3227b;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget9.J[0];
            this.d = dimensionBehaviour3;
            if (dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour3 == dimensionBehaviour4 && (((constraintWidget7 = constraintWidget9.K) != null && constraintWidget7.J[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget7.J[0] == dimensionBehaviour4)) {
                    int iO = (constraintWidget7.o() - this.f3227b.f3206y.c()) - this.f3227b.A.c();
                    c cVar = constraintWidget7.d;
                    WidgetRun.b(dependencyNode2, cVar.f3232h, this.f3227b.f3206y.c());
                    WidgetRun.b(dependencyNode, cVar.f3233i, -this.f3227b.A.c());
                    aVar.d(iO);
                    return;
                }
                if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED) {
                    aVar.d(constraintWidget9.o());
                }
            }
        }
        if (!aVar.f3222j) {
            if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                constraintWidget5 = this.f3227b;
                i10 = constraintWidget5.f3193j;
                arrayList = aVar.f3223k;
                arrayList2 = aVar.f3224l;
                if (i10 != 2) {
                    constraintWidget6 = constraintWidget5.K;
                    if (constraintWidget6 != null) {
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = constraintWidget6.f3185e.f3229e;
                        arrayList2.add(aVar2);
                        aVar2.f3223k.add(aVar);
                        aVar.f3215b = true;
                        arrayList.add(dependencyNode2);
                        arrayList.add(dependencyNode);
                    }
                } else if (i10 == 3) {
                    i11 = constraintWidget5.f3194k;
                    dVar = constraintWidget5.f3185e;
                    if (i11 == 3) {
                        dependencyNode2.f3214a = this;
                        dependencyNode.f3214a = this;
                        dVar.f3232h.f3214a = this;
                        dVar.f3233i.f3214a = this;
                        aVar.f3214a = this;
                        if (constraintWidget5.u()) {
                            arrayList2.add(this.f3227b.f3185e.f3229e);
                            this.f3227b.f3185e.f3229e.f3223k.add(aVar);
                            d dVar2 = this.f3227b.f3185e;
                            dVar2.f3229e.f3214a = this;
                            arrayList2.add(dVar2.f3232h);
                            arrayList2.add(this.f3227b.f3185e.f3233i);
                            this.f3227b.f3185e.f3232h.f3223k.add(aVar);
                            arrayList3 = this.f3227b.f3185e.f3233i.f3223k;
                        } else if (this.f3227b.t()) {
                            this.f3227b.f3185e.f3229e.f3224l.add(aVar);
                            arrayList.add(this.f3227b.f3185e.f3229e);
                        } else {
                            arrayList3 = this.f3227b.f3185e.f3229e.f3224l;
                        }
                    } else {
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = dVar.f3229e;
                        arrayList2.add(aVar3);
                        aVar3.f3223k.add(aVar);
                        this.f3227b.f3185e.f3232h.f3223k.add(aVar);
                        this.f3227b.f3185e.f3233i.f3223k.add(aVar);
                        aVar.f3215b = true;
                        arrayList.add(dependencyNode2);
                        arrayList.add(dependencyNode);
                        dependencyNode2.f3224l.add(aVar);
                        arrayList3 = dependencyNode.f3224l;
                    }
                    arrayList3.add(aVar);
                }
            }
            constraintWidget3 = this.f3227b;
            constraintAnchorArr = constraintWidget3.G;
            constraintAnchor = constraintAnchorArr[0];
            constraintAnchor2 = constraintAnchor.d;
            if (constraintAnchor2 != null) {
            }
            if (constraintAnchor2 == null) {
                constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.d == null) {
                    if (constraintWidget3 instanceof x3.a) {
                        return;
                    } else {
                        return;
                    }
                }
                dependencyNodeH = WidgetRun.h(constraintAnchor3);
                if (dependencyNodeH != null) {
                    WidgetRun.b(dependencyNode, dependencyNodeH, -this.f3227b.G[1].c());
                    c(dependencyNode2, dependencyNode, -1, aVar);
                    return;
                }
                return;
            }
            dependencyNodeH2 = WidgetRun.h(constraintAnchor);
            if (dependencyNodeH2 != null) {
                return;
            } else {
                WidgetRun.b(dependencyNode2, dependencyNodeH2, this.f3227b.G[0].c());
            }
            c(dependencyNode, dependencyNode2, 1, aVar);
            return;
        }
        ConstraintWidget constraintWidget10 = this.f3227b;
        if (constraintWidget10.f3179a) {
            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.G;
            ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[0];
            ConstraintAnchor constraintAnchor6 = constraintAnchor5.d;
            if (constraintAnchor6 == null || constraintAnchorArr2[1].d == null) {
                if (constraintAnchor6 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor5);
                    if (dependencyNodeH3 == null) {
                        return;
                    } else {
                        WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f3227b.G[0].c());
                    }
                } else {
                    ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[1];
                    if (constraintAnchor7.d != null) {
                        DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor7);
                        if (dependencyNodeH4 != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f3227b.G[1].c());
                            WidgetRun.b(dependencyNode2, dependencyNode, -aVar.f3219g);
                            return;
                        }
                        return;
                    }
                    if ((constraintWidget10 instanceof x3.a) || constraintWidget10.K == null || constraintWidget10.k(ConstraintAnchor.Type.CENTER).d != null) {
                        return;
                    }
                    ConstraintWidget constraintWidget11 = this.f3227b;
                    WidgetRun.b(dependencyNode2, constraintWidget11.K.d.f3232h, constraintWidget11.p());
                }
                WidgetRun.b(dependencyNode, dependencyNode2, aVar.f3219g);
                return;
            }
            if (!constraintWidget10.t()) {
                DependencyNode dependencyNodeH5 = WidgetRun.h(this.f3227b.G[0]);
                if (dependencyNodeH5 != null) {
                    WidgetRun.b(dependencyNode2, dependencyNodeH5, this.f3227b.G[0].c());
                }
                DependencyNode dependencyNodeH6 = WidgetRun.h(this.f3227b.G[1]);
                if (dependencyNodeH6 != null) {
                    WidgetRun.b(dependencyNode, dependencyNodeH6, -this.f3227b.G[1].c());
                }
                dependencyNode2.f3215b = true;
                dependencyNode.f3215b = true;
                return;
            }
            dependencyNode2.f3218f = this.f3227b.G[0].c();
            constraintAnchor4 = this.f3227b.G[1];
        } else {
            if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                constraintWidget5 = this.f3227b;
                i10 = constraintWidget5.f3193j;
                arrayList = aVar.f3223k;
                arrayList2 = aVar.f3224l;
                if (i10 != 2) {
                    constraintWidget6 = constraintWidget5.K;
                    if (constraintWidget6 != null) {
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = constraintWidget6.f3185e.f3229e;
                        arrayList2.add(aVar4);
                        aVar4.f3223k.add(aVar);
                        aVar.f3215b = true;
                        arrayList.add(dependencyNode2);
                        arrayList.add(dependencyNode);
                    }
                } else if (i10 == 3) {
                    i11 = constraintWidget5.f3194k;
                    dVar = constraintWidget5.f3185e;
                    if (i11 == 3) {
                        dependencyNode2.f3214a = this;
                        dependencyNode.f3214a = this;
                        dVar.f3232h.f3214a = this;
                        dVar.f3233i.f3214a = this;
                        aVar.f3214a = this;
                        if (constraintWidget5.u()) {
                            arrayList2.add(this.f3227b.f3185e.f3229e);
                            this.f3227b.f3185e.f3229e.f3223k.add(aVar);
                            d dVar3 = this.f3227b.f3185e;
                            dVar3.f3229e.f3214a = this;
                            arrayList2.add(dVar3.f3232h);
                            arrayList2.add(this.f3227b.f3185e.f3233i);
                            this.f3227b.f3185e.f3232h.f3223k.add(aVar);
                            arrayList3 = this.f3227b.f3185e.f3233i.f3223k;
                        } else if (this.f3227b.t()) {
                            this.f3227b.f3185e.f3229e.f3224l.add(aVar);
                            arrayList.add(this.f3227b.f3185e.f3229e);
                        } else {
                            arrayList3 = this.f3227b.f3185e.f3229e.f3224l;
                        }
                    } else {
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = dVar.f3229e;
                        arrayList2.add(aVar5);
                        aVar5.f3223k.add(aVar);
                        this.f3227b.f3185e.f3232h.f3223k.add(aVar);
                        this.f3227b.f3185e.f3233i.f3223k.add(aVar);
                        aVar.f3215b = true;
                        arrayList.add(dependencyNode2);
                        arrayList.add(dependencyNode);
                        dependencyNode2.f3224l.add(aVar);
                        arrayList3 = dependencyNode.f3224l;
                    }
                    arrayList3.add(aVar);
                }
            }
            constraintWidget3 = this.f3227b;
            constraintAnchorArr = constraintWidget3.G;
            constraintAnchor = constraintAnchorArr[0];
            constraintAnchor2 = constraintAnchor.d;
            if (constraintAnchor2 != null || constraintAnchorArr[1].d == null) {
                if (constraintAnchor2 == null) {
                    dependencyNodeH2 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH2 != null) {
                        return;
                    } else {
                        WidgetRun.b(dependencyNode2, dependencyNodeH2, this.f3227b.G[0].c());
                    }
                } else {
                    constraintAnchor3 = constraintAnchorArr[1];
                    if (constraintAnchor3.d == null) {
                        dependencyNodeH = WidgetRun.h(constraintAnchor3);
                        if (dependencyNodeH != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH, -this.f3227b.G[1].c());
                            c(dependencyNode2, dependencyNode, -1, aVar);
                            return;
                        }
                        return;
                    }
                    if ((constraintWidget3 instanceof x3.a) || (constraintWidget4 = constraintWidget3.K) == null) {
                        return;
                    } else {
                        WidgetRun.b(dependencyNode2, constraintWidget4.d.f3232h, constraintWidget3.p());
                    }
                }
                c(dependencyNode, dependencyNode2, 1, aVar);
                return;
            }
            if (!constraintWidget3.t()) {
                DependencyNode dependencyNodeH7 = WidgetRun.h(this.f3227b.G[0]);
                DependencyNode dependencyNodeH8 = WidgetRun.h(this.f3227b.G[1]);
                dependencyNodeH7.b(this);
                dependencyNodeH8.b(this);
                this.f3234j = WidgetRun.RunType.CENTER;
                return;
            }
            dependencyNode2.f3218f = this.f3227b.G[0].c();
            constraintAnchor4 = this.f3227b.G[1];
        }
        dependencyNode.f3218f = -constraintAnchor4.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f3232h;
        if (dependencyNode.f3222j) {
            this.f3227b.P = dependencyNode.f3219g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f3228c = null;
        this.f3232h.c();
        this.f3233i.c();
        this.f3229e.c();
        this.f3231g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3227b.f3193j == 0;
    }

    public final void n() {
        this.f3231g = false;
        DependencyNode dependencyNode = this.f3232h;
        dependencyNode.c();
        dependencyNode.f3222j = false;
        DependencyNode dependencyNode2 = this.f3233i;
        dependencyNode2.c();
        dependencyNode2.f3222j = false;
        this.f3229e.f3222j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f3227b.Y;
    }
}
