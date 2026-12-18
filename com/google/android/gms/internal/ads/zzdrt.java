package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wa.i4;
import wa.r2;
import wa.s;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrt implements zzcur, zzcxj, zzcwg {
    private final zzdsf zza;
    private final String zzb;
    private final String zzc;
    private int zzd = 0;
    private zzdrs zze = zzdrs.AD_REQUESTED;
    private zzcuh zzf;
    private r2 zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private boolean zzk;

    public zzdrt(zzdsf zzdsfVar, zzeyx zzeyxVar, String str) {
        this.zza = zzdsfVar;
        this.zzc = str;
        this.zzb = zzeyxVar.zzf;
    }

    private static JSONObject zzh(r2 r2Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", r2Var.f17769c);
        jSONObject.put("errorCode", r2Var.f17767a);
        jSONObject.put("errorDescription", r2Var.f17768b);
        r2 r2Var2 = r2Var.d;
        jSONObject.put("underlyingError", r2Var2 == null ? null : zzh(r2Var2));
        return jSONObject;
    }

    private final JSONObject zzi(zzcuh zzcuhVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", zzcuhVar.zzg());
        jSONObject.put("responseSecsSinceEpoch", zzcuhVar.zzc());
        jSONObject.put("responseId", zzcuhVar.zzi());
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziw)).booleanValue()) {
            String strZzd = zzcuhVar.zzd();
            if (!TextUtils.isEmpty(strZzd)) {
                zzbza.zze("Bidding data: ".concat(String.valueOf(strZzd)));
                jSONObject.put("biddingData", new JSONObject(strZzd));
            }
        }
        if (!TextUtils.isEmpty(this.zzh)) {
            jSONObject.put("adRequestUrl", this.zzh);
        }
        if (!TextUtils.isEmpty(this.zzi)) {
            jSONObject.put("postBody", this.zzi);
        }
        JSONArray jSONArray = new JSONArray();
        for (i4 i4Var : zzcuhVar.zzj()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", i4Var.f17692a);
            jSONObject2.put("latencyMillis", i4Var.f17693b);
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzix)).booleanValue()) {
                jSONObject2.put("credentials", s.f17771f.f17772a.zzi(i4Var.d));
            }
            r2 r2Var = i4Var.f17694c;
            jSONObject2.put("error", r2Var == null ? null : zzh(r2Var));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzcur
    public final void zza(r2 r2Var) {
        this.zze = zzdrs.AD_LOAD_FAILED;
        this.zzg = r2Var;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziB)).booleanValue()) {
            this.zza.zzf(this.zzb, this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzb(zzeyo zzeyoVar) {
        if (!zzeyoVar.zzb.zza.isEmpty()) {
            this.zzd = ((zzeyc) zzeyoVar.zzb.zza.get(0)).zzb;
        }
        if (!TextUtils.isEmpty(zzeyoVar.zzb.zzb.zzk)) {
            this.zzh = zzeyoVar.zzb.zzb.zzk;
        }
        if (TextUtils.isEmpty(zzeyoVar.zzb.zzb.zzl)) {
            return;
        }
        this.zzi = zzeyoVar.zzb.zzb.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzbA(zzbtn zzbtnVar) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziB)).booleanValue()) {
            return;
        }
        this.zza.zzf(this.zzb, this);
    }

    @Override // com.google.android.gms.internal.ads.zzcwg
    public final void zzbD(zzcqm zzcqmVar) {
        this.zzf = zzcqmVar.zzl();
        this.zze = zzdrs.AD_LOADED;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziB)).booleanValue()) {
            this.zza.zzf(this.zzb, this);
        }
    }

    public final String zzc() {
        return this.zzc;
    }

    public final JSONObject zzd() throws JSONException {
        JSONObject jSONObjectZzi;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.zze);
        jSONObject.put("format", zzeyc.zza(this.zzd));
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziB)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.zzj);
            if (this.zzj) {
                jSONObject.put("shown", this.zzk);
            }
        }
        zzcuh zzcuhVar = this.zzf;
        if (zzcuhVar != null) {
            jSONObjectZzi = zzi(zzcuhVar);
        } else {
            r2 r2Var = this.zzg;
            JSONObject jSONObjectZzi2 = null;
            if (r2Var != null && (iBinder = r2Var.f17770e) != null) {
                zzcuh zzcuhVar2 = (zzcuh) iBinder;
                jSONObjectZzi2 = zzi(zzcuhVar2);
                if (zzcuhVar2.zzj().isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(zzh(this.zzg));
                    jSONObjectZzi2.put("errors", jSONArray);
                }
            }
            jSONObjectZzi = jSONObjectZzi2;
        }
        jSONObject.put("responseInfo", jSONObjectZzi);
        return jSONObject;
    }

    public final void zze() {
        this.zzj = true;
    }

    public final void zzf() {
        this.zzk = true;
    }

    public final boolean zzg() {
        return this.zze != zzdrs.AD_REQUESTED;
    }
}
