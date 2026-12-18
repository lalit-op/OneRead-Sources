package f4;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f11042k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11045c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f11048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f11049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f11050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f11051j;

    static {
        float f10;
        float f11;
        float[] fArr = a0.b.G;
        float fY = (float) ((((double) a0.b.y()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = a0.b.E;
        float f12 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f13 = fArr3[0] * f12;
        float f14 = fArr[1];
        float f15 = (fArr3[1] * f14) + f13;
        float f16 = fArr[2];
        float f17 = (fArr3[2] * f16) + f15;
        float[] fArr4 = fArr2[1];
        float f18 = (fArr4[2] * f16) + (fArr4[1] * f14) + (fArr4[0] * f12);
        float[] fArr5 = fArr2[2];
        float f19 = (f16 * fArr5[2]) + (f14 * fArr5[1]) + (f12 * fArr5[0]);
        if (1.0f >= 0.9d) {
            f10 = 0.100000046f;
            f11 = 0.59f;
        } else {
            f10 = 0.12999998f;
            f11 = 0.525f;
        }
        float f20 = f10 + f11;
        float fExp = (1.0f - (((float) Math.exp(((-fY) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f17) * fExp) + 1.0f) - fExp, (((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp};
        float f21 = 1.0f / ((5.0f * fY) + 1.0f);
        float f22 = f21 * f21 * f21 * f21;
        float f23 = 1.0f - f22;
        float fCbrt = (0.1f * f23 * f23 * ((float) Math.cbrt(((double) fY) * 5.0d))) + (f22 * fY);
        float fY2 = a0.b.y() / fArr[1];
        double d10 = fY2;
        float fSqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float fPow2 = (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f19)) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f17)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f18)) / 100.0d, 0.42d), fPow2};
        float f24 = fArr7[0];
        float f25 = fArr7[1];
        f11042k = new k(fY2, ((((400.0f * fPow2) / (fPow2 + 27.13f)) * 0.05f) + (((f24 * 400.0f) / (f24 + 27.13f)) * 2.0f) + ((f25 * 400.0f) / (f25 + 27.13f))) * fPow, fPow, fPow, f20, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public k(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f11047f = f10;
        this.f11043a = f11;
        this.f11044b = f12;
        this.f11045c = f13;
        this.d = f14;
        this.f11046e = f15;
        this.f11048g = fArr;
        this.f11049h = f16;
        this.f11050i = f17;
        this.f11051j = f18;
    }
}
