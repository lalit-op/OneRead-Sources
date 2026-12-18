package m6;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14372a = new b();

    public static void a() {
        f14372a.getClass();
    }

    public static void b(String str) {
        f14372a.getClass();
        HashSet hashSet = b.f14371a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        hashSet.add(str);
    }
}
