package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:168:0x025f  */
    /* JADX WARN: Code duplicated, block: B:188:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:190:0x02be  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:194:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:300:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:301:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:303:0x0505  */
    /* JADX WARN: Code duplicated, block: B:304:0x0508  */
    /* JADX WARN: Code duplicated, block: B:308:0x0510  */
    /* JADX WARN: Code duplicated, block: B:310:0x0518  */
    /* JADX WARN: Code duplicated, block: B:327:0x0576  */
    /* JADX WARN: Code duplicated, block: B:397:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:398:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:401:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:402:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:404:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:406:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:409:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:411:0x06f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x0710 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    public static void a(d dVar, androidx.constraintlayout.solver.c cVar, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        ConstraintAnchor[] constraintAnchorArr;
        ConstraintWidget constraintWidget;
        ConstraintAnchor[] constraintAnchorArr2;
        int i15;
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget2;
        int i16;
        SolverVariable solverVariable3;
        ConstraintAnchor constraintAnchor4;
        SolverVariable solverVariable4;
        ConstraintAnchor constraintAnchor5;
        int iC;
        int i17;
        int iC2;
        ConstraintAnchor constraintAnchor6;
        SolverVariable solverVariable5;
        ConstraintAnchor constraintAnchor7;
        int size;
        float f10;
        ConstraintAnchor constraintAnchor8;
        ConstraintWidget constraintWidget3;
        int i18;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        int i19;
        boolean z16;
        ConstraintWidget constraintWidget4;
        d dVar2 = dVar;
        if (i10 == 0) {
            i11 = dVar2.f3266p0;
            cVarArr = dVar2.f3267s0;
            i12 = 0;
        } else {
            i11 = dVar2.q0;
            cVarArr = dVar2.r0;
            i12 = 2;
        }
        int i20 = 0;
        while (i20 < i11) {
            c cVar2 = cVarArr[i20];
            boolean z17 = cVar2.f3258q;
            int i21 = 8;
            int i22 = 1;
            ConstraintWidget constraintWidget5 = cVar2.f3243a;
            if (z17) {
                i13 = i20;
                i14 = i11;
            } else {
                int i23 = cVar2.f3253l;
                int i24 = i23 * 2;
                ConstraintWidget constraintWidget6 = constraintWidget5;
                ConstraintWidget constraintWidget7 = constraintWidget6;
                boolean z18 = false;
                while (!z18) {
                    cVar2.f3250i += i22;
                    constraintWidget6.f3186e0[i23] = null;
                    constraintWidget6.f3184d0[i23] = null;
                    int i25 = constraintWidget6.X;
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget6.G;
                    if (i25 != i21) {
                        constraintWidget6.l(i23);
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        constraintAnchorArr3[i24].c();
                        int i26 = i24 + 1;
                        constraintAnchorArr3[i26].c();
                        constraintAnchorArr3[i24].c();
                        constraintAnchorArr3[i26].c();
                        if (cVar2.f3244b == null) {
                            cVar2.f3244b = constraintWidget6;
                        }
                        cVar2.d = constraintWidget6;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget6.J[i23];
                        if (dimensionBehaviour2 == dimensionBehaviour) {
                            int i27 = constraintWidget6.f3195l[i23];
                            z16 = z18;
                            if (i27 == 0 || i27 == 3 || i27 == 2) {
                                cVar2.f3251j++;
                                float f11 = constraintWidget6.c0[i23];
                                if (f11 > 0.0f) {
                                    cVar2.f3252k += f11;
                                }
                                if (constraintWidget6.X != 8 && dimensionBehaviour2 == dimensionBehaviour && (i27 == 0 || i27 == 3)) {
                                    if (f11 < 0.0f) {
                                        cVar2.f3255n = true;
                                    } else {
                                        cVar2.f3256o = true;
                                    }
                                    if (cVar2.f3249h == null) {
                                        cVar2.f3249h = new ArrayList<>();
                                    }
                                    cVar2.f3249h.add(constraintWidget6);
                                }
                                if (cVar2.f3247f == null) {
                                    cVar2.f3247f = constraintWidget6;
                                }
                                ConstraintWidget constraintWidget8 = cVar2.f3248g;
                                if (constraintWidget8 != null) {
                                    constraintWidget8.f3184d0[i23] = constraintWidget6;
                                }
                                cVar2.f3248g = constraintWidget6;
                            }
                        } else {
                            z16 = z18;
                        }
                        i20 = i20;
                    } else {
                        z16 = z18;
                        i20 = i20;
                    }
                    ConstraintWidget constraintWidget9 = constraintWidget7;
                    if (constraintWidget9 != constraintWidget6) {
                        constraintWidget9.f3186e0[i23] = constraintWidget6;
                    }
                    ConstraintAnchor constraintAnchor9 = constraintAnchorArr3[i24 + 1].d;
                    if (constraintAnchor9 != null) {
                        constraintWidget4 = constraintAnchor9.f3172b;
                        ConstraintAnchor constraintAnchor10 = constraintWidget4.G[i24].d;
                        if (constraintAnchor10 == null || constraintAnchor10.f3172b != constraintWidget6) {
                            constraintWidget4 = null;
                        }
                    } else {
                        constraintWidget4 = null;
                    }
                    if (constraintWidget4 != null) {
                        z18 = z16;
                    } else {
                        constraintWidget4 = constraintWidget6;
                        z18 = true;
                    }
                    constraintWidget7 = constraintWidget6;
                    i20 = i20;
                    i11 = i11;
                    i22 = 1;
                    i21 = 8;
                    constraintWidget6 = constraintWidget4;
                }
                i13 = i20;
                i14 = i11;
                ConstraintWidget constraintWidget10 = cVar2.f3244b;
                if (constraintWidget10 != null) {
                    constraintWidget10.G[i24].c();
                }
                ConstraintWidget constraintWidget11 = cVar2.d;
                if (constraintWidget11 != null) {
                    constraintWidget11.G[i24 + 1].c();
                }
                cVar2.f3245c = constraintWidget6;
                if (i23 == 0 && cVar2.f3254m) {
                    cVar2.f3246e = constraintWidget6;
                } else {
                    cVar2.f3246e = constraintWidget5;
                }
                cVar2.f3257p = cVar2.f3256o && cVar2.f3255n;
            }
            cVar2.f3258q = true;
            ConstraintWidget constraintWidget12 = cVar2.f3245c;
            ConstraintWidget constraintWidget13 = cVar2.f3244b;
            ConstraintWidget constraintWidget14 = cVar2.d;
            ConstraintWidget constraintWidget15 = cVar2.f3246e;
            float f12 = cVar2.f3252k;
            boolean z19 = dVar2.J[i10] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (i10 == 0) {
                int i28 = constraintWidget15.f3180a0;
                boolean z20 = i28 == 0;
                z11 = i28 == 1;
                if (i28 == 2) {
                    z12 = z20;
                    z13 = z12;
                    z14 = z11;
                    z15 = true;
                } else {
                    z10 = z20;
                    z13 = z10;
                    z14 = z11;
                    z15 = false;
                }
            } else {
                int i29 = constraintWidget15.f3182b0;
                boolean z21 = i29 == 0;
                boolean z22 = i29 == 1;
                if (i29 == 2) {
                    z12 = z21;
                    z11 = z22;
                    z13 = z12;
                    z14 = z11;
                    z15 = true;
                } else {
                    z10 = z21;
                    z11 = z22;
                    z13 = z10;
                    z14 = z11;
                    z15 = false;
                }
            }
            ConstraintWidget constraintWidget16 = constraintWidget5;
            boolean z23 = false;
            while (true) {
                constraintAnchorArr = dVar2.G;
                if (z23) {
                    break;
                }
                float f13 = f12;
                ConstraintAnchor constraintAnchor11 = constraintWidget16.G[i12];
                int i30 = z15 ? 1 : 4;
                int iC3 = constraintAnchor11.c();
                boolean z24 = z23;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget16.J[i10];
                c[] cVarArr2 = cVarArr;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z25 = dimensionBehaviour3 == dimensionBehaviour4 && constraintWidget16.f3195l[i10] == 0;
                ConstraintAnchor constraintAnchor12 = constraintAnchor11.d;
                if (constraintAnchor12 != null && constraintWidget16 != constraintWidget5) {
                    iC3 = constraintAnchor12.c() + iC3;
                }
                int i31 = iC3;
                if (z15 && constraintWidget16 != constraintWidget5 && constraintWidget16 != constraintWidget13) {
                    i30 = 5;
                }
                ConstraintAnchor constraintAnchor13 = constraintAnchor11.d;
                if (constraintAnchor13 != null) {
                    if (constraintWidget16 == constraintWidget13) {
                        solverVariable6 = constraintAnchor11.f3176g;
                        solverVariable7 = constraintAnchor13.f3176g;
                        i19 = 6;
                    } else {
                        solverVariable6 = constraintAnchor11.f3176g;
                        solverVariable7 = constraintAnchor13.f3176g;
                        i19 = 8;
                    }
                    cVar.f(solverVariable6, solverVariable7, i31, i19);
                    cVar.e(constraintAnchor11.f3176g, constraintAnchor11.d.f3176g, i31, (!z25 || z15) ? i30 : 5);
                } else {
                    cVar2 = cVar2;
                }
                ConstraintAnchor[] constraintAnchorArr4 = constraintWidget16.G;
                if (z19) {
                    if (constraintWidget16.X == 8 || constraintWidget16.J[i10] != dimensionBehaviour4) {
                        i18 = 0;
                    } else {
                        i18 = 0;
                        cVar.f(constraintAnchorArr4[i12 + 1].f3176g, constraintAnchorArr4[i12].f3176g, 0, 5);
                    }
                    cVar.f(constraintAnchorArr4[i12].f3176g, constraintAnchorArr[i12].f3176g, i18, 8);
                }
                ConstraintAnchor constraintAnchor14 = constraintAnchorArr4[i12 + 1].d;
                if (constraintAnchor14 != null) {
                    constraintWidget3 = constraintAnchor14.f3172b;
                    ConstraintAnchor constraintAnchor15 = constraintWidget3.G[i12].d;
                    if (constraintAnchor15 == null || constraintAnchor15.f3172b != constraintWidget16) {
                        constraintWidget3 = null;
                    }
                } else {
                    constraintWidget3 = null;
                }
                if (constraintWidget3 != null) {
                    constraintWidget16 = constraintWidget3;
                    z23 = z24;
                } else {
                    z23 = true;
                }
                f12 = f13;
                constraintWidget5 = constraintWidget5;
                cVarArr = cVarArr2;
                constraintWidget15 = constraintWidget15;
                constraintWidget13 = constraintWidget13;
                cVar2 = cVar2;
            }
            c cVar3 = cVar2;
            ConstraintWidget constraintWidget17 = constraintWidget15;
            float f14 = f12;
            ConstraintWidget constraintWidget18 = constraintWidget5;
            ConstraintWidget constraintWidget19 = constraintWidget13;
            c[] cVarArr3 = cVarArr;
            if (constraintWidget14 != null) {
                int i32 = i12 + 1;
                if (constraintWidget12.G[i32].d != null) {
                    ConstraintAnchor constraintAnchor16 = constraintWidget14.G[i32];
                    if ((constraintWidget14.J[i10] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget14.f3195l[i10] == 0) && !z15) {
                        ConstraintAnchor constraintAnchor17 = constraintAnchor16.d;
                        if (constraintAnchor17.f3172b == dVar2) {
                            cVar.e(constraintAnchor16.f3176g, constraintAnchor17.f3176g, -constraintAnchor16.c(), 5);
                        } else if (z15) {
                            constraintAnchor8 = constraintAnchor16.d;
                            if (constraintAnchor8.f3172b == dVar2) {
                                cVar.e(constraintAnchor16.f3176g, constraintAnchor8.f3176g, -constraintAnchor16.c(), 4);
                            }
                        }
                    } else if (z15) {
                        constraintAnchor8 = constraintAnchor16.d;
                        if (constraintAnchor8.f3172b == dVar2) {
                            cVar.e(constraintAnchor16.f3176g, constraintAnchor8.f3176g, -constraintAnchor16.c(), 4);
                        }
                    }
                    cVar.g(constraintAnchor16.f3176g, constraintWidget12.G[i32].d.f3176g, -constraintAnchor16.c(), 6);
                }
            }
            if (z19) {
                int i33 = i12 + 1;
                SolverVariable solverVariable8 = constraintAnchorArr[i33].f3176g;
                ConstraintAnchor constraintAnchor18 = constraintWidget12.G[i33];
                cVar.f(solverVariable8, constraintAnchor18.f3176g, constraintAnchor18.c(), 8);
            }
            ArrayList<ConstraintWidget> arrayList = cVar3.f3249h;
            if (arrayList != null && (size = arrayList.size()) > 1) {
                if (cVar3.f3255n && !cVar3.f3257p) {
                    f14 = cVar3.f3251j;
                }
                ConstraintWidget constraintWidget20 = null;
                float f15 = 0.0f;
                int i34 = 0;
                while (i34 < size) {
                    ConstraintWidget constraintWidget21 = arrayList.get(i34);
                    float f16 = constraintWidget21.c0[i10];
                    ConstraintAnchor[] constraintAnchorArr5 = constraintWidget21.G;
                    if (f16 < 0.0f) {
                        if (cVar3.f3257p) {
                            cVar.e(constraintAnchorArr5[i12 + 1].f3176g, constraintAnchorArr5[i12].f3176g, 0, 4);
                        } else {
                            f16 = 1.0f;
                            f10 = 0.0f;
                        }
                        arrayList = arrayList;
                        size = size;
                        i34++;
                        arrayList = arrayList;
                        size = size;
                    } else {
                        f10 = 0.0f;
                    }
                    if (f16 == f10) {
                        cVar.e(constraintAnchorArr5[i12 + 1].f3176g, constraintAnchorArr5[i12].f3176g, 0, 8);
                        arrayList = arrayList;
                        size = size;
                    } else {
                        if (constraintWidget20 != null) {
                            ConstraintAnchor[] constraintAnchorArr6 = constraintWidget20.G;
                            SolverVariable solverVariable9 = constraintAnchorArr6[i12].f3176g;
                            int i35 = i12 + 1;
                            SolverVariable solverVariable10 = constraintAnchorArr6[i35].f3176g;
                            SolverVariable solverVariable11 = constraintAnchorArr5[i12].f3176g;
                            SolverVariable solverVariable12 = constraintAnchorArr5[i35].f3176g;
                            androidx.constraintlayout.solver.b bVarL = cVar.l();
                            bVarL.f3137b = 0.0f;
                            if (f14 == 0.0f || f15 == f16) {
                                bVarL.d.i(solverVariable9, 1.0f);
                                bVarL.d.i(solverVariable10, -1.0f);
                                bVarL.d.i(solverVariable12, 1.0f);
                                bVarL.d.i(solverVariable11, -1.0f);
                            } else if (f15 == 0.0f) {
                                bVarL.d.i(solverVariable9, 1.0f);
                                bVarL.d.i(solverVariable10, -1.0f);
                            } else if (f16 == f10) {
                                bVarL.d.i(solverVariable11, 1.0f);
                                bVarL.d.i(solverVariable12, -1.0f);
                            } else {
                                float f17 = (f15 / f14) / (f16 / f14);
                                bVarL.d.i(solverVariable9, 1.0f);
                                bVarL.d.i(solverVariable10, -1.0f);
                                bVarL.d.i(solverVariable12, f17);
                                bVarL.d.i(solverVariable11, -f17);
                            }
                            cVar.c(bVarL);
                        }
                        f15 = f16;
                        constraintWidget20 = constraintWidget21;
                    }
                    i34++;
                    arrayList = arrayList;
                    size = size;
                }
            }
            if (constraintWidget19 != null) {
                constraintWidget = constraintWidget19;
                if (constraintWidget == constraintWidget14 || z15) {
                    ConstraintAnchor constraintAnchor19 = constraintWidget18.G[i12];
                    int i36 = i12 + 1;
                    ConstraintAnchor constraintAnchor20 = constraintWidget12.G[i36];
                    ConstraintAnchor constraintAnchor21 = constraintAnchor19.d;
                    SolverVariable solverVariable13 = constraintAnchor21 != null ? constraintAnchor21.f3176g : null;
                    ConstraintAnchor constraintAnchor22 = constraintAnchor20.d;
                    SolverVariable solverVariable14 = constraintAnchor22 != null ? constraintAnchor22.f3176g : null;
                    ConstraintAnchor constraintAnchor23 = constraintWidget.G[i12];
                    ConstraintAnchor constraintAnchor24 = constraintWidget14.G[i36];
                    if (solverVariable13 == null || solverVariable14 == null) {
                        i13 = i13;
                        i13 = i13;
                    } else {
                        cVar.b(constraintAnchor23.f3176g, solverVariable13, constraintAnchor23.c(), i10 == 0 ? constraintWidget17.U : constraintWidget17.V, solverVariable14, constraintAnchor24.f3176g, constraintAnchor24.c(), 7);
                    }
                }
                if ((z13 || z14) && constraintWidget != null && constraintWidget != constraintWidget14) {
                    constraintAnchorArr2 = constraintWidget.G;
                    ConstraintAnchor constraintAnchor25 = constraintAnchorArr2[i12];
                    i15 = i12 + 1;
                    constraintAnchor = constraintWidget14.G[i15];
                    constraintAnchor2 = constraintAnchor25.d;
                    if (constraintAnchor2 != null) {
                        solverVariable = constraintAnchor2.f3176g;
                    } else {
                        solverVariable = null;
                    }
                    constraintAnchor3 = constraintAnchor.d;
                    if (constraintAnchor3 != null) {
                        solverVariable2 = constraintAnchor3.f3176g;
                    } else {
                        solverVariable2 = null;
                    }
                    if (constraintWidget12 != constraintWidget14) {
                        ConstraintAnchor constraintAnchor26 = constraintWidget12.G[i15].d;
                        solverVariable2 = constraintAnchor26 != null ? constraintAnchor26.f3176g : null;
                    }
                    if (constraintWidget == constraintWidget14) {
                        constraintAnchor = constraintAnchorArr2[i15];
                    }
                    if (solverVariable == null && solverVariable2 != null) {
                        cVar.b(constraintAnchor25.f3176g, solverVariable, constraintAnchor25.c(), 0.5f, solverVariable2, constraintAnchor.f3176g, constraintWidget14.G[i15].c(), 5);
                    }
                }
                i20 = i13 + 1;
                dVar2 = dVar;
                i11 = i14;
                cVarArr = cVarArr3;
            } else {
                constraintWidget = constraintWidget19;
            }
            if (!z13 || constraintWidget == null) {
                i13 = i13;
                int i37 = 8;
                if (z14 && constraintWidget != null) {
                    int i38 = cVar3.f3251j;
                    boolean z26 = i38 > 0 && cVar3.f3250i == i38;
                    ConstraintWidget constraintWidget22 = constraintWidget;
                    ConstraintWidget constraintWidget23 = constraintWidget22;
                    while (constraintWidget23 != null) {
                        ConstraintWidget constraintWidget24 = constraintWidget23.f3186e0[i10];
                        while (constraintWidget24 != null && constraintWidget24.X == i37) {
                            constraintWidget24 = constraintWidget24.f3186e0[i10];
                        }
                        if (constraintWidget23 == constraintWidget || constraintWidget23 == constraintWidget14 || constraintWidget24 == null) {
                            constraintWidget2 = constraintWidget22;
                            i16 = 8;
                        } else {
                            ConstraintWidget constraintWidget25 = constraintWidget24 == constraintWidget14 ? null : constraintWidget24;
                            ConstraintAnchor[] constraintAnchorArr7 = constraintWidget23.G;
                            ConstraintAnchor constraintAnchor27 = constraintAnchorArr7[i12];
                            SolverVariable solverVariable15 = constraintAnchor27.f3176g;
                            int i39 = i12 + 1;
                            SolverVariable solverVariable16 = constraintWidget22.G[i39].f3176g;
                            int iC4 = constraintAnchor27.c();
                            int iC5 = constraintAnchorArr7[i39].c();
                            if (constraintWidget25 != null) {
                                constraintAnchor4 = constraintWidget25.G[i12];
                                solverVariable4 = constraintAnchor4.f3176g;
                                ConstraintAnchor constraintAnchor28 = constraintAnchor4.d;
                                solverVariable3 = constraintAnchor28 != null ? constraintAnchor28.f3176g : null;
                            } else {
                                ConstraintAnchor constraintAnchor29 = constraintWidget14.G[i12];
                                SolverVariable solverVariable17 = constraintAnchor29 != null ? constraintAnchor29.f3176g : null;
                                solverVariable3 = constraintAnchorArr7[i39].f3176g;
                                constraintAnchor4 = constraintAnchor29;
                                solverVariable4 = solverVariable17;
                            }
                            int iC6 = constraintAnchor4 != null ? constraintAnchor4.c() + iC5 : iC5;
                            int iC7 = constraintWidget22.G[i39].c() + iC4;
                            int i40 = z26 ? 8 : 4;
                            if (solverVariable15 == null || solverVariable16 == null || solverVariable4 == null || solverVariable3 == null) {
                                constraintWidget2 = constraintWidget22;
                                i16 = 8;
                            } else {
                                SolverVariable solverVariable18 = solverVariable3;
                                constraintWidget2 = constraintWidget22;
                                i16 = 8;
                                cVar.b(solverVariable15, solverVariable16, iC7, 0.5f, solverVariable4, solverVariable18, iC6, i40);
                            }
                            constraintWidget24 = constraintWidget25;
                        }
                        constraintWidget22 = constraintWidget23.X != i16 ? constraintWidget23 : constraintWidget2;
                        constraintWidget23 = constraintWidget24;
                        i37 = 8;
                    }
                    ConstraintAnchor constraintAnchor30 = constraintWidget.G[i12];
                    ConstraintAnchor constraintAnchor31 = constraintWidget18.G[i12].d;
                    int i41 = i12 + 1;
                    ConstraintAnchor constraintAnchor32 = constraintWidget14.G[i41];
                    ConstraintAnchor constraintAnchor33 = constraintWidget12.G[i41].d;
                    if (constraintAnchor31 != null) {
                        if (constraintWidget != constraintWidget14) {
                            cVar.e(constraintAnchor30.f3176g, constraintAnchor31.f3176g, constraintAnchor30.c(), 5);
                        } else if (constraintAnchor33 != null) {
                            cVar.b(constraintAnchor30.f3176g, constraintAnchor31.f3176g, constraintAnchor30.c(), 0.5f, constraintAnchor32.f3176g, constraintAnchor33.f3176g, constraintAnchor32.c(), 5);
                        }
                    }
                    if (constraintAnchor33 != null && constraintWidget != constraintWidget14) {
                        cVar.e(constraintAnchor32.f3176g, constraintAnchor33.f3176g, -constraintAnchor32.c(), 5);
                    }
                }
            } else {
                int i42 = cVar3.f3251j;
                boolean z27 = i42 > 0 && cVar3.f3250i == i42;
                ConstraintWidget constraintWidget26 = constraintWidget;
                ConstraintWidget constraintWidget27 = constraintWidget26;
                while (constraintWidget27 != null) {
                    ConstraintWidget constraintWidget28 = constraintWidget27.f3186e0[i10];
                    while (constraintWidget28 != null && constraintWidget28.X == 8) {
                        constraintWidget28 = constraintWidget28.f3186e0[i10];
                    }
                    if (constraintWidget28 != null || constraintWidget27 == constraintWidget14) {
                        ConstraintAnchor[] constraintAnchorArr8 = constraintWidget27.G;
                        ConstraintAnchor constraintAnchor34 = constraintAnchorArr8[i12];
                        SolverVariable solverVariable19 = constraintAnchor34.f3176g;
                        ConstraintAnchor constraintAnchor35 = constraintAnchor34.d;
                        SolverVariable solverVariable20 = constraintAnchor35 != null ? constraintAnchor35.f3176g : null;
                        if (constraintWidget26 != constraintWidget27) {
                            constraintAnchor5 = constraintWidget26.G[i12 + 1];
                        } else {
                            if (constraintWidget27 == constraintWidget && constraintWidget26 == constraintWidget27) {
                                constraintAnchor5 = constraintWidget18.G[i12].d;
                                if (constraintAnchor5 == null) {
                                    solverVariable20 = null;
                                }
                            }
                            iC = constraintAnchor34.c();
                            i17 = i12 + 1;
                            iC2 = constraintAnchorArr8[i17].c();
                            if (constraintWidget28 != null) {
                                constraintAnchor6 = constraintWidget28.G[i12];
                                solverVariable5 = constraintAnchor6.f3176g;
                                constraintAnchor7 = constraintAnchorArr8[i17];
                            } else {
                                constraintAnchor6 = constraintWidget12.G[i17].d;
                                if (constraintAnchor6 != null) {
                                    solverVariable5 = constraintAnchor6.f3176g;
                                } else {
                                    solverVariable5 = null;
                                }
                                constraintAnchor7 = constraintAnchorArr8[i17];
                            }
                            SolverVariable solverVariable21 = constraintAnchor7.f3176g;
                            if (constraintAnchor6 != null) {
                                iC2 = constraintAnchor6.c() + iC2;
                            }
                            if (constraintWidget26 != null) {
                                iC += constraintWidget26.G[i17].c();
                            }
                            if (solverVariable19 == null && solverVariable20 != null && solverVariable5 != null && solverVariable21 != null) {
                                if (constraintWidget27 == constraintWidget) {
                                    iC = constraintWidget.G[i12].c();
                                }
                                int i43 = iC;
                                if (constraintWidget27 == constraintWidget14) {
                                    iC2 = constraintWidget14.G[i17].c();
                                }
                                constraintWidget18 = constraintWidget18;
                                constraintWidget28 = constraintWidget28;
                                int i44 = iC2;
                                constraintWidget26 = constraintWidget26;
                                i13 = i13;
                                cVar.b(solverVariable19, solverVariable20, i43, 0.5f, solverVariable5, solverVariable21, i44, z27 ? 8 : 5);
                            }
                            if (constraintWidget27.X != 8) {
                                constraintWidget26 = constraintWidget27;
                            }
                            constraintWidget26 = constraintWidget26;
                            constraintWidget27 = constraintWidget28;
                            i13 = i13;
                            constraintWidget18 = constraintWidget18;
                        }
                        solverVariable20 = constraintAnchor5.f3176g;
                        iC = constraintAnchor34.c();
                        i17 = i12 + 1;
                        iC2 = constraintAnchorArr8[i17].c();
                        if (constraintWidget28 != null) {
                            constraintAnchor6 = constraintWidget28.G[i12];
                            solverVariable5 = constraintAnchor6.f3176g;
                            constraintAnchor7 = constraintAnchorArr8[i17];
                        } else {
                            constraintAnchor6 = constraintWidget12.G[i17].d;
                            if (constraintAnchor6 != null) {
                                solverVariable5 = constraintAnchor6.f3176g;
                            } else {
                                solverVariable5 = null;
                            }
                            constraintAnchor7 = constraintAnchorArr8[i17];
                        }
                        SolverVariable solverVariable22 = constraintAnchor7.f3176g;
                        if (constraintAnchor6 != null) {
                            iC2 = constraintAnchor6.c() + iC2;
                        }
                        if (constraintWidget26 != null) {
                            iC += constraintWidget26.G[i17].c();
                        }
                        if (solverVariable19 == null) {
                        }
                    }
                    if (constraintWidget27.X != 8) {
                        constraintWidget26 = constraintWidget27;
                    }
                    constraintWidget26 = constraintWidget26;
                    constraintWidget27 = constraintWidget28;
                    i13 = i13;
                    constraintWidget18 = constraintWidget18;
                }
                i13 = i13;
            }
            if (z13) {
                constraintAnchorArr2 = constraintWidget.G;
                ConstraintAnchor constraintAnchor210 = constraintAnchorArr2[i12];
                i15 = i12 + 1;
                constraintAnchor = constraintWidget14.G[i15];
                constraintAnchor2 = constraintAnchor210.d;
                if (constraintAnchor2 != null) {
                    solverVariable = constraintAnchor2.f3176g;
                } else {
                    solverVariable = null;
                }
                constraintAnchor3 = constraintAnchor.d;
                if (constraintAnchor3 != null) {
                    solverVariable2 = constraintAnchor3.f3176g;
                } else {
                    solverVariable2 = null;
                }
                if (constraintWidget12 != constraintWidget14) {
                    ConstraintAnchor constraintAnchor211 = constraintWidget12.G[i15].d;
                    solverVariable2 = constraintAnchor211 != null ? constraintAnchor211.f3176g : null;
                }
                if (constraintWidget == constraintWidget14) {
                    constraintAnchor = constraintAnchorArr2[i15];
                }
                if (solverVariable == null) {
                }
            } else {
                constraintAnchorArr2 = constraintWidget.G;
                ConstraintAnchor constraintAnchor212 = constraintAnchorArr2[i12];
                i15 = i12 + 1;
                constraintAnchor = constraintWidget14.G[i15];
                constraintAnchor2 = constraintAnchor212.d;
                if (constraintAnchor2 != null) {
                    solverVariable = constraintAnchor2.f3176g;
                } else {
                    solverVariable = null;
                }
                constraintAnchor3 = constraintAnchor.d;
                if (constraintAnchor3 != null) {
                    solverVariable2 = constraintAnchor3.f3176g;
                } else {
                    solverVariable2 = null;
                }
                if (constraintWidget12 != constraintWidget14) {
                    ConstraintAnchor constraintAnchor213 = constraintWidget12.G[i15].d;
                    solverVariable2 = constraintAnchor213 != null ? constraintAnchor213.f3176g : null;
                }
                if (constraintWidget == constraintWidget14) {
                    constraintAnchor = constraintAnchorArr2[i15];
                }
                if (solverVariable == null) {
                }
            }
            i20 = i13 + 1;
            dVar2 = dVar;
            i11 = i14;
            cVarArr = cVarArr3;
        }
    }
}
