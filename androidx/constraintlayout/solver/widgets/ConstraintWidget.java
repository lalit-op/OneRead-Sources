package androidx.constraintlayout.solver.widgets;

import a.j;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public final ConstraintAnchor A;
    public final ConstraintAnchor B;
    public final ConstraintAnchor C;
    public final ConstraintAnchor D;
    public final ConstraintAnchor E;
    public final ConstraintAnchor F;
    public final ConstraintAnchor[] G;
    public final ArrayList<ConstraintAnchor> H;
    public final boolean[] I;
    public DimensionBehaviour[] J;
    public ConstraintWidget K;
    public int L;
    public int M;
    public float N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public Object W;
    public int X;
    public String Y;
    public String Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f3180a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y3.c f3181b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3182b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y3.c f3183c;
    public final float[] c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ConstraintWidget[] f3184d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ConstraintWidget[] f3186e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ConstraintWidget f3188f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ConstraintWidget f3190g0;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ConstraintAnchor f3206y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ConstraintAnchor f3207z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3179a = false;
    public final androidx.constraintlayout.solver.widgets.analyzer.c d = new androidx.constraintlayout.solver.widgets.analyzer.c(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.d f3185e = new androidx.constraintlayout.solver.widgets.analyzer.d(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f3187f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3189g = {0, 0, 0, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3191h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3192i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3193j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3194k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f3195l = new int[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3196m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3197n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3198o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3199p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3200q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3201r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3202s = -1;
    public float t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f3203u = {com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3204v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3205w = false;

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3210b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f3210b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3210b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3210b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3210b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f3209a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3209a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3209a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3209a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3209a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3209a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3209a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3209a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3209a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f3206y = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f3207z = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.A = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.B = constraintAnchor4;
        ConstraintAnchor constraintAnchor5 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.C = constraintAnchor5;
        ConstraintAnchor constraintAnchor6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.D = constraintAnchor6;
        ConstraintAnchor constraintAnchor7 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.E = constraintAnchor7;
        ConstraintAnchor constraintAnchor8 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.F = constraintAnchor8;
        this.G = new ConstraintAnchor[]{constraintAnchor, constraintAnchor3, constraintAnchor2, constraintAnchor4, constraintAnchor5, constraintAnchor8};
        ArrayList<ConstraintAnchor> arrayList = new ArrayList<>();
        this.H = arrayList;
        this.I = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.J = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.K = null;
        this.L = 0;
        this.M = 0;
        this.N = 0.0f;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.U = 0.5f;
        this.V = 0.5f;
        this.X = 0;
        this.Y = null;
        this.Z = null;
        this.f3180a0 = 0;
        this.f3182b0 = 0;
        this.c0 = new float[]{-1.0f, -1.0f};
        this.f3184d0 = new ConstraintWidget[]{null, null};
        this.f3186e0 = new ConstraintWidget[]{null, null};
        this.f3188f0 = null;
        this.f3190g0 = null;
        arrayList.add(constraintAnchor);
        arrayList.add(constraintAnchor2);
        arrayList.add(constraintAnchor3);
        arrayList.add(constraintAnchor4);
        arrayList.add(constraintAnchor6);
        arrayList.add(constraintAnchor7);
        arrayList.add(constraintAnchor8);
        arrayList.add(constraintAnchor5);
    }

    public final void A(DimensionBehaviour dimensionBehaviour) {
        this.J[1] = dimensionBehaviour;
    }

    public final void B(int i10) {
        this.L = i10;
        int i11 = this.S;
        if (i10 < i11) {
            this.L = i11;
        }
    }

    public void C(boolean z10, boolean z11) {
        int i10;
        int i11;
        androidx.constraintlayout.solver.widgets.analyzer.c cVar = this.d;
        boolean z12 = z10 & cVar.f3231g;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.f3185e;
        boolean z13 = z11 & dVar.f3231g;
        int i12 = cVar.f3232h.f3219g;
        int i13 = dVar.f3232h.f3219g;
        int i14 = cVar.f3233i.f3219g;
        int i15 = dVar.f3233i.f3219g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i15 = 0;
            i12 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (z12) {
            this.P = i12;
        }
        if (z13) {
            this.Q = i13;
        }
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        if (z12) {
            if (this.J[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.L)) {
                i17 = i11;
            }
            this.L = i17;
            int i19 = this.S;
            if (i17 < i19) {
                this.L = i19;
            }
        }
        if (z13) {
            if (this.J[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.M)) {
                i18 = i10;
            }
            this.M = i18;
            int i20 = this.T;
            if (i18 < i20) {
                this.M = i20;
            }
        }
    }

    public void D(androidx.constraintlayout.solver.c cVar) {
        int i10;
        int i11;
        cVar.getClass();
        int iN = androidx.constraintlayout.solver.c.n(this.f3206y);
        int iN2 = androidx.constraintlayout.solver.c.n(this.f3207z);
        int iN3 = androidx.constraintlayout.solver.c.n(this.A);
        int iN4 = androidx.constraintlayout.solver.c.n(this.B);
        androidx.constraintlayout.solver.widgets.analyzer.c cVar2 = this.d;
        DependencyNode dependencyNode = cVar2.f3232h;
        if (dependencyNode.f3222j) {
            DependencyNode dependencyNode2 = cVar2.f3233i;
            if (dependencyNode2.f3222j) {
                iN = dependencyNode.f3219g;
                iN3 = dependencyNode2.f3219g;
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.f3185e;
        DependencyNode dependencyNode3 = dVar.f3232h;
        if (dependencyNode3.f3222j) {
            DependencyNode dependencyNode4 = dVar.f3233i;
            if (dependencyNode4.f3222j) {
                iN2 = dependencyNode3.f3219g;
                iN4 = dependencyNode4.f3219g;
            }
        }
        int i12 = iN4 - iN2;
        if (iN3 - iN < 0 || i12 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i13 = iN3 - iN;
        int i14 = iN4 - iN2;
        this.P = iN;
        this.Q = iN2;
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.J;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i13 < (i11 = this.L)) {
            i13 = i11;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i14 < (i10 = this.M)) {
            i14 = i10;
        }
        this.L = i13;
        this.M = i14;
        int i15 = this.T;
        if (i14 < i15) {
            this.M = i15;
        }
        int i16 = this.S;
        if (i13 < i16) {
            this.L = i16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0231  */
    /* JADX WARN: Code duplicated, block: B:150:0x0237  */
    /* JADX WARN: Code duplicated, block: B:155:0x024b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0259  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:204:0x0305  */
    /* JADX WARN: Code duplicated, block: B:206:0x030d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0314  */
    /* JADX WARN: Code duplicated, block: B:217:0x0344  */
    /* JADX WARN: Code duplicated, block: B:219:0x035c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0369  */
    /* JADX WARN: Code duplicated, block: B:222:0x0372  */
    /* JADX WARN: Code duplicated, block: B:225:0x0378  */
    /* JADX WARN: Code duplicated, block: B:226:0x0381  */
    /* JADX WARN: Code duplicated, block: B:228:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:231:0x0403  */
    /* JADX WARN: Code duplicated, block: B:233:0x0409  */
    /* JADX WARN: Code duplicated, block: B:241:0x0442  */
    /* JADX WARN: Code duplicated, block: B:243:0x0448  */
    /* JADX WARN: Code duplicated, block: B:246:0x045c  */
    /* JADX WARN: Code duplicated, block: B:248:0x045f  */
    /* JADX WARN: Code duplicated, block: B:253:0x046e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0472  */
    /* JADX WARN: Code duplicated, block: B:262:0x0480  */
    /* JADX WARN: Code duplicated, block: B:265:0x0486  */
    /* JADX WARN: Code duplicated, block: B:266:0x048d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0493  */
    /* JADX WARN: Code duplicated, block: B:274:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:276:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:278:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:280:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:282:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:285:0x0514  */
    /* JADX WARN: Code duplicated, block: B:288:0x051c  */
    /* JADX WARN: Code duplicated, block: B:290:0x0523  */
    /* JADX WARN: Code duplicated, block: B:291:0x052c  */
    /* JADX WARN: Code duplicated, block: B:295:0x053f  */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    public void d(androidx.constraintlayout.solver.c cVar) {
        ConstraintAnchor constraintAnchor;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        DependencyNode dependencyNode;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z16;
        int i14;
        ConstraintAnchor constraintAnchor2;
        boolean z17;
        boolean z18;
        boolean z19;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar;
        DependencyNode dependencyNode2;
        ConstraintWidget constraintWidget;
        androidx.constraintlayout.solver.c cVar2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        int i15;
        int i16;
        int i17;
        boolean z20;
        int i18;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        boolean z21;
        boolean z22;
        ConstraintWidget constraintWidget2;
        SolverVariable solverVariableK;
        int i19;
        ConstraintAnchor constraintAnchor3;
        boolean z23;
        int i20;
        DependencyNode dependencyNode3;
        ConstraintWidget constraintWidget3;
        DependencyNode dependencyNode4;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableK2;
        ConstraintWidget constraintWidget5;
        SolverVariable solverVariableK3;
        DependencyNode dependencyNode5;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean zT;
        boolean zU;
        boolean z24;
        ConstraintAnchor constraintAnchor4 = this.f3206y;
        SolverVariable solverVariableK4 = cVar.k(constraintAnchor4);
        ConstraintAnchor constraintAnchor5 = this.A;
        SolverVariable solverVariableK5 = cVar.k(constraintAnchor5);
        ConstraintAnchor constraintAnchor6 = this.f3207z;
        SolverVariable solverVariableK6 = cVar.k(constraintAnchor6);
        ConstraintAnchor constraintAnchor7 = this.B;
        SolverVariable solverVariableK7 = cVar.k(constraintAnchor7);
        ConstraintAnchor constraintAnchor8 = this.C;
        SolverVariable solverVariableK8 = cVar.k(constraintAnchor8);
        androidx.constraintlayout.solver.widgets.analyzer.c cVar3 = this.d;
        DependencyNode dependencyNode6 = cVar3.f3232h;
        boolean z25 = dependencyNode6.f3222j;
        DependencyNode dependencyNode7 = cVar3.f3233i;
        boolean[] zArr = this.f3187f;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = this.f3185e;
        if (z25 && dependencyNode7.f3222j && dVar2.f3232h.f3222j) {
            DependencyNode dependencyNode8 = dVar2.f3233i;
            if (dependencyNode8.f3222j) {
                cVar.d(solverVariableK4, dependencyNode6.f3219g);
                cVar.d(solverVariableK5, dependencyNode7.f3219g);
                cVar.d(solverVariableK6, dVar2.f3232h.f3219g);
                cVar.d(solverVariableK7, dependencyNode8.f3219g);
                cVar.d(solverVariableK8, dVar2.f3240k.f3219g);
                ConstraintWidget constraintWidget6 = this.K;
                if (constraintWidget6 != null) {
                    DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.J;
                    DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
                    DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.WRAP_CONTENT;
                    boolean z26 = dimensionBehaviour3 == dimensionBehaviour4;
                    boolean z27 = dimensionBehaviourArr[1] == dimensionBehaviour4;
                    if (z26 && zArr[0] && !t()) {
                        cVar.f(cVar.k(this.K.A), solverVariableK5, 0, 8);
                    }
                    if (z27 && zArr[1] && !u()) {
                        cVar.f(cVar.k(this.K.B), solverVariableK7, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ConstraintWidget constraintWidget7 = this.K;
        if (constraintWidget7 != null) {
            DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidget7.J;
            DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr2[0];
            DimensionBehaviour dimensionBehaviour6 = DimensionBehaviour.WRAP_CONTENT;
            boolean z28 = dimensionBehaviour5 == dimensionBehaviour6;
            boolean z29 = dimensionBehaviourArr2[1] == dimensionBehaviour6;
            if (s(0)) {
                ((d) this.K).F(this, 0);
                zT = true;
            } else {
                zT = t();
            }
            if (s(1)) {
                ((d) this.K).F(this, 1);
                zU = true;
            } else {
                zU = u();
            }
            if (zT || !z28) {
                z24 = zT;
            } else {
                z24 = zT;
                if (this.X != 8 && constraintAnchor4.d == null && constraintAnchor5.d == null) {
                    cVar.f(cVar.k(this.K.A), solverVariableK5, 0, 1);
                }
                if (zU && z29 && this.X != 8 && constraintAnchor6.d == null) {
                    constraintAnchor = constraintAnchor7;
                    if (constraintAnchor.d == null && constraintAnchor8 == null) {
                        cVar.f(cVar.k(this.K.B), solverVariableK7, 0, 1);
                    }
                    z12 = zU;
                    z10 = z29;
                    z13 = z24;
                    z11 = z28;
                } else {
                    constraintAnchor = constraintAnchor7;
                }
                z12 = zU;
                z10 = z29;
                z13 = z24;
                z11 = z28;
            }
            if (zU) {
                constraintAnchor = constraintAnchor7;
            } else {
                constraintAnchor = constraintAnchor7;
            }
            z12 = zU;
            z10 = z29;
            z13 = z24;
            z11 = z28;
        } else {
            constraintAnchor = constraintAnchor7;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        int i25 = this.L;
        int i26 = this.S;
        if (i25 >= i26) {
            i26 = i25;
        }
        int i27 = this.M;
        int i28 = this.T;
        int i29 = i26;
        if (i27 >= i28) {
            i28 = i27;
        }
        DimensionBehaviour[] dimensionBehaviourArr3 = this.J;
        int i30 = i28;
        DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr3[0];
        DimensionBehaviour dimensionBehaviour8 = DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z30 = dimensionBehaviour7 != dimensionBehaviour8;
        DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr3[1];
        boolean z31 = dimensionBehaviour9 != dimensionBehaviour8;
        int i31 = this.O;
        this.f3202s = i31;
        float f10 = this.N;
        this.t = f10;
        int i32 = this.f3193j;
        int i33 = this.f3194k;
        if (f10 > 0.0f) {
            dependencyNode = dependencyNode7;
            if (this.X != 8) {
                if (dimensionBehaviour7 == dimensionBehaviour8 && i32 == 0) {
                    i32 = 3;
                }
                if (dimensionBehaviour9 == dimensionBehaviour8 && i33 == 0) {
                    i33 = 3;
                }
                if (dimensionBehaviour7 == dimensionBehaviour8 && dimensionBehaviour9 == dimensionBehaviour8 && i32 == 3 && i33 == 3) {
                    if (i31 == -1) {
                        if (z30 && !z31) {
                            this.f3202s = 0;
                        } else if (!z30 && z31) {
                            this.f3202s = 1;
                            if (i31 == -1) {
                                this.t = 1.0f / f10;
                            }
                        }
                    }
                    if (this.f3202s == 0 && (!constraintAnchor6.f() || !constraintAnchor.f())) {
                        i23 = 1;
                    } else if (this.f3202s != 1 || (constraintAnchor4.f() && constraintAnchor5.f())) {
                        if (this.f3202s == -1 && (!constraintAnchor6.f() || !constraintAnchor.f() || !constraintAnchor4.f() || !constraintAnchor5.f())) {
                            if (!constraintAnchor6.f() && constraintAnchor.f()) {
                                this.f3202s = 0;
                            } else if (constraintAnchor4.f() && constraintAnchor5.f()) {
                                this.t = 1.0f / this.t;
                                this.f3202s = 1;
                            }
                        }
                        if (this.f3202s == -1) {
                            i24 = this.f3196m;
                            if (i24 <= 0 && this.f3199p == 0) {
                                this.f3202s = 0;
                            } else if (i24 == 0 && this.f3199p > 0) {
                                this.t = 1.0f / this.t;
                                this.f3202s = 1;
                            }
                        }
                    } else {
                        i23 = 0;
                    }
                    this.f3202s = i23;
                    if (this.f3202s == -1) {
                        if (!constraintAnchor6.f()) {
                            if (constraintAnchor4.f()) {
                                this.t = 1.0f / this.t;
                                this.f3202s = 1;
                            }
                        } else if (constraintAnchor4.f()) {
                            this.t = 1.0f / this.t;
                            this.f3202s = 1;
                        }
                    }
                    if (this.f3202s == -1) {
                        i24 = this.f3196m;
                        if (i24 <= 0) {
                            if (i24 == 0) {
                                this.t = 1.0f / this.t;
                                this.f3202s = 1;
                            }
                        } else if (i24 == 0) {
                            this.t = 1.0f / this.t;
                            this.f3202s = 1;
                        }
                    }
                } else if (dimensionBehaviour7 == dimensionBehaviour8 && i32 == 3) {
                    this.f3202s = 0;
                    int i34 = (int) (f10 * i27);
                    if (dimensionBehaviour9 != dimensionBehaviour8) {
                        i12 = i34;
                        i11 = i33;
                        i13 = i30;
                        z14 = false;
                        i10 = 4;
                    } else {
                        i12 = i34;
                        i22 = i30;
                        i10 = i32;
                        i11 = i33;
                        i13 = i22;
                        z14 = true;
                    }
                } else if (dimensionBehaviour9 == dimensionBehaviour8 && i33 == 3) {
                    this.f3202s = 1;
                    if (i31 == -1) {
                        this.t = 1.0f / f10;
                    }
                    int i35 = (int) (this.t * i25);
                    if (dimensionBehaviour7 != dimensionBehaviour8) {
                        i13 = i35;
                        i10 = i32;
                        i12 = i29;
                        z14 = false;
                        i11 = 4;
                    } else {
                        i22 = i35;
                        i12 = i29;
                        i10 = i32;
                        i11 = i33;
                        i13 = i22;
                        z14 = true;
                    }
                }
                i12 = i29;
                i22 = i30;
                i10 = i32;
                i11 = i33;
                i13 = i22;
                z14 = true;
            }
            int[] iArr = this.f3195l;
            iArr[0] = i10;
            iArr[1] = i11;
            z15 = !z14 && ((i21 = this.f3202s) == 0 || i21 == -1);
            dimensionBehaviour = this.J[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof d)) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                i14 = 0;
            } else {
                i14 = i12;
            }
            constraintAnchor2 = this.F;
            z17 = !constraintAnchor2.f();
            boolean[] zArr2 = this.I;
            z18 = zArr2[0];
            z19 = zArr2[1];
            if (this.f3191h != 2) {
                dependencyNode4 = cVar3.f3232h;
                if (dependencyNode4.f3222j) {
                    dependencyNode5 = dependencyNode;
                    if (dependencyNode5.f3222j) {
                        cVar.d(solverVariableK4, dependencyNode4.f3219g);
                        cVar.d(solverVariableK5, dependencyNode5.f3219g);
                        if (this.K == null && z11 && zArr[0] && !t()) {
                            cVar.f(cVar.k(this.K.A), solverVariableK5, 0, 8);
                        }
                        solverVariable2 = solverVariableK4;
                        dVar = dVar2;
                        solverVariable = solverVariableK5;
                    } else {
                        constraintWidget4 = this.K;
                        if (constraintWidget4 != null) {
                            solverVariableK2 = cVar.k(constraintWidget4.A);
                        } else {
                            solverVariableK2 = null;
                        }
                        constraintWidget5 = this.K;
                        if (constraintWidget5 != null) {
                            solverVariableK3 = cVar.k(constraintWidget5.f3206y);
                        } else {
                            solverVariableK3 = null;
                        }
                        solverVariable = solverVariableK5;
                        solverVariable2 = solverVariableK4;
                        f(cVar, true, z11, z10, zArr[0], solverVariableK3, solverVariableK2, this.J[0], z16, this.f3206y, this.A, this.P, i14, this.S, this.f3203u[0], this.U, z15, z13, z12, z18, i10, i11, this.f3196m, this.f3197n, this.f3198o, z17);
                        dVar = dVar2;
                    }
                } else {
                    constraintWidget4 = this.K;
                    if (constraintWidget4 != null) {
                        solverVariableK2 = cVar.k(constraintWidget4.A);
                    } else {
                        solverVariableK2 = null;
                    }
                    constraintWidget5 = this.K;
                    if (constraintWidget5 != null) {
                        solverVariableK3 = cVar.k(constraintWidget5.f3206y);
                    } else {
                        solverVariableK3 = null;
                    }
                    solverVariable = solverVariableK5;
                    solverVariable2 = solverVariableK4;
                    f(cVar, true, z11, z10, zArr[0], solverVariableK3, solverVariableK2, this.J[0], z16, this.f3206y, this.A, this.P, i14, this.S, this.f3203u[0], this.U, z15, z13, z12, z18, i10, i11, this.f3196m, this.f3197n, this.f3198o, z17);
                    dVar = dVar2;
                }
            } else {
                solverVariable = solverVariableK5;
                solverVariable2 = solverVariableK4;
                dVar = dVar2;
            }
            dependencyNode2 = dVar.f3232h;
            if (dependencyNode2.f3222j) {
                dependencyNode3 = dVar.f3233i;
                if (dependencyNode3.f3222j) {
                    cVar2 = cVar;
                    solverVariable5 = solverVariableK6;
                    cVar2.d(solverVariable5, dependencyNode2.f3219g);
                    solverVariable4 = solverVariableK7;
                    cVar2.d(solverVariable4, dependencyNode3.f3219g);
                    solverVariable3 = solverVariableK8;
                    cVar2.d(solverVariable3, dVar.f3240k.f3219g);
                    constraintWidget = this;
                    constraintWidget3 = constraintWidget.K;
                    if (constraintWidget3 == null && !z12 && z10) {
                        i17 = 1;
                        if (zArr[1]) {
                            i15 = 8;
                            i16 = 0;
                            cVar2.f(cVar2.k(constraintWidget3.B), solverVariable4, 0, 8);
                        } else {
                            i15 = 8;
                            i16 = 0;
                        }
                    } else {
                        i15 = 8;
                        i16 = 0;
                        i17 = 1;
                    }
                    z20 = false;
                } else {
                    constraintWidget = this;
                    cVar2 = cVar;
                    solverVariable3 = solverVariableK8;
                    solverVariable4 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x044e: MOVE (r7v3 'solverVariable4' androidx.constraintlayout.solver.SolverVariable) = (r32v0 androidx.constraintlayout.solver.SolverVariable) (LINE:1103) in method: androidx.constraintlayout.solver.widgets.ConstraintWidget.d(androidx.constraintlayout.solver.c):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r32v0 androidx.constraintlayout.solver.SolverVariable
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1529
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.d(androidx.constraintlayout.solver.c):void");
                }

                public boolean e() {
                    return this.X != 8;
                }

                /* JADX WARN: Code duplicated, block: B:101:0x0188 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:102:0x018a  */
                /* JADX WARN: Code duplicated, block: B:103:0x019a  */
                /* JADX WARN: Code duplicated, block: B:104:0x019c A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:107:0x01a1 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:112:0x01af A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:117:0x01cd  */
                /* JADX WARN: Code duplicated, block: B:119:0x01d6 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:183:0x029f  */
                /* JADX WARN: Code duplicated, block: B:185:0x02a5  */
                /* JADX WARN: Code duplicated, block: B:187:0x02ab  */
                /* JADX WARN: Code duplicated, block: B:188:0x02ae  */
                /* JADX WARN: Code duplicated, block: B:190:0x02e5  */
                /* JADX WARN: Code duplicated, block: B:193:0x02fd A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:194:0x02fe  */
                /* JADX WARN: Code duplicated, block: B:196:0x0304  */
                /* JADX WARN: Code duplicated, block: B:204:0x0314  */
                /* JADX WARN: Code duplicated, block: B:206:0x032c  */
                /* JADX WARN: Code duplicated, block: B:214:0x0341  */
                /* JADX WARN: Code duplicated, block: B:216:0x0347  */
                /* JADX WARN: Code duplicated, block: B:227:0x035c  */
                /* JADX WARN: Code duplicated, block: B:232:0x0366  */
                /* JADX WARN: Code duplicated, block: B:234:0x036a  */
                /* JADX WARN: Code duplicated, block: B:235:0x036c  */
                /* JADX WARN: Code duplicated, block: B:238:0x0374  */
                /* JADX WARN: Code duplicated, block: B:244:0x0382  */
                /* JADX WARN: Code duplicated, block: B:247:0x0394 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:248:0x0396  */
                /* JADX WARN: Code duplicated, block: B:249:0x039b  */
                /* JADX WARN: Code duplicated, block: B:251:0x039e  */
                /* JADX WARN: Code duplicated, block: B:252:0x03a3  */
                /* JADX WARN: Code duplicated, block: B:263:0x03bb A[PHI: r1 r2 r6
  0x03bb: PHI (r1v84 int) = (r1v45 int), (r1v45 int), (r1v45 int), (r1v45 int), (r1v85 int) binds: [B:253:0x03a4, B:254:0x03a6, B:255:0x03a8, B:256:0x03aa, B:110:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x03bb: PHI (r2v47 androidx.constraintlayout.solver.SolverVariable) = 
  (r2v23 androidx.constraintlayout.solver.SolverVariable)
  (r2v23 androidx.constraintlayout.solver.SolverVariable)
  (r2v23 androidx.constraintlayout.solver.SolverVariable)
  (r2v23 androidx.constraintlayout.solver.SolverVariable)
  (r2v48 androidx.constraintlayout.solver.SolverVariable)
 binds: [B:253:0x03a4, B:254:0x03a6, B:255:0x03a8, B:256:0x03aa, B:110:0x01aa] A[DONT_GENERATE, DONT_INLINE]
  0x03bb: PHI (r6v18 androidx.constraintlayout.solver.SolverVariable) = 
  (r6v11 androidx.constraintlayout.solver.SolverVariable)
  (r6v11 androidx.constraintlayout.solver.SolverVariable)
  (r6v11 androidx.constraintlayout.solver.SolverVariable)
  (r6v11 androidx.constraintlayout.solver.SolverVariable)
  (r8v0 androidx.constraintlayout.solver.SolverVariable)
 binds: [B:253:0x03a4, B:254:0x03a6, B:255:0x03a8, B:256:0x03aa, B:110:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:264:0x03bd A[PHI: r3 r6
  0x03bd: PHI (r3v30 int) = (r3v5 int), (r3v5 int), (r3v31 int) binds: [B:118:0x01d4, B:119:0x01d6, B:115:0x01bf] A[DONT_GENERATE, DONT_INLINE]
  0x03bd: PHI (r6v13 androidx.constraintlayout.solver.SolverVariable) = 
  (r6v9 androidx.constraintlayout.solver.SolverVariable)
  (r6v9 androidx.constraintlayout.solver.SolverVariable)
  (r6v15 androidx.constraintlayout.solver.SolverVariable)
 binds: [B:118:0x01d4, B:119:0x01d6, B:115:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:266:0x03c4 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:274:0x03d8  */
                /* JADX WARN: Code duplicated, block: B:276:0x03e8 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:295:0x0419  */
                /* JADX WARN: Code duplicated, block: B:29:0x007a  */
                /* JADX WARN: Code duplicated, block: B:300:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:303:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:30:0x007e  */
                /* JADX WARN: Code duplicated, block: B:32:0x0082  */
                /* JADX WARN: Code duplicated, block: B:36:0x008e A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:37:0x0090 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:39:0x009e  */
                /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
                /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
                /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
                /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
                /* JADX WARN: Code duplicated, block: B:51:0x00bf  */
                /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
                /* JADX WARN: Code duplicated, block: B:63:0x00df  */
                /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
                /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
                /* JADX WARN: Code duplicated, block: B:73:0x00f6  */
                /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
                /* JADX WARN: Code duplicated, block: B:77:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:79:0x0100  */
                /* JADX WARN: Code duplicated, block: B:80:0x0106  */
                /* JADX WARN: Code duplicated, block: B:82:0x010d  */
                /* JADX WARN: Code duplicated, block: B:85:0x0112 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:86:0x0114  */
                /* JADX WARN: Code duplicated, block: B:87:0x0118  */
                /* JADX WARN: Code duplicated, block: B:89:0x0125  */
                /* JADX WARN: Code duplicated, block: B:91:0x0128  */
                /* JADX WARN: Code duplicated, block: B:93:0x012e  */
                /* JADX WARN: Code duplicated, block: B:97:0x0144  */
                /* JADX WARN: Code duplicated, block: B:99:0x0182  */
                public final void f(androidx.constraintlayout.solver.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z14, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, int i14, int i15, int i16, int i17, float f11, boolean z19) {
                    int i18;
                    boolean z20;
                    int iMin;
                    int i19;
                    int i20;
                    int i21;
                    boolean z21;
                    ConstraintAnchor.Type type;
                    ConstraintAnchor.Type type2;
                    SolverVariable solverVariableK;
                    ConstraintWidget constraintWidget;
                    ConstraintAnchor.Type type3;
                    boolean z22;
                    int i22;
                    int i23;
                    char c4;
                    boolean z23;
                    ConstraintAnchor constraintAnchor3;
                    SolverVariable solverVariable3;
                    int iC;
                    int i24;
                    boolean z24;
                    int i25;
                    boolean z25;
                    boolean z26;
                    boolean z27;
                    boolean z28;
                    int i26;
                    int i27;
                    boolean z29;
                    boolean z30;
                    int i28;
                    boolean z31;
                    boolean z32;
                    int i29;
                    SolverVariable solverVariable4;
                    SolverVariable solverVariable5;
                    int i30;
                    int iMax;
                    int i31;
                    int iC2;
                    int iMin2;
                    int i32;
                    int i33;
                    int i34;
                    int i35;
                    int i36;
                    int i37;
                    int i38;
                    int i39;
                    int i40;
                    boolean z33;
                    int i41;
                    int i42;
                    boolean z34;
                    int i43 = i16;
                    int i44 = i17;
                    SolverVariable solverVariableK2 = cVar.k(constraintAnchor);
                    SolverVariable solverVariableK3 = cVar.k(constraintAnchor2);
                    SolverVariable solverVariableK4 = cVar.k(constraintAnchor.d);
                    SolverVariable solverVariableK5 = cVar.k(constraintAnchor2.d);
                    boolean zF = constraintAnchor.f();
                    boolean zF2 = constraintAnchor2.f();
                    boolean zF3 = this.F.f();
                    int i45 = zF2 ? (zF ? 1 : 0) + 1 : zF ? 1 : 0;
                    if (zF3) {
                        i45++;
                    }
                    int i46 = i45;
                    int i47 = z15 ? 3 : i14;
                    int i48 = a.f3210b[dimensionBehaviour.ordinal()];
                    if (i48 != 1 && i48 != 2 && i48 != 3 && i48 == 4) {
                        i18 = i47;
                        if (i18 != 4) {
                            z20 = true;
                        }
                        if (this.X == 8) {
                            iMin = 0;
                            z20 = false;
                        } else {
                            iMin = i11;
                        }
                        if (z19) {
                            if (zF && !zF2 && !zF3) {
                                cVar.d(solverVariableK2, i10);
                            } else if (zF && !zF2) {
                                i19 = 8;
                                cVar.e(solverVariableK2, solverVariableK4, constraintAnchor.c(), 8);
                            }
                            i19 = 8;
                        } else {
                            i19 = 8;
                        }
                        if (!z20) {
                            if (i46 != 2 || z15 || (i18 != 1 && i18 != 0)) {
                                if (i43 == -2) {
                                    i43 = iMin;
                                }
                                if (i44 == -2) {
                                    i44 = iMin;
                                }
                                if (iMin > 0 && i18 != 1) {
                                    iMin = 0;
                                }
                                if (i43 > 0) {
                                    cVar.f(solverVariableK3, solverVariableK2, i43, 8);
                                    iMin = Math.max(iMin, i43);
                                }
                                if (i44 > 0) {
                                    if (z11 || i18 != 1) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (z22) {
                                        i20 = 8;
                                        cVar.g(solverVariableK3, solverVariableK2, i44, 8);
                                    } else {
                                        i20 = 8;
                                    }
                                    iMin = Math.min(iMin, i44);
                                } else {
                                    i20 = 8;
                                }
                                if (i18 == 1) {
                                    if (z11) {
                                        cVar.e(solverVariableK3, solverVariableK2, iMin, i20);
                                    } else {
                                        cVar.e(solverVariableK3, solverVariableK2, iMin, 5);
                                        cVar.g(solverVariableK3, solverVariableK2, iMin, i20);
                                    }
                                } else if (i18 == 2) {
                                    type = ConstraintAnchor.Type.TOP;
                                    type2 = constraintAnchor.f3173c;
                                    if (type2 != type || type2 == ConstraintAnchor.Type.BOTTOM) {
                                        solverVariableK = cVar.k(this.K.k(type));
                                        constraintWidget = this.K;
                                        type3 = ConstraintAnchor.Type.BOTTOM;
                                    } else {
                                        solverVariableK = cVar.k(this.K.k(ConstraintAnchor.Type.LEFT));
                                        constraintWidget = this.K;
                                        type3 = ConstraintAnchor.Type.RIGHT;
                                    }
                                    SolverVariable solverVariableK6 = cVar.k(constraintWidget.k(type3));
                                    androidx.constraintlayout.solver.b bVarL = cVar.l();
                                    bVarL.d.i(solverVariableK3, -1.0f);
                                    bVarL.d.i(solverVariableK2, 1.0f);
                                    bVarL.d.i(solverVariableK6, f11);
                                    bVarL.d.i(solverVariableK, -f11);
                                    cVar.c(bVarL);
                                    z21 = z13;
                                    i21 = i43;
                                    z20 = false;
                                } else {
                                    i21 = i43;
                                    z21 = true;
                                }
                                if (z19) {
                                    i22 = 0;
                                    i23 = 8;
                                    c4 = 2;
                                } else {
                                    if (z16) {
                                        if ((!zF || zF2 || zF3) && (!zF || zF2)) {
                                            if (!zF || !zF2) {
                                                solverVariable3 = solverVariableK5;
                                                iC = 0;
                                                if (zF && zF2) {
                                                    ConstraintWidget constraintWidget2 = constraintAnchor.d.f3172b;
                                                    ConstraintWidget constraintWidget3 = constraintAnchor2.d.f3172b;
                                                    ConstraintWidget constraintWidget4 = this.K;
                                                    int i49 = 6;
                                                    if (z20) {
                                                        if (i18 == 0) {
                                                            if (i44 == 0 && i21 == 0) {
                                                                i41 = 8;
                                                                i42 = 8;
                                                                z34 = false;
                                                                z28 = true;
                                                            } else {
                                                                i41 = 5;
                                                                i42 = 5;
                                                                z34 = true;
                                                                z28 = false;
                                                            }
                                                            if ((constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                                i27 = i41;
                                                                z30 = z34;
                                                                i28 = 6;
                                                                z29 = false;
                                                                i26 = 4;
                                                            } else {
                                                                z30 = z34;
                                                                i28 = 6;
                                                                i26 = i42;
                                                                i27 = i41;
                                                                z29 = false;
                                                            }
                                                        } else {
                                                            if (i18 == 1) {
                                                                i39 = 6;
                                                                i40 = 4;
                                                                z33 = false;
                                                            } else {
                                                                if (i18 == 3) {
                                                                    if (this.f3202s == -1) {
                                                                        if (z17) {
                                                                            i39 = z11 ? 5 : 4;
                                                                        } else {
                                                                            i39 = 8;
                                                                        }
                                                                        i40 = 5;
                                                                        z33 = true;
                                                                    } else {
                                                                        if (z15) {
                                                                            if (i15 == 2 || i15 == 1) {
                                                                                i37 = 4;
                                                                                i38 = 5;
                                                                            } else {
                                                                                i37 = 5;
                                                                                i38 = 8;
                                                                            }
                                                                            i36 = i37;
                                                                            i35 = i38;
                                                                        } else {
                                                                            if (i44 > 0) {
                                                                                i24 = 5;
                                                                            } else if (i44 != 0 || i21 != 0) {
                                                                                i24 = 4;
                                                                            } else if (z17) {
                                                                                i35 = (constraintWidget2 == constraintWidget4 || constraintWidget3 == constraintWidget4) ? 5 : 4;
                                                                                i36 = 4;
                                                                            } else {
                                                                                i24 = 8;
                                                                            }
                                                                            z24 = true;
                                                                        }
                                                                        i26 = i36;
                                                                        i28 = 6;
                                                                        z29 = true;
                                                                        z28 = true;
                                                                        i27 = i35;
                                                                    }
                                                                    z30 = true;
                                                                } else {
                                                                    z27 = false;
                                                                    z26 = false;
                                                                    z25 = false;
                                                                    i25 = 4;
                                                                }
                                                                z28 = z25;
                                                                i26 = i25;
                                                                i27 = 5;
                                                                z29 = z27;
                                                                z30 = z26;
                                                                i28 = 6;
                                                            }
                                                            i26 = i40;
                                                            z28 = z33;
                                                            z29 = true;
                                                            i27 = 8;
                                                            i28 = i39;
                                                            z30 = true;
                                                        }
                                                        if (z29 || solverVariableK4 != solverVariable3 || constraintWidget2 == constraintWidget4) {
                                                            z31 = z29;
                                                            z32 = true;
                                                        } else {
                                                            z31 = false;
                                                            z32 = false;
                                                        }
                                                        if (z30) {
                                                            if (this.X == 8) {
                                                                i34 = 4;
                                                            } else {
                                                                i34 = i28;
                                                            }
                                                            i29 = 8;
                                                            cVar.b(solverVariableK2, solverVariableK4, constraintAnchor.c(), f10, solverVariable3, solverVariableK3, constraintAnchor2.c(), i34);
                                                        } else {
                                                            i29 = 8;
                                                        }
                                                        if (this.X == i29) {
                                                            return;
                                                        }
                                                        solverVariable4 = solverVariable3;
                                                        if (z31) {
                                                            if (z11 || solverVariableK4 == solverVariable4 || z20 || !((constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a))) {
                                                                i33 = i27;
                                                            } else {
                                                                i33 = 6;
                                                            }
                                                            solverVariable5 = solverVariableK2;
                                                            cVar.f(solverVariable5, solverVariableK4, constraintAnchor.c(), i33);
                                                            solverVariableK3 = solverVariableK3;
                                                            cVar.g(solverVariableK3, solverVariable4, -constraintAnchor2.c(), i33);
                                                            i27 = i33;
                                                        } else {
                                                            solverVariableK3 = solverVariableK3;
                                                            solverVariable5 = solverVariableK2;
                                                        }
                                                        if (z11 || !z18 || (constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                            i30 = i27;
                                                            iMax = i26;
                                                        } else {
                                                            i30 = 6;
                                                            iMax = 6;
                                                            z32 = true;
                                                        }
                                                        if (z32) {
                                                            if (z28 && (!z17 || z12)) {
                                                                if (constraintWidget2 != constraintWidget4 && constraintWidget3 != constraintWidget4) {
                                                                    i49 = iMax;
                                                                }
                                                                if ((constraintWidget2 instanceof f) || (constraintWidget3 instanceof f)) {
                                                                    i49 = 5;
                                                                }
                                                                if ((constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) || (constraintWidget3 instanceof androidx.constraintlayout.solver.widgets.a)) {
                                                                    i49 = 5;
                                                                }
                                                                if (z17) {
                                                                    i32 = 5;
                                                                } else {
                                                                    i32 = i49;
                                                                }
                                                                iMax = Math.max(i32, iMax);
                                                            }
                                                            if (z11) {
                                                                iMin2 = Math.min(i30, iMax);
                                                                if (z15 && !z17 && (constraintWidget2 == constraintWidget4 || constraintWidget3 == constraintWidget4)) {
                                                                    iMin2 = 4;
                                                                }
                                                            } else {
                                                                iMin2 = iMax;
                                                            }
                                                            cVar.e(solverVariable5, solverVariableK4, constraintAnchor.c(), iMin2);
                                                            cVar.e(solverVariableK3, solverVariable4, -constraintAnchor2.c(), iMin2);
                                                        }
                                                        if (z11) {
                                                            if (solverVariable == solverVariableK4) {
                                                                iC2 = constraintAnchor.c();
                                                            } else {
                                                                iC2 = 0;
                                                            }
                                                            if (solverVariableK4 != solverVariable) {
                                                                i31 = 5;
                                                                cVar.f(solverVariable5, solverVariable, iC2, 5);
                                                            } else {
                                                                i31 = 5;
                                                            }
                                                        } else {
                                                            i31 = 5;
                                                        }
                                                        if (!z11 && z20 && i12 == 0 && i21 == 0) {
                                                            if (z20 && i18 == 3) {
                                                                iC = 0;
                                                            } else {
                                                                iC = 0;
                                                                i29 = 5;
                                                            }
                                                            cVar.f(solverVariableK3, solverVariable5, iC, i29);
                                                        } else {
                                                            iC = 0;
                                                        }
                                                    } else {
                                                        i24 = 4;
                                                        z24 = false;
                                                    }
                                                    i25 = i24;
                                                    z25 = z24;
                                                    z27 = true;
                                                    z26 = true;
                                                    z28 = z25;
                                                    i26 = i25;
                                                    i27 = 5;
                                                    z29 = z27;
                                                    z30 = z26;
                                                    i28 = 6;
                                                    if (z29) {
                                                        z31 = z29;
                                                        z32 = true;
                                                    } else {
                                                        z31 = z29;
                                                        z32 = true;
                                                    }
                                                    if (z30) {
                                                        if (this.X == 8) {
                                                            i34 = 4;
                                                        } else {
                                                            i34 = i28;
                                                        }
                                                        i29 = 8;
                                                        cVar.b(solverVariableK2, solverVariableK4, constraintAnchor.c(), f10, solverVariable3, solverVariableK3, constraintAnchor2.c(), i34);
                                                    } else {
                                                        i29 = 8;
                                                    }
                                                    if (this.X == i29) {
                                                        return;
                                                    }
                                                    solverVariable4 = solverVariable3;
                                                    if (z31) {
                                                        if (z11) {
                                                            i33 = i27;
                                                        } else {
                                                            i33 = i27;
                                                        }
                                                        solverVariable5 = solverVariableK2;
                                                        cVar.f(solverVariable5, solverVariableK4, constraintAnchor.c(), i33);
                                                        solverVariableK3 = solverVariableK3;
                                                        cVar.g(solverVariableK3, solverVariable4, -constraintAnchor2.c(), i33);
                                                        i27 = i33;
                                                    } else {
                                                        solverVariableK3 = solverVariableK3;
                                                        solverVariable5 = solverVariableK2;
                                                    }
                                                    if (z11) {
                                                        i30 = i27;
                                                        iMax = i26;
                                                    } else {
                                                        i30 = i27;
                                                        iMax = i26;
                                                    }
                                                    if (z32) {
                                                        if (z28) {
                                                            if (constraintWidget2 != constraintWidget4) {
                                                                i49 = iMax;
                                                            }
                                                            if (constraintWidget2 instanceof f) {
                                                                i49 = 5;
                                                            } else {
                                                                i49 = 5;
                                                            }
                                                            if (constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.a) {
                                                                i49 = 5;
                                                            } else {
                                                                i49 = 5;
                                                            }
                                                            if (z17) {
                                                                i32 = 5;
                                                            } else {
                                                                i32 = i49;
                                                            }
                                                            iMax = Math.max(i32, iMax);
                                                        }
                                                        if (z11) {
                                                            iMin2 = Math.min(i30, iMax);
                                                            if (z15) {
                                                                iMin2 = 4;
                                                            }
                                                        } else {
                                                            iMin2 = iMax;
                                                        }
                                                        cVar.e(solverVariable5, solverVariableK4, constraintAnchor.c(), iMin2);
                                                        cVar.e(solverVariableK3, solverVariable4, -constraintAnchor2.c(), iMin2);
                                                    }
                                                    if (z11) {
                                                        i31 = 5;
                                                    } else {
                                                        if (solverVariable == solverVariableK4) {
                                                            iC2 = constraintAnchor.c();
                                                        } else {
                                                            iC2 = 0;
                                                        }
                                                        if (solverVariableK4 != solverVariable) {
                                                            i31 = 5;
                                                            cVar.f(solverVariable5, solverVariable, iC2, 5);
                                                        } else {
                                                            i31 = 5;
                                                        }
                                                    }
                                                    if (!z11) {
                                                        iC = 0;
                                                    } else {
                                                        iC = 0;
                                                    }
                                                }
                                                if (z11 || !z21) {
                                                    return;
                                                }
                                                if (constraintAnchor2.d != null) {
                                                    iC = constraintAnchor2.c();
                                                }
                                                if (solverVariable4 != solverVariable2) {
                                                    cVar.f(solverVariable2, solverVariableK3, iC, i31);
                                                    return;
                                                }
                                                return;
                                            }
                                            solverVariable3 = solverVariableK5;
                                            cVar.e(solverVariableK3, solverVariable3, -constraintAnchor2.c(), 8);
                                            if (z11) {
                                                iC = 0;
                                                cVar.f(solverVariableK2, solverVariable, 0, 5);
                                            } else {
                                                solverVariable4 = solverVariable3;
                                            }
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                            if (z11) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        solverVariable4 = solverVariableK5;
                                        i31 = 5;
                                        iC = 0;
                                        if (z11) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    c4 = 2;
                                    i22 = 0;
                                    i23 = 8;
                                }
                                if (i46 >= c4 && z11 && z21) {
                                    cVar.f(solverVariableK2, solverVariable, i22, i23);
                                    ConstraintAnchor constraintAnchor4 = this.C;
                                    boolean z35 = z10 || constraintAnchor4.d == null;
                                    if (z10 || (constraintAnchor3 = constraintAnchor4.d) == null) {
                                        z23 = z35;
                                    } else {
                                        ConstraintWidget constraintWidget5 = constraintAnchor3.f3172b;
                                        if (constraintWidget5.N != 0.0f) {
                                            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.J;
                                            DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[i22];
                                            DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                                            if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[1] == dimensionBehaviour3) {
                                                z23 = true;
                                            } else {
                                                z23 = false;
                                            }
                                        } else {
                                            z23 = false;
                                        }
                                    }
                                    if (z23) {
                                        cVar.f(solverVariable2, solverVariableK3, i22, i23);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            int iMax2 = Math.max(i43, iMin);
                            if (i44 > 0) {
                                iMax2 = Math.min(i44, iMax2);
                            }
                            cVar.e(solverVariableK3, solverVariableK2, iMax2, 8);
                            z20 = false;
                        } else if (z14) {
                            cVar.e(solverVariableK3, solverVariableK2, 0, 3);
                            if (i12 > 0) {
                                cVar.f(solverVariableK3, solverVariableK2, i12, i19);
                            }
                            if (i13 < Integer.MAX_VALUE) {
                                cVar.g(solverVariableK3, solverVariableK2, i13, i19);
                            }
                        } else {
                            cVar.e(solverVariableK3, solverVariableK2, iMin, i19);
                        }
                        z21 = z13;
                        i21 = i43;
                        if (z19) {
                            i22 = 0;
                            i23 = 8;
                            c4 = 2;
                        } else {
                            if (z16) {
                                if (zF) {
                                    if (!zF) {
                                        solverVariable3 = solverVariableK5;
                                        iC = 0;
                                        if (zF) {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        } else {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        }
                                    } else {
                                        solverVariable3 = solverVariableK5;
                                        iC = 0;
                                        if (zF) {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        } else {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        }
                                    }
                                } else if (!zF) {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                } else {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                }
                                if (z11) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            c4 = 2;
                            i22 = 0;
                            i23 = 8;
                        }
                        if (i46 >= c4) {
                        }
                    }
                    i18 = i47;
                    z20 = false;
                    if (this.X == 8) {
                        iMin = 0;
                        z20 = false;
                    } else {
                        iMin = i11;
                    }
                    if (z19) {
                        i19 = 8;
                    } else if (zF) {
                        if (zF) {
                            i19 = 8;
                        } else {
                            i19 = 8;
                        }
                    } else if (zF) {
                        i19 = 8;
                    } else {
                        i19 = 8;
                    }
                    if (!z20) {
                        if (i46 != 2) {
                            if (i43 == -2) {
                                i43 = iMin;
                            }
                            if (i44 == -2) {
                                i44 = iMin;
                            }
                            if (iMin > 0) {
                                iMin = 0;
                            }
                            if (i43 > 0) {
                                cVar.f(solverVariableK3, solverVariableK2, i43, 8);
                                iMin = Math.max(iMin, i43);
                            }
                            if (i44 > 0) {
                                if (z11) {
                                    z22 = true;
                                } else {
                                    z22 = true;
                                }
                                if (z22) {
                                    i20 = 8;
                                    cVar.g(solverVariableK3, solverVariableK2, i44, 8);
                                } else {
                                    i20 = 8;
                                }
                                iMin = Math.min(iMin, i44);
                            } else {
                                i20 = 8;
                            }
                            if (i18 == 1) {
                                if (z11) {
                                    cVar.e(solverVariableK3, solverVariableK2, iMin, i20);
                                } else {
                                    cVar.e(solverVariableK3, solverVariableK2, iMin, 5);
                                    cVar.g(solverVariableK3, solverVariableK2, iMin, i20);
                                }
                            } else if (i18 == 2) {
                                type = ConstraintAnchor.Type.TOP;
                                type2 = constraintAnchor.f3173c;
                                if (type2 != type) {
                                    solverVariableK = cVar.k(this.K.k(type));
                                    constraintWidget = this.K;
                                    type3 = ConstraintAnchor.Type.BOTTOM;
                                } else {
                                    solverVariableK = cVar.k(this.K.k(type));
                                    constraintWidget = this.K;
                                    type3 = ConstraintAnchor.Type.BOTTOM;
                                }
                                SolverVariable solverVariableK7 = cVar.k(constraintWidget.k(type3));
                                androidx.constraintlayout.solver.b bVarL2 = cVar.l();
                                bVarL2.d.i(solverVariableK3, -1.0f);
                                bVarL2.d.i(solverVariableK2, 1.0f);
                                bVarL2.d.i(solverVariableK7, f11);
                                bVarL2.d.i(solverVariableK, -f11);
                                cVar.c(bVarL2);
                                z21 = z13;
                                i21 = i43;
                                z20 = false;
                            } else {
                                i21 = i43;
                                z21 = true;
                            }
                        } else {
                            if (i43 == -2) {
                                i43 = iMin;
                            }
                            if (i44 == -2) {
                                i44 = iMin;
                            }
                            if (iMin > 0) {
                                iMin = 0;
                            }
                            if (i43 > 0) {
                                cVar.f(solverVariableK3, solverVariableK2, i43, 8);
                                iMin = Math.max(iMin, i43);
                            }
                            if (i44 > 0) {
                                if (z11) {
                                    z22 = true;
                                } else {
                                    z22 = true;
                                }
                                if (z22) {
                                    i20 = 8;
                                    cVar.g(solverVariableK3, solverVariableK2, i44, 8);
                                } else {
                                    i20 = 8;
                                }
                                iMin = Math.min(iMin, i44);
                            } else {
                                i20 = 8;
                            }
                            if (i18 == 1) {
                                if (z11) {
                                    cVar.e(solverVariableK3, solverVariableK2, iMin, i20);
                                } else {
                                    cVar.e(solverVariableK3, solverVariableK2, iMin, 5);
                                    cVar.g(solverVariableK3, solverVariableK2, iMin, i20);
                                }
                            } else if (i18 == 2) {
                                type = ConstraintAnchor.Type.TOP;
                                type2 = constraintAnchor.f3173c;
                                if (type2 != type) {
                                    solverVariableK = cVar.k(this.K.k(type));
                                    constraintWidget = this.K;
                                    type3 = ConstraintAnchor.Type.BOTTOM;
                                } else {
                                    solverVariableK = cVar.k(this.K.k(type));
                                    constraintWidget = this.K;
                                    type3 = ConstraintAnchor.Type.BOTTOM;
                                }
                                SolverVariable solverVariableK8 = cVar.k(constraintWidget.k(type3));
                                androidx.constraintlayout.solver.b bVarL3 = cVar.l();
                                bVarL3.d.i(solverVariableK3, -1.0f);
                                bVarL3.d.i(solverVariableK2, 1.0f);
                                bVarL3.d.i(solverVariableK8, f11);
                                bVarL3.d.i(solverVariableK, -f11);
                                cVar.c(bVarL3);
                                z21 = z13;
                                i21 = i43;
                                z20 = false;
                            } else {
                                i21 = i43;
                                z21 = true;
                            }
                        }
                        if (z19) {
                            i22 = 0;
                            i23 = 8;
                            c4 = 2;
                        } else {
                            if (z16) {
                                if (zF) {
                                    if (!zF) {
                                        solverVariable3 = solverVariableK5;
                                        iC = 0;
                                        if (zF) {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        } else {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        }
                                    } else {
                                        solverVariable3 = solverVariableK5;
                                        iC = 0;
                                        if (zF) {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        } else {
                                            solverVariable4 = solverVariable3;
                                            solverVariableK3 = solverVariableK3;
                                            z21 = z21;
                                            i31 = 5;
                                        }
                                    }
                                } else if (!zF) {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                } else {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                }
                                if (z11) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            c4 = 2;
                            i22 = 0;
                            i23 = 8;
                        }
                        if (i46 >= c4) {
                        }
                    }
                    if (z14) {
                        cVar.e(solverVariableK3, solverVariableK2, 0, 3);
                        if (i12 > 0) {
                            cVar.f(solverVariableK3, solverVariableK2, i12, i19);
                        }
                        if (i13 < Integer.MAX_VALUE) {
                            cVar.g(solverVariableK3, solverVariableK2, i13, i19);
                        }
                    } else {
                        cVar.e(solverVariableK3, solverVariableK2, iMin, i19);
                    }
                    z21 = z13;
                    i21 = i43;
                    if (z19) {
                        i22 = 0;
                        i23 = 8;
                        c4 = 2;
                    } else {
                        if (z16) {
                            if (zF) {
                                if (!zF) {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                } else {
                                    solverVariable3 = solverVariableK5;
                                    iC = 0;
                                    if (zF) {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    } else {
                                        solverVariable4 = solverVariable3;
                                        solverVariableK3 = solverVariableK3;
                                        z21 = z21;
                                        i31 = 5;
                                    }
                                }
                            } else if (!zF) {
                                solverVariable3 = solverVariableK5;
                                iC = 0;
                                if (zF) {
                                    solverVariable4 = solverVariable3;
                                    solverVariableK3 = solverVariableK3;
                                    z21 = z21;
                                    i31 = 5;
                                } else {
                                    solverVariable4 = solverVariable3;
                                    solverVariableK3 = solverVariableK3;
                                    z21 = z21;
                                    i31 = 5;
                                }
                            } else {
                                solverVariable3 = solverVariableK5;
                                iC = 0;
                                if (zF) {
                                    solverVariable4 = solverVariable3;
                                    solverVariableK3 = solverVariableK3;
                                    z21 = z21;
                                    i31 = 5;
                                } else {
                                    solverVariable4 = solverVariable3;
                                    solverVariableK3 = solverVariableK3;
                                    z21 = z21;
                                    i31 = 5;
                                }
                            }
                            if (z11) {
                                return;
                            } else {
                                return;
                            }
                        }
                        c4 = 2;
                        i22 = 0;
                        i23 = 8;
                    }
                    if (i46 >= c4) {
                    }
                }

                /* JADX WARN: Code duplicated, block: B:100:0x01b8 A[PHI: r9 r11
  0x01b8: PHI (r9v3 androidx.constraintlayout.solver.widgets.ConstraintAnchor) = 
  (r9v2 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
  (r9v5 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
 binds: [B:99:0x01b6, B:90:0x018f] A[DONT_GENERATE, DONT_INLINE]
  0x01b8: PHI (r11v6 androidx.constraintlayout.solver.widgets.ConstraintAnchor) = 
  (r11v5 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
  (r11v9 androidx.constraintlayout.solver.widgets.ConstraintAnchor)
 binds: [B:99:0x01b6, B:90:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
                public final void g(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10) {
                    ConstraintAnchor constraintAnchorD;
                    ConstraintAnchor constraintAnchorK;
                    ConstraintAnchor constraintAnchorK2;
                    ConstraintAnchor.Type type3;
                    ConstraintAnchor.Type type4;
                    ConstraintAnchor constraintAnchorK3;
                    boolean z10;
                    ConstraintAnchor.Type type5;
                    ConstraintAnchor.Type type6 = ConstraintAnchor.Type.CENTER;
                    if (type == type6) {
                        ConstraintAnchor.Type type7 = ConstraintAnchor.Type.LEFT;
                        if (type2 == type6) {
                            ConstraintAnchor constraintAnchorK4 = k(type7);
                            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.RIGHT;
                            ConstraintAnchor constraintAnchorK5 = k(type8);
                            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.TOP;
                            ConstraintAnchor constraintAnchorK6 = k(type9);
                            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.BOTTOM;
                            ConstraintAnchor constraintAnchorK7 = k(type10);
                            boolean z11 = true;
                            if ((constraintAnchorK4 == null || !constraintAnchorK4.f()) && (constraintAnchorK5 == null || !constraintAnchorK5.f())) {
                                g(type7, constraintWidget, type7, 0);
                                g(type8, constraintWidget, type8, 0);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if ((constraintAnchorK6 == null || !constraintAnchorK6.f()) && (constraintAnchorK7 == null || !constraintAnchorK7.f())) {
                                g(type9, constraintWidget, type9, 0);
                                g(type10, constraintWidget, type10, 0);
                            } else {
                                z11 = false;
                            }
                            if (!z10 || !z11) {
                                if (z10) {
                                    type5 = ConstraintAnchor.Type.CENTER_X;
                                } else if (!z11) {
                                    return;
                                } else {
                                    type5 = ConstraintAnchor.Type.CENTER_Y;
                                }
                                k(type5).a(constraintWidget.k(type5), 0);
                                return;
                            }
                            constraintAnchorK2 = k(type6);
                            constraintAnchorK3 = constraintWidget.k(type6);
                        } else {
                            if (type2 == type7 || type2 == ConstraintAnchor.Type.RIGHT) {
                                g(type7, constraintWidget, type2, 0);
                                g(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                            } else {
                                ConstraintAnchor.Type type11 = ConstraintAnchor.Type.TOP;
                                if (type2 != type11 && type2 != ConstraintAnchor.Type.BOTTOM) {
                                    return;
                                }
                                g(type11, constraintWidget, type2, 0);
                                g(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                            }
                            constraintAnchorK2 = k(type6);
                            constraintAnchorK3 = constraintWidget.k(type2);
                        }
                    } else {
                        ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                        if (type == type12 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
                            ConstraintAnchor constraintAnchorK8 = k(type4);
                            constraintAnchorK3 = constraintWidget.k(type2);
                            ConstraintAnchor constraintAnchorK9 = k(ConstraintAnchor.Type.RIGHT);
                            constraintAnchorK8.a(constraintAnchorK3, 0);
                            constraintAnchorK9.a(constraintAnchorK3, 0);
                            constraintAnchorK2 = k(type12);
                        } else {
                            ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                            if (type == type13 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
                                ConstraintAnchor constraintAnchorK10 = constraintWidget.k(type2);
                                k(type3).a(constraintAnchorK10, 0);
                                k(ConstraintAnchor.Type.BOTTOM).a(constraintAnchorK10, 0);
                                k(type13).a(constraintAnchorK10, 0);
                                return;
                            }
                            if (type == type12 && type2 == type12) {
                                ConstraintAnchor.Type type14 = ConstraintAnchor.Type.LEFT;
                                k(type14).a(constraintWidget.k(type14), 0);
                                ConstraintAnchor.Type type15 = ConstraintAnchor.Type.RIGHT;
                                k(type15).a(constraintWidget.k(type15), 0);
                                constraintAnchorK2 = k(type12);
                            } else {
                                if (type != type13 || type2 != type13) {
                                    ConstraintAnchor constraintAnchorK11 = k(type);
                                    ConstraintAnchor constraintAnchorK12 = constraintWidget.k(type2);
                                    if (constraintAnchorK11.g(constraintAnchorK12)) {
                                        ConstraintAnchor.Type type16 = ConstraintAnchor.Type.BASELINE;
                                        if (type == type16) {
                                            ConstraintAnchor constraintAnchorK13 = k(ConstraintAnchor.Type.TOP);
                                            ConstraintAnchor constraintAnchorK14 = k(ConstraintAnchor.Type.BOTTOM);
                                            if (constraintAnchorK13 != null) {
                                                constraintAnchorK13.h();
                                            }
                                            if (constraintAnchorK14 != null) {
                                                constraintAnchorK14.h();
                                            }
                                            i10 = 0;
                                        } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                                            ConstraintAnchor constraintAnchorK15 = k(type16);
                                            if (constraintAnchorK15 != null) {
                                                constraintAnchorK15.h();
                                            }
                                            ConstraintAnchor constraintAnchorK16 = k(type6);
                                            if (constraintAnchorK16.d != constraintAnchorK12) {
                                                constraintAnchorK16.h();
                                            }
                                            constraintAnchorD = k(type).d();
                                            constraintAnchorK = k(type13);
                                            if (constraintAnchorK.f()) {
                                                constraintAnchorD.h();
                                                constraintAnchorK.h();
                                            }
                                        } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                                            ConstraintAnchor constraintAnchorK17 = k(type6);
                                            if (constraintAnchorK17.d != constraintAnchorK12) {
                                                constraintAnchorK17.h();
                                            }
                                            constraintAnchorD = k(type).d();
                                            constraintAnchorK = k(type12);
                                            if (constraintAnchorK.f()) {
                                                constraintAnchorD.h();
                                                constraintAnchorK.h();
                                            }
                                        }
                                        constraintAnchorK11.a(constraintAnchorK12, i10);
                                        return;
                                    }
                                    return;
                                }
                                ConstraintAnchor.Type type17 = ConstraintAnchor.Type.TOP;
                                k(type17).a(constraintWidget.k(type17), 0);
                                ConstraintAnchor.Type type18 = ConstraintAnchor.Type.BOTTOM;
                                k(type18).a(constraintWidget.k(type18), 0);
                                constraintAnchorK2 = k(type13);
                            }
                            constraintAnchorK3 = constraintWidget.k(type2);
                        }
                    }
                    constraintAnchorK2.a(constraintAnchorK3, 0);
                }

                public final void h(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
                    if (constraintAnchor.f3172b == this) {
                        g(constraintAnchor.f3173c, constraintAnchor2.f3172b, constraintAnchor2.f3173c, i10);
                    }
                }

                public void i(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
                    this.f3191h = constraintWidget.f3191h;
                    this.f3192i = constraintWidget.f3192i;
                    this.f3193j = constraintWidget.f3193j;
                    this.f3194k = constraintWidget.f3194k;
                    int[] iArr = constraintWidget.f3195l;
                    int i10 = iArr[0];
                    int[] iArr2 = this.f3195l;
                    iArr2[0] = i10;
                    iArr2[1] = iArr[1];
                    this.f3196m = constraintWidget.f3196m;
                    this.f3197n = constraintWidget.f3197n;
                    this.f3199p = constraintWidget.f3199p;
                    this.f3200q = constraintWidget.f3200q;
                    this.f3201r = constraintWidget.f3201r;
                    this.f3202s = constraintWidget.f3202s;
                    this.t = constraintWidget.t;
                    int[] iArr3 = constraintWidget.f3203u;
                    this.f3203u = Arrays.copyOf(iArr3, iArr3.length);
                    this.f3204v = constraintWidget.f3204v;
                    this.f3205w = constraintWidget.f3205w;
                    this.x = constraintWidget.x;
                    this.f3206y.h();
                    this.f3207z.h();
                    this.A.h();
                    this.B.h();
                    this.C.h();
                    this.D.h();
                    this.E.h();
                    this.F.h();
                    this.J = (DimensionBehaviour[]) Arrays.copyOf(this.J, 2);
                    this.K = this.K == null ? null : map.get(constraintWidget.K);
                    this.L = constraintWidget.L;
                    this.M = constraintWidget.M;
                    this.N = constraintWidget.N;
                    this.O = constraintWidget.O;
                    this.P = constraintWidget.P;
                    this.Q = constraintWidget.Q;
                    this.R = constraintWidget.R;
                    this.S = constraintWidget.S;
                    this.T = constraintWidget.T;
                    this.U = constraintWidget.U;
                    this.V = constraintWidget.V;
                    this.W = constraintWidget.W;
                    this.X = constraintWidget.X;
                    this.Y = constraintWidget.Y;
                    this.Z = constraintWidget.Z;
                    this.f3180a0 = constraintWidget.f3180a0;
                    this.f3182b0 = constraintWidget.f3182b0;
                    float[] fArr = constraintWidget.c0;
                    float f10 = fArr[0];
                    float[] fArr2 = this.c0;
                    fArr2[0] = f10;
                    fArr2[1] = fArr[1];
                    ConstraintWidget[] constraintWidgetArr = constraintWidget.f3184d0;
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[0];
                    ConstraintWidget[] constraintWidgetArr2 = this.f3184d0;
                    constraintWidgetArr2[0] = constraintWidget2;
                    constraintWidgetArr2[1] = constraintWidgetArr[1];
                    ConstraintWidget[] constraintWidgetArr3 = constraintWidget.f3186e0;
                    ConstraintWidget constraintWidget3 = constraintWidgetArr3[0];
                    ConstraintWidget[] constraintWidgetArr4 = this.f3186e0;
                    constraintWidgetArr4[0] = constraintWidget3;
                    constraintWidgetArr4[1] = constraintWidgetArr3[1];
                    ConstraintWidget constraintWidget4 = constraintWidget.f3188f0;
                    this.f3188f0 = constraintWidget4 == null ? null : map.get(constraintWidget4);
                    ConstraintWidget constraintWidget5 = constraintWidget.f3190g0;
                    this.f3190g0 = constraintWidget5 != null ? map.get(constraintWidget5) : null;
                }

                public final void j(androidx.constraintlayout.solver.c cVar) {
                    cVar.k(this.f3206y);
                    cVar.k(this.f3207z);
                    cVar.k(this.A);
                    cVar.k(this.B);
                    if (this.R > 0) {
                        cVar.k(this.C);
                    }
                }

                public ConstraintAnchor k(ConstraintAnchor.Type type) {
                    switch (a.f3209a[type.ordinal()]) {
                        case 1:
                            return this.f3206y;
                        case 2:
                            return this.f3207z;
                        case 3:
                            return this.A;
                        case 4:
                            return this.B;
                        case 5:
                            return this.C;
                        case 6:
                            return this.F;
                        case 7:
                            return this.D;
                        case 8:
                            return this.E;
                        case 9:
                            return null;
                        default:
                            throw new AssertionError(type.name());
                    }
                }

                public final DimensionBehaviour l(int i10) {
                    if (i10 == 0) {
                        return this.J[0];
                    }
                    if (i10 == 1) {
                        return this.J[1];
                    }
                    return null;
                }

                public final int m() {
                    if (this.X == 8) {
                        return 0;
                    }
                    return this.M;
                }

                public final ConstraintWidget n(int i10) {
                    ConstraintAnchor constraintAnchor;
                    ConstraintAnchor constraintAnchor2;
                    if (i10 != 0) {
                        if (i10 == 1 && (constraintAnchor2 = (constraintAnchor = this.B).d) != null && constraintAnchor2.d == constraintAnchor) {
                            return constraintAnchor2.f3172b;
                        }
                        return null;
                    }
                    ConstraintAnchor constraintAnchor3 = this.A;
                    ConstraintAnchor constraintAnchor4 = constraintAnchor3.d;
                    if (constraintAnchor4 == null || constraintAnchor4.d != constraintAnchor3) {
                        return null;
                    }
                    return constraintAnchor4.f3172b;
                }

                public final int o() {
                    if (this.X == 8) {
                        return 0;
                    }
                    return this.L;
                }

                public final int p() {
                    ConstraintWidget constraintWidget = this.K;
                    return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.P : ((d) constraintWidget).f3264n0 + this.P;
                }

                public final int q() {
                    ConstraintWidget constraintWidget = this.K;
                    return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.Q : ((d) constraintWidget).f3265o0 + this.Q;
                }

                public final void r(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
                    k(type).b(constraintWidget.k(type2), i10, i11, true);
                }

                public final boolean s(int i10) {
                    ConstraintAnchor constraintAnchor;
                    ConstraintAnchor constraintAnchor2;
                    int i11 = i10 * 2;
                    ConstraintAnchor[] constraintAnchorArr = this.G;
                    ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
                    ConstraintAnchor constraintAnchor4 = constraintAnchor3.d;
                    return (constraintAnchor4 == null || constraintAnchor4.d == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i11 + 1]).d) == null || constraintAnchor2.d != constraintAnchor) ? false : true;
                }

                public final boolean t() {
                    ConstraintAnchor constraintAnchor = this.f3206y;
                    ConstraintAnchor constraintAnchor2 = constraintAnchor.d;
                    if (constraintAnchor2 != null && constraintAnchor2.d == constraintAnchor) {
                        return true;
                    }
                    ConstraintAnchor constraintAnchor3 = this.A;
                    ConstraintAnchor constraintAnchor4 = constraintAnchor3.d;
                    return constraintAnchor4 != null && constraintAnchor4.d == constraintAnchor3;
                }

                public String toString() {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.Z != null ? alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("type: "), this.Z, " ") : "");
                    sb2.append(this.Y != null ? alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("id: "), this.Y, " ") : "");
                    sb2.append("(");
                    sb2.append(this.P);
                    sb2.append(", ");
                    sb2.append(this.Q);
                    sb2.append(") - (");
                    sb2.append(this.L);
                    sb2.append(" x ");
                    return j.j(sb2, this.M, ")");
                }

                public final boolean u() {
                    ConstraintAnchor constraintAnchor = this.f3207z;
                    ConstraintAnchor constraintAnchor2 = constraintAnchor.d;
                    if (constraintAnchor2 != null && constraintAnchor2.d == constraintAnchor) {
                        return true;
                    }
                    ConstraintAnchor constraintAnchor3 = this.B;
                    ConstraintAnchor constraintAnchor4 = constraintAnchor3.d;
                    return constraintAnchor4 != null && constraintAnchor4.d == constraintAnchor3;
                }

                public void v() {
                    this.f3206y.h();
                    this.f3207z.h();
                    this.A.h();
                    this.B.h();
                    this.C.h();
                    this.D.h();
                    this.E.h();
                    this.F.h();
                    this.K = null;
                    this.f3204v = 0.0f;
                    this.L = 0;
                    this.M = 0;
                    this.N = 0.0f;
                    this.O = -1;
                    this.P = 0;
                    this.Q = 0;
                    this.R = 0;
                    this.S = 0;
                    this.T = 0;
                    this.U = 0.5f;
                    this.V = 0.5f;
                    DimensionBehaviour[] dimensionBehaviourArr = this.J;
                    DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
                    dimensionBehaviourArr[0] = dimensionBehaviour;
                    dimensionBehaviourArr[1] = dimensionBehaviour;
                    this.W = null;
                    this.X = 0;
                    this.Z = null;
                    this.f3180a0 = 0;
                    this.f3182b0 = 0;
                    float[] fArr = this.c0;
                    fArr[0] = -1.0f;
                    fArr[1] = -1.0f;
                    this.f3191h = -1;
                    this.f3192i = -1;
                    int[] iArr = this.f3203u;
                    iArr[0] = Integer.MAX_VALUE;
                    iArr[1] = Integer.MAX_VALUE;
                    this.f3193j = 0;
                    this.f3194k = 0;
                    this.f3198o = 1.0f;
                    this.f3201r = 1.0f;
                    this.f3197n = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    this.f3200q = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    this.f3196m = 0;
                    this.f3199p = 0;
                    this.f3202s = -1;
                    this.t = 1.0f;
                    boolean[] zArr = this.f3187f;
                    zArr[0] = true;
                    zArr[1] = true;
                    boolean[] zArr2 = this.I;
                    zArr2[0] = false;
                    zArr2[1] = false;
                }

                public final void w() {
                    ConstraintWidget constraintWidget = this.K;
                    if (constraintWidget != null && (constraintWidget instanceof d)) {
                        ((d) constraintWidget).getClass();
                    }
                    ArrayList<ConstraintAnchor> arrayList = this.H;
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        arrayList.get(i10).h();
                    }
                }

                public void x(w5.g gVar) {
                    this.f3206y.i();
                    this.f3207z.i();
                    this.A.i();
                    this.B.i();
                    this.C.i();
                    this.F.i();
                    this.D.i();
                    this.E.i();
                }

                public final void y(int i10) {
                    this.M = i10;
                    int i11 = this.T;
                    if (i10 < i11) {
                        this.M = i11;
                    }
                }

                public final void z(DimensionBehaviour dimensionBehaviour) {
                    this.J[0] = dimensionBehaviour;
                }
            }
