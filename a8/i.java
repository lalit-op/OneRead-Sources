package a8;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f189b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f190a;

    public i(Context context) {
        if (this.f190a == null) {
            this.f190a = context.getSharedPreferences("user_public_name", 0);
        }
    }
}
