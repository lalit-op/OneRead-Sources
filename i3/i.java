package i3;

import androidx.appcompat.widget.wps.fc.codec.CharEncoding;

/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int[] f12330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int[] f12331c;
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f12332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int[] f12333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f12334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f12335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f12336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f12337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f12338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f12339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f12340m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12341a;

    public i(int i10) {
        this.f12341a = i10;
        if (i10 == 1) {
            f12333f = new int[]{1, 0, 0, 4096, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 38813696, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153};
            f12334g = new int[]{285213456, 572657937, 335548706, 341120533, 336872468, 36};
            f12336i = "HZ-GB-2312";
            f12335h = 6;
            return;
        }
        if (i10 != 2) {
            f12330b = new int[]{1145324612, 1430537284, 1145324612, 1145328708, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1145324612, 1431655765, 827675989, 1431655765, 1431655765, 572662309, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 0, 0, 0, 1342177280};
            f12331c = new int[]{286282563, 572657937, 286265378, 319885329, 4371};
            f12332e = "EUC-JP";
            d = 6;
            return;
        }
        f12337j = new int[]{0, 2097408, 0, 12288, 0, 3355440, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1409286144};
        f12338k = new int[]{288647014, 572657937, 303387938, 1712657749, 357927015, 1427182933, 1381717};
        f12340m = CharEncoding.UTF_16LE;
        f12339l = 6;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int E() {
        switch (this.f12341a) {
            case 0:
                return d;
            case 1:
                return f12335h;
            default:
                return f12339l;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] F() {
        switch (this.f12341a) {
            case 0:
                return f12331c;
            case 1:
                return f12334g;
            default:
                return f12338k;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] r() {
        switch (this.f12341a) {
            case 0:
                return f12330b;
            case 1:
                return f12333f;
            default:
                return f12337j;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final String s() {
        switch (this.f12341a) {
            case 0:
                return f12332e;
            case 1:
                return f12336i;
            default:
                return f12340m;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final boolean v() {
        switch (this.f12341a) {
            case 0:
            case 1:
                return false;
            default:
                return true;
        }
    }
}
