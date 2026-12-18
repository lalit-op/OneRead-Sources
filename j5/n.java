package j5;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f12821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f12822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f12823c;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f12821a = true;
        f12822b = true;
        f12823c = i10 >= 28;
    }
}
