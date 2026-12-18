package qb;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static void a(Context context, Throwable th2) {
        try {
            com.google.android.gms.common.internal.l.h(context);
        } catch (Exception e4) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e4);
        }
    }
}
