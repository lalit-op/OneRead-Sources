package i3;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int[] f12342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int[] f12343c;
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f12344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int[] f12345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f12346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f12347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f12348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f12349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f12350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f12351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f12352m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12353a;

    public j(int i10) {
        this.f12353a = i10;
        if (i10 == 1) {
            f12345f = new int[]{2, 0, 0, 4096, 0, 48, 0, 0, 16384, 0, 0, 0, 0, 0, 0, 0, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306};
            f12346g = new int[]{304, 286331152, 572662289, 336663074, 286335249, 286331237, 286335249, 18944273};
            f12348i = "ISO-2022-CN";
            f12347h = 9;
            return;
        }
        if (i10 != 2) {
            f12342b = new int[]{286331153, 1118481, 286331153, 286327057, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 0, 0, 0, 0, 572662304, 858923554, 572662306, 572662306, 572662306, 572662322, 572662306, 572662306, 572662306, 572662306, 572662306, 35791394};
            f12343c = new int[]{286331649, 1122850};
            f12344e = "EUC-KR";
            d = 4;
            return;
        }
        f12349j = new int[]{286331153, 1118481, 286331153, 286327057, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 858989090, 1145324612, 1145324612, 1145324612, 1431655765, 1431655765, 1431655765, 1431655765, 1717986816, 1717986918, 1717986918, 1717986918, -2004318073, -2003269496, -1145324614, 16702940};
        f12350k = new int[]{-1408167679, 878082233, 286331153, 286331153, 572662306, 572662306, 290805009, 286331153, 290803985, 286331153, 293041937, 286331153, 293015825, 286331153, 295278865, 286331153, 294719761, 286331153, 298634257, 286331153, 297865489, 286331153, 287099921, 286331153, 285212689, 286331153};
        f12352m = "UTF-8";
        f12351l = 16;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int E() {
        switch (this.f12353a) {
            case 0:
                return d;
            case 1:
                return f12347h;
            default:
                return f12351l;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] F() {
        switch (this.f12353a) {
            case 0:
                return f12343c;
            case 1:
                return f12346g;
            default:
                return f12350k;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] r() {
        switch (this.f12353a) {
            case 0:
                return f12342b;
            case 1:
                return f12345f;
            default:
                return f12349j;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final String s() {
        switch (this.f12353a) {
            case 0:
                return f12344e;
            case 1:
                return f12348i;
            default:
                return f12352m;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final boolean v() {
        return false;
    }
}
