package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x3.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f3264n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f3265o0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final y3.b f3259i0 = new y3.b(this);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final y3.e f3260j0 = new y3.e(this);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public y3.b.InterfaceC0220b f3261k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f3262l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.c f3263m0 = new androidx.constraintlayout.solver.c();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f3266p0 = 0;
    public int q0 = 0;
    public c[] r0 = new c[4];

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public c[] f3267s0 = new c[4];

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3268t0 = 263;
    public boolean u0 = false;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f3269v0 = false;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void C(boolean z10, boolean z11) {
        super.C(z10, z11);
        int size = this.f18703h0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f18703h0.get(i10).C(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0167 A[Catch: Exception -> 0x017e, TRY_ENTER, TryCatch #2 {Exception -> 0x017e, blocks: (B:115:0x0196, B:110:0x0184, B:101:0x0167, B:106:0x017b, B:122:0x01c2, B:124:0x01dd, B:129:0x01f1, B:130:0x01fd, B:132:0x0201), top: B:204:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01c2 A[Catch: Exception -> 0x017e, TryCatch #2 {Exception -> 0x017e, blocks: (B:115:0x0196, B:110:0x0184, B:101:0x0167, B:106:0x017b, B:122:0x01c2, B:124:0x01dd, B:129:0x01f1, B:130:0x01fd, B:132:0x0201), top: B:204:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01db  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:132:0x0201 A[Catch: Exception -> 0x017e, TRY_LEAVE, TryCatch #2 {Exception -> 0x017e, blocks: (B:115:0x0196, B:110:0x0184, B:101:0x0167, B:106:0x017b, B:122:0x01c2, B:124:0x01dd, B:129:0x01f1, B:130:0x01fd, B:132:0x0201), top: B:204:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0242  */
    /* JADX WARN: Code duplicated, block: B:145:0x0251 A[LOOP:5: B:144:0x024f->B:145:0x0251, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x025f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0265 A[LOOP:7: B:147:0x0263->B:148:0x0265, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:150:0x0275  */
    /* JADX WARN: Code duplicated, block: B:167:0x02de  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:173:0x030f  */
    /* JADX WARN: Code duplicated, block: B:174:0x031c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0320  */
    /* JADX WARN: Code duplicated, block: B:178:0x0329 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x0341  */
    /* JADX WARN: Code duplicated, block: B:186:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x0366  */
    /* JADX WARN: Code duplicated, block: B:192:0x036e  */
    /* JADX WARN: Code duplicated, block: B:202:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x010d A[Catch: Exception -> 0x01ac, TryCatch #5 {Exception -> 0x01ac, blocks: (B:62:0x00ec, B:68:0x00f9, B:65:0x00f1, B:75:0x010d, B:76:0x011d, B:78:0x0121), top: B:210:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0121 A[Catch: Exception -> 0x01ac, TRY_LEAVE, TryCatch #5 {Exception -> 0x01ac, blocks: (B:62:0x00ec, B:68:0x00f9, B:65:0x00f1, B:75:0x010d, B:76:0x011d, B:78:0x0121), top: B:210:0x00ec }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0131  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0143 A[Catch: Exception -> 0x018d, TRY_LEAVE, TryCatch #3 {Exception -> 0x018d, blocks: (B:82:0x012d, B:85:0x0133, B:88:0x0138, B:91:0x013f, B:93:0x0143), top: B:206:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x015e  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    @Override // x3.c
    public final void E() {
        boolean z10;
        w5.g gVar;
        int i10;
        int i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ArrayList<ConstraintWidget> arrayList;
        boolean z11;
        boolean[] zArr;
        int i12;
        boolean z12;
        boolean z13;
        int iMax;
        int iMax2;
        ?? r3;
        boolean z14;
        int i13;
        int i14;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        boolean z15;
        boolean z16;
        int size;
        int i15;
        int i16;
        boolean z17;
        int i17;
        boolean z18;
        int i18;
        boolean z19;
        int i19;
        int i20;
        int i21;
        int i22;
        float f10;
        androidx.constraintlayout.solver.b bVar;
        int i23;
        SolverVariable solverVariable;
        float f11;
        int i24;
        float f12;
        androidx.constraintlayout.solver.b bVar2;
        boolean z20;
        int i25 = 0;
        this.P = 0;
        this.Q = 0;
        int iMax3 = Math.max(0, o());
        int iMax4 = Math.max(0, m());
        this.u0 = false;
        this.f3269v0 = false;
        int i26 = this.f3268t0;
        if ((i26 & 64) == 64) {
            z10 = true;
        } else if ((i26 & 128) == 128) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.constraintlayout.solver.c cVar = this.f3263m0;
        cVar.getClass();
        cVar.f3146f = false;
        if (this.f3268t0 != 0 && z10) {
            cVar.f3146f = true;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.J;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
        ArrayList<ConstraintWidget> arrayList2 = this.f18703h0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z21 = dimensionBehaviour5 == dimensionBehaviour6 || dimensionBehaviour4 == dimensionBehaviour6;
        this.f3266p0 = 0;
        this.q0 = 0;
        int size2 = arrayList2.size();
        for (int i27 = 0; i27 < size2; i27++) {
            ConstraintWidget constraintWidget = this.f18703h0.get(i27);
            if (constraintWidget instanceof x3.c) {
                ((x3.c) constraintWidget).E();
            }
        }
        int i28 = 0;
        boolean z22 = true;
        boolean z23 = false;
        while (true) {
            gVar = cVar.f3151k;
            if (!z22) {
                break;
            }
            int i29 = i28 + 1;
            try {
                cVar.r();
                this.f3266p0 = i25;
                this.q0 = i25;
                j(cVar);
                for (int i30 = 0; i30 < size2; i30++) {
                    this.f18703h0.get(i30).j(cVar);
                }
                G(cVar);
                try {
                    androidx.constraintlayout.solver.d dVar = cVar.f3143b;
                    if (cVar.f3146f) {
                        int i31 = 0;
                        while (true) {
                            if (i31 >= cVar.f3149i) {
                                z20 = true;
                                break;
                            } else {
                                if (!cVar.f3145e[i31].f3139e) {
                                    z20 = false;
                                    break;
                                }
                                i31++;
                            }
                        }
                        if (z20) {
                            for (int i32 = 0; i32 < cVar.f3149i; i32++) {
                                androidx.constraintlayout.solver.b bVar3 = cVar.f3145e[i32];
                                bVar3.f3136a.f3118e = bVar3.f3137b;
                            }
                            i10 = iMax3;
                            i11 = iMax4;
                            dimensionBehaviour = dimensionBehaviour4;
                            arrayList = arrayList2;
                            z11 = z23;
                        } else {
                            i16 = 0;
                            while (true) {
                                if (i16 < cVar.f3149i) {
                                    z11 = z23;
                                    z17 = false;
                                    break;
                                }
                                try {
                                    bVar2 = cVar.f3145e[i16];
                                    z11 = z23;
                                    try {
                                        if (bVar2.f3136a.f3122i != SolverVariable.Type.UNRESTRICTED && bVar2.f3137b < 0.0f) {
                                            z17 = true;
                                            break;
                                        }
                                        i16++;
                                        z23 = z11;
                                    } catch (Exception e4) {
                                        e = e4;
                                        i10 = iMax3;
                                        i11 = iMax4;
                                        dimensionBehaviour = dimensionBehaviour4;
                                        arrayList = arrayList2;
                                        z22 = true;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                        zArr = g.f3298a;
                                        if (z22) {
                                            zArr[2] = false;
                                            D(cVar);
                                            size = this.f18703h0.size();
                                            for (i15 = 0; i15 < size; i15++) {
                                                this.f18703h0.get(i15).D(cVar);
                                            }
                                        } else {
                                            D(cVar);
                                            for (i12 = 0; i12 < size2; i12++) {
                                                this.f18703h0.get(i12).D(cVar);
                                            }
                                        }
                                        if (z21) {
                                            dimensionBehaviour = dimensionBehaviour;
                                            z12 = z11;
                                            z13 = false;
                                        } else {
                                            dimensionBehaviour = dimensionBehaviour;
                                            z12 = z11;
                                            z13 = false;
                                        }
                                        iMax = Math.max(this.S, o());
                                        if (iMax > o()) {
                                            B(iMax);
                                            this.J[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                            z13 = true;
                                            z12 = true;
                                        }
                                        iMax2 = Math.max(this.T, m());
                                        if (iMax2 > m()) {
                                            y(iMax2);
                                            r3 = 1;
                                            this.J[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                            z13 = true;
                                            z14 = true;
                                        } else {
                                            r3 = 1;
                                            z14 = z12;
                                        }
                                        if (z14) {
                                            i13 = i11;
                                            i14 = i10;
                                        } else {
                                            dimensionBehaviour2 = this.J[0];
                                            dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                            if (dimensionBehaviour2 == dimensionBehaviour3) {
                                                i14 = i10;
                                                boolean z24 = z14;
                                                z15 = z13;
                                                z16 = z24;
                                            } else {
                                                i14 = i10;
                                                boolean z25 = z14;
                                                z15 = z13;
                                                z16 = z25;
                                            }
                                            if (this.J[r3] == dimensionBehaviour3) {
                                                i13 = i11;
                                                boolean z26 = z15;
                                                z14 = z16;
                                                z13 = z26;
                                            } else {
                                                i13 = i11;
                                                boolean z27 = z15;
                                                z14 = z16;
                                                z13 = z27;
                                            }
                                            dimensionBehaviour4 = dimensionBehaviour;
                                            iMax4 = i13;
                                            iMax3 = i14;
                                            i28 = i29;
                                            arrayList2 = arrayList;
                                            i25 = 0;
                                        }
                                        z23 = z14;
                                        z22 = z13;
                                        dimensionBehaviour4 = dimensionBehaviour;
                                        iMax4 = i13;
                                        iMax3 = i14;
                                        i28 = i29;
                                        arrayList2 = arrayList;
                                        i25 = 0;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    z11 = z23;
                                }
                            }
                            if (z17) {
                                z18 = false;
                                i18 = 0;
                                while (!z18) {
                                    i18++;
                                    z19 = z18;
                                    i19 = -1;
                                    i20 = 0;
                                    i21 = 0;
                                    i22 = -1;
                                    f10 = Float.MAX_VALUE;
                                    while (i20 < cVar.f3149i) {
                                        bVar = cVar.f3145e[i20];
                                        arrayList = arrayList2;
                                        try {
                                            i11 = iMax4;
                                            try {
                                                if (bVar.f3136a.f3122i != SolverVariable.Type.UNRESTRICTED && !bVar.f3139e) {
                                                    if (bVar.f3137b < 0.0f) {
                                                        i23 = 1;
                                                        while (i23 < cVar.f3148h) {
                                                            solverVariable = ((SolverVariable[]) gVar.d)[i23];
                                                            int i33 = i19;
                                                            f11 = bVar.d.f(solverVariable);
                                                            i10 = iMax3;
                                                            dimensionBehaviour = dimensionBehaviour4;
                                                            if (f11 <= 0.0f) {
                                                                int i34 = i21;
                                                                for (i24 = 0; i24 < 9; i24++) {
                                                                    f12 = solverVariable.f3120g[i24] / f11;
                                                                    if ((f12 >= f10 && i24 == i34) || i24 > i34) {
                                                                        i22 = i23;
                                                                        f10 = f12;
                                                                        i33 = i20;
                                                                        i34 = i24;
                                                                    }
                                                                }
                                                                i21 = i34;
                                                            }
                                                            i19 = i33;
                                                            i23++;
                                                            bVar = bVar;
                                                            iMax3 = i10;
                                                            dimensionBehaviour4 = dimensionBehaviour;
                                                        }
                                                    }
                                                }
                                                try {
                                                    i10 = iMax3;
                                                    dimensionBehaviour = dimensionBehaviour4;
                                                    i20++;
                                                    arrayList2 = arrayList;
                                                    iMax4 = i11;
                                                    iMax3 = i10;
                                                    dimensionBehaviour4 = dimensionBehaviour;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    z22 = true;
                                                    e.printStackTrace();
                                                    System.out.println("EXCEPTION : " + e);
                                                    zArr = g.f3298a;
                                                    if (z22) {
                                                        zArr[2] = false;
                                                        D(cVar);
                                                        size = this.f18703h0.size();
                                                        while (i15 < size) {
                                                            this.f18703h0.get(i15).D(cVar);
                                                        }
                                                    } else {
                                                        D(cVar);
                                                        while (i12 < size2) {
                                                            this.f18703h0.get(i12).D(cVar);
                                                        }
                                                    }
                                                    if (z21) {
                                                        dimensionBehaviour = dimensionBehaviour;
                                                        z12 = z11;
                                                        z13 = false;
                                                    } else {
                                                        dimensionBehaviour = dimensionBehaviour;
                                                        z12 = z11;
                                                        z13 = false;
                                                    }
                                                    iMax = Math.max(this.S, o());
                                                    if (iMax > o()) {
                                                        B(iMax);
                                                        this.J[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                                        z13 = true;
                                                        z12 = true;
                                                    }
                                                    iMax2 = Math.max(this.T, m());
                                                    if (iMax2 > m()) {
                                                        y(iMax2);
                                                        r3 = 1;
                                                        this.J[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                                        z13 = true;
                                                        z14 = true;
                                                    } else {
                                                        r3 = 1;
                                                        z14 = z12;
                                                    }
                                                    if (z14) {
                                                        dimensionBehaviour2 = this.J[0];
                                                        dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                                        if (dimensionBehaviour2 == dimensionBehaviour3) {
                                                            i14 = i10;
                                                            boolean z28 = z14;
                                                            z15 = z13;
                                                            z16 = z28;
                                                        } else {
                                                            i14 = i10;
                                                            boolean z29 = z14;
                                                            z15 = z13;
                                                            z16 = z29;
                                                        }
                                                        if (this.J[r3] == dimensionBehaviour3) {
                                                            i13 = i11;
                                                            boolean z210 = z15;
                                                            z14 = z16;
                                                            z13 = z210;
                                                        } else {
                                                            i13 = i11;
                                                            boolean z211 = z15;
                                                            z14 = z16;
                                                            z13 = z211;
                                                        }
                                                        dimensionBehaviour4 = dimensionBehaviour;
                                                        iMax4 = i13;
                                                        iMax3 = i14;
                                                        i28 = i29;
                                                        arrayList2 = arrayList;
                                                        i25 = 0;
                                                    } else {
                                                        i13 = i11;
                                                        i14 = i10;
                                                    }
                                                    z23 = z14;
                                                    z22 = z13;
                                                    dimensionBehaviour4 = dimensionBehaviour;
                                                    iMax4 = i13;
                                                    iMax3 = i14;
                                                    i28 = i29;
                                                    arrayList2 = arrayList;
                                                    i25 = 0;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                i10 = iMax3;
                                                dimensionBehaviour = dimensionBehaviour4;
                                                z22 = true;
                                                e.printStackTrace();
                                                System.out.println("EXCEPTION : " + e);
                                                zArr = g.f3298a;
                                                if (z22) {
                                                    zArr[2] = false;
                                                    D(cVar);
                                                    size = this.f18703h0.size();
                                                    while (i15 < size) {
                                                        this.f18703h0.get(i15).D(cVar);
                                                    }
                                                } else {
                                                    D(cVar);
                                                    while (i12 < size2) {
                                                        this.f18703h0.get(i12).D(cVar);
                                                    }
                                                }
                                                if (z21) {
                                                    dimensionBehaviour = dimensionBehaviour;
                                                    z12 = z11;
                                                    z13 = false;
                                                } else {
                                                    dimensionBehaviour = dimensionBehaviour;
                                                    z12 = z11;
                                                    z13 = false;
                                                }
                                                iMax = Math.max(this.S, o());
                                                if (iMax > o()) {
                                                    B(iMax);
                                                    this.J[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                                                    z13 = true;
                                                    z12 = true;
                                                }
                                                iMax2 = Math.max(this.T, m());
                                                if (iMax2 > m()) {
                                                    y(iMax2);
                                                    r3 = 1;
                                                    this.J[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                                                    z13 = true;
                                                    z14 = true;
                                                } else {
                                                    r3 = 1;
                                                    z14 = z12;
                                                }
                                                if (z14) {
                                                    dimensionBehaviour2 = this.J[0];
                                                    dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                                                        i14 = i10;
                                                        boolean z212 = z14;
                                                        z15 = z13;
                                                        z16 = z212;
                                                    } else {
                                                        i14 = i10;
                                                        boolean z213 = z14;
                                                        z15 = z13;
                                                        z16 = z213;
                                                    }
                                                    if (this.J[r3] == dimensionBehaviour3) {
                                                        i13 = i11;
                                                        boolean z214 = z15;
                                                        z14 = z16;
                                                        z13 = z214;
                                                    } else {
                                                        i13 = i11;
                                                        boolean z215 = z15;
                                                        z14 = z16;
                                                        z13 = z215;
                                                    }
                                                    dimensionBehaviour4 = dimensionBehaviour;
                                                    iMax4 = i13;
                                                    iMax3 = i14;
                                                    i28 = i29;
                                                    arrayList2 = arrayList;
                                                    i25 = 0;
                                                } else {
                                                    i13 = i11;
                                                    i14 = i10;
                                                }
                                                z23 = z14;
                                                z22 = z13;
                                                dimensionBehaviour4 = dimensionBehaviour;
                                                iMax4 = i13;
                                                iMax3 = i14;
                                                i28 = i29;
                                                arrayList2 = arrayList;
                                                i25 = 0;
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            i10 = iMax3;
                                            i11 = iMax4;
                                        }
                                    }
                                    i10 = iMax3;
                                    int i35 = iMax4;
                                    dimensionBehaviour = dimensionBehaviour4;
                                    ArrayList<ConstraintWidget> arrayList3 = arrayList2;
                                    if (i19 != -1) {
                                        androidx.constraintlayout.solver.b bVar4 = cVar.f3145e[i19];
                                        bVar4.f3136a.f3117c = -1;
                                        bVar4.f(((SolverVariable[]) gVar.d)[i22]);
                                        SolverVariable solverVariable2 = bVar4.f3136a;
                                        solverVariable2.f3117c = i19;
                                        solverVariable2.d(bVar4);
                                    } else {
                                        z19 = true;
                                    }
                                    if (i18 > cVar.f3148h / 2) {
                                        z18 = true;
                                    } else {
                                        z18 = z19;
                                    }
                                    arrayList2 = arrayList3;
                                    iMax4 = i35;
                                    iMax3 = i10;
                                    dimensionBehaviour4 = dimensionBehaviour;
                                }
                            }
                            i10 = iMax3;
                            i11 = iMax4;
                            dimensionBehaviour = dimensionBehaviour4;
                            arrayList = arrayList2;
                            cVar.p(dVar);
                            for (i17 = 0; i17 < cVar.f3149i; i17++) {
                                androidx.constraintlayout.solver.b bVar5 = cVar.f3145e[i17];
                                bVar5.f3136a.f3118e = bVar5.f3137b;
                            }
                        }
                        z22 = true;
                    } else {
                        i16 = 0;
                        while (true) {
                            if (i16 < cVar.f3149i) {
                                z11 = z23;
                                z17 = false;
                                break;
                            }
                            bVar2 = cVar.f3145e[i16];
                            z11 = z23;
                            if (bVar2.f3136a.f3122i != SolverVariable.Type.UNRESTRICTED) {
                                z17 = true;
                                break;
                            }
                            i16++;
                            z23 = z11;
                        }
                        if (z17) {
                            z18 = false;
                            i18 = 0;
                            while (!z18) {
                                i18++;
                                z19 = z18;
                                i19 = -1;
                                i20 = 0;
                                i21 = 0;
                                i22 = -1;
                                f10 = Float.MAX_VALUE;
                                while (i20 < cVar.f3149i) {
                                    bVar = cVar.f3145e[i20];
                                    arrayList = arrayList2;
                                    i11 = iMax4;
                                    if (bVar.f3136a.f3122i != SolverVariable.Type.UNRESTRICTED) {
                                        if (bVar.f3137b < 0.0f) {
                                            i23 = 1;
                                            while (i23 < cVar.f3148h) {
                                                solverVariable = ((SolverVariable[]) gVar.d)[i23];
                                                int i36 = i19;
                                                f11 = bVar.d.f(solverVariable);
                                                i10 = iMax3;
                                                dimensionBehaviour = dimensionBehaviour4;
                                                if (f11 <= 0.0f) {
                                                    int i37 = i21;
                                                    while (i24 < 9) {
                                                        f12 = solverVariable.f3120g[i24] / f11;
                                                        if (f12 >= f10) {
                                                        }
                                                    }
                                                    i21 = i37;
                                                }
                                                i19 = i36;
                                                i23++;
                                                bVar = bVar;
                                                iMax3 = i10;
                                                dimensionBehaviour4 = dimensionBehaviour;
                                            }
                                        }
                                    }
                                    i10 = iMax3;
                                    dimensionBehaviour = dimensionBehaviour4;
                                    i20++;
                                    arrayList2 = arrayList;
                                    iMax4 = i11;
                                    iMax3 = i10;
                                    dimensionBehaviour4 = dimensionBehaviour;
                                }
                                i10 = iMax3;
                                int i38 = iMax4;
                                dimensionBehaviour = dimensionBehaviour4;
                                ArrayList<ConstraintWidget> arrayList4 = arrayList2;
                                if (i19 != -1) {
                                    androidx.constraintlayout.solver.b bVar6 = cVar.f3145e[i19];
                                    bVar6.f3136a.f3117c = -1;
                                    bVar6.f(((SolverVariable[]) gVar.d)[i22]);
                                    SolverVariable solverVariable3 = bVar6.f3136a;
                                    solverVariable3.f3117c = i19;
                                    solverVariable3.d(bVar6);
                                } else {
                                    z19 = true;
                                }
                                if (i18 > cVar.f3148h / 2) {
                                    z18 = true;
                                } else {
                                    z18 = z19;
                                }
                                arrayList2 = arrayList4;
                                iMax4 = i38;
                                iMax3 = i10;
                                dimensionBehaviour4 = dimensionBehaviour;
                            }
                        }
                        i10 = iMax3;
                        i11 = iMax4;
                        dimensionBehaviour = dimensionBehaviour4;
                        arrayList = arrayList2;
                        cVar.p(dVar);
                        while (i17 < cVar.f3149i) {
                            androidx.constraintlayout.solver.b bVar7 = cVar.f3145e[i17];
                            bVar7.f3136a.f3118e = bVar7.f3137b;
                        }
                        z22 = true;
                    }
                } catch (Exception e14) {
                    e = e14;
                    i10 = iMax3;
                    i11 = iMax4;
                    dimensionBehaviour = dimensionBehaviour4;
                    arrayList = arrayList2;
                    z11 = z23;
                }
            } catch (Exception e15) {
                e = e15;
                i10 = iMax3;
                i11 = iMax4;
                dimensionBehaviour = dimensionBehaviour4;
                arrayList = arrayList2;
                z11 = z23;
            }
            zArr = g.f3298a;
            if (z22) {
                zArr[2] = false;
                D(cVar);
                size = this.f18703h0.size();
                while (i15 < size) {
                    this.f18703h0.get(i15).D(cVar);
                }
            } else {
                D(cVar);
                while (i12 < size2) {
                    this.f18703h0.get(i12).D(cVar);
                }
            }
            if (z21 || i29 >= 8 || !zArr[2]) {
                dimensionBehaviour = dimensionBehaviour;
                z12 = z11;
                z13 = false;
            } else {
                int iMax5 = 0;
                int iMax6 = 0;
                for (int i39 = 0; i39 < size2; i39++) {
                    ConstraintWidget constraintWidget2 = this.f18703h0.get(i39);
                    iMax5 = Math.max(iMax5, constraintWidget2.o() + constraintWidget2.P);
                    iMax6 = Math.max(iMax6, constraintWidget2.m() + constraintWidget2.Q);
                }
                int iMax7 = Math.max(this.S, iMax5);
                int iMax8 = Math.max(this.T, iMax6);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour5 != dimensionBehaviour7 || o() >= iMax7) {
                    z12 = z11;
                    z13 = false;
                } else {
                    B(iMax7);
                    this.J[0] = dimensionBehaviour7;
                    z13 = true;
                    z12 = true;
                }
                if (dimensionBehaviour == dimensionBehaviour7 && m() < iMax8) {
                    y(iMax8);
                    this.J[1] = dimensionBehaviour7;
                    z13 = true;
                    z12 = true;
                }
            }
            iMax = Math.max(this.S, o());
            if (iMax > o()) {
                B(iMax);
                this.J[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z13 = true;
                z12 = true;
            }
            iMax2 = Math.max(this.T, m());
            if (iMax2 > m()) {
                y(iMax2);
                r3 = 1;
                this.J[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z13 = true;
                z14 = true;
            } else {
                r3 = 1;
                z14 = z12;
            }
            if (z14) {
                dimensionBehaviour2 = this.J[0];
                dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour2 == dimensionBehaviour3 || i10 <= 0) {
                    i14 = i10;
                } else {
                    i14 = i10;
                    if (o() > i14) {
                        this.u0 = r3;
                        this.J[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                        B(i14);
                        z16 = true;
                        z15 = true;
                    }
                    if (this.J[r3] == dimensionBehaviour3 || i11 <= 0) {
                        i13 = i11;
                    } else {
                        i13 = i11;
                        if (m() > i13) {
                            this.f3269v0 = r3;
                            this.J[r3] = ConstraintWidget.DimensionBehaviour.FIXED;
                            y(i13);
                            z22 = true;
                            z23 = true;
                        }
                        dimensionBehaviour4 = dimensionBehaviour;
                        iMax4 = i13;
                        iMax3 = i14;
                        i28 = i29;
                        arrayList2 = arrayList;
                        i25 = 0;
                    }
                    boolean z216 = z15;
                    z14 = z16;
                    z13 = z216;
                }
                boolean z217 = z14;
                z15 = z13;
                z16 = z217;
                if (this.J[r3] == dimensionBehaviour3) {
                    i13 = i11;
                    boolean z218 = z15;
                    z14 = z16;
                    z13 = z218;
                } else {
                    i13 = i11;
                    boolean z219 = z15;
                    z14 = z16;
                    z13 = z219;
                }
                dimensionBehaviour4 = dimensionBehaviour;
                iMax4 = i13;
                iMax3 = i14;
                i28 = i29;
                arrayList2 = arrayList;
                i25 = 0;
            } else {
                i13 = i11;
                i14 = i10;
            }
            z23 = z14;
            z22 = z13;
            dimensionBehaviour4 = dimensionBehaviour;
            iMax4 = i13;
            iMax3 = i14;
            i28 = i29;
            arrayList2 = arrayList;
            i25 = 0;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = dimensionBehaviour4;
        boolean z30 = z23;
        this.f18703h0 = arrayList2;
        if (z30) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.J;
            dimensionBehaviourArr2[0] = dimensionBehaviour5;
            dimensionBehaviourArr2[1] = dimensionBehaviour8;
        }
        x(gVar);
    }

    public final void F(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            int i11 = this.f3266p0 + 1;
            c[] cVarArr = this.f3267s0;
            if (i11 >= cVarArr.length) {
                this.f3267s0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            c[] cVarArr2 = this.f3267s0;
            int i12 = this.f3266p0;
            cVarArr2[i12] = new c(constraintWidget, 0, this.f3262l0);
            this.f3266p0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.q0 + 1;
            c[] cVarArr3 = this.r0;
            if (i13 >= cVarArr3.length) {
                this.r0 = (c[]) Arrays.copyOf(cVarArr3, cVarArr3.length * 2);
            }
            c[] cVarArr4 = this.r0;
            int i14 = this.q0;
            cVarArr4[i14] = new c(constraintWidget, 1, this.f3262l0);
            this.q0 = i14 + 1;
        }
    }

    public final void G(androidx.constraintlayout.solver.c cVar) {
        d(cVar);
        int size = this.f18703h0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f18703h0.get(i10);
            boolean[] zArr = constraintWidget.I;
            zArr[0] = false;
            zArr[1] = false;
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = this.f18703h0.get(i11);
                if (constraintWidget2 instanceof a) {
                    a aVar = (a) constraintWidget2;
                    for (int i12 = 0; i12 < aVar.f18702i0; i12++) {
                        ConstraintWidget constraintWidget3 = aVar.f18701h0[i12];
                        int i13 = aVar.f3211j0;
                        if (i13 == 0 || i13 == 1) {
                            constraintWidget3.I[0] = true;
                        } else if (i13 == 2 || i13 == 3) {
                            constraintWidget3.I[1] = true;
                        }
                    }
                }
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = this.f18703h0.get(i14);
            constraintWidget4.getClass();
            if ((constraintWidget4 instanceof h) || (constraintWidget4 instanceof f)) {
                constraintWidget4.d(cVar);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            ConstraintWidget constraintWidget5 = this.f18703h0.get(i15);
            if (constraintWidget5 instanceof d) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget5.z(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget5.A(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget5.d(cVar);
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget5.z(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget5.A(dimensionBehaviour2);
                }
            } else {
                constraintWidget5.f3191h = -1;
                constraintWidget5.f3192i = -1;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.J[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour4 != dimensionBehaviour5 && constraintWidget5.J[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    ConstraintAnchor constraintAnchor = constraintWidget5.f3206y;
                    int i16 = constraintAnchor.f3174e;
                    int iO = o();
                    ConstraintAnchor constraintAnchor2 = constraintWidget5.A;
                    int i17 = iO - constraintAnchor2.f3174e;
                    constraintAnchor.f3176g = cVar.k(constraintAnchor);
                    constraintAnchor2.f3176g = cVar.k(constraintAnchor2);
                    cVar.d(constraintAnchor.f3176g, i16);
                    cVar.d(constraintAnchor2.f3176g, i17);
                    constraintWidget5.f3191h = 2;
                    constraintWidget5.P = i16;
                    int i18 = i17 - i16;
                    constraintWidget5.L = i18;
                    int i19 = constraintWidget5.S;
                    if (i18 < i19) {
                        constraintWidget5.L = i19;
                    }
                }
                if (this.J[1] != dimensionBehaviour5 && constraintWidget5.J[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    ConstraintAnchor constraintAnchor3 = constraintWidget5.f3207z;
                    int i20 = constraintAnchor3.f3174e;
                    int iM = m();
                    ConstraintAnchor constraintAnchor4 = constraintWidget5.B;
                    int i21 = iM - constraintAnchor4.f3174e;
                    constraintAnchor3.f3176g = cVar.k(constraintAnchor3);
                    constraintAnchor4.f3176g = cVar.k(constraintAnchor4);
                    cVar.d(constraintAnchor3.f3176g, i20);
                    cVar.d(constraintAnchor4.f3176g, i21);
                    if (constraintWidget5.R > 0 || constraintWidget5.X == 8) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget5.C;
                        SolverVariable solverVariableK = cVar.k(constraintAnchor5);
                        constraintAnchor5.f3176g = solverVariableK;
                        cVar.d(solverVariableK, constraintWidget5.R + i20);
                    }
                    constraintWidget5.f3192i = 2;
                    constraintWidget5.Q = i20;
                    int i22 = i21 - i20;
                    constraintWidget5.M = i22;
                    int i23 = constraintWidget5.T;
                    if (i22 < i23) {
                        constraintWidget5.M = i23;
                    }
                }
                if (!((constraintWidget5 instanceof h) || (constraintWidget5 instanceof f))) {
                    constraintWidget5.d(cVar);
                }
            }
        }
        if (this.f3266p0 > 0) {
            b.a(this, cVar, 0);
        }
        if (this.q0 > 0) {
            b.a(this, cVar, 1);
        }
    }

    public final boolean H(int i10, boolean z10) {
        boolean z11;
        boolean z12;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar;
        int iM;
        boolean z13 = z10 & true;
        y3.e eVar = this.f3260j0;
        d dVar = eVar.f18859a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourL = dVar.l(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourL2 = dVar.l(1);
        int iP = dVar.p();
        int iQ = dVar.q();
        ArrayList<WidgetRun> arrayList = eVar.f18862e;
        androidx.constraintlayout.solver.widgets.analyzer.c cVar = dVar.d;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = dVar.f3185e;
        if (z13 && (dimensionBehaviourL == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourL2 == dimensionBehaviour)) {
            for (WidgetRun widgetRun : arrayList) {
                if (widgetRun.f3230f == i10 && !widgetRun.k()) {
                    z13 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z13 && dimensionBehaviourL == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    dVar.z(ConstraintWidget.DimensionBehaviour.FIXED);
                    dVar.B(eVar.d(dVar, 0));
                    aVar = cVar.f3229e;
                    iM = dVar.o();
                    aVar.d(iM);
                }
            } else if (z13 && dimensionBehaviourL2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                dVar.A(ConstraintWidget.DimensionBehaviour.FIXED);
                dVar.y(eVar.d(dVar, 1));
                aVar = dVar2.f3229e;
                iM = dVar.m();
                aVar.d(iM);
            }
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = dVar.J;
        if (i10 == 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iO = dVar.o() + iP;
                cVar.f3233i.d(iO);
                cVar.f3229e.d(iO - iP);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM2 = dVar.m() + iQ;
                dVar2.f3233i.d(iM2);
                dVar2.f3229e.d(iM2 - iQ);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        for (WidgetRun widgetRun2 : arrayList) {
            if (widgetRun2.f3230f == i10 && (widgetRun2.f3227b != dVar || widgetRun2.f3231g)) {
                widgetRun2.e();
            }
        }
        for (WidgetRun widgetRun3 : arrayList) {
            if (widgetRun3.f3230f == i10 && (z11 || widgetRun3.f3227b != dVar)) {
                if (!widgetRun3.f3232h.f3222j || !widgetRun3.f3233i.f3222j || (!(widgetRun3 instanceof y3.c) && !widgetRun3.f3229e.f3222j)) {
                    z12 = false;
                    dVar.z(dimensionBehaviourL);
                    dVar.A(dimensionBehaviourL2);
                    return z12;
                }
            }
        }
        z12 = true;
        dVar.z(dimensionBehaviourL);
        dVar.A(dimensionBehaviourL2);
        return z12;
    }

    public final void I() {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ArrayList<ConstraintWidget> arrayList = this.f3259i0.f18845a;
        arrayList.clear();
        int size = this.f18703h0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f18703h0.get(i10);
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour3 == dimensionBehaviour4 || dimensionBehaviour3 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT) || (dimensionBehaviour2 = dimensionBehaviourArr[1]) == dimensionBehaviour4 || dimensionBehaviour2 == dimensionBehaviour) {
                arrayList.add(constraintWidget);
            }
        }
        this.f3260j0.f18860b = true;
    }

    @Override // x3.c, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void v() {
        this.f3263m0.r();
        this.f3264n0 = 0;
        this.f3265o0 = 0;
        super.v();
    }
}
