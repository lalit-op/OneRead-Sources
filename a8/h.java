package a8;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference<SharedPreferences> f188a;

    public static SharedPreferences a(Context context) {
        WeakReference<SharedPreferences> weakReference = f188a;
        SharedPreferences sharedPreferences = weakReference != null ? weakReference.get() : null;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("rate", 0);
        f188a = new WeakReference<>(sharedPreferences2);
        return sharedPreferences2;
    }
}
