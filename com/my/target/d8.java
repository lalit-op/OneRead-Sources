package com.my.target;

import android.content.Context;
import com.google.ads.ADRequestList;

/* JADX INFO: loaded from: classes2.dex */
public class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f9005a;

    static {
        if (n4.a()) {
            f9005a |= 2;
        }
        if (b()) {
            f9005a |= 1;
        }
    }

    public static int a() {
        return f9005a;
    }

    public static void a(boolean z10) {
        f9005a = z10 ? f9005a | 16 : f9005a & (-17);
    }

    public static void b(Context context) {
        z.b(new defpackage.b(context, 19));
    }

    public static void b(boolean z10) {
        f9005a = z10 ? f9005a | 32 : f9005a & (-33);
    }

    public static boolean b() {
        try {
            try {
                Class.forName("com.unity3d.player.UnityPlayerActivity");
                return true;
            } catch (Throwable unused) {
                Runtime.getRuntime().loadLibrary(ADRequestList.UNITY);
                return true;
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static void c() {
        f9005a |= 8;
    }

    public static void d() {
        f9005a |= 4;
    }

    public static void e() {
        f9005a |= 64;
    }

    public static void f() {
        f9005a |= 128;
    }

    public static void g() {
        f9005a &= -3;
    }
}
