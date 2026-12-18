package fa;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11288c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11289e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f11295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f11296l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f11299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f11300p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f11302r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11290f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11291g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11292h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11293i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11294j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11297m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11298n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11301q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f11303s = Float.MAX_VALUE;

    public final void a(f fVar) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (fVar != null) {
            if (!this.f11288c && fVar.f11288c) {
                this.f11287b = fVar.f11287b;
                this.f11288c = true;
            }
            if (this.f11292h == -1) {
                this.f11292h = fVar.f11292h;
            }
            if (this.f11293i == -1) {
                this.f11293i = fVar.f11293i;
            }
            if (this.f11286a == null && (str = fVar.f11286a) != null) {
                this.f11286a = str;
            }
            if (this.f11290f == -1) {
                this.f11290f = fVar.f11290f;
            }
            if (this.f11291g == -1) {
                this.f11291g = fVar.f11291g;
            }
            if (this.f11298n == -1) {
                this.f11298n = fVar.f11298n;
            }
            if (this.f11299o == null && (alignment2 = fVar.f11299o) != null) {
                this.f11299o = alignment2;
            }
            if (this.f11300p == null && (alignment = fVar.f11300p) != null) {
                this.f11300p = alignment;
            }
            if (this.f11301q == -1) {
                this.f11301q = fVar.f11301q;
            }
            if (this.f11294j == -1) {
                this.f11294j = fVar.f11294j;
                this.f11295k = fVar.f11295k;
            }
            if (this.f11302r == null) {
                this.f11302r = fVar.f11302r;
            }
            if (this.f11303s == Float.MAX_VALUE) {
                this.f11303s = fVar.f11303s;
            }
            if (!this.f11289e && fVar.f11289e) {
                this.d = fVar.d;
                this.f11289e = true;
            }
            if (this.f11297m != -1 || (i10 = fVar.f11297m) == -1) {
                return;
            }
            this.f11297m = i10;
        }
    }
}
