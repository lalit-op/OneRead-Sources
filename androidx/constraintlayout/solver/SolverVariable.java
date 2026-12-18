package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class SolverVariable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3115a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3118e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Type f3122i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3116b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3117c = -1;
    public int d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3119f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3120g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f3121h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f3123j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3124k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3125l = 0;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type) {
        this.f3122i = type;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f3124k;
            if (i10 >= i11) {
                b[] bVarArr = this.f3123j;
                if (i11 >= bVarArr.length) {
                    this.f3123j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f3123j;
                int i12 = this.f3124k;
                bVarArr2[i12] = bVar;
                this.f3124k = i12 + 1;
                return;
            }
            if (this.f3123j[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void b(b bVar) {
        int i10 = this.f3124k;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f3123j[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f3123j;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f3124k--;
                return;
            }
            i11++;
        }
    }

    public final void c() {
        this.f3122i = Type.UNKNOWN;
        this.d = 0;
        this.f3116b = -1;
        this.f3117c = -1;
        this.f3118e = 0.0f;
        this.f3119f = false;
        int i10 = this.f3124k;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3123j[i11] = null;
        }
        this.f3124k = 0;
        this.f3125l = 0;
        this.f3115a = false;
        Arrays.fill(this.f3121h, 0.0f);
    }

    public final void d(b bVar) {
        int i10 = this.f3124k;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f3123j[i11].i(bVar, false);
        }
        this.f3124k = 0;
    }

    public final String toString() {
        return "" + this.f3116b;
    }
}
