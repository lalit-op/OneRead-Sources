package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class z6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile z6 f10069b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f10070a;

    public z6(SharedPreferences sharedPreferences) {
        this.f10070a = sharedPreferences;
    }

    public static z6 a(Context context) {
        z6 z6Var = f10069b;
        if (z6Var == null) {
            synchronized (z6.class) {
                z6Var = f10069b;
                if (z6Var == null) {
                    z6Var = new z6(context.getSharedPreferences("mytarget_prefs", 0));
                    f10069b = z6Var;
                }
            }
        }
        return z6Var;
    }

    public final int a(String str) {
        try {
            return this.f10070a.getInt(str, -1);
        } catch (Throwable th2) {
            c9.c("PrefsCache exception - " + th2);
            return 0;
        }
    }

    public String a() {
        return b("asid");
    }

    public void a(int i10) {
        a("asis", i10);
    }

    @SuppressLint({"ApplySharedPref"})
    public final void a(String str, int i10) {
        try {
            SharedPreferences.Editor editorEdit = this.f10070a.edit();
            editorEdit.putInt(str, i10);
            editorEdit.commit();
        } catch (Throwable th2) {
            c9.c("PrefsCache exception - " + th2);
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public final void a(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.f10070a.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Throwable th2) {
            c9.c("PrefsCache exception - " + th2);
        }
    }

    public int b() {
        return a("asis");
    }

    public final String b(String str) {
        try {
            String string = this.f10070a.getString(str, null);
            return string != null ? string : "";
        } catch (Throwable th2) {
            c9.c("PrefsCache exception - " + th2);
            return "";
        }
    }

    public void b(int i10) {
        a("sdk_flags", i10);
    }

    public int c() {
        return a("sdk_flags");
    }

    public void c(String str) {
        a("asid", str);
    }

    public String d() {
        return b("hlimit");
    }

    public void d(String str) {
        a("hoaid", str);
    }

    public String e() {
        return b("hoaid");
    }

    public void e(String str) {
        a("hlimit", str);
    }

    public String f() {
        return b("hosts");
    }

    public void f(String str) {
        a("hosts", str);
    }

    public String g() {
        return b("instanceId");
    }

    public void g(String str) {
        a("instanceId", str);
    }
}
