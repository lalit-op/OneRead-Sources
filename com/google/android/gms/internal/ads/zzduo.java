package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.ads.nonagon.signalgeneration.s;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.s0;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzduo {
    private final zzcgd zza;
    private final Context zzb;
    private final zzbzg zzc;
    private final zzeyx zzd;
    private final Executor zze;
    private final String zzf;
    private final zzfen zzg;
    private final zzezj zzh;
    private final zzdpd zzi;

    public zzduo(zzcgd zzcgdVar, Context context, zzbzg zzbzgVar, zzeyx zzeyxVar, Executor executor, String str, zzfen zzfenVar, zzdpd zzdpdVar) {
        this.zza = zzcgdVar;
        this.zzb = context;
        this.zzc = zzbzgVar;
        this.zzd = zzeyxVar;
        this.zze = executor;
        this.zzf = str;
        this.zzg = zzfenVar;
        this.zzh = zzcgdVar.zzv();
        this.zzi = zzdpdVar;
    }

    private final zzfut zzc(final String str, final String str2) {
        zzfec zzfecVarZza = zzfeb.zza(this.zzb, 11);
        zzfecVarZza.zzh();
        zzbmf zzbmfVarZza = q.B.f17172p.zza(this.zzb, this.zzc, this.zza.zzy());
        zzblz zzblzVar = zzbmc.zza;
        final zzblv zzblvVarZza = zzbmfVarZza.zza("google.afma.response.normalize", zzblzVar, zzblzVar);
        zzfut zzfutVarZzm = zzfuj.zzm(zzfuj.zzm(zzfuj.zzm(zzfuj.zzh(""), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdul
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) throws JSONException {
                String str3 = str;
                String str4 = str2;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put("response", jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return zzfuj.zzh(jSONObject);
                } catch (JSONException e4) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e4.getCause())));
                }
            }
        }, this.zze), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdum
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzblvVarZza.zzb((JSONObject) obj);
            }
        }, this.zze), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdun
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzb((JSONObject) obj);
            }
        }, this.zze);
        zzfem.zza(zzfutVarZzm, this.zzg, zzfecVarZza);
        return zzfutVarZzm;
    }

    private final String zzd(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzf));
            }
            return jSONObject.toString();
        } catch (JSONException e4) {
            zzbza.zzj("Failed to update the ad types for rendering. ".concat(e4.toString()));
            return str;
        }
    }

    private static final String zze(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    public final zzfut zza() {
        String string;
        String str;
        Boolean bool;
        String strZzb = this.zzd.zzd.x;
        if (!TextUtils.isEmpty(strZzb)) {
            zzbaj zzbajVar = zzbar.zzgz;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                String strZze = zze(strZzb);
                zzbaj zzbajVar2 = zzbar.zzgL;
                if (((Boolean) uVar.f17802c.zzb(zzbajVar2)).booleanValue() && strZze.isEmpty()) {
                    int iLastIndexOf = strZzb.lastIndexOf("&request_id=");
                    strZze = iLastIndexOf != -1 ? strZzb.substring(iLastIndexOf + 12) : "";
                }
                if (TextUtils.isEmpty(strZze)) {
                    return zzfuj.zzg(new zzeek(15, "Invalid ad string."));
                }
                s sVarZzm = this.zza.zzm();
                zzdpd zzdpdVar = this.zzi;
                synchronized (sVarZzm) {
                    Pair pair = (Pair) sVarZzm.f7188e.get(strZze);
                    zzdpdVar.zza().put("rid", strZze);
                    string = null;
                    if (pair != null) {
                        str = (String) pair.second;
                        sVarZzm.f7188e.remove(strZze);
                        zzdpdVar.zza().put("mhit", "true");
                    } else {
                        zzdpdVar.zza().put("mhit", "false");
                        str = null;
                    }
                }
                if (((Boolean) uVar.f17802c.zzb(zzbajVar2)).booleanValue()) {
                    zzdpd zzdpdVar2 = this.zzi;
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            bool = new JSONObject(str).optString("is_gbid").equals("true") ? Boolean.TRUE : Boolean.FALSE;
                        } catch (JSONException unused) {
                        }
                        if (bool.booleanValue()) {
                            int iLastIndexOf2 = strZzb.lastIndexOf("&");
                            String strSubstring = iLastIndexOf2 != -1 ? strZzb.substring(0, iLastIndexOf2) : null;
                            if (!TextUtils.isEmpty(strSubstring)) {
                                try {
                                    byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                    byte[] bytes = strZze.getBytes("UTF-8");
                                    try {
                                        string = new JSONObject(str).getString("arek");
                                    } catch (JSONException e4) {
                                        x0.a("Failed to get key from QueryJSONMap".concat(e4.toString()));
                                        q.B.f17163g.zzu(e4, "CryptoUtils.getKeyFromQueryJsonMap");
                                    }
                                    strZzb = zzezj.zzb(bArrDecode, bytes, string, zzdpdVar2);
                                } catch (UnsupportedEncodingException e10) {
                                    x0.a("Failed to decode the adResponse. ".concat(e10.toString()));
                                    q.B.f17163g.zzu(e10, "PreloadedLoader.decryptAdResponseIfNecessary");
                                }
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    return zzc(strZzb, zzd(str));
                }
            }
        }
        s0 s0Var = this.zzd.zzd.f17841s;
        if (s0Var != null) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzgx)).booleanValue()) {
                String strZze2 = zze(s0Var.f17776a);
                String strZze3 = zze(s0Var.f17777b);
                if (TextUtils.isEmpty(strZze3) || !strZze2.equals(strZze3)) {
                    this.zzi.zza().put("ridmm", "true");
                } else {
                    this.zza.zzm().b(strZze2);
                    this.zzi.zza().put("rid", strZze2);
                }
            }
            return zzc(s0Var.f17776a, zzd(s0Var.f17777b));
        }
        return zzfuj.zzg(new zzeek(14, "Mismatch request IDs."));
    }

    public final /* synthetic */ zzfut zzb(JSONObject jSONObject) {
        return zzfuj.zzh(new zzeyo(new zzeyl(this.zzd), zzeyn.zza(new StringReader(jSONObject.toString()))));
    }
}
