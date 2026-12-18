package eb;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.nonagon.signalgeneration.y;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbrt;
import com.google.android.gms.internal.ads.zzbyp;
import oa.e;
import wa.u;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(Context context, AdFormat adFormat, e eVar, b bVar) {
        zzbar.zzc(context);
        if (((Boolean) zzbci.zzk.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                zzbyp.zzb.execute(new y(1, context, adFormat, eVar, bVar));
                return;
            }
        }
        new zzbrt(context, adFormat, eVar.f15034a).zzb(bVar);
    }
}
