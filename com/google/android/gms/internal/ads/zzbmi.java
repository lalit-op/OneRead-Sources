package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbmi implements zzbic {
    final /* synthetic */ zzbmj zza;
    private final zzbll zzb;
    private final zzbzs zzc;

    public zzbmi(zzbmj zzbmjVar, zzbll zzbllVar, zzbzs zzbzsVar) {
        this.zza = zzbmjVar;
        this.zzb = zzbllVar;
        this.zzc = zzbzsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final void zza(String str) {
        try {
            if (str == null) {
                this.zzc.zze(new zzblu());
            } else {
                this.zzc.zze(new zzblu(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            this.zzb.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbic
    public final void zzb(JSONObject jSONObject) {
        try {
            try {
                this.zzc.zzd(this.zza.zza.zza(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e4) {
                this.zzc.zze(e4);
            }
        } finally {
            this.zzb.zzb();
        }
    }
}
