package com.my.target;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: loaded from: classes2.dex */
public final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Integer f9297a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f9298b;

    public static boolean a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if ("debug_phone".equals(Settings.Secure.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused) {
            c9.b("LoggingUtils: case 0 failure");
        }
        try {
            if ("debug_phone".equals(Settings.System.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused2) {
            c9.b("LoggingUtils: case 1 failure");
        }
        try {
            return "debug_phone".equals(Settings.Global.getString(contentResolver, "device_name"));
        } catch (Throwable unused3) {
            c9.b("LoggingUtils: case 2 failure");
            return false;
        }
    }

    public static boolean b(Context context) {
        if (String.valueOf(f9297a).equals(a9.a(String.format("%s_mytarget_debug", context.getPackageName())))) {
            c9.a("LoggingUtils: debug data in SystemProperties has been found");
            return true;
        }
        c9.a("LoggingUtils: no debug data in SystemProperties");
        return false;
    }

    public static void c(Context context) {
        if (c9.f8925a || f9298b) {
            return;
        }
        f9298b = true;
        try {
            if (a(context)) {
                c9.f8925a = true;
                c9.a("LoggingUtils: debug mode is enabled by device name");
                return;
            }
            if (f9297a.equals((Integer) a9.a(context, "com.my.target.debugMode", Integer.class))) {
                c9.f8925a = true;
                c9.a("LoggingUtils: debug mode is enabled by manifest metadata");
            } else if (b(context)) {
                c9.f8925a = true;
                c9.a("LoggingUtils: debug mode is enabled by system properties");
            }
        } catch (Throwable unused) {
        }
    }
}
