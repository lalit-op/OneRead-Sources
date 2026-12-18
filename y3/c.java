package y3;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<WidgetRun> f18857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f18858l;

    /* JADX WARN: Code duplicated, block: B:9:0x001e A[PHI: r2
  0x001e: PHI (r2v2 androidx.constraintlayout.solver.widgets.ConstraintAnchor) = 
  (r2v0 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
  (r2v3 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
 binds: [B:14:0x002b, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    public c(ConstraintWidget constraintWidget, int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintWidget constraintWidget2;
        super(constraintWidget);
        this.f18857k = new ArrayList<>();
        this.f3230f = i10;
        ConstraintWidget constraintWidgetN = this.f3227b;
        while (true) {
            int i11 = this.f3230f;
            if (i11 == 0) {
                ConstraintAnchor constraintAnchor2 = constraintWidgetN.f3206y;
                constraintAnchor = constraintAnchor2.d;
                if (constraintAnchor == null || constraintAnchor.d != constraintAnchor2) {
                    constraintWidget2 = null;
                } else {
                    constraintWidget2 = constraintAnchor.f3172b;
                }
            } else {
                if (i11 == 1) {
                    ConstraintAnchor constraintAnchor3 = constraintWidgetN.f3207z;
                    constraintAnchor = constraintAnchor3.d;
                    if (constraintAnchor != null && constraintAnchor.d == constraintAnchor3) {
                        constraintWidget2 = constraintAnchor.f3172b;
                    }
                } else {
                    constraintWidgetN.getClass();
                }
                constraintWidget2 = null;
            }
            if (constraintWidget2 == null) {
                break;
            } else {
                constraintWidgetN = constraintWidget2;
            }
        }
        this.f3227b = constraintWidgetN;
        int i12 = this.f3230f;
        WidgetRun widgetRun = i12 == 0 ? constraintWidgetN.d : i12 == 1 ? constraintWidgetN.f3185e : null;
        ArrayList<WidgetRun> arrayList = this.f18857k;
        while (true) {
            arrayList.add(widgetRun);
            constraintWidgetN = constraintWidgetN.n(this.f3230f);
            if (constraintWidgetN == null) {
                break;
            }
            int i13 = this.f3230f;
            widgetRun = i13 == 0 ? constraintWidgetN.d : i13 == 1 ? constraintWidgetN.f3185e : null;
        }
        for (WidgetRun widgetRun2 : arrayList) {
            int i14 = this.f3230f;
            if (i14 == 0) {
                widgetRun2.f3227b.f3181b = this;
            } else if (i14 == 1) {
                widgetRun2.f3227b.f3183c = this;
            }
        }
        if ((this.f3230f == 0 && ((androidx.constraintlayout.solver.widgets.d) this.f3227b.K).f3262l0) && arrayList.size() > 1) {
            this.f3227b = arrayList.get(arrayList.size() - 1).f3227b;
        }
        this.f18858l = this.f3230f == 0 ? this.f3227b.f3180a0 : this.f3227b.f3182b0;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01bd A[PHI: r2 r25
  0x01bd: PHI (r2v70 int) = (r2v66 int), (r2v75 int) binds: [B:120:0x01bb, B:111:0x019b] A[DONT_GENERATE, DONT_INLINE]
  0x01bd: PHI (r25v3 float) = (r25v2 float), (r25v5 float) binds: [B:120:0x01bb, B:111:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:310:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2 A[ADDED_TO_REGION] */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, y3.d
    public final void a(d dVar) {
        int i10;
        ArrayList<WidgetRun> arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        int i15;
        boolean z10;
        ArrayList<WidgetRun> arrayList2;
        int i16;
        int i17;
        int i18;
        float f11;
        int iMax;
        int i19;
        int i20;
        float f12;
        DependencyNode dependencyNode = this.f3232h;
        if (dependencyNode.f3222j) {
            DependencyNode dependencyNode2 = this.f3233i;
            if (dependencyNode2.f3222j) {
                ConstraintWidget constraintWidget = this.f3227b.K;
                boolean z11 = (constraintWidget == null || !(constraintWidget instanceof androidx.constraintlayout.solver.widgets.d)) ? false : ((androidx.constraintlayout.solver.widgets.d) constraintWidget).f3262l0;
                int i21 = dependencyNode2.f3219g - dependencyNode.f3219g;
                ArrayList<WidgetRun> arrayList3 = this.f18857k;
                int size = arrayList3.size();
                int i22 = 0;
                while (true) {
                    i10 = -1;
                    if (i22 >= size) {
                        i22 = -1;
                        break;
                    } else if (arrayList3.get(i22).f3227b.X != 8) {
                        break;
                    } else {
                        i22++;
                    }
                }
                int i23 = size - 1;
                for (int i24 = i23; i24 >= 0; i24--) {
                    if (arrayList3.get(i24).f3227b.X != 8) {
                        i10 = i24;
                        break;
                    }
                }
                int i25 = 0;
                while (true) {
                    if (i25 >= 2) {
                        arrayList = arrayList3;
                        i11 = i22;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        f10 = 0.0f;
                        break;
                    }
                    int i26 = 0;
                    i14 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    f10 = 0.0f;
                    while (i26 < size) {
                        WidgetRun widgetRun = arrayList3.get(i26);
                        ConstraintWidget constraintWidget2 = widgetRun.f3227b;
                        ArrayList<WidgetRun> arrayList4 = arrayList3;
                        if (constraintWidget2.X == 8) {
                            i19 = i22;
                        } else {
                            i28++;
                            if (i26 > 0 && i26 >= i22) {
                                i14 += widgetRun.f3232h.f3218f;
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar = widgetRun.f3229e;
                            int i29 = aVar.f3219g;
                            i19 = i22;
                            boolean z12 = widgetRun.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z12) {
                                int i30 = this.f3230f;
                                if (i30 == 0 && !constraintWidget2.d.f3229e.f3222j) {
                                    return;
                                }
                                if (i30 == 1 && !constraintWidget2.f3185e.f3229e.f3222j) {
                                    return;
                                }
                            } else {
                                if (widgetRun.f3226a == 1 && i25 == 0) {
                                    i20 = aVar.f3237m;
                                    i27++;
                                } else {
                                    if (aVar.f3222j) {
                                        i20 = i29;
                                    }
                                    if (z12) {
                                        i14 += i20;
                                    } else {
                                        i27++;
                                        f12 = constraintWidget2.c0[this.f3230f];
                                        if (f12 >= 0.0f) {
                                            f10 += f12;
                                        }
                                    }
                                    if (i26 >= i23 && i26 < i10) {
                                        i14 += -widgetRun.f3233i.f3218f;
                                    }
                                }
                                z12 = true;
                                if (z12) {
                                    i27++;
                                    f12 = constraintWidget2.c0[this.f3230f];
                                    if (f12 >= 0.0f) {
                                        f10 += f12;
                                    }
                                } else {
                                    i14 += i20;
                                }
                                if (i26 >= i23) {
                                }
                            }
                            i20 = i29;
                            if (z12) {
                                i27++;
                                f12 = constraintWidget2.c0[this.f3230f];
                                if (f12 >= 0.0f) {
                                    f10 += f12;
                                }
                            } else {
                                i14 += i20;
                            }
                            if (i26 >= i23) {
                            }
                        }
                        i26++;
                        arrayList3 = arrayList4;
                        i22 = i19;
                    }
                    arrayList = arrayList3;
                    i11 = i22;
                    if (i14 < i21 || i27 == 0) {
                        i12 = i27;
                        i13 = i28;
                        break;
                    } else {
                        i25++;
                        arrayList3 = arrayList;
                        i22 = i11;
                    }
                }
                int i31 = dependencyNode.f3219g;
                if (z11) {
                    i31 = dependencyNode2.f3219g;
                }
                if (i14 > i21) {
                    int i32 = (int) (((i14 - i21) / 2.0f) + 0.5f);
                    i31 = z11 ? i31 + i32 : i31 - i32;
                }
                if (i12 > 0) {
                    float f13 = i21 - i14;
                    int i33 = (int) ((f13 / i12) + 0.5f);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < size) {
                        ArrayList<WidgetRun> arrayList5 = arrayList;
                        WidgetRun widgetRun2 = arrayList5.get(i34);
                        int i36 = i33;
                        ConstraintWidget constraintWidget3 = widgetRun2.f3227b;
                        int i37 = i14;
                        int i38 = i31;
                        if (constraintWidget3.X != 8 && widgetRun2.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = widgetRun2.f3229e;
                            if (aVar2.f3222j) {
                                z11 = z11;
                                f11 = f13;
                            } else {
                                int i39 = f10 > 0.0f ? (int) (((constraintWidget3.c0[this.f3230f] * f13) / f10) + 0.5f) : i36;
                                if (this.f3230f == 0) {
                                    int i40 = constraintWidget3.f3197n;
                                    f11 = f13;
                                    iMax = Math.max(constraintWidget3.f3196m, widgetRun2.f3226a == 1 ? Math.min(i39, aVar2.f3237m) : i39);
                                    if (i40 > 0) {
                                        iMax = Math.min(i40, iMax);
                                    }
                                    if (iMax != i39) {
                                        i35++;
                                        i39 = iMax;
                                    }
                                } else {
                                    f11 = f13;
                                    int i41 = constraintWidget3.f3200q;
                                    iMax = Math.max(constraintWidget3.f3199p, widgetRun2.f3226a == 1 ? Math.min(i39, aVar2.f3237m) : i39);
                                    if (i41 > 0) {
                                        iMax = Math.min(i41, iMax);
                                    }
                                    if (iMax != i39) {
                                        i35++;
                                        i39 = iMax;
                                    }
                                }
                                aVar2.d(i39);
                            }
                        } else {
                            z11 = z11;
                            f11 = f13;
                        }
                        i34++;
                        i33 = i36;
                        i14 = i37;
                        i31 = i38;
                        z11 = z11;
                        f13 = f11;
                        arrayList = arrayList5;
                    }
                    i15 = i31;
                    z10 = z11;
                    arrayList2 = arrayList;
                    int i42 = i14;
                    if (i35 > 0) {
                        i12 -= i35;
                        int i43 = 0;
                        int i44 = 0;
                        while (i43 < size) {
                            WidgetRun widgetRun3 = arrayList2.get(i43);
                            if (widgetRun3.f3227b.X == 8) {
                                i18 = i11;
                            } else {
                                i18 = i11;
                                if (i43 > 0 && i43 >= i18) {
                                    i44 += widgetRun3.f3232h.f3218f;
                                }
                                i44 += widgetRun3.f3229e.f3219g;
                                if (i43 < i23 && i43 < i10) {
                                    i44 += -widgetRun3.f3233i.f3218f;
                                }
                            }
                            i43++;
                            i11 = i18;
                        }
                        i16 = i11;
                        i14 = i44;
                    } else {
                        i16 = i11;
                        i14 = i42;
                    }
                    i17 = 2;
                    if (this.f18858l == 2 && i35 == 0) {
                        this.f18858l = 0;
                    }
                } else {
                    i15 = i31;
                    z10 = z11;
                    arrayList2 = arrayList;
                    i16 = i11;
                    i17 = 2;
                }
                if (i14 > i21) {
                    this.f18858l = i17;
                }
                if (i13 > 0 && i12 == 0 && i16 == i10) {
                    this.f18858l = i17;
                }
                int i45 = this.f18858l;
                if (i45 == 1) {
                    int i46 = i13 > 1 ? (i21 - i14) / (i13 - 1) : i13 == 1 ? (i21 - i14) / 2 : 0;
                    if (i12 > 0) {
                        i46 = 0;
                    }
                    int i47 = i15;
                    for (int i48 = 0; i48 < size; i48++) {
                        WidgetRun widgetRun4 = arrayList2.get(z10 ? size - (i48 + 1) : i48);
                        int i49 = widgetRun4.f3227b.X;
                        DependencyNode dependencyNode3 = widgetRun4.f3233i;
                        DependencyNode dependencyNode4 = widgetRun4.f3232h;
                        if (i49 == 8) {
                            dependencyNode4.d(i47);
                            dependencyNode3.d(i47);
                        } else {
                            if (i48 > 0) {
                                i47 = z10 ? i47 - i46 : i47 + i46;
                            }
                            if (i48 > 0 && i48 >= i16) {
                                int i50 = dependencyNode4.f3218f;
                                i47 = z10 ? i47 - i50 : i47 + i50;
                            }
                            if (z10) {
                                dependencyNode3.d(i47);
                            } else {
                                dependencyNode4.d(i47);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = widgetRun4.f3229e;
                            int i51 = aVar3.f3219g;
                            if (widgetRun4.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f3226a == 1) {
                                i51 = aVar3.f3237m;
                            }
                            i47 = z10 ? i47 - i51 : i47 + i51;
                            if (z10) {
                                dependencyNode4.d(i47);
                            } else {
                                dependencyNode3.d(i47);
                            }
                            widgetRun4.f3231g = true;
                            if (i48 < i23 && i48 < i10) {
                                int i52 = -dependencyNode3.f3218f;
                                i47 = z10 ? i47 - i52 : i47 + i52;
                            }
                        }
                    }
                    return;
                }
                if (i45 == 0) {
                    int i53 = (i21 - i14) / (i13 + 1);
                    if (i12 > 0) {
                        i53 = 0;
                    }
                    int i54 = i15;
                    for (int i55 = 0; i55 < size; i55++) {
                        WidgetRun widgetRun5 = arrayList2.get(z10 ? size - (i55 + 1) : i55);
                        int i56 = widgetRun5.f3227b.X;
                        DependencyNode dependencyNode5 = widgetRun5.f3233i;
                        DependencyNode dependencyNode6 = widgetRun5.f3232h;
                        if (i56 == 8) {
                            dependencyNode6.d(i54);
                            dependencyNode5.d(i54);
                        } else {
                            int i57 = z10 ? i54 - i53 : i54 + i53;
                            if (i55 > 0 && i55 >= i16) {
                                int i58 = dependencyNode6.f3218f;
                                i57 = z10 ? i57 - i58 : i57 + i58;
                            }
                            if (z10) {
                                dependencyNode5.d(i57);
                            } else {
                                dependencyNode6.d(i57);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = widgetRun5.f3229e;
                            int iMin = aVar4.f3219g;
                            if (widgetRun5.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f3226a == 1) {
                                iMin = Math.min(iMin, aVar4.f3237m);
                            }
                            i54 = z10 ? i57 - iMin : i57 + iMin;
                            if (z10) {
                                dependencyNode6.d(i54);
                            } else {
                                dependencyNode5.d(i54);
                            }
                            if (i55 < i23 && i55 < i10) {
                                int i59 = -dependencyNode5.f3218f;
                                i54 = z10 ? i54 - i59 : i54 + i59;
                            }
                        }
                    }
                    return;
                }
                if (i45 == 2) {
                    float f14 = this.f3230f == 0 ? this.f3227b.U : this.f3227b.V;
                    if (z10) {
                        f14 = 1.0f - f14;
                    }
                    int i60 = (int) (((i21 - i14) * f14) + 0.5f);
                    if (i60 < 0 || i12 > 0) {
                        i60 = 0;
                    }
                    int i61 = z10 ? i15 - i60 : i15 + i60;
                    for (int i62 = 0; i62 < size; i62++) {
                        WidgetRun widgetRun6 = arrayList2.get(z10 ? size - (i62 + 1) : i62);
                        int i63 = widgetRun6.f3227b.X;
                        DependencyNode dependencyNode7 = widgetRun6.f3233i;
                        DependencyNode dependencyNode8 = widgetRun6.f3232h;
                        if (i63 == 8) {
                            dependencyNode8.d(i61);
                            dependencyNode7.d(i61);
                        } else {
                            if (i62 > 0 && i62 >= i16) {
                                int i64 = dependencyNode8.f3218f;
                                i61 = z10 ? i61 - i64 : i61 + i64;
                            }
                            if (z10) {
                                dependencyNode7.d(i61);
                            } else {
                                dependencyNode8.d(i61);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = widgetRun6.f3229e;
                            int i65 = aVar5.f3219g;
                            if (widgetRun6.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f3226a == 1) {
                                i65 = aVar5.f3237m;
                            }
                            i61 = z10 ? i61 - i65 : i61 + i65;
                            if (z10) {
                                dependencyNode8.d(i61);
                            } else {
                                dependencyNode7.d(i61);
                            }
                            if (i62 < i23 && i62 < i10) {
                                int i66 = -dependencyNode7.f3218f;
                                i61 = z10 ? i61 - i66 : i61 + i66;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f A[PHI: r0 r1
  0x009f: PHI (r0v9 int) = (r0v6 int), (r0v13 int) binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r1v10 androidx.constraintlayout.solver.widgets.analyzer.DependencyNode) = 
  (r1v7 androidx.constraintlayout.solver.widgets.analyzer.DependencyNode)
  (r1v14 androidx.constraintlayout.solver.widgets.analyzer.DependencyNode)
 binds: [B:29:0x009d, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        DependencyNode dependencyNodeI;
        int iC;
        ArrayList<WidgetRun> arrayList = this.f18857k;
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = arrayList.get(0).f3227b;
        ConstraintWidget constraintWidget2 = arrayList.get(size - 1).f3227b;
        int i10 = this.f3230f;
        DependencyNode dependencyNode = this.f3233i;
        DependencyNode dependencyNode2 = this.f3232h;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.f3206y;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.A;
            DependencyNode dependencyNodeI2 = WidgetRun.i(constraintAnchor, 0);
            int iC2 = constraintAnchor.c();
            ConstraintWidget constraintWidgetM = m();
            if (constraintWidgetM != null) {
                iC2 = constraintWidgetM.f3206y.c();
            }
            if (dependencyNodeI2 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI2, iC2);
            }
            dependencyNodeI = WidgetRun.i(constraintAnchor2, 0);
            iC = constraintAnchor2.c();
            ConstraintWidget constraintWidgetN = n();
            if (constraintWidgetN != null) {
                iC = constraintWidgetN.A.c();
            }
            if (dependencyNodeI != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI, -iC);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.f3207z;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.B;
            DependencyNode dependencyNodeI3 = WidgetRun.i(constraintAnchor3, 1);
            int iC3 = constraintAnchor3.c();
            ConstraintWidget constraintWidgetM2 = m();
            if (constraintWidgetM2 != null) {
                iC3 = constraintWidgetM2.f3207z.c();
            }
            if (dependencyNodeI3 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI3, iC3);
            }
            dependencyNodeI = WidgetRun.i(constraintAnchor4, 1);
            iC = constraintAnchor4.c();
            ConstraintWidget constraintWidgetN2 = n();
            if (constraintWidgetN2 != null) {
                iC = constraintWidgetN2.B.c();
            }
            if (dependencyNodeI != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI, -iC);
            }
        }
        dependencyNode2.f3214a = this;
        dependencyNode.f3214a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f18857k;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).e();
            i10++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f3228c = null;
        Iterator<WidgetRun> it = this.f18857k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final long j() {
        ArrayList<WidgetRun> arrayList = this.f18857k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = arrayList.get(i10);
            j10 = ((long) widgetRun.f3233i.f3218f) + widgetRun.j() + j10 + ((long) widgetRun.f3232h.f3218f);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        ArrayList<WidgetRun> arrayList = this.f18857k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).k()) {
                return false;
            }
        }
        return true;
    }

    public final ConstraintWidget m() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f18857k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            ConstraintWidget constraintWidget = arrayList.get(i10).f3227b;
            if (constraintWidget.X != 8) {
                return constraintWidget;
            }
            i10++;
        }
    }

    public final ConstraintWidget n() {
        ArrayList<WidgetRun> arrayList = this.f18857k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ConstraintWidget constraintWidget = arrayList.get(size).f3227b;
            if (constraintWidget.X != 8) {
                return constraintWidget;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f3230f == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.f18857k) {
            strConcat = androidx.appcompat.widget.wps.fc.codec.a.h(androidx.appcompat.widget.wps.fc.codec.a.h(strConcat, "<") + widgetRun, "> ");
        }
        return strConcat;
    }
}
