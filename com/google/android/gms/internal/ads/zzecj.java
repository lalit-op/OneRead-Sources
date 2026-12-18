package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.concurrent.Executor;
import va.q;
import xa.g;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecj implements zzeat {
    private final Context zza;
    private final zzddw zzb;
    private final Executor zzc;
    private final zzeyb zzd;

    public zzecj(Context context, Executor executor, zzddw zzddwVar, zzeyb zzeybVar) {
        this.zza = context;
        this.zzb = zzddwVar;
        this.zzc = executor;
        this.zzd = zzeybVar;
    }

    private static String zzd(zzeyc zzeycVar) {
        try {
            return zzeycVar.zzw.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final zzfut zza(final zzeyo zzeyoVar, final zzeyc zzeycVar) {
        String strZzd = zzd(zzeycVar);
        final Uri uri = strZzd != null ? Uri.parse(strZzd) : null;
        return zzfuj.zzm(zzfuj.zzh(null), new zzftq() { // from class: com.google.android.gms.internal.ads.zzech
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzc(uri, zzeyoVar, zzeycVar, obj);
            }
        }, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzeat
    public final boolean zzb(zzeyo zzeyoVar, zzeyc zzeycVar) {
        Context context = this.zza;
        return (context instanceof Activity) && zzbbs.zzg(context) && !TextUtils.isEmpty(zzd(zzeycVar));
    }

    public final zzfut zzc(Uri uri, zzeyo zzeyoVar, zzeyc zzeycVar, Object obj) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                intent.putExtras(bundle);
            }
            intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
            intent.putExtras(new Bundle());
            intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
            intent.setData(uri);
            g gVar = new g(intent, null);
            final zzbzs zzbzsVar = new zzbzs();
            zzdcw zzdcwVarZze = this.zzb.zze(new zzcrb(zzeyoVar, zzeycVar, null), new zzdcz(new zzdee() { // from class: com.google.android.gms.internal.ads.zzeci
                @Override // com.google.android.gms.internal.ads.zzdee
                public final void zza(boolean z10, Context context, zzcvb zzcvbVar) {
                    zzbzs zzbzsVar2 = zzbzsVar;
                    try {
                        rb.a aVar = q.B.f17159b;
                        rb.a.v0(context, (AdOverlayInfoParcel) zzbzsVar2.get(), true);
                    } catch (Exception unused) {
                    }
                }
            }, null));
            zzbzsVar.zzd(new AdOverlayInfoParcel(gVar, null, zzdcwVarZze.zza(), null, new zzbzg(0, 0, false, false, false), null, null));
            this.zzd.zza();
            return zzfuj.zzh(zzdcwVarZze.zzg());
        } catch (Throwable th2) {
            zzbza.zzh("Error in CustomTabsAdRenderer", th2);
            throw th2;
        }
    }
}
