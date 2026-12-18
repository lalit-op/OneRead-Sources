package qa;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.ads.zzavg;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbyp;
import oa.e;
import oa.i;
import oa.n;
import oa.q;
import wa.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int APP_OPEN_AD_ORIENTATION_LANDSCAPE = 2;
    public static final int APP_OPEN_AD_ORIENTATION_PORTRAIT = 1;

    /* JADX INFO: renamed from: qa.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0181a extends oa.c<a> {
    }

    @Deprecated
    public static void load(final Context context, final String str, final e eVar, final int i10, final AbstractC0181a abstractC0181a) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null.");
        }
        if (str == null) {
            throw new NullPointerException("adUnitId cannot be null.");
        }
        if (eVar == null) {
            throw new NullPointerException("AdRequest cannot be null.");
        }
        l.d("#008 Must be called on the main UI thread.");
        zzbar.zzc(context);
        if (((Boolean) zzbci.zzd.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                zzbyp.zzb.execute(new Runnable() { // from class: qa.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        String str2 = str;
                        e eVar2 = eVar;
                        try {
                            new zzavg(context2, str2, eVar2.f15034a, i10, abstractC0181a).zza();
                        } catch (IllegalStateException e4) {
                            zzbsf.zza(context2).zzf(e4, "AppOpenAd.load");
                        }
                    }
                });
                return;
            }
        }
        new zzavg(context, str, eVar.f15034a, i10, abstractC0181a).zza();
    }

    public abstract String getAdUnitId();

    public abstract i getFullScreenContentCallback();

    public abstract n getOnPaidEventListener();

    public abstract q getResponseInfo();

    public abstract void setFullScreenContentCallback(i iVar);

    public abstract void setImmersiveMode(boolean z10);

    public abstract void setOnPaidEventListener(n nVar);

    public abstract void show(Activity activity);

    public static void load(Context context, String str, e eVar, AbstractC0181a abstractC0181a) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null.");
        }
        if (str == null) {
            throw new NullPointerException("adUnitId cannot be null.");
        }
        if (eVar != null) {
            l.d("#008 Must be called on the main UI thread.");
            zzbar.zzc(context);
            if (((Boolean) zzbci.zzd.zze()).booleanValue()) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                    zzbyp.zzb.execute(new b(context, str, eVar, abstractC0181a, 0));
                    return;
                }
            }
            new zzavg(context, str, eVar.f15034a, 3, abstractC0181a).zza();
            return;
        }
        throw new NullPointerException("AdRequest cannot be null.");
    }

    @Deprecated
    public static void load(Context context, String str, pa.a aVar, int i10, AbstractC0181a abstractC0181a) {
        if (context == null) {
            throw new NullPointerException("Context cannot be null.");
        }
        if (str == null) {
            throw new NullPointerException("adUnitId cannot be null.");
        }
        throw new NullPointerException("AdManagerAdRequest cannot be null.");
    }
}
