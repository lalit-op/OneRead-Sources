package com.drojian.pdfscanner.baselib.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5680b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile d f5681c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f5682a;

    public static final class a {
        public final d a(Context context) {
            f.f(context, "context");
            d dVar = d.f5681c;
            if (dVar == null) {
                synchronized (this) {
                    dVar = d.f5681c;
                    if (dVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, "context.applicationContext");
                        dVar = new d(applicationContext);
                        d.f5681c = dVar;
                    }
                }
            }
            return dVar;
        }
    }

    public d(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("m_ps", 0);
        f.e(sharedPreferences, "context.getSharedPreferences(PREF_FILE_NAME, Context.MODE_PRIVATE)");
        this.f5682a = sharedPreferences;
    }

    public static void e(d dVar, String key, boolean z10) {
        f.f(key, "key");
        dVar.f5682a.edit().putBoolean(key, z10).apply();
    }

    public static void g(d dVar, String key, long j10) {
        f.f(key, "key");
        dVar.f5682a.edit().putLong(key, j10).apply();
    }

    public static void h(d dVar, String key, String value) {
        f.f(key, "key");
        f.f(value, "value");
        dVar.f5682a.edit().putString(key, value).apply();
    }

    public final boolean a(String key, boolean z10) {
        f.f(key, "key");
        return this.f5682a.getBoolean(key, z10);
    }

    public final int b(int i10, String key) {
        f.f(key, "key");
        return this.f5682a.getInt(key, i10);
    }

    public final long c(long j10, String key) {
        f.f(key, "key");
        return this.f5682a.getLong(key, j10);
    }

    public final String d(String key, String defaultValue) {
        f.f(key, "key");
        f.f(defaultValue, "defaultValue");
        String string = this.f5682a.getString(key, defaultValue);
        return string == null ? "" : string;
    }

    public final void f(int i10, String key, boolean z10) {
        f.f(key, "key");
        SharedPreferences sharedPreferences = this.f5682a;
        sharedPreferences.edit().putInt(key, i10).apply();
        if (z10) {
            sharedPreferences.edit().putLong(f.j("_e", key), System.currentTimeMillis()).apply();
        }
    }
}
