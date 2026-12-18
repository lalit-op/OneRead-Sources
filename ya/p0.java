package ya;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbza;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    @Deprecated
    public static Object a(Context context, Callable callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            zzbza.zzh("Unexpected exception.", th2);
            zzbsf.zza(context).zzf(th2, "StrictModeUtil.runWithLaxStrictMode");
            return null;
        }
    }
}
