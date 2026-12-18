package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdj {
    private final HashMap zza;
    private final zzfdp zzb;

    private zzfdj() {
        HashMap map = new HashMap();
        this.zza = map;
        this.zzb = new zzfdp(q.B.f17166j);
        map.put("new_csi", "1");
    }

    public static zzfdj zzb(String str) {
        zzfdj zzfdjVar = new zzfdj();
        zzfdjVar.zza.put("action", str);
        return zzfdjVar;
    }

    public static zzfdj zzc(String str) {
        zzfdj zzfdjVar = new zzfdj();
        zzfdjVar.zza.put("request_id", str);
        return zzfdjVar;
    }

    public final zzfdj zza(String str, String str2) {
        this.zza.put(str, str2);
        return this;
    }

    public final zzfdj zzd(String str) {
        this.zzb.zzb(str);
        return this;
    }

    public final zzfdj zze(String str, String str2) {
        this.zzb.zzc(str, str2);
        return this;
    }

    public final zzfdj zzf(zzeyc zzeycVar) {
        this.zza.put("aai", zzeycVar.zzx);
        return this;
    }

    public final zzfdj zzg(zzeyf zzeyfVar) {
        if (!TextUtils.isEmpty(zzeyfVar.zzb)) {
            this.zza.put("gqi", zzeyfVar.zzb);
        }
        return this;
    }

    public final zzfdj zzh(zzeyo zzeyoVar, zzbyn zzbynVar) {
        HashMap map;
        String str;
        zzeyn zzeynVar = zzeyoVar.zzb;
        zzg(zzeynVar.zzb);
        if (!zzeynVar.zza.isEmpty()) {
            String str2 = "ad_format";
            switch (((zzeyc) zzeynVar.zza.get(0)).zzb) {
                case 1:
                    map = this.zza;
                    str = "banner";
                    map.put(str2, str);
                    break;
                case 2:
                    map = this.zza;
                    str = "interstitial";
                    map.put(str2, str);
                    break;
                case 3:
                    map = this.zza;
                    str = "native_express";
                    map.put(str2, str);
                    break;
                case 4:
                    map = this.zza;
                    str = "native_advanced";
                    map.put(str2, str);
                    break;
                case 5:
                    map = this.zza;
                    str = "rewarded";
                    map.put(str2, str);
                    break;
                case 6:
                    this.zza.put("ad_format", "app_open_ad");
                    if (zzbynVar != null) {
                        map = this.zza;
                        str = true != zzbynVar.zzj() ? "0" : "1";
                        str2 = "as";
                        map.put(str2, str);
                    }
                    break;
                default:
                    map = this.zza;
                    str = "unknown";
                    map.put(str2, str);
                    break;
            }
        }
        return this;
    }

    public final zzfdj zzi(Bundle bundle) {
        if (bundle.containsKey("cnt")) {
            this.zza.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            this.zza.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
        return this;
    }

    public final Map zzj() {
        HashMap map = new HashMap(this.zza);
        for (zzfdo zzfdoVar : this.zzb.zza()) {
            map.put(zzfdoVar.zza, zzfdoVar.zzb);
        }
        return map;
    }
}
