package z5;

import android.content.Context;
import android.os.PowerManager;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19733a = p5.h.e("WakeLocks");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<PowerManager.WakeLock, String> f19734b = new WeakHashMap<>();

    public static PowerManager.WakeLock a(Context context, String str) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        String strD = a.a.d("WorkManager: ", str);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strD);
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = f19734b;
        synchronized (weakHashMap) {
            weakHashMap.put(wakeLockNewWakeLock, strD);
        }
        return wakeLockNewWakeLock;
    }
}
