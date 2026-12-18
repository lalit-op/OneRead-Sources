package oa;

import android.content.Context;
import android.util.DisplayMetrics;
import com.google.android.gms.internal.ads.zzbyt;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f15036h = new f(320, 50, "320x50_mb");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f15037i = new f(468, 60, "468x60_as");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f15038j = new f(320, 100, "320x100_as");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f15039k = new f(728, 90, "728x90_as");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f15040l = new f(300, 250, "300x250_as");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f15041m = new f(160, 600, "160x600_as");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    public static final f f15042n = new f(-1, -2, "smart_banner");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f15043o = new f(-3, -4, "fluid");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f15044p = new f(0, 0, "invalid");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f15045q = new f(50, 50, "50x50_mb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15048c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15051g;

    static {
        new f(-3, 0, "search_v2");
    }

    public f(int i10, int i11) {
        this(i10, i11, (i10 == -1 ? "FULL" : String.valueOf(i10)) + "x" + (i11 == -2 ? "AUTO" : String.valueOf(i11)) + "_as");
    }

    public f(int i10, int i11, String str) {
        if (i10 < 0 && i10 != -1 && i10 != -3) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid width for AdSize: ", i10));
        }
        if (i11 < 0 && i11 != -2 && i11 != -4) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid height for AdSize: ", i11));
        }
        this.f15046a = i10;
        this.f15047b = i11;
        this.f15048c = str;
    }

    public final int a(Context context) {
        int i10;
        int i11 = this.f15047b;
        if (i11 == -4 || i11 == -3) {
            return -1;
        }
        if (i11 != -2) {
            zzbyt zzbytVar = wa.s.f17771f.f17772a;
            return zzbyt.zzy(context, i11);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f10 = displayMetrics.heightPixels;
        float f11 = displayMetrics.density;
        int i12 = (int) (f10 / f11);
        if (i12 <= 400) {
            i10 = 32;
        } else {
            i10 = i12 <= 720 ? 50 : 90;
        }
        return (int) (i10 * f11);
    }

    public final int b(Context context) {
        int i10 = this.f15046a;
        if (i10 == -3) {
            return -1;
        }
        if (i10 == -1) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        zzbyt zzbytVar = wa.s.f17771f.f17772a;
        return zzbyt.zzy(context, i10);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f15046a == fVar.f15046a && this.f15047b == fVar.f15047b && this.f15048c.equals(fVar.f15048c);
    }

    public final int hashCode() {
        return this.f15048c.hashCode();
    }

    public final String toString() {
        return this.f15048c;
    }
}
