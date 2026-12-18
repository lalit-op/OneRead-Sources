package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.AdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import wa.r2;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfen implements Runnable {
    private final zzfep zzb;
    private String zzc;
    private String zzd;
    private zzeyn zze;
    private r2 zzf;
    private Future zzg;
    private final List zza = new ArrayList();
    private int zzh = 2;

    public zzfen(zzfep zzfepVar) {
        this.zzb = zzfepVar;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        zzg();
    }

    public final synchronized zzfen zza(zzfec zzfecVar) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            List list = this.zza;
            zzfecVar.zzi();
            list.add(zzfecVar);
            Future future = this.zzg;
            if (future != null) {
                future.cancel(false);
            }
            this.zzg = zzbzn.zzd.schedule(this, ((Integer) u.d.f17802c.zzb(zzbar.zzhZ)).intValue(), TimeUnit.MILLISECONDS);
        }
        return this;
    }

    public final synchronized zzfen zzb(String str) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue() && zzfem.zze(str)) {
            this.zzc = str;
        }
        return this;
    }

    public final synchronized zzfen zzc(r2 r2Var) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            this.zzf = r2Var;
        }
        return this;
    }

    public final synchronized zzfen zzd(ArrayList arrayList) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            if (arrayList.contains("banner") || arrayList.contains(AdFormat.BANNER.name())) {
                this.zzh = 3;
            } else if (arrayList.contains("interstitial") || arrayList.contains(AdFormat.INTERSTITIAL.name())) {
                this.zzh = 4;
            } else if (arrayList.contains("native") || arrayList.contains(AdFormat.NATIVE.name())) {
                this.zzh = 8;
            } else if (arrayList.contains("rewarded") || arrayList.contains(AdFormat.REWARDED.name())) {
                this.zzh = 5;
            } else if (arrayList.contains("app_open_ad")) {
                this.zzh = 7;
            } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(AdFormat.REWARDED_INTERSTITIAL.name())) {
                this.zzh = 6;
            }
        }
        return this;
    }

    public final synchronized zzfen zze(String str) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            this.zzd = str;
        }
        return this;
    }

    public final synchronized zzfen zzf(zzeyn zzeynVar) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            this.zze = zzeynVar;
        }
        return this;
    }

    public final synchronized void zzg() {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            Future future = this.zzg;
            if (future != null) {
                future.cancel(false);
            }
            for (zzfec zzfecVar : this.zza) {
                int i10 = this.zzh;
                if (i10 != 2) {
                    zzfecVar.zzm(i10);
                }
                if (!TextUtils.isEmpty(this.zzc)) {
                    zzfecVar.zze(this.zzc);
                }
                if (!TextUtils.isEmpty(this.zzd) && !zzfecVar.zzk()) {
                    zzfecVar.zzd(this.zzd);
                }
                zzeyn zzeynVar = this.zze;
                if (zzeynVar != null) {
                    zzfecVar.zzb(zzeynVar);
                } else {
                    r2 r2Var = this.zzf;
                    if (r2Var != null) {
                        zzfecVar.zza(r2Var);
                    }
                }
                this.zzb.zzb(zzfecVar.zzl());
            }
            this.zza.clear();
        }
    }

    public final synchronized zzfen zzh(int i10) {
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            this.zzh = i10;
        }
        return this;
    }
}
