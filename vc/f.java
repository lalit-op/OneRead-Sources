package vc;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17185a;

    public f(float f10) {
        this.f17185a = f10 - 0.001f;
    }

    @Override // vc.e
    public final void b(float f10, float f11, float f12, n nVar) {
        double d = this.f17185a;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        nVar.e(f11 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        nVar.d(f11, (float) (-((Math.sqrt(2.0d) * d) - d)));
        nVar.d(f11 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
