package ya;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbyt;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public class j1 extends i1 {
    @Override // ya.a
    public final boolean a(Activity activity, Configuration configuration) {
        zzbaj zzbajVar = zzbar.zzes;
        wa.u uVar = wa.u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return false;
        }
        zzbaj zzbajVar2 = zzbar.zzeu;
        zzbap zzbapVar = uVar.f17802c;
        if (((Boolean) zzbapVar.zzb(zzbajVar2)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        zzbyt zzbytVar = wa.s.f17771f.f17772a;
        int iZzy = zzbyt.zzy(activity, configuration.screenHeightDp);
        int iZzy2 = zzbyt.zzy(activity, configuration.screenWidthDp);
        WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
        h1 h1Var = va.q.B.f17160c;
        DisplayMetrics displayMetricsD = h1.D(windowManager);
        int i10 = displayMetricsD.heightPixels;
        int i11 = displayMetricsD.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int iIntValue = ((Integer) zzbapVar.zzb(zzbar.zzeq)).intValue() * ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d));
        if (Math.abs(i10 - (iZzy + dimensionPixelSize)) <= iIntValue) {
            return !(Math.abs(i11 - iZzy2) <= iIntValue);
        }
        return true;
    }
}
