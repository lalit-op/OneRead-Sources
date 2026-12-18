package com.google.android.gms.internal.ads;

import com.google.ads.ADRequestList;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnt {
    private final zzfdk zza;
    private final zzdpi zzb;
    private final zzeyo zzc;

    public zzcnt(zzdpi zzdpiVar, zzeyo zzeyoVar, zzfdk zzfdkVar) {
        this.zza = zzfdkVar;
        this.zzb = zzdpiVar;
        this.zzc = zzeyoVar;
    }

    private static String zzb(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return ADRequestList.ORDER_H;
        }
        if (i11 == 1) {
            return "bb";
        }
        if (i11 == 2) {
            return "cc";
        }
        if (i11 != 3) {
            return i11 != 4 ? "u" : "ac";
        }
        return "cb";
    }

    public final void zza(long j10, int i10) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
            zzfdk zzfdkVar = this.zza;
            zzfdj zzfdjVarZzb = zzfdj.zzb("ad_closed");
            zzfdjVarZzb.zzg(this.zzc.zzb.zzb);
            zzfdjVarZzb.zza("show_time", String.valueOf(j10));
            zzfdjVarZzb.zza("ad_format", "app_open_ad");
            zzfdjVarZzb.zza("acr", zzb(i10));
            zzfdkVar.zzb(zzfdjVarZzb);
            return;
        }
        zzdph zzdphVarZza = this.zzb.zza();
        zzdphVarZza.zze(this.zzc.zzb.zzb);
        zzdphVarZza.zzb("action", "ad_closed");
        zzdphVarZza.zzb("show_time", String.valueOf(j10));
        zzdphVarZza.zzb("ad_format", "app_open_ad");
        zzdphVarZza.zzb("acr", zzb(i10));
        zzdphVarZza.zzg();
    }
}
