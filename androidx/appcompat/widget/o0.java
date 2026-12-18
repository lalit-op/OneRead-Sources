package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2463a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2464b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2465c = Integer.MIN_VALUE;
    public int d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2466e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2467f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2468g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2469h = false;

    public final void a(int i10, int i11) {
        this.f2465c = i10;
        this.d = i11;
        this.f2469h = true;
        if (this.f2468g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f2463a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f2464b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f2463a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2464b = i11;
        }
    }
}
