package fc;

import a.i;
import vc.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends vc.e implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11323c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11324e;

    public e(float f10, float f11, float f12) {
        this.f11322b = f10;
        this.f11321a = f11;
        if (f12 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.d = f12;
        this.f11324e = 0.0f;
    }

    @Override // vc.e
    public final void b(float f10, float f11, float f12, n nVar) {
        float f13 = this.f11323c;
        if (f13 == 0.0f) {
            nVar.d(f10, 0.0f);
            return;
        }
        float f14 = ((this.f11322b * 2.0f) + f13) / 2.0f;
        float f15 = f12 * this.f11321a;
        float f16 = f11 + this.f11324e;
        float fB = i.b(1.0f, f12, f14, this.d * f12);
        if (fB / f14 >= 1.0f) {
            nVar.d(f10, 0.0f);
            return;
        }
        float f17 = f14 + f15;
        float f18 = fB + f15;
        float fSqrt = (float) Math.sqrt((f17 * f17) - (f18 * f18));
        float f19 = f16 - fSqrt;
        float f20 = f16 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f18));
        float f21 = 90.0f - degrees;
        nVar.d(f19, 0.0f);
        float f22 = f15 * 2.0f;
        nVar.a(f19 - f15, 0.0f, f19 + f15, f22, 270.0f, degrees);
        nVar.a(f16 - f14, (-f14) - fB, f16 + f14, f14 - fB, 180.0f - f21, (f21 * 2.0f) - 180.0f);
        nVar.a(f20 - f15, 0.0f, f20 + f15, f22, 270.0f - degrees, degrees);
        nVar.d(f10, 0.0f);
    }
}
