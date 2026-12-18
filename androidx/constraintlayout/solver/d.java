package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.Comparator;
import w5.g;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.constraintlayout.solver.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SolverVariable[] f3155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable[] f3156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3158i;

    public class a implements Comparator<SolverVariable> {
        @Override // java.util.Comparator
        public final int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f3116b - solverVariable2.f3116b;
        }
    }

    public class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SolverVariable f3159a;

        public b() {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f3159a.f3116b - ((SolverVariable) obj).f3116b;
        }

        public final String toString() {
            String string = "[ ";
            if (this.f3159a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbH = a.a.h(string);
                    sbH.append(this.f3159a.f3121h[i10]);
                    sbH.append(" ");
                    string = sbH.toString();
                }
            }
            StringBuilder sbK = a.a.k(string, "] ");
            sbK.append(this.f3159a);
            return sbK.toString();
        }
    }

    public d(g gVar) {
        super(gVar);
        this.f3155f = new SolverVariable[128];
        this.f3156g = new SolverVariable[128];
        this.f3157h = 0;
        this.f3158i = new b();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.c.a
    public final SolverVariable a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f3157h; i11++) {
            SolverVariable[] solverVariableArr = this.f3155f;
            SolverVariable solverVariable = solverVariableArr[i11];
            if (!zArr[solverVariable.f3116b]) {
                b bVar = this.f3158i;
                bVar.f3159a = solverVariable;
                boolean z10 = true;
                int i12 = 8;
                if (i10 == -1) {
                    while (true) {
                        if (i12 >= 0) {
                            float f10 = bVar.f3159a.f3121h[i12];
                            if (f10 <= 0.0f) {
                                if (f10 < 0.0f) {
                                    break;
                                }
                                i12--;
                            }
                        }
                        z10 = false;
                        break;
                    }
                    if (z10) {
                        i10 = i11;
                    }
                } else {
                    SolverVariable solverVariable2 = solverVariableArr[i10];
                    while (true) {
                        if (i12 >= 0) {
                            float f11 = solverVariable2.f3121h[i12];
                            float f12 = bVar.f3159a.f3121h[i12];
                            if (f12 != f11) {
                                if (f12 < f11) {
                                    break;
                                }
                                break;
                            }
                            i12--;
                        }
                        z10 = false;
                        break;
                    }
                    if (z10) {
                        i10 = i11;
                    }
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f3155f[i10];
    }

    @Override // androidx.constraintlayout.solver.b
    public final void i(androidx.constraintlayout.solver.b bVar, boolean z10) {
        boolean z11;
        SolverVariable solverVariable = bVar.f3136a;
        if (solverVariable == null) {
            return;
        }
        androidx.constraintlayout.solver.b.a aVar = bVar.d;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = aVar.b(i10);
            float fD = aVar.d(i10);
            b bVar2 = this.f3158i;
            bVar2.f3159a = solverVariableB;
            boolean z12 = solverVariableB.f3115a;
            float[] fArr = solverVariable.f3121h;
            if (z12) {
                boolean z13 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = bVar2.f3159a.f3121h;
                    float f10 = (fArr[i11] * fD) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar2.f3159a.f3121h[i11] = 0.0f;
                    } else {
                        z13 = false;
                    }
                }
                if (z13) {
                    d.this.k(bVar2.f3159a);
                }
                z11 = false;
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * fD;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar2.f3159a.f3121h[i12] = f12;
                    } else {
                        bVar2.f3159a.f3121h[i12] = 0.0f;
                    }
                }
                z11 = true;
            }
            if (z11) {
                j(solverVariableB);
            }
            this.f3137b = (bVar.f3137b * fD) + this.f3137b;
        }
        k(solverVariable);
    }

    public final void j(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f3157h + 1;
        SolverVariable[] solverVariableArr = this.f3155f;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f3155f = solverVariableArr2;
            this.f3156g = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f3155f;
        int i12 = this.f3157h;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f3157h = i13;
        if (i13 > 1 && solverVariableArr3[i13 - 1].f3116b > solverVariable.f3116b) {
            int i14 = 0;
            while (true) {
                i10 = this.f3157h;
                if (i14 >= i10) {
                    break;
                }
                this.f3156g[i14] = this.f3155f[i14];
                i14++;
            }
            Arrays.sort(this.f3156g, 0, i10, new a());
            for (int i15 = 0; i15 < this.f3157h; i15++) {
                this.f3155f[i15] = this.f3156g[i15];
            }
        }
        solverVariable.f3115a = true;
        solverVariable.a(this);
    }

    public final void k(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f3157h) {
            if (this.f3155f[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f3157h;
                    if (i10 >= i11 - 1) {
                        this.f3157h = i11 - 1;
                        solverVariable.f3115a = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f3155f;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b
    public final String toString() {
        String str = " goal -> (" + this.f3137b + ") : ";
        for (int i10 = 0; i10 < this.f3157h; i10++) {
            SolverVariable solverVariable = this.f3155f[i10];
            b bVar = this.f3158i;
            bVar.f3159a = solverVariable;
            str = str + bVar + " ";
        }
        return str;
    }
}
