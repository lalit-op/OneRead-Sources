package androidx.constraintlayout.solver;

import java.util.Arrays;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3161a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3162b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f3163c = new int[16];
    public int[] d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f3164e = new float[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3165f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f3166g = new int[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3167h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3168i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f3169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f3170k;

    public e(b bVar, g gVar) {
        this.f3169j = bVar;
        this.f3170k = gVar;
        clear();
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int a() {
        return this.f3167h;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable b(int i10) {
        int i11 = this.f3167h;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f3168i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return ((SolverVariable[]) this.f3170k.d)[this.d[i12]];
            }
            i12 = this.f3166g[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c() {
        int i10 = this.f3167h;
        int i11 = this.f3168i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f3164e;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f3166g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i10 = this.f3167h;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableB = b(i11);
            if (solverVariableB != null) {
                solverVariableB.b(this.f3169j);
            }
        }
        for (int i12 = 0; i12 < this.f3161a; i12++) {
            this.d[i12] = -1;
            this.f3163c[i12] = -1;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            this.f3162b[i13] = -1;
        }
        this.f3167h = 0;
        this.f3168i = -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(int i10) {
        int i11 = this.f3167h;
        int i12 = this.f3168i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f3164e[i12];
            }
            i12 = this.f3166g[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void e(SolverVariable solverVariable, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int iN = n(solverVariable);
            if (iN == -1) {
                i(solverVariable, f10);
                return;
            }
            float[] fArr = this.f3164e;
            float f11 = fArr[iN] + f10;
            fArr[iN] = f11;
            if (f11 <= -0.001f || f11 >= 0.001f) {
                return;
            }
            fArr[iN] = 0.0f;
            j(solverVariable, z10);
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float f(SolverVariable solverVariable) {
        int iN = n(solverVariable);
        if (iN != -1) {
            return this.f3164e[iN];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean g(SolverVariable solverVariable) {
        return n(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(b bVar, boolean z10) {
        float f10 = f(bVar.f3136a);
        j(bVar.f3136a, z10);
        e eVar = (e) bVar.d;
        int i10 = eVar.f3167h;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = eVar.d[i12];
            if (i13 != -1) {
                e(((SolverVariable[]) this.f3170k.d)[i13], eVar.f3164e[i12] * f10, z10);
                i11++;
            }
            i12++;
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void i(SolverVariable solverVariable, float f10) {
        if (f10 > -0.001f && f10 < 0.001f) {
            j(solverVariable, true);
            return;
        }
        int i10 = 0;
        if (this.f3167h == 0) {
            m(0, solverVariable, f10);
            l(solverVariable, 0);
            this.f3168i = 0;
            return;
        }
        int iN = n(solverVariable);
        if (iN != -1) {
            this.f3164e[iN] = f10;
            return;
        }
        int i11 = this.f3167h + 1;
        int i12 = this.f3161a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.d = Arrays.copyOf(this.d, i13);
            this.f3164e = Arrays.copyOf(this.f3164e, i13);
            this.f3165f = Arrays.copyOf(this.f3165f, i13);
            this.f3166g = Arrays.copyOf(this.f3166g, i13);
            this.f3163c = Arrays.copyOf(this.f3163c, i13);
            for (int i14 = this.f3161a; i14 < i13; i14++) {
                this.d[i14] = -1;
                this.f3163c[i14] = -1;
            }
            this.f3161a = i13;
        }
        int i15 = this.f3167h;
        int i16 = this.f3168i;
        int i17 = -1;
        for (int i18 = 0; i18 < i15; i18++) {
            int i19 = this.d[i16];
            int i20 = solverVariable.f3116b;
            if (i19 == i20) {
                this.f3164e[i16] = f10;
                return;
            }
            if (i19 < i20) {
                i17 = i16;
            }
            i16 = this.f3166g[i16];
            if (i16 == -1) {
                break;
            }
        }
        while (true) {
            if (i10 >= this.f3161a) {
                i10 = -1;
                break;
            } else if (this.d[i10] == -1) {
                break;
            } else {
                i10++;
            }
        }
        m(i10, solverVariable, f10);
        int[] iArr = this.f3165f;
        if (i17 != -1) {
            iArr[i10] = i17;
            int[] iArr2 = this.f3166g;
            iArr2[i10] = iArr2[i17];
            iArr2[i17] = i10;
        } else {
            iArr[i10] = -1;
            if (this.f3167h > 0) {
                this.f3166g[i10] = this.f3168i;
                this.f3168i = i10;
            } else {
                this.f3166g[i10] = -1;
            }
        }
        int i21 = this.f3166g[i10];
        if (i21 != -1) {
            this.f3165f[i21] = i10;
        }
        l(solverVariable, i10);
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float j(SolverVariable solverVariable, boolean z10) {
        int[] iArr;
        int i10;
        int iN = n(solverVariable);
        if (iN == -1) {
            return 0.0f;
        }
        int i11 = solverVariable.f3116b;
        int i12 = i11 % 16;
        int[] iArr2 = this.f3162b;
        int i13 = iArr2[i12];
        if (i13 != -1) {
            if (this.d[i13] == i11) {
                int[] iArr3 = this.f3163c;
                iArr2[i12] = iArr3[i13];
                iArr3[i13] = -1;
            } else {
                while (true) {
                    iArr = this.f3163c;
                    i10 = iArr[i13];
                    if (i10 == -1 || this.d[i10] == i11) {
                        break;
                    }
                    i13 = i10;
                }
                if (i10 != -1 && this.d[i10] == i11) {
                    iArr[i13] = iArr[i10];
                    iArr[i10] = -1;
                }
            }
        }
        float f10 = this.f3164e[iN];
        if (this.f3168i == iN) {
            this.f3168i = this.f3166g[iN];
        }
        this.d[iN] = -1;
        int[] iArr4 = this.f3165f;
        int i14 = iArr4[iN];
        if (i14 != -1) {
            int[] iArr5 = this.f3166g;
            iArr5[i14] = iArr5[iN];
        }
        int i15 = this.f3166g[iN];
        if (i15 != -1) {
            iArr4[i15] = iArr4[iN];
        }
        this.f3167h--;
        solverVariable.f3125l--;
        if (z10) {
            solverVariable.b(this.f3169j);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void k(float f10) {
        int i10 = this.f3167h;
        int i11 = this.f3168i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f3164e;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f3166g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public final void l(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f3116b % 16;
        int[] iArr2 = this.f3162b;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f3163c;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f3163c[i10] = -1;
    }

    public final void m(int i10, SolverVariable solverVariable, float f10) {
        this.d[i10] = solverVariable.f3116b;
        this.f3164e[i10] = f10;
        this.f3165f[i10] = -1;
        this.f3166g[i10] = -1;
        solverVariable.a(this.f3169j);
        solverVariable.f3125l++;
        this.f3167h++;
    }

    public final int n(SolverVariable solverVariable) {
        if (this.f3167h == 0) {
            return -1;
        }
        int i10 = solverVariable.f3116b;
        int i11 = this.f3162b[i10 % 16];
        if (i11 == -1) {
            return -1;
        }
        if (this.d[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f3163c[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.d[i11] != i10);
        if (i11 != -1 && this.d[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sbK;
        String strH;
        String strH2 = hashCode() + " { ";
        int i10 = this.f3167h;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableB = b(i11);
            if (solverVariableB != null) {
                String str = strH2 + solverVariableB + " = " + d(i11) + " ";
                int iN = n(solverVariableB);
                String strH3 = androidx.appcompat.widget.wps.fc.codec.a.h(str, "[p: ");
                int i12 = this.f3165f[iN];
                g gVar = this.f3170k;
                if (i12 != -1) {
                    sbK = a.a.h(strH3);
                    sbK.append(((SolverVariable[]) gVar.d)[this.d[this.f3165f[iN]]]);
                } else {
                    sbK = a.a.k(strH3, "none");
                }
                String strH4 = androidx.appcompat.widget.wps.fc.codec.a.h(sbK.toString(), ", n: ");
                if (this.f3166g[iN] != -1) {
                    StringBuilder sbH = a.a.h(strH4);
                    sbH.append(((SolverVariable[]) gVar.d)[this.d[this.f3166g[iN]]]);
                    strH = sbH.toString();
                } else {
                    strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH4, "none");
                }
                strH2 = androidx.appcompat.widget.wps.fc.codec.a.h(strH, "]");
            }
        }
        return androidx.appcompat.widget.wps.fc.codec.a.h(strH2, " }");
    }
}
