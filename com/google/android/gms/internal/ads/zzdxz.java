package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdxz extends zzbtc {
    private final Context zza;
    private final zzeqv zzb;
    private final zzeqt zzc;
    private final zzdyh zzd;
    private final zzfuu zze;
    private final zzdye zzf;
    private final zzbtz zzg;

    public zzdxz(Context context, zzeqv zzeqvVar, zzeqt zzeqtVar, zzdye zzdyeVar, zzdyh zzdyhVar, zzfuu zzfuuVar, zzbtz zzbtzVar, byte[] bArr) {
        this.zza = context;
        this.zzb = zzeqvVar;
        this.zzc = zzeqtVar;
        this.zzf = zzdyeVar;
        this.zzd = zzdyhVar;
        this.zze = zzfuuVar;
        this.zzg = zzbtzVar;
    }

    private final void zzc(zzfut zzfutVar, zzbtg zzbtgVar) {
        zzfuj.zzq(zzfuj.zzm(zzfua.zzv(zzfutVar), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdxr
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzfuj.zzh(zzezw.zza((InputStream) obj));
            }
        }, zzbzn.zza), new zzdxy(this, zzbtgVar), zzbzn.zzf);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    public final zzfut zzb(zzbsv zzbsvVar, int i10) {
        zzfut zzfutVarZzh;
        String str = zzbsvVar.zza;
        int i11 = zzbsvVar.zzb;
        Bundle bundle = zzbsvVar.zzc;
        HashMap map = new HashMap();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                String string = bundle.getString(str2);
                if (string != null) {
                    map.put(str2, string);
                }
            }
        }
        final zzdyb zzdybVar = new zzdyb(str, i11, map, zzbsvVar.zzd, "", zzbsvVar.zze);
        zzeqt zzeqtVar = this.zzc;
        zzeqtVar.zza(new zzesa(zzbsvVar));
        zzequ zzequVarZzb = zzeqtVar.zzb();
        if (zzdybVar.zzf) {
            String str3 = zzbsvVar.zza;
            String str4 = (String) zzbcr.zzc.zze();
            if (TextUtils.isEmpty(str4)) {
                zzfutVarZzh = zzfuj.zzh(zzdybVar);
            } else {
                String host = Uri.parse(str3).getHost();
                if (TextUtils.isEmpty(host)) {
                    zzfutVarZzh = zzfuj.zzh(zzdybVar);
                } else {
                    Iterator it = zzfoh.zzc(zzfng.zzc(';')).zzd(str4).iterator();
                    while (it.hasNext()) {
                        if (host.endsWith((String) it.next())) {
                            zzfutVarZzh = zzfuj.zzl(zzequVarZzb.zza().zza(new JSONObject()), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzdxx
                                @Override // com.google.android.gms.internal.ads.zzfnj
                                public final Object apply(Object obj) {
                                    zzdyb zzdybVar2 = zzdybVar;
                                    zzdyh.zza(zzdybVar2.zzc, (JSONObject) obj);
                                    return zzdybVar2;
                                }
                            }, this.zze);
                        }
                    }
                    zzfutVarZzh = zzfuj.zzh(zzdybVar);
                }
            }
        } else {
            zzfutVarZzh = zzfuj.zzh(zzdybVar);
        }
        zzfda zzfdaVarZzb = zzequVarZzb.zzb();
        return zzfuj.zzm(zzfdaVarZzb.zzb(zzfcu.HTTP, zzfutVarZzh).zze(new zzdyd(this.zza, "", this.zzg, i10, null)).zza(), new zzftq() { // from class: com.google.android.gms.internal.ads.zzdxt
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) throws JSONException {
                zzdyc zzdycVar = (zzdyc) obj;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("response", zzdycVar.zza);
                    JSONObject jSONObject2 = new JSONObject();
                    for (String str5 : zzdycVar.zzb.keySet()) {
                        if (str5 != null) {
                            List<String> list = (List) zzdycVar.zzb.get(str5);
                            JSONArray jSONArray = new JSONArray();
                            for (String str6 : list) {
                                if (str6 != null) {
                                    jSONArray.put(str6);
                                }
                            }
                            jSONObject2.put(str5, jSONArray);
                        }
                    }
                    jSONObject.put("headers", jSONObject2);
                    Object obj2 = zzdycVar.zzc;
                    if (obj2 != null) {
                        jSONObject.put("body", obj2);
                    }
                    jSONObject.put("latency", zzdycVar.zzd);
                    return zzfuj.zzh(new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8)));
                } catch (JSONException e4) {
                    zzbza.zzj("Error converting response to JSONObject: ".concat(String.valueOf(e4.getMessage())));
                    throw new JSONException("Parsing HTTP Response: ".concat(String.valueOf(e4.getCause())));
                }
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzbtd
    public final void zze(zzbsv zzbsvVar, zzbtg zzbtgVar) {
        zzc(zzb(zzbsvVar, Binder.getCallingUid()), zzbtgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbtd
    public final void zzf(zzbsr zzbsrVar, zzbtg zzbtgVar) {
        int callingUid = Binder.getCallingUid();
        zzeqv zzeqvVar = this.zzb;
        zzeqvVar.zza(new zzeqk(zzbsrVar, callingUid));
        final zzeqw zzeqwVarZzb = zzeqvVar.zzb();
        zzfda zzfdaVarZzb = zzeqwVarZzb.zzb();
        zzfcf zzfcfVarZza = zzfdaVarZzb.zzb(zzfcu.GMS_SIGNALS, zzfuj.zzi()).zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzdxw
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzeqwVarZzb.zza().zza(new JSONObject());
            }
        }).zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzdxv
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                x0.a("GMS AdRequest Signals: ");
                x0.a(jSONObject.toString(2));
                return jSONObject;
            }
        }).zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzdxu
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzfuj.zzh(new ByteArrayInputStream(((JSONObject) obj).toString().getBytes(StandardCharsets.UTF_8)));
            }
        }).zza();
        zzc(zzfcfVarZza, zzbtgVar);
        if (((Boolean) zzbck.zzd.zze()).booleanValue()) {
            final zzdyh zzdyhVar = this.zzd;
            zzdyhVar.getClass();
            zzfcfVarZza.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxs
                @Override // java.lang.Runnable
                public final void run() {
                    zzdyhVar.zzb();
                }
            }, this.zze);
        }
    }
}
