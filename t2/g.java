package t2;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16175c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16176e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16177f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f16178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f16179h;

    public final void a(n2.d dVar, int i10, int i11) {
        double d;
        int i12;
        double d10;
        int i13;
        this.f16173a = 0;
        this.f16174b = 0;
        this.d = 0.0f;
        this.f16175c = 0.0f;
        this.f16176e = true;
        this.f16177f = true;
        this.f16178g = i11;
        this.f16179h = i10;
        dVar.getClass();
        boolean z10 = dVar.f14675a.f14706l;
        int i14 = z10 ? 65536 : 1048576;
        int i15 = z10 ? 256 : 16384;
        if (i11 > 0) {
            int i16 = dVar.f14676b;
            int i17 = dVar.f14677c;
            int i18 = dVar.f14692s;
            while (true) {
                d10 = this.f16178g;
                if (d10 < 1.0d || (i13 = this.f16173a) > i14) {
                    break;
                }
                n2.b bVarH = (i13 < i16 || i13 > i17) ? null : dVar.h(i13);
                if (bVarH == null || !bVarH.d()) {
                    float f10 = bVarH == null ? i18 : bVarH.f14670f;
                    this.d = f10;
                    this.f16178g -= (double) f10;
                }
                this.f16173a++;
            }
            int i19 = this.f16173a;
            if (i19 != i14) {
                this.f16173a = i19 - 1;
                double dAbs = Math.abs(d10);
                this.f16178g = dAbs;
                if (dAbs < 1.0d) {
                    this.f16173a++;
                } else {
                    this.f16176e = false;
                }
            } else {
                while (true) {
                    int i20 = i19 - 1;
                    this.f16173a = i20;
                    n2.b bVarH2 = dVar.h(i20);
                    if (bVarH2 == null || !bVarH2.d()) {
                        break;
                    } else {
                        i19 = this.f16173a;
                    }
                }
            }
            this.f16178g = 0.0d;
        }
        if (i10 > 0) {
            while (true) {
                d = this.f16179h;
                if (d < 1.0d || (i12 = this.f16174b) > i15) {
                    break;
                }
                if (!dVar.l(i12)) {
                    float fE = dVar.e(this.f16174b);
                    this.f16175c = fE;
                    this.f16179h -= (double) fE;
                }
                this.f16174b++;
            }
            int i21 = this.f16174b;
            if (i21 != i15) {
                this.f16174b = i21 - 1;
                double dAbs2 = Math.abs(d);
                this.f16179h = dAbs2;
                if (dAbs2 >= 1.0d) {
                    this.f16177f = false;
                    return;
                }
                this.f16174b++;
            } else {
                this.f16174b = i21 - 1;
                while (dVar.l(this.f16174b)) {
                    this.f16174b--;
                }
            }
            this.f16179h = 0.0d;
        }
    }
}
