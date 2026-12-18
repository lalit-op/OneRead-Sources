package u3;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16466c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16468f;

    public final void a(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f16466c;
        float f17 = f13 + this.d;
        float f18 = (this.f16464a * f14) + f16;
        float f19 = (this.f16465b * f15) + f17;
        float radians = (float) Math.toRadians(this.f16468f);
        float radians2 = (float) Math.toRadians(this.f16467e);
        double d = radians;
        double d10 = i11 * f15;
        float fSin = (((float) ((Math.sin(d) * ((double) ((-i10) * f14))) - (Math.cos(d) * d10))) * radians2) + f18;
        float fCos = (radians2 * ((float) ((Math.cos(d) * ((double) (i10 * f14))) - (Math.sin(d) * d10)))) + f19;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }
}
