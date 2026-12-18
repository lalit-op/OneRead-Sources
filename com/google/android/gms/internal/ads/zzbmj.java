package com.google.android.gms.internal.ads;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbmj implements zzblv {
    private final zzblx zza;
    private final zzbly zzb;
    private final zzblr zzc;
    private final String zzd;

    public zzbmj(zzblr zzblrVar, String str, zzbly zzblyVar, zzblx zzblxVar) {
        this.zzc = zzblrVar;
        this.zzd = str;
        this.zzb = zzblyVar;
        this.zza = zzblxVar;
    }

    public static void zzd(zzbmj zzbmjVar, zzbll zzbllVar, zzbls zzblsVar, Object obj, zzbzs zzbzsVar) {
        try {
            h1 h1Var = q.B.f17160c;
            String string = UUID.randomUUID().toString();
            zzbho.zzo.zzc(string, new zzbmi(zzbmjVar, zzbllVar, zzbzsVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(FacebookMediationAdapter.KEY_ID, string);
            jSONObject.put("args", zzbmjVar.zzb.zzb(obj));
            zzblsVar.zzl(zzbmjVar.zzd, jSONObject);
        } catch (Exception e4) {
            try {
                zzbzsVar.zze(e4);
                zzbza.zzh("Unable to invokeJavascript", e4);
            } finally {
                zzbllVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzftq
    public final zzfut zza(Object obj) {
        return zzb(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzblv
    public final zzfut zzb(Object obj) {
        zzbzs zzbzsVar = new zzbzs();
        zzbll zzbllVarZzb = this.zzc.zzb(null);
        zzbllVarZzb.zzi(new zzbmg(this, zzbllVarZzb, obj, zzbzsVar), new zzbmh(this, zzbzsVar, zzbllVarZzb));
        return zzbzsVar;
    }
}
