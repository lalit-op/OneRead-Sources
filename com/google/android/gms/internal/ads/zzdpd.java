package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.nonagon.signalgeneration.v;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzdpd {
    private final ConcurrentHashMap zza;
    private final zzbyn zzb;
    private final zzeyx zzc;
    private final String zzd;
    private final String zze;

    public zzdpd(zzdpn zzdpnVar, zzbyn zzbynVar, zzeyx zzeyxVar, String str, String str2) {
        ConcurrentHashMap concurrentHashMapZzc = zzdpnVar.zzc();
        this.zza = concurrentHashMapZzc;
        this.zzb = zzbynVar;
        this.zzc = zzeyxVar;
        this.zzd = str;
        this.zze = str2;
        zzbaj zzbajVar = zzbar.zzgC;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            int iD = v.d(zzeyxVar);
            int i10 = iD - 1;
            if (i10 == 0) {
                concurrentHashMapZzc.put("scar", "false");
                return;
            }
            concurrentHashMapZzc.put("se", i10 != 1 ? i10 != 2 ? i10 != 3 ? "r_both" : "r_adstring" : "r_adinfo" : "query_g");
            concurrentHashMapZzc.put("scar", "true");
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzhb)).booleanValue()) {
                concurrentHashMapZzc.put("ad_format", str2);
            }
            if (iD == 2) {
                concurrentHashMapZzc.put("rid", str);
            }
            zzd("ragent", zzeyxVar.zzd.f17838p);
            zzd("rtype", v.a(v.b(zzeyxVar.zzd)));
        }
    }

    private final void zzd(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.zza.put(str, str2);
    }

    public final Map zza() {
        return this.zza;
    }

    public final void zzb(zzeyo zzeyoVar) {
        ConcurrentHashMap concurrentHashMap;
        String str;
        if (zzeyoVar.zzb.zza.size() > 0) {
            switch (((zzeyc) zzeyoVar.zzb.zza.get(0)).zzb) {
                case 1:
                    concurrentHashMap = this.zza;
                    str = "banner";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 2:
                    concurrentHashMap = this.zza;
                    str = "interstitial";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 3:
                    concurrentHashMap = this.zza;
                    str = "native_express";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 4:
                    concurrentHashMap = this.zza;
                    str = "native_advanced";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 5:
                    concurrentHashMap = this.zza;
                    str = "rewarded";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 6:
                    this.zza.put("ad_format", "app_open_ad");
                    this.zza.put("as", true != this.zzb.zzj() ? "0" : "1");
                    break;
                default:
                    concurrentHashMap = this.zza;
                    str = "unknown";
                    concurrentHashMap.put("ad_format", str);
                    break;
            }
        }
        zzd("gqi", zzeyoVar.zzb.zzb.zzb);
    }

    public final void zzc(Bundle bundle) {
        if (bundle.containsKey("cnt")) {
            this.zza.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            this.zza.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }
}
