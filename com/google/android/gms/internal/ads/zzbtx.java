package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbtx extends zzbty {
    private final Object zza = new Object();
    private final Context zzb;
    private SharedPreferences zzc;
    private final zzblv zzd;

    public zzbtx(Context context, zzblv zzblvVar) {
        this.zzb = context.getApplicationContext();
        this.zzd = zzblvVar;
    }

    public static JSONObject zzc(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("js", zzbzg.zza().zza);
            jSONObject.put("mf", zzbck.zza.zze());
            jSONObject.put("cl", "513548808");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", DynamiteModule.d(context, ModuleDescriptor.MODULE_ID, false));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzbty
    public final zzfut zza() {
        synchronized (this.zza) {
            if (this.zzc == null) {
                this.zzc = this.zzb.getSharedPreferences("google_ads_flags_meta", 0);
            }
        }
        long j10 = this.zzc.getLong("js_last_update", 0L);
        q.B.f17166j.getClass();
        if (System.currentTimeMillis() - j10 < ((Long) zzbck.zzb.zze()).longValue()) {
            return zzfuj.zzh(null);
        }
        return zzfuj.zzl(this.zzd.zzb(zzc(this.zzb)), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzbtw
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                this.zza.zzb((JSONObject) obj);
                return null;
            }
        }, zzbzn.zzf);
    }

    public final Void zzb(JSONObject jSONObject) {
        zzbar.zzd(this.zzb, 1, jSONObject);
        SharedPreferences.Editor editorEdit = this.zzc.edit();
        q.B.f17166j.getClass();
        editorEdit.putLong("js_last_update", System.currentTimeMillis()).apply();
        return null;
    }
}
