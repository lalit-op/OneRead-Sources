package androidx.constraintlayout.solver;

import java.util.Arrays;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f3129c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3127a = 0;
    public int d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3130e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3131f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f3132g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3133h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3134i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3135j = false;

    public a(b bVar, g gVar) {
        this.f3128b = bVar;
        this.f3129c = gVar;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int a() {
        return this.f3127a;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable b(int i10) {
        int i11 = this.f3133h;
        for (int i12 = 0; i11 != -1 && i12 < this.f3127a; i12++) {
            if (i12 == i10) {
                return ((SolverVariable[]) this.f3129c.d)[this.f3130e[i11]];
            }
            i11 = this.f3131f[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c() {
        int i10 = this.f3133h;
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            float[] fArr = this.f3132g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f3131f[i10];
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i10 = this.f3133h;
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            SolverVariable solverVariable = ((SolverVariable[]) this.f3129c.d)[this.f3130e[i10]];
            if (solverVariable != null) {
                solverVariable.b(this.f3128b);
            }
            i10 = this.f3131f[i10];
        }
        this.f3133h = -1;
        this.f3134i = -1;
        this.f3135j = false;
        this.f3127a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(int i10) {
        int i11 = this.f3133h;
        for (int i12 = 0; i11 != -1 && i12 < this.f3127a; i12++) {
            if (i12 == i10) {
                return this.f3132g[i11];
            }
            i11 = this.f3131f[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void e(SolverVariable solverVariable, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i10 = this.f3133h;
            b bVar = this.f3128b;
            if (i10 == -1) {
                this.f3133h = 0;
                this.f3132g[0] = f10;
                this.f3130e[0] = solverVariable.f3116b;
                this.f3131f[0] = -1;
                solverVariable.f3125l++;
                solverVariable.a(bVar);
                this.f3127a++;
                if (this.f3135j) {
                    return;
                }
                int i11 = this.f3134i + 1;
                this.f3134i = i11;
                int[] iArr = this.f3130e;
                if (i11 >= iArr.length) {
                    this.f3135j = true;
                    this.f3134i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f3127a; i13++) {
                int i14 = this.f3130e[i10];
                int i15 = solverVariable.f3116b;
                if (i14 == i15) {
                    float[] fArr = this.f3132g;
                    float f11 = fArr[i10] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i10] = f11;
                    if (f11 == 0.0f) {
                        if (i10 == this.f3133h) {
                            this.f3133h = this.f3131f[i10];
                        } else {
                            int[] iArr2 = this.f3131f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.b(bVar);
                        }
                        if (this.f3135j) {
                            this.f3134i = i10;
                        }
                        solverVariable.f3125l--;
                        this.f3127a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f3131f[i10];
            }
            int length = this.f3134i;
            int i16 = length + 1;
            if (this.f3135j) {
                int[] iArr3 = this.f3130e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f3130e;
            if (length >= iArr4.length && this.f3127a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f3130e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f3130e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.d * 2;
                this.d = i18;
                this.f3135j = false;
                this.f3134i = length - 1;
                this.f3132g = Arrays.copyOf(this.f3132g, i18);
                this.f3130e = Arrays.copyOf(this.f3130e, this.d);
                this.f3131f = Arrays.copyOf(this.f3131f, this.d);
            }
            this.f3130e[length] = solverVariable.f3116b;
            this.f3132g[length] = f10;
            int[] iArr7 = this.f3131f;
            if (i12 != -1) {
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                iArr7[length] = this.f3133h;
                this.f3133h = length;
            }
            solverVariable.f3125l++;
            solverVariable.a(bVar);
            this.f3127a++;
            if (!this.f3135j) {
                this.f3134i++;
            }
            int i19 = this.f3134i;
            int[] iArr8 = this.f3130e;
            if (i19 >= iArr8.length) {
                this.f3135j = true;
                this.f3134i = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float f(SolverVariable solverVariable) {
        int i10 = this.f3133h;
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            if (this.f3130e[i10] == solverVariable.f3116b) {
                return this.f3132g[i10];
            }
            i10 = this.f3131f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean g(SolverVariable solverVariable) {
        int i10 = this.f3133h;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            if (this.f3130e[i10] == solverVariable.f3116b) {
                return true;
            }
            i10 = this.f3131f[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(b bVar, boolean z10) {
        float f10 = f(bVar.f3136a);
        j(bVar.f3136a, z10);
        b.a aVar = bVar.d;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = aVar.b(i10);
            e(solverVariableB, aVar.f(solverVariableB) * f10, z10);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void i(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            j(solverVariable, true);
            return;
        }
        int i10 = this.f3133h;
        b bVar = this.f3128b;
        if (i10 == -1) {
            this.f3133h = 0;
            this.f3132g[0] = f10;
            this.f3130e[0] = solverVariable.f3116b;
            this.f3131f[0] = -1;
            solverVariable.f3125l++;
            solverVariable.a(bVar);
            this.f3127a++;
            if (this.f3135j) {
                return;
            }
            int i11 = this.f3134i + 1;
            this.f3134i = i11;
            int[] iArr = this.f3130e;
            if (i11 >= iArr.length) {
                this.f3135j = true;
                this.f3134i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f3127a; i13++) {
            int i14 = this.f3130e[i10];
            int i15 = solverVariable.f3116b;
            if (i14 == i15) {
                this.f3132g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f3131f[i10];
        }
        int length = this.f3134i;
        int i16 = length + 1;
        if (this.f3135j) {
            int[] iArr2 = this.f3130e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f3130e;
        if (length >= iArr3.length && this.f3127a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f3130e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f3130e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.d * 2;
            this.d = i18;
            this.f3135j = false;
            this.f3134i = length - 1;
            this.f3132g = Arrays.copyOf(this.f3132g, i18);
            this.f3130e = Arrays.copyOf(this.f3130e, this.d);
            this.f3131f = Arrays.copyOf(this.f3131f, this.d);
        }
        this.f3130e[length] = solverVariable.f3116b;
        this.f3132g[length] = f10;
        int[] iArr6 = this.f3131f;
        if (i12 != -1) {
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            iArr6[length] = this.f3133h;
            this.f3133h = length;
        }
        solverVariable.f3125l++;
        solverVariable.a(bVar);
        int i19 = this.f3127a + 1;
        this.f3127a = i19;
        if (!this.f3135j) {
            this.f3134i++;
        }
        int[] iArr7 = this.f3130e;
        if (i19 >= iArr7.length) {
            this.f3135j = true;
        }
        if (this.f3134i >= iArr7.length) {
            this.f3135j = true;
            this.f3134i = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float j(SolverVariable solverVariable, boolean z10) {
        int i10 = this.f3133h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f3127a) {
            if (this.f3130e[i10] == solverVariable.f3116b) {
                if (i10 == this.f3133h) {
                    this.f3133h = this.f3131f[i10];
                } else {
                    int[] iArr = this.f3131f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.b(this.f3128b);
                }
                solverVariable.f3125l--;
                this.f3127a--;
                this.f3130e[i10] = -1;
                if (this.f3135j) {
                    this.f3134i = i10;
                }
                return this.f3132g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f3131f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void k(float f10) {
        int i10 = this.f3133h;
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            float[] fArr = this.f3132g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f3131f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f3133h;
        String string = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f3127a; i11++) {
            StringBuilder sbH = a.a.h(androidx.appcompat.widget.wps.fc.codec.a.h(string, " -> "));
            sbH.append(this.f3132g[i10]);
            sbH.append(" : ");
            StringBuilder sbH2 = a.a.h(sbH.toString());
            sbH2.append(((SolverVariable[]) this.f3129c.d)[this.f3130e[i10]]);
            string = sbH2.toString();
            i10 = this.f3131f[i10];
        }
        return string;
    }
}
