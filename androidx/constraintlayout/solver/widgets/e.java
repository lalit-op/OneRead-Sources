package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    public ConstraintWidget[] R0;
    public int u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f3270v0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f3271w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f3272x0 = -1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f3273y0 = -1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f3274z0 = -1;
    public float A0 = 0.5f;
    public float B0 = 0.5f;
    public float C0 = 0.5f;
    public float D0 = 0.5f;
    public float E0 = 0.5f;
    public float F0 = 0.5f;
    public int G0 = 0;
    public int H0 = 0;
    public int I0 = 2;
    public int J0 = 2;
    public int K0 = 0;
    public int L0 = -1;
    public int M0 = 0;
    public final ArrayList<a> N0 = new ArrayList<>();
    public ConstraintWidget[] O0 = null;
    public ConstraintWidget[] P0 = null;
    public int[] Q0 = null;
    public int S0 = 0;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3275a;
        public ConstraintAnchor d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ConstraintAnchor f3278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ConstraintAnchor f3279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ConstraintAnchor f3280g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3281h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3282i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3283j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3284k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3290q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget f3276b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3277c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f3285l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3286m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3287n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f3288o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3289p = 0;

        public a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f3281h = 0;
            this.f3282i = 0;
            this.f3283j = 0;
            this.f3284k = 0;
            this.f3290q = 0;
            this.f3275a = i10;
            this.d = constraintAnchor;
            this.f3278e = constraintAnchor2;
            this.f3279f = constraintAnchor3;
            this.f3280g = constraintAnchor4;
            this.f3281h = e.this.f3303n0;
            this.f3282i = e.this.f3299j0;
            this.f3283j = e.this.f3304o0;
            this.f3284k = e.this.f3300k0;
            this.f3290q = i11;
        }

        public final void a(ConstraintWidget constraintWidget) {
            int i10 = this.f3275a;
            e eVar = e.this;
            if (i10 == 0) {
                int iH = eVar.H(constraintWidget, this.f3290q);
                if (constraintWidget.J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3289p++;
                    iH = 0;
                }
                this.f3285l = iH + (constraintWidget.X != 8 ? eVar.G0 : 0) + this.f3285l;
                int iG = eVar.G(constraintWidget, this.f3290q);
                if (this.f3276b == null || this.f3277c < iG) {
                    this.f3276b = constraintWidget;
                    this.f3277c = iG;
                    this.f3286m = iG;
                }
            } else {
                int iH2 = eVar.H(constraintWidget, this.f3290q);
                int iG2 = eVar.G(constraintWidget, this.f3290q);
                if (constraintWidget.J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3289p++;
                    iG2 = 0;
                }
                this.f3286m = iG2 + (constraintWidget.X != 8 ? eVar.H0 : 0) + this.f3286m;
                if (this.f3276b == null || this.f3277c < iH2) {
                    this.f3276b = constraintWidget;
                    this.f3277c = iH2;
                    this.f3285l = iH2;
                }
            }
            this.f3288o++;
        }

        /* JADX WARN: Code duplicated, block: B:196:0x0291  */
        public final void b(int i10, boolean z10, boolean z11) {
            e eVar;
            int i11;
            int i12;
            int i13;
            ConstraintWidget constraintWidget;
            int i14;
            ConstraintAnchor constraintAnchor;
            int i15;
            int i16;
            int i17;
            int i18 = this.f3288o;
            int i19 = 0;
            while (true) {
                eVar = e.this;
                if (i19 >= i18 || (i17 = this.f3287n + i19) >= eVar.S0) {
                    break;
                }
                ConstraintWidget constraintWidget2 = eVar.R0[i17];
                if (constraintWidget2 != null) {
                    constraintWidget2.w();
                }
                i19++;
            }
            if (i18 == 0 || this.f3276b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i20 = -1;
            int i21 = -1;
            for (int i22 = 0; i22 < i18; i22++) {
                int i23 = this.f3287n + (z10 ? (i18 - 1) - i22 : i22);
                if (i23 >= eVar.S0) {
                    break;
                }
                if (eVar.R0[i23].X == 0) {
                    if (i20 == -1) {
                        i20 = i22;
                    }
                    i21 = i22;
                }
            }
            if (this.f3275a != 0) {
                ConstraintWidget constraintWidget3 = this.f3276b;
                constraintWidget3.f3180a0 = eVar.u0;
                int i24 = this.f3281h;
                if (i10 > 0) {
                    i24 += eVar.G0;
                }
                ConstraintAnchor constraintAnchor2 = constraintWidget3.A;
                ConstraintAnchor constraintAnchor3 = constraintWidget3.f3206y;
                if (z10) {
                    constraintAnchor2.a(this.f3279f, i24);
                    if (z11) {
                        constraintAnchor3.a(this.d, this.f3283j);
                    }
                    if (i10 > 0) {
                        this.f3279f.f3172b.f3206y.a(constraintAnchor2, 0);
                    }
                } else {
                    constraintAnchor3.a(this.d, i24);
                    if (z11) {
                        constraintAnchor2.a(this.f3279f, this.f3283j);
                    }
                    if (i10 > 0) {
                        this.d.f3172b.A.a(constraintAnchor3, 0);
                    }
                }
                int i25 = 0;
                ConstraintWidget constraintWidget4 = null;
                while (i25 < i18) {
                    int i26 = this.f3287n + i25;
                    if (i26 >= eVar.S0) {
                        return;
                    }
                    ConstraintWidget constraintWidget5 = eVar.R0[i26];
                    if (i25 == 0) {
                        constraintWidget5.h(constraintWidget5.f3207z, this.f3278e, this.f3282i);
                        int i27 = eVar.f3270v0;
                        float f10 = eVar.B0;
                        if (this.f3287n == 0) {
                            int i28 = eVar.f3272x0;
                            i13 = -1;
                            if (i28 != -1) {
                                f10 = eVar.D0;
                            }
                            i27 = i28;
                            constraintWidget5.f3182b0 = i27;
                            constraintWidget5.V = f10;
                        } else {
                            i13 = -1;
                        }
                        if (z11 && (i28 = eVar.f3274z0) != i13) {
                            f10 = eVar.F0;
                            i27 = i28;
                        }
                        constraintWidget5.f3182b0 = i27;
                        constraintWidget5.V = f10;
                    }
                    if (i25 == i18 - 1) {
                        constraintWidget5.h(constraintWidget5.B, this.f3280g, this.f3284k);
                    }
                    if (constraintWidget4 != null) {
                        ConstraintAnchor constraintAnchor4 = constraintWidget5.f3207z;
                        int i29 = eVar.H0;
                        ConstraintAnchor constraintAnchor5 = constraintWidget4.B;
                        constraintAnchor4.a(constraintAnchor5, i29);
                        ConstraintAnchor constraintAnchor6 = constraintWidget5.f3207z;
                        if (i25 == i20) {
                            int i30 = this.f3282i;
                            if (constraintAnchor6.f()) {
                                constraintAnchor6.f3175f = i30;
                            }
                        }
                        constraintAnchor5.a(constraintAnchor6, 0);
                        if (i25 == i21 + 1) {
                            int i31 = this.f3284k;
                            if (constraintAnchor5.f()) {
                                constraintAnchor5.f3175f = i31;
                            }
                        }
                    }
                    if (constraintWidget5 != constraintWidget3) {
                        if (z10) {
                            int i32 = eVar.I0;
                            if (i32 == 0) {
                                i12 = 0;
                            } else if (i32 == 1) {
                                constraintWidget5.f3206y.a(constraintAnchor3, 0);
                            } else if (i32 == 2) {
                                i12 = 0;
                                constraintWidget5.f3206y.a(constraintAnchor3, 0);
                            }
                            constraintWidget5.A.a(constraintAnchor2, i12);
                        } else {
                            int i33 = eVar.I0;
                            if (i33 != 0) {
                                if (i33 == 1) {
                                    i11 = 0;
                                } else if (i33 == 2) {
                                    ConstraintAnchor constraintAnchor7 = constraintWidget5.f3206y;
                                    if (z12) {
                                        constraintAnchor7.a(this.d, this.f3281h);
                                        constraintWidget5.A.a(this.f3279f, this.f3283j);
                                    } else {
                                        i11 = 0;
                                        constraintAnchor7.a(constraintAnchor3, 0);
                                    }
                                }
                                constraintWidget5.A.a(constraintAnchor2, i11);
                            } else {
                                constraintWidget5.f3206y.a(constraintAnchor3, 0);
                            }
                        }
                    }
                    i25++;
                    constraintWidget4 = constraintWidget5;
                }
                return;
            }
            ConstraintWidget constraintWidget6 = this.f3276b;
            constraintWidget6.f3182b0 = eVar.f3270v0;
            int i34 = this.f3282i;
            if (i10 > 0) {
                i34 += eVar.H0;
            }
            ConstraintAnchor constraintAnchor8 = this.f3278e;
            ConstraintAnchor constraintAnchor9 = constraintWidget6.f3207z;
            constraintAnchor9.a(constraintAnchor8, i34);
            ConstraintAnchor constraintAnchor10 = constraintWidget6.B;
            if (z11) {
                constraintAnchor10.a(this.f3280g, this.f3284k);
            }
            if (i10 > 0) {
                this.f3278e.f3172b.B.a(constraintAnchor9, 0);
            }
            if (eVar.J0 != 3 || constraintWidget6.f3205w) {
                constraintWidget = constraintWidget6;
                break;
            }
            int i35 = 0;
            while (true) {
                if (i35 < i18) {
                    int i36 = this.f3287n + (z10 ? (i18 - 1) - i35 : i35);
                    if (i36 < eVar.S0) {
                        constraintWidget = eVar.R0[i36];
                        if (constraintWidget.f3205w) {
                            break;
                        } else {
                            i35++;
                        }
                    }
                }
                constraintWidget = constraintWidget6;
                break;
            }
            ConstraintWidget constraintWidget7 = null;
            int i37 = 0;
            while (i37 < i18) {
                int i38 = z10 ? (i18 - 1) - i37 : i37;
                int i39 = this.f3287n + i38;
                if (i39 >= eVar.S0) {
                    return;
                }
                ConstraintWidget constraintWidget8 = eVar.R0[i39];
                if (i37 == 0) {
                    constraintWidget8.h(constraintWidget8.f3206y, this.d, this.f3281h);
                }
                if (i38 == 0) {
                    int i40 = eVar.u0;
                    float f11 = eVar.A0;
                    if (this.f3287n == 0) {
                        int i41 = eVar.f3271w0;
                        i15 = -1;
                        if (i41 != -1) {
                            f11 = eVar.C0;
                        }
                        i16 = i41;
                        constraintWidget8.f3180a0 = i16;
                        constraintWidget8.U = f11;
                    } else {
                        i15 = -1;
                    }
                    if (!z11 || (i41 = eVar.f3273y0) == i15) {
                        i16 = i40;
                    } else {
                        f11 = eVar.E0;
                        i16 = i41;
                    }
                    constraintWidget8.f3180a0 = i16;
                    constraintWidget8.U = f11;
                }
                if (i37 == i18 - 1) {
                    constraintWidget8.h(constraintWidget8.A, this.f3279f, this.f3283j);
                }
                if (constraintWidget7 != null) {
                    ConstraintAnchor constraintAnchor11 = constraintWidget8.f3206y;
                    int i42 = eVar.G0;
                    ConstraintAnchor constraintAnchor12 = constraintWidget7.A;
                    constraintAnchor11.a(constraintAnchor12, i42);
                    ConstraintAnchor constraintAnchor13 = constraintWidget8.f3206y;
                    if (i37 == i20) {
                        int i43 = this.f3281h;
                        if (constraintAnchor13.f()) {
                            constraintAnchor13.f3175f = i43;
                        }
                    }
                    constraintAnchor12.a(constraintAnchor13, 0);
                    if (i37 == i21 + 1) {
                        int i44 = this.f3283j;
                        if (constraintAnchor12.f()) {
                            constraintAnchor12.f3175f = i44;
                        }
                    }
                }
                if (constraintWidget8 != constraintWidget6) {
                    int i45 = eVar.J0;
                    if (i45 == 3 && constraintWidget.f3205w && constraintWidget8 != constraintWidget && constraintWidget8.f3205w) {
                        constraintWidget8.C.a(constraintWidget.C, 0);
                    } else if (i45 != 0) {
                        if (i45 != 1) {
                            ConstraintAnchor constraintAnchor14 = constraintWidget8.f3207z;
                            constraintAnchor = constraintWidget8.B;
                            if (z12) {
                                constraintAnchor14.a(this.f3278e, this.f3282i);
                                constraintAnchor.a(this.f3280g, this.f3284k);
                            } else {
                                i14 = 0;
                                constraintAnchor14.a(constraintAnchor9, 0);
                            }
                        } else {
                            i14 = 0;
                            constraintAnchor = constraintWidget8.B;
                        }
                        constraintAnchor.a(constraintAnchor10, i14);
                    } else {
                        constraintWidget8.f3207z.a(constraintAnchor9, 0);
                    }
                }
                i37++;
                constraintWidget7 = constraintWidget8;
            }
        }

        public final int c() {
            return this.f3275a == 1 ? this.f3286m - e.this.H0 : this.f3286m;
        }

        public final int d() {
            return this.f3275a == 0 ? this.f3285l - e.this.G0 : this.f3285l;
        }

        public final void e(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f3275a = i10;
            this.d = constraintAnchor;
            this.f3278e = constraintAnchor2;
            this.f3279f = constraintAnchor3;
            this.f3280g = constraintAnchor4;
            this.f3281h = i11;
            this.f3282i = i12;
            this.f3283j = i13;
            this.f3284k = i14;
            this.f3290q = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0199  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:144:0x01df  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x0207  */
    /* JADX WARN: Code duplicated, block: B:157:0x020d  */
    /* JADX WARN: Code duplicated, block: B:160:0x021b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0221  */
    /* JADX WARN: Code duplicated, block: B:167:0x0241  */
    /* JADX WARN: Code duplicated, block: B:169:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0249  */
    /* JADX WARN: Code duplicated, block: B:175:0x0259  */
    /* JADX WARN: Code duplicated, block: B:177:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0261  */
    /* JADX WARN: Code duplicated, block: B:186:0x027c  */
    /* JADX WARN: Code duplicated, block: B:187:0x027e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:393:0x028f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:190:0x028f -> B:191:0x029a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.constraintlayout.solver.widgets.h
    public final void E(int r37, int r38, int r39, int r40) {
        /*
            Method dump skipped, instruction units count: 1790
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.e.E(int, int, int, int):void");
    }

    public final int G(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f3194k;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f3201r * i10);
                if (i12 != constraintWidget.m()) {
                    F(constraintWidget, constraintWidget.J[0], constraintWidget.o(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            }
            if (i11 == 1) {
                return constraintWidget.m();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget.o() * constraintWidget.N) + 0.5f);
            }
        }
        return constraintWidget.m();
    }

    public final int H(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f3193j;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f3198o * i10);
                if (i12 != constraintWidget.o()) {
                    F(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, constraintWidget.J[1], constraintWidget.m());
                }
                return i12;
            }
            if (i11 == 1) {
                return constraintWidget.o();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget.m() * constraintWidget.N) + 0.5f);
            }
        }
        return constraintWidget.o();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void d(androidx.constraintlayout.solver.c cVar) {
        ConstraintWidget constraintWidget;
        super.d(cVar);
        ConstraintWidget constraintWidget2 = this.K;
        boolean z10 = constraintWidget2 != null ? ((d) constraintWidget2).f3262l0 : false;
        int i10 = this.K0;
        ArrayList<a> arrayList = this.N0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    arrayList.get(i11).b(i11, z10, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2 && this.Q0 != null && this.P0 != null && this.O0 != null) {
                for (int i12 = 0; i12 < this.S0; i12++) {
                    this.R0[i12].w();
                }
                int[] iArr = this.Q0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                ConstraintWidget constraintWidget3 = null;
                for (int i15 = 0; i15 < i13; i15++) {
                    ConstraintWidget constraintWidget4 = this.P0[z10 ? (i13 - i15) - 1 : i15];
                    if (constraintWidget4 != null && constraintWidget4.X != 8) {
                        ConstraintAnchor constraintAnchor = constraintWidget4.f3206y;
                        if (i15 == 0) {
                            constraintWidget4.h(constraintAnchor, this.f3206y, this.f3303n0);
                            constraintWidget4.f3180a0 = this.u0;
                            constraintWidget4.U = this.A0;
                        }
                        if (i15 == i13 - 1) {
                            constraintWidget4.h(constraintWidget4.A, this.A, this.f3304o0);
                        }
                        if (i15 > 0) {
                            constraintWidget4.h(constraintAnchor, constraintWidget3.A, this.G0);
                            constraintWidget3.h(constraintWidget3.A, constraintAnchor, 0);
                        }
                        constraintWidget3 = constraintWidget4;
                    }
                }
                for (int i16 = 0; i16 < i14; i16++) {
                    ConstraintWidget constraintWidget5 = this.O0[i16];
                    if (constraintWidget5 != null && constraintWidget5.X != 8) {
                        ConstraintAnchor constraintAnchor2 = constraintWidget5.f3207z;
                        if (i16 == 0) {
                            constraintWidget5.h(constraintAnchor2, this.f3207z, this.f3299j0);
                            constraintWidget5.f3182b0 = this.f3270v0;
                            constraintWidget5.V = this.B0;
                        }
                        if (i16 == i14 - 1) {
                            constraintWidget5.h(constraintWidget5.B, this.B, this.f3300k0);
                        }
                        if (i16 > 0) {
                            constraintWidget5.h(constraintAnchor2, constraintWidget3.B, this.H0);
                            constraintWidget3.h(constraintWidget3.B, constraintAnchor2, 0);
                        }
                        constraintWidget3 = constraintWidget5;
                    }
                }
                for (int i17 = 0; i17 < i13; i17++) {
                    for (int i18 = 0; i18 < i14; i18++) {
                        int i19 = (i18 * i13) + i17;
                        if (this.M0 == 1) {
                            i19 = (i17 * i14) + i18;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.R0;
                        if (i19 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i19]) != null && constraintWidget.X != 8) {
                            ConstraintWidget constraintWidget6 = this.P0[i17];
                            ConstraintWidget constraintWidget7 = this.O0[i18];
                            if (constraintWidget != constraintWidget6) {
                                constraintWidget.h(constraintWidget.f3206y, constraintWidget6.f3206y, 0);
                                constraintWidget.h(constraintWidget.A, constraintWidget6.A, 0);
                            }
                            if (constraintWidget != constraintWidget7) {
                                constraintWidget.h(constraintWidget.f3207z, constraintWidget7.f3207z, 0);
                                constraintWidget.h(constraintWidget.B, constraintWidget7.B, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z10, true);
        }
        this.f3305p0 = false;
    }

    @Override // x3.b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void i(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.i(constraintWidget, map);
        e eVar = (e) constraintWidget;
        this.u0 = eVar.u0;
        this.f3270v0 = eVar.f3270v0;
        this.f3271w0 = eVar.f3271w0;
        this.f3272x0 = eVar.f3272x0;
        this.f3273y0 = eVar.f3273y0;
        this.f3274z0 = eVar.f3274z0;
        this.A0 = eVar.A0;
        this.B0 = eVar.B0;
        this.C0 = eVar.C0;
        this.D0 = eVar.D0;
        this.E0 = eVar.E0;
        this.F0 = eVar.F0;
        this.G0 = eVar.G0;
        this.H0 = eVar.H0;
        this.I0 = eVar.I0;
        this.J0 = eVar.J0;
        this.K0 = eVar.K0;
        this.L0 = eVar.L0;
        this.M0 = eVar.M0;
    }
}
