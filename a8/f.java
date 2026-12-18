package a8;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference<SharedPreferences> f183a;

    public static long[] a(Context context, String str) {
        SharedPreferences sharedPreferencesB = b(context);
        String string = sharedPreferencesB.getString("preview_page_idx", "");
        if (str == null) {
            str = string;
        } else if (!str.equals(string)) {
            sharedPreferencesB.edit().putString("preview_page_idx", str).apply();
        }
        if (TextUtils.isEmpty(str) || !str.contains(",")) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        long[] jArr = new long[3];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (i10 <= 2) {
                jArr[i10] = Long.parseLong(strArrSplit[i10]);
            }
        }
        return jArr;
    }

    public static SharedPreferences b(Context context) {
        WeakReference<SharedPreferences> weakReference = f183a;
        SharedPreferences sharedPreferences = weakReference != null ? weakReference.get() : null;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("config", 0);
        f183a = new WeakReference<>(sharedPreferences2);
        return sharedPreferences2;
    }
}
