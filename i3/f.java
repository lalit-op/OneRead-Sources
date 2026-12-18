package i3;

/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int[] f12298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int[] f12299c;
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f12300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int[] f12301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f12302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f12303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f12304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f12305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f12306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f12307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f12308m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12309a;

    public f(int i10) {
        this.f12309a = i10;
        if (i10 == 1) {
            f12301f = new int[]{572662306, 2236962, 572662306, 572654114, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 0, 100663296, 0, 0, 1145324592, 286331221, 286331153, 286331153, 858985233, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 53687091};
            f12302g = new int[]{338898961, 571543825, 269623842, 286330880, 1052949, 16};
            f12304i = "x-euc-tw";
            f12303h = 7;
            return;
        }
        if (i10 != 2) {
            f12298b = new int[]{286331153, 1118481, 286331153, 286327057, 286331153, 286331153, 286331153, 286331153, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 304226850, 1145324612, 1145324612, 1145324612, 1145324612, 858993460, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 858993459, 53687091};
            f12299c = new int[]{286339073, 304226833, 1};
            f12300e = "Big5";
            d = 5;
            return;
        }
        f12305j = new int[]{2, 0, 0, 4096, 196608, 64, 0, 0, 20480, 0, 0, 0, 0, 0, 0, 0, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306};
        f12306k = new int[]{285212976, 572657937, 289476898, 286593297, 8465};
        f12308m = "ISO-2022-KR";
        f12307l = 6;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int E() {
        switch (this.f12309a) {
            case 0:
                return d;
            case 1:
                return f12303h;
            default:
                return f12307l;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] F() {
        switch (this.f12309a) {
            case 0:
                return f12299c;
            case 1:
                return f12302g;
            default:
                return f12306k;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] r() {
        switch (this.f12309a) {
            case 0:
                return f12298b;
            case 1:
                return f12301f;
            default:
                return f12305j;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final String s() {
        switch (this.f12309a) {
            case 0:
                return f12300e;
            case 1:
                return f12304i;
            default:
                return f12308m;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final boolean v() {
        return false;
    }
}
