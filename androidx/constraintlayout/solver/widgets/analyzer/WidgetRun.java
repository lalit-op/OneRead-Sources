package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import y3.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements y3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintWidget f3227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f3228c;
    public ConstraintWidget.DimensionBehaviour d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.a f3229e = new androidx.constraintlayout.solver.widgets.analyzer.a(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3230f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3231g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DependencyNode f3232h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DependencyNode f3233i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RunType f3234j = RunType.NONE;

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3236a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f3236a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3236a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3236a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3236a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3236a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f3227b = constraintWidget;
    }

    public static void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f3224l.add(dependencyNode2);
        dependencyNode.f3218f = i10;
        dependencyNode2.f3223k.add(dependencyNode);
    }

    public static DependencyNode h(ConstraintAnchor constraintAnchor) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.d;
        if (constraintAnchor2 == null) {
            return null;
        }
        int i10 = a.f3236a[constraintAnchor2.f3173c.ordinal()];
        ConstraintWidget constraintWidget = constraintAnchor2.f3172b;
        if (i10 != 1) {
            if (i10 == 2) {
                widgetRun2 = constraintWidget.d;
            } else if (i10 == 3) {
                widgetRun = constraintWidget.f3185e;
            } else {
                if (i10 == 4) {
                    return constraintWidget.f3185e.f3240k;
                }
                if (i10 != 5) {
                    return null;
                }
                widgetRun2 = constraintWidget.f3185e;
            }
            return widgetRun2.f3233i;
        }
        widgetRun = constraintWidget.d;
        return widgetRun.f3232h;
    }

    public static DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.d;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3172b;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.d : constraintWidget.f3185e;
        int i11 = a.f3236a[constraintAnchor2.f3173c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f3233i;
        }
        return widgetRun.f3232h;
    }

    @Override // y3.d
    public void a(y3.d dVar) {
    }

    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, androidx.constraintlayout.solver.widgets.analyzer.a aVar) {
        dependencyNode.f3224l.add(dependencyNode2);
        dependencyNode.f3224l.add(this.f3229e);
        dependencyNode.f3220h = i10;
        dependencyNode.f3221i = aVar;
        dependencyNode2.f3223k.add(dependencyNode);
        aVar.f3223k.add(dependencyNode);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        int iMax;
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f3227b;
            int i12 = constraintWidget.f3197n;
            iMax = Math.max(constraintWidget.f3196m, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f3227b;
            int i13 = constraintWidget2.f3200q;
            iMax = Math.max(constraintWidget2.f3199p, i10);
            if (i13 > 0) {
                iMax = Math.min(i13, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        }
        return iMax;
    }

    public long j() {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f3229e;
        if (aVar.f3222j) {
            return aVar.f3219g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        int i11;
        int iG;
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f3222j && dependencyNodeH2.f3222j) {
            int iC = constraintAnchor.c() + dependencyNodeH.f3219g;
            int iC2 = dependencyNodeH2.f3219g - constraintAnchor2.c();
            int i12 = iC2 - iC;
            androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f3229e;
            if (!aVar.f3222j) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    int i13 = this.f3226a;
                    if (i13 != 0) {
                        if (i13 == 1) {
                            iG = Math.min(g(aVar.f3237m, i10), i12);
                        } else if (i13 == 2) {
                            ConstraintWidget constraintWidget = this.f3227b;
                            ConstraintWidget constraintWidget2 = constraintWidget.K;
                            if (constraintWidget2 != null) {
                                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = (i10 == 0 ? constraintWidget2.d : constraintWidget2.f3185e).f3229e;
                                if (aVar2.f3222j) {
                                    i11 = (int) ((aVar2.f3219g * (i10 == 0 ? constraintWidget.f3198o : constraintWidget.f3201r)) + 0.5f);
                                }
                            }
                        } else if (i13 == 3) {
                            ConstraintWidget constraintWidget3 = this.f3227b;
                            WidgetRun widgetRun = constraintWidget3.d;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = widgetRun.d;
                            d dVar = constraintWidget3.f3185e;
                            if (dimensionBehaviour3 != dimensionBehaviour2 || widgetRun.f3226a != 3 || dVar.d != dimensionBehaviour2 || dVar.f3226a != 3) {
                                if (i10 == 0) {
                                    widgetRun = dVar;
                                }
                                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = widgetRun.f3229e;
                                if (aVar3.f3222j) {
                                    float f10 = constraintWidget3.N;
                                    iG = i10 == 1 ? (int) ((aVar3.f3219g / f10) + 0.5f) : (int) ((f10 * aVar3.f3219g) + 0.5f);
                                }
                            }
                        }
                        aVar.d(iG);
                    } else {
                        i11 = i12;
                    }
                    iG = g(i11, i10);
                    aVar.d(iG);
                }
            }
            if (aVar.f3222j) {
                int i14 = aVar.f3219g;
                DependencyNode dependencyNode = this.f3233i;
                DependencyNode dependencyNode2 = this.f3232h;
                if (i14 == i12) {
                    dependencyNode2.d(iC);
                    dependencyNode.d(iC2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.f3227b;
                float f11 = i10 == 0 ? constraintWidget4.U : constraintWidget4.V;
                if (dependencyNodeH == dependencyNodeH2) {
                    iC = dependencyNodeH.f3219g;
                    iC2 = dependencyNodeH2.f3219g;
                    f11 = 0.5f;
                }
                dependencyNode2.d((int) ((((iC2 - iC) - i14) * f11) + iC + 0.5f));
                dependencyNode.d(dependencyNode2.f3219g + aVar.f3219g);
            }
        }
    }
}
