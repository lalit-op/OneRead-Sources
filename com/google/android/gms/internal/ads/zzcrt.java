package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import va.q;
import wa.r2;
import wa.u;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrt {
    private final zzduo zza;
    private final zzeyx zzb;
    private final zzfda zzc;
    private final zzclq zzd;
    private final zzeem zze;
    private final zzczt zzf;
    private zzeyo zzg;
    private final zzdvt zzh;
    private final zzctt zzi;
    private final Executor zzj;
    private final zzdvf zzk;
    private final zzeay zzl;
    private final zzdwj zzm;
    private final zzdwq zzn;

    public zzcrt(zzduo zzduoVar, zzeyx zzeyxVar, zzfda zzfdaVar, zzclq zzclqVar, zzeem zzeemVar, zzczt zzcztVar, zzeyo zzeyoVar, zzdvt zzdvtVar, zzctt zzcttVar, Executor executor, zzdvf zzdvfVar, zzeay zzeayVar, zzdwj zzdwjVar, zzdwq zzdwqVar) {
        this.zza = zzduoVar;
        this.zzb = zzeyxVar;
        this.zzc = zzfdaVar;
        this.zzd = zzclqVar;
        this.zze = zzeemVar;
        this.zzf = zzcztVar;
        this.zzg = zzeyoVar;
        this.zzh = zzdvtVar;
        this.zzi = zzcttVar;
        this.zzj = executor;
        this.zzk = zzdvfVar;
        this.zzl = zzeayVar;
        this.zzm = zzdwjVar;
        this.zzn = zzdwqVar;
    }

    public final r2 zza(Throwable th2) {
        return zzezx.zzb(th2, this.zzl);
    }

    public final zzczt zzc() {
        return this.zzf;
    }

    public final /* synthetic */ zzeyo zzd(zzeyo zzeyoVar) {
        this.zzd.zza(zzeyoVar);
        return zzeyoVar;
    }

    public final zzfut zze(final zzfaq zzfaqVar) {
        zzfcf zzfcfVarZza = this.zzc.zzb(zzfcu.GET_CACHE_KEY, this.zzi.zzc()).zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzcrq
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzf(zzfaqVar, (zzbtn) obj);
            }
        }).zza();
        zzfuj.zzq(zzfcfVarZza, new zzcrr(this), this.zzj);
        return zzfcfVarZza;
    }

    public final /* synthetic */ zzfut zzf(zzfaq zzfaqVar, zzbtn zzbtnVar) {
        zzbtnVar.zzi = zzfaqVar;
        return this.zzh.zza(zzbtnVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ zzfut zzg(zzfut zzfutVar, zzfut zzfutVar2, zzfut zzfutVar3) {
        return this.zzn.zzc((zzbtn) zzfutVar.get(), (JSONObject) zzfutVar2.get(), (zzbtq) zzfutVar3.get());
    }

    public final zzfut zzh(zzbtn zzbtnVar) {
        zzfcf zzfcfVarZza = this.zzc.zzb(zzfcu.NOTIFY_CACHE_HIT, this.zzh.zzg(zzbtnVar)).zza();
        zzfuj.zzq(zzfcfVarZza, new zzcrs(this), this.zzj);
        return zzfcfVarZza;
    }

    public final zzfut zzi(zzfut zzfutVar) {
        zzfcr zzfcrVarZzf = this.zzc.zzb(zzfcu.RENDERER, zzfutVar).zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzcrp
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                zzeyo zzeyoVar = (zzeyo) obj;
                this.zza.zzd(zzeyoVar);
                return zzeyoVar;
            }
        }).zzf(this.zze);
        zzbaj zzbajVar = zzbar.zzfb;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            zzfcrVarZzf = zzfcrVarZzf.zzi(((Integer) uVar.f17802c.zzb(zzbar.zzfc)).intValue(), TimeUnit.SECONDS);
        }
        return zzfcrVarZzf.zza();
    }

    public final zzfut zzj() {
        z3 z3Var = this.zzb.zzd;
        if (z3Var.x == null && z3Var.f17841s == null) {
            return zzk(this.zzi.zzc());
        }
        zzfda zzfdaVar = this.zzc;
        return zzfck.zzc(this.zza.zza(), zzfcu.PRELOADED_LOADER, zzfdaVar).zza();
    }

    public final zzfut zzk(final zzfut zzfutVar) {
        zzfcr zzfcrVarZzf;
        zzeyo zzeyoVar = this.zzg;
        if (zzeyoVar != null) {
            zzfcrVarZzf = zzfck.zzc(zzfuj.zzh(zzeyoVar), zzfcu.SERVER_TRANSACTION, this.zzc);
        } else {
            q.B.f17165i.zzj();
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjG)).booleanValue() || ((Boolean) zzbcq.zzb.zze()).booleanValue()) {
                zzfcr zzfcrVarZzb = this.zzc.zzb(zzfcu.SERVER_TRANSACTION, zzfutVar);
                final zzdvf zzdvfVar = this.zzk;
                zzfcrVarZzf = zzfcrVarZzb.zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzcro
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        return zzdvfVar.zzb((zzbtn) obj);
                    }
                });
            } else {
                final zzdwj zzdwjVar = this.zzm;
                final zzfut zzfutVarZzm = zzfuj.zzm(zzfutVar, new zzftq() { // from class: com.google.android.gms.internal.ads.zzcrk
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        return zzdwjVar.zza((zzbtn) obj);
                    }
                }, this.zzj);
                zzfcr zzfcrVarZzb2 = this.zzc.zzb(zzfcu.BUILD_URL, zzfutVarZzm);
                final zzdvt zzdvtVar = this.zzh;
                final zzfcf zzfcfVarZza = zzfcrVarZzb2.zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzcrl
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        return zzdvtVar.zzb((JSONObject) obj);
                    }
                }).zza();
                zzfcrVarZzf = this.zzc.zza(zzfcu.SERVER_TRANSACTION, zzfutVar, zzfutVarZzm, zzfcfVarZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzcrm
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.zza.zzg(zzfutVar, zzfutVarZzm, zzfcfVarZza);
                    }
                }).zzf(new zzftq() { // from class: com.google.android.gms.internal.ads.zzcrn
                    @Override // com.google.android.gms.internal.ads.zzftq
                    public final zzfut zza(Object obj) {
                        return (zzfut) obj;
                    }
                });
            }
        }
        return zzfcrVarZzf.zza();
    }

    public final void zzl(zzeyo zzeyoVar) {
        this.zzg = zzeyoVar;
    }
}
