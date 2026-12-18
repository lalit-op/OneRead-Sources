package qb;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f15529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f15530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f15531c;
    public static Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f15532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f15533f;

    public static boolean a(Context context) {
        if (f15531c == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z10 = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z10 = true;
            }
            f15531c = Boolean.valueOf(z10);
        }
        return f15531c.booleanValue();
    }

    @TargetApi(20)
    public static boolean b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f15529a == null) {
            f15529a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f15529a.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @TargetApi(26)
    public static boolean c(Context context) {
        if (b(context)) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (d(context)) {
                }
                return false;
            }
        } else if (d(context) || (h.a() && !h.b())) {
            return false;
        }
        return true;
    }

    @TargetApi(21)
    public static boolean d(Context context) {
        if (f15530b == null) {
            f15530b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f15530b.booleanValue();
    }
}
