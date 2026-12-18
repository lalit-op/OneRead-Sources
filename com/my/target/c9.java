package com.my.target;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8925a = false;

    public static void a(String str) {
        if (f8925a) {
            if (str == null) {
                str = "null";
            }
            Log.d("[myTarget]", str);
        }
    }

    public static void b(String str) {
        if (f8925a) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTarget]", str);
        }
    }

    public static void c(String str) {
        if (str == null) {
            str = "null";
        }
        Log.i("[myTarget]", str);
    }

    public static void d(String str) {
        if (f8925a) {
            if (str == null) {
                str = "null";
            }
            Log.w("[myTarget]", str);
        }
    }
}
