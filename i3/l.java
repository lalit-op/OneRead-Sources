package i3;

import androidx.appcompat.widget.wps.fc.codec.CharEncoding;

/* JADX INFO: loaded from: classes.dex */
public final class l extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int[] f12359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int[] f12360c;
    public static int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f12361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int[] f12362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f12363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f12364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f12365i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12366a;

    public l(int i10) {
        this.f12366a = i10;
        if (i10 != 1) {
            f12359b = new int[]{286331153, 1118481, 286331153, 286327057, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 286331153, 0, 0, 0, 0, 572662304, 858993442, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 572662306, 35791394};
            f12360c = new int[]{286331649, 1122850};
            f12361e = "GB2312";
            d = 4;
            return;
        }
        f12362f = new int[]{0, 2097408, 0, 12288, 0, 3355440, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1409286144};
        f12363g = new int[]{288626549, 572657937, 291923490, 1713792614, 393569894, 1717659269, 1140326};
        f12365i = CharEncoding.UTF_16BE;
        f12364h = 6;
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int E() {
        switch (this.f12366a) {
            case 0:
                return d;
            default:
                return f12364h;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] F() {
        switch (this.f12366a) {
            case 0:
                return f12360c;
            default:
                return f12363g;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final int[] r() {
        switch (this.f12366a) {
            case 0:
                return f12359b;
            default:
                return f12362f;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final String s() {
        switch (this.f12366a) {
            case 0:
                return f12361e;
            default:
                return f12365i;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.b
    public final boolean v() {
        switch (this.f12366a) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
