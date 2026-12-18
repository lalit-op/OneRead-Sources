package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ConstraintAnchor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintWidget f3172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f3173c;
    public ConstraintAnchor d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable f3176g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<ConstraintAnchor> f3171a = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3174e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3175f = -1;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3178a;

        static {
            int[] iArr = new int[Type.values().length];
            f3178a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3178a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3178a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3178a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3178a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3178a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3178a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3178a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3178a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f3172b = constraintWidget;
        this.f3173c = type;
    }

    public final void a(ConstraintAnchor constraintAnchor, int i10) {
        b(constraintAnchor, i10, -1, false);
    }

    public final boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            h();
            return true;
        }
        if (!z10 && !g(constraintAnchor)) {
            return false;
        }
        this.d = constraintAnchor;
        if (constraintAnchor.f3171a == null) {
            constraintAnchor.f3171a = new HashSet<>();
        }
        this.d.f3171a.add(this);
        if (i10 > 0) {
            this.f3174e = i10;
        } else {
            this.f3174e = 0;
        }
        this.f3175f = i11;
        return true;
    }

    public final int c() {
        ConstraintAnchor constraintAnchor;
        if (this.f3172b.X == 8) {
            return 0;
        }
        int i10 = this.f3175f;
        return (i10 <= -1 || (constraintAnchor = this.d) == null || constraintAnchor.f3172b.X != 8) ? this.f3174e : i10;
    }

    public final ConstraintAnchor d() {
        int[] iArr = a.f3178a;
        Type type = this.f3173c;
        int i10 = iArr[type.ordinal()];
        ConstraintWidget constraintWidget = this.f3172b;
        switch (i10) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return constraintWidget.A;
            case 3:
                return constraintWidget.f3206y;
            case 4:
                return constraintWidget.B;
            case 5:
                return constraintWidget.f3207z;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final boolean e() {
        HashSet<ConstraintAnchor> hashSet = this.f3171a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.d != null;
    }

    public final boolean g(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type type = this.f3173c;
        ConstraintWidget constraintWidget = constraintAnchor.f3172b;
        Type type2 = constraintAnchor.f3173c;
        if (type2 == type) {
            return type != Type.BASELINE || (constraintWidget.f3205w && this.f3172b.f3205w);
        }
        switch (a.f3178a[type.ordinal()]) {
            case 1:
                return (type2 == Type.BASELINE || type2 == Type.CENTER_X || type2 == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = type2 == Type.LEFT || type2 == Type.RIGHT;
                if (constraintWidget instanceof f) {
                    return z10 || type2 == Type.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = type2 == Type.TOP || type2 == Type.BOTTOM;
                if (constraintWidget instanceof f) {
                    return z11 || type2 == Type.CENTER_Y;
                }
                return z11;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final void h() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.d;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f3171a) != null) {
            hashSet.remove(this);
        }
        this.d = null;
        this.f3174e = 0;
        this.f3175f = -1;
    }

    public final void i() {
        SolverVariable solverVariable = this.f3176g;
        if (solverVariable == null) {
            this.f3176g = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable.c();
        }
    }

    public final String toString() {
        return this.f3172b.Y + ":" + this.f3173c.toString();
    }
}
