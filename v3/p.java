package v3;

import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Comparable<p> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f16965o = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3.c f16966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16968c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap<String, ConstraintAttribute> f16975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double[] f16977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f16978n;

    public p() {
        this.f16967b = 0;
        this.f16973i = Float.NaN;
        this.f16974j = -1;
        this.f16975k = new LinkedHashMap<>();
        this.f16976l = 0;
        this.f16977m = new double[18];
        this.f16978n = new double[18];
    }

    public p(int i10, int i11, i iVar, p pVar, p pVar2) {
        float f10;
        int i12;
        this.f16967b = 0;
        this.f16973i = Float.NaN;
        this.f16974j = -1;
        this.f16975k = new LinkedHashMap<>();
        this.f16976l = 0;
        this.f16977m = new double[18];
        this.f16978n = new double[18];
        int i13 = iVar.f16888o;
        if (i13 == 1) {
            float f11 = iVar.f16824a / 100.0f;
            this.f16968c = f11;
            this.f16967b = iVar.f16881h;
            float f12 = Float.isNaN(iVar.f16882i) ? f11 : iVar.f16882i;
            float f13 = Float.isNaN(iVar.f16883j) ? f11 : iVar.f16883j;
            float f14 = pVar2.f16971g - pVar.f16971g;
            float f15 = pVar2.f16972h - pVar.f16972h;
            this.d = this.f16968c;
            f11 = Float.isNaN(iVar.f16884k) ? f11 : iVar.f16884k;
            float f16 = pVar.f16969e;
            float f17 = pVar.f16971g;
            float f18 = pVar.f16970f;
            float f19 = pVar.f16972h;
            float f20 = ((pVar2.f16971g / 2.0f) + pVar2.f16969e) - ((f17 / 2.0f) + f16);
            float f21 = ((pVar2.f16972h / 2.0f) + pVar2.f16970f) - ((f19 / 2.0f) + f18);
            float f22 = f20 * f11;
            float f23 = f14 * f12;
            float f24 = f23 / 2.0f;
            this.f16969e = (int) ((f16 + f22) - f24);
            float f25 = f11 * f21;
            float f26 = f15 * f13;
            float f27 = f26 / 2.0f;
            this.f16970f = (int) ((f18 + f25) - f27);
            this.f16971g = (int) (f17 + f23);
            this.f16972h = (int) (f19 + f26);
            float f28 = Float.isNaN(iVar.f16885l) ? 0.0f : iVar.f16885l;
            this.f16976l = 1;
            float f29 = (int) ((pVar.f16969e + f22) - f24);
            float f30 = (int) ((pVar.f16970f + f25) - f27);
            this.f16969e = f29 + ((-f21) * f28);
            this.f16970f = f30 + (f20 * f28);
            this.f16966a = u3.c.c(iVar.f16879f);
            this.f16974j = iVar.f16880g;
            return;
        }
        if (i13 == 2) {
            float f31 = iVar.f16824a / 100.0f;
            this.f16968c = f31;
            this.f16967b = iVar.f16881h;
            float f32 = Float.isNaN(iVar.f16882i) ? f31 : iVar.f16882i;
            float f33 = Float.isNaN(iVar.f16883j) ? f31 : iVar.f16883j;
            float f34 = pVar2.f16971g;
            float f35 = pVar.f16971g;
            float f36 = f34 - f35;
            float f37 = pVar2.f16972h;
            float f38 = pVar.f16972h;
            float f39 = f37 - f38;
            this.d = this.f16968c;
            float f40 = pVar.f16969e;
            float f41 = pVar.f16970f;
            float f42 = (f34 / 2.0f) + pVar2.f16969e;
            float f43 = (f37 / 2.0f) + pVar2.f16970f;
            float f44 = f36 * f32;
            this.f16969e = (int) ((((f42 - ((f35 / 2.0f) + f40)) * f31) + f40) - (f44 / 2.0f));
            float f45 = f39 * f33;
            this.f16970f = (int) ((((f43 - ((f38 / 2.0f) + f41)) * f31) + f41) - (f45 / 2.0f));
            this.f16971g = (int) (f35 + f44);
            this.f16972h = (int) (f38 + f45);
            this.f16976l = 3;
            if (!Float.isNaN(iVar.f16884k)) {
                this.f16969e = (int) (iVar.f16884k * ((int) (i10 - this.f16971g)));
            }
            if (!Float.isNaN(iVar.f16885l)) {
                this.f16970f = (int) (iVar.f16885l * ((int) (i11 - this.f16972h)));
            }
            this.f16966a = u3.c.c(iVar.f16879f);
            this.f16974j = iVar.f16880g;
            return;
        }
        float f46 = iVar.f16824a / 100.0f;
        this.f16968c = f46;
        this.f16967b = iVar.f16881h;
        float f47 = Float.isNaN(iVar.f16882i) ? f46 : iVar.f16882i;
        float f48 = Float.isNaN(iVar.f16883j) ? f46 : iVar.f16883j;
        float f49 = pVar2.f16971g;
        float f50 = pVar.f16971g;
        float f51 = f49 - f50;
        float f52 = pVar2.f16972h;
        float f53 = pVar.f16972h;
        float f54 = f52 - f53;
        this.d = this.f16968c;
        float f55 = pVar.f16969e;
        float f56 = pVar.f16970f;
        float f57 = ((f49 / 2.0f) + pVar2.f16969e) - ((f50 / 2.0f) + f55);
        float f58 = ((f52 / 2.0f) + pVar2.f16970f) - ((f53 / 2.0f) + f56);
        float f59 = f51 * f47;
        float f60 = f59 / 2.0f;
        this.f16969e = (int) (((f57 * f46) + f55) - f60);
        float f61 = (f58 * f46) + f56;
        float f62 = f54 * f48;
        float f63 = f62 / 2.0f;
        this.f16970f = (int) (f61 - f63);
        this.f16971g = (int) (f50 + f59);
        this.f16972h = (int) (f53 + f62);
        float f64 = Float.isNaN(iVar.f16884k) ? f46 : iVar.f16884k;
        float f65 = iVar.f16887n;
        f65 = Float.isNaN(f65) ? 0.0f : f65;
        f46 = Float.isNaN(iVar.f16885l) ? f46 : iVar.f16885l;
        float f66 = iVar.f16886m;
        if (Float.isNaN(f66)) {
            i12 = 2;
            f10 = 0.0f;
        } else {
            f10 = f66;
            i12 = 2;
        }
        this.f16976l = i12;
        this.f16969e = (int) (((f10 * f58) + ((f64 * f57) + pVar.f16969e)) - f60);
        this.f16970f = (int) (((f58 * f46) + ((f57 * f65) + pVar.f16970f)) - f63);
        this.f16966a = u3.c.c(iVar.f16879f);
        this.f16974j = iVar.f16880g;
    }

    public static boolean b(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public static void d(float f10, float f11, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            float f16 = (float) dArr[i10];
            double d = dArr2[i10];
            int i11 = iArr[i10];
            if (i11 == 1) {
                f13 = f16;
            } else if (i11 == 2) {
                f15 = f16;
            } else if (i11 == 3) {
                f12 = f16;
            } else if (i11 == 4) {
                f14 = f16;
            }
        }
        float f17 = f13 - ((0.0f * f12) / 2.0f);
        float f18 = f15 - ((0.0f * f14) / 2.0f);
        fArr[0] = (((f12 * 1.0f) + f17) * f10) + ((1.0f - f10) * f17) + 0.0f;
        fArr[1] = (((f14 * 1.0f) + f18) * f11) + ((1.0f - f11) * f18) + 0.0f;
    }

    public final void a(androidx.constraintlayout.widget.a.C0021a c0021a) {
        this.f16966a = u3.c.c(c0021a.f3449c.f3488c);
        androidx.constraintlayout.widget.a.c cVar = c0021a.f3449c;
        this.f16974j = cVar.d;
        this.f16973i = cVar.f3491g;
        this.f16967b = cVar.f3489e;
        float f10 = c0021a.f3448b.f3495e;
        for (String str : c0021a.f3451f.keySet()) {
            ConstraintAttribute constraintAttribute = c0021a.f3451f.get(str);
            if (constraintAttribute.f3357b != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f16975k.put(str, constraintAttribute);
            }
        }
    }

    public final void c(int[] iArr, double[] dArr, float[] fArr, int i10) {
        float f10 = this.f16969e;
        float f11 = this.f16970f;
        float f12 = this.f16971g;
        float f13 = this.f16972h;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f14 = (float) dArr[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f10 = f14;
            } else if (i12 == 2) {
                f11 = f14;
            } else if (i12 == 3) {
                f12 = f14;
            } else if (i12 == 4) {
                f13 = f14;
            }
        }
        fArr[i10] = (f12 / 2.0f) + f10 + 0.0f;
        fArr[i10 + 1] = (f13 / 2.0f) + f11 + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(p pVar) {
        return Float.compare(this.d, pVar.d);
    }
}
