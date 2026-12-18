package j4;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        String str = Build.VERSION.CODENAME;
        return !"REL".equals(str) && str.compareTo("S") >= 0;
    }
}
