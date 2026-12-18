package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdhu {
    private final zzdmq zza;
    private final zzdlf zzb;
    private final zzcnq zzc;
    private final zzdgq zzd;

    public zzdhu(zzdmq zzdmqVar, zzdlf zzdlfVar, zzcnq zzcnqVar, zzdgq zzdgqVar) {
        this.zza = zzdmqVar;
        this.zzb = zzdlfVar;
        this.zzc = zzcnqVar;
        this.zzd = zzdgqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zza() {
        zzcei zzceiVarZza = this.zza.zza(e4.t(), null, null);
        ((View) zzceiVarZza).setVisibility(8);
        zzceiVarZza.zzad("/sendMessageToSdk", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdho
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzb((zzcei) obj, map);
            }
        });
        zzceiVarZza.zzad("/adMuted", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhp
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzc((zzcei) obj, map);
            }
        });
        this.zzb.zzj(new WeakReference(zzceiVarZza), "/loadHtml", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhq
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, final Map map) {
                final zzdhu zzdhuVar = this.zza;
                zzcei zzceiVar = (zzcei) obj;
                zzceiVar.zzN().zzA(new zzcft() { // from class: com.google.android.gms.internal.ads.zzdht
                    @Override // com.google.android.gms.internal.ads.zzcft
                    public final void zza(boolean z10) {
                        zzdhuVar.zzd(map, z10);
                    }
                });
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    zzceiVar.loadData(str, "text/html", "UTF-8");
                } else {
                    zzceiVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                }
            }
        });
        this.zzb.zzj(new WeakReference(zzceiVarZza), "/showOverlay", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhr
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zze((zzcei) obj, map);
            }
        });
        this.zzb.zzj(new WeakReference(zzceiVarZza), "/hideOverlay", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhs
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzf((zzcei) obj, map);
            }
        });
        return (View) zzceiVarZza;
    }

    public final /* synthetic */ void zzb(zzcei zzceiVar, Map map) {
        this.zzb.zzg("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(zzcei zzceiVar, Map map) {
        this.zzd.zzg();
    }

    public final /* synthetic */ void zzd(Map map, boolean z10) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "htmlLoaded");
        map2.put(FacebookMediationAdapter.KEY_ID, (String) map.get(FacebookMediationAdapter.KEY_ID));
        this.zzb.zzg("sendMessageToNativeJs", map2);
    }

    public final /* synthetic */ void zze(zzcei zzceiVar, Map map) {
        zzbza.zzi("Showing native ads overlay.");
        zzceiVar.zzF().setVisibility(0);
        this.zzc.zze(true);
    }

    public final /* synthetic */ void zzf(zzcei zzceiVar, Map map) {
        zzbza.zzi("Hiding native ads overlay.");
        zzceiVar.zzF().setVisibility(8);
        this.zzc.zze(false);
    }
}
