package wd;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f18537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.e f18538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18539c;
    public zb.h<Void> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f18542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zb.h<Void> f18543h;

    public a0(fd.e eVar) {
        Boolean boolValueOf;
        Object obj = new Object();
        this.f18539c = obj;
        this.d = new zb.h<>();
        this.f18540e = false;
        this.f18541f = false;
        this.f18543h = new zb.h<>();
        eVar.a();
        Context context = eVar.f11351a;
        this.f18538b = eVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f18537a = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f18541f = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        this.f18542g = boolValueOf == null ? a(context) : boolValueOf;
        synchronized (obj) {
            if (b()) {
                this.d.d(null);
                this.f18540e = true;
            }
        }
    }

    public final Boolean a(Context context) {
        Boolean boolValueOf;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e4) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e4);
        }
        if (boolValueOf == null) {
            this.f18541f = false;
            return null;
        }
        this.f18541f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolValueOf));
    }

    public final synchronized boolean b() {
        boolean zBooleanValue;
        Boolean bool = this.f18542g;
        zBooleanValue = bool != null ? bool.booleanValue() : this.f18538b.g();
        c(zBooleanValue);
        return zBooleanValue;
    }

    public final void c(boolean z10) {
        String str;
        String str2 = z10 ? "ENABLED" : "DISABLED";
        if (this.f18542g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f18541f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        String str3 = String.format("Crashlytics automatic data collection %s by %s.", str2, str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str3, null);
        }
    }
}
