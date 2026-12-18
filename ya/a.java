package ya;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public /* synthetic */ a(int i10) {
    }

    public boolean a(Activity activity, Configuration configuration) {
        return false;
    }

    public void b(Context context) {
    }

    public boolean c(Context context) {
        return false;
    }

    public int d(Context context, TelephonyManager telephonyManager) {
        return 1001;
    }

    public int e(AudioManager audioManager) {
        return 0;
    }

    public void f(Activity activity) {
    }

    public int g(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
    }
}
