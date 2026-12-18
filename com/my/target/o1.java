package com.my.target;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes2.dex */
public class o1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9544a = false;

    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !str.matches("^[0]+(-[0]+)+$");
    }

    @SuppressLint({"HardwareIds"})
    public final void a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return;
        }
        String string = Settings.Secure.getString(contentResolver, "android_id");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        addParam("android_id", string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Context context) {
        c9.a("GoogleAIdDataProvider: Send google AId");
        String id2 = null;
        try {
            id2 = AdvertisingIdClient.getAdvertisingIdInfo(context).getId();
            c9.a("GoogleAIdDataProvider: Google AId - " + id2);
            int i10 = !AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled() ? 1 : 0;
            c9.a("GoogleAIdDataProvider: Ad tracking enabled - " + (i10 ^ 1));
            addParam("advertising_id", id2);
            addParam("advertising_tracking_enabled", i10 + "");
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("GoogleAIdDataProvider: Failed to send google AId - "));
        }
        if (a(id2)) {
            return;
        }
        a(context);
    }

    @Override // com.my.target.i1
    public synchronized void collectData(Context context) {
        if (z.a()) {
            c9.a("GoogleAIdDataProvider: You must not call collectData method from main thread");
        } else {
            if (this.f9544a) {
                return;
            }
            b(context);
            this.f9544a = true;
        }
    }
}
