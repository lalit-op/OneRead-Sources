package com.my.target;

import android.app.Application;
import android.content.Context;
import com.my.tracker.MyTracker;

/* JADX INFO: loaded from: classes2.dex */
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f9431a;

    public static void a(Context context) {
        if (f9431a) {
            return;
        }
        try {
            String str = (String) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get("com.my.target.myTrackerSdkKey");
            if (str != null) {
                MyTracker.initTracker(str, (Application) context.getApplicationContext());
            } else {
                c9.a("MyTrackerUtils: myTracker SDK key is not provided");
            }
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("MyTrackerUtils: Unable to initialize myTracker - "));
        }
        f9431a = true;
    }
}
