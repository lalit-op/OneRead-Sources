package u3;

import v3.o;

/* JADX INFO: loaded from: classes.dex */
public final class g extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16454c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16461k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16463m;

    @Override // v3.o
    public final float a() {
        return this.f16461k ? -c(this.f16463m) : c(this.f16463m);
    }

    public final void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16;
        this.f16462l = f10;
        boolean z10 = f10 > f11;
        this.f16461k = z10;
        if (z10) {
            f12 = -f12;
            f16 = f10 - f11;
        } else {
            f16 = f11 - f10;
        }
        d(f12, f16, f14, f15, f13);
    }

    public final float c(float f10) {
        float f11;
        float f12;
        float f13 = this.d;
        if (f10 <= f13) {
            f11 = this.f16452a;
            f12 = this.f16453b;
        } else {
            int i10 = this.f16460j;
            if (i10 == 1) {
                return 0.0f;
            }
            f10 -= f13;
            f13 = this.f16455e;
            if (f10 >= f13) {
                if (i10 == 2) {
                    return this.f16458h;
                }
                float f14 = f10 - f13;
                float f15 = this.f16456f;
                if (f14 >= f15) {
                    return this.f16459i;
                }
                float f16 = this.f16454c;
                return f16 - ((f14 * f16) / f15);
            }
            f11 = this.f16453b;
            f12 = this.f16454c;
        }
        return (((f12 - f11) * f10) / f13) + f11;
    }

    public final void d(float f10, float f11, float f12, float f13, float f14) {
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        this.f16452a = f10;
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f16460j = 2;
                this.f16452a = f10;
                this.f16453b = fSqrt;
                this.f16454c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.d = f17;
                this.f16455e = fSqrt / f12;
                this.f16457g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f16458h = f11;
                this.f16459i = f11;
                return;
            }
            this.f16460j = 3;
            this.f16452a = f10;
            this.f16453b = f13;
            this.f16454c = f13;
            float f18 = (f13 - f10) / f12;
            this.d = f18;
            float f19 = f13 / f12;
            this.f16456f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f16455e = ((f11 - f20) - f21) / f13;
            this.f16457g = f20;
            this.f16458h = f11 - f21;
            this.f16459i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f16460j = 1;
            this.f16452a = f10;
            this.f16453b = 0.0f;
            this.f16457g = f11;
            this.d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f16460j = 2;
            this.f16452a = f10;
            this.f16453b = f10;
            this.f16454c = 0.0f;
            this.f16457g = f22;
            this.f16458h = f11;
            this.d = f23;
            this.f16455e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f10 * f10) / 2.0f) + (f12 * f11));
        float f24 = (fSqrt2 - f10) / f12;
        this.d = f24;
        float f25 = fSqrt2 / f12;
        this.f16455e = f25;
        if (fSqrt2 < f13) {
            this.f16460j = 2;
            this.f16452a = f10;
            this.f16453b = fSqrt2;
            this.f16454c = 0.0f;
            this.d = f24;
            this.f16455e = f25;
            this.f16457g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f16458h = f11;
            return;
        }
        this.f16460j = 3;
        this.f16452a = f10;
        this.f16453b = f13;
        this.f16454c = f13;
        float f26 = (f13 - f10) / f12;
        this.d = f26;
        float f27 = f13 / f12;
        this.f16456f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f16455e = ((f11 - f28) - f29) / f13;
        this.f16457g = f28;
        this.f16458h = f11 - f29;
        this.f16459i = f11;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float f11;
        float f12 = this.d;
        if (f10 <= f12) {
            float f13 = this.f16452a;
            f11 = ((((this.f16453b - f13) * f10) * f10) / (f12 * 2.0f)) + (f13 * f10);
        } else {
            int i10 = this.f16460j;
            if (i10 == 1) {
                f11 = this.f16457g;
            } else {
                float f14 = f10 - f12;
                float f15 = this.f16455e;
                if (f14 < f15) {
                    float f16 = this.f16457g;
                    float f17 = this.f16453b;
                    f11 = ((((this.f16454c - f17) * f14) * f14) / (f15 * 2.0f)) + (f17 * f14) + f16;
                } else if (i10 == 2) {
                    f11 = this.f16458h;
                } else {
                    float f18 = f14 - f15;
                    float f19 = this.f16456f;
                    if (f18 < f19) {
                        float f20 = this.f16458h;
                        float f21 = this.f16454c * f18;
                        f11 = (f20 + f21) - ((f21 * f18) / (f19 * 2.0f));
                    } else {
                        f11 = this.f16459i;
                    }
                }
            }
        }
        this.f16463m = f10;
        return this.f16461k ? this.f16462l - f11 : this.f16462l + f11;
    }
}
