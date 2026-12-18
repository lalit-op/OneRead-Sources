package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import wa.e4;
import wa.u;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzexp implements zzeir {
    private final Context zza;
    private final Executor zzb;
    private final zzcgd zzc;
    private final zzexf zzd;
    private final zzevt zze;
    private final zzeyp zzf;
    private final zzfep zzg;

    @GuardedBy("this")
    private final zzeyv zzh;

    @GuardedBy("this")
    private zzfut zzi;

    public zzexp(Context context, Executor executor, zzcgd zzcgdVar, zzevt zzevtVar, zzexf zzexfVar, zzeyv zzeyvVar, zzeyp zzeypVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcgdVar;
        this.zze = zzevtVar;
        this.zzd = zzexfVar;
        this.zzh = zzeyvVar;
        this.zzf = zzeypVar;
        this.zzg = zzcgdVar.zzy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdly zzk(zzevr zzevrVar) {
        zzdly zzdlyVarZzh = this.zzc.zzh();
        zzctx zzctxVar = new zzctx();
        zzctxVar.zzd(this.zza);
        zzctxVar.zzh(((zzexo) zzevrVar).zza);
        zzctxVar.zzg(this.zzf);
        zzdlyVarZzh.zzd(zzctxVar.zzi());
        zzdlyVarZzh.zzc(new zzczz().zzn());
        return zzdlyVarZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zza() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zzb(z3 z3Var, String str, zzeip zzeipVar, zzeiq zzeiqVar) {
        zzfen zzfenVar;
        zzbuk zzbukVar = new zzbuk(z3Var, str);
        if (zzbukVar.zzb == null) {
            zzbza.zzg("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzexi
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi();
                }
            });
        } else {
            zzfut zzfutVar = this.zzi;
            if (zzfutVar == null || zzfutVar.isDone()) {
                if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
                    zzevt zzevtVar = this.zze;
                    if (zzevtVar.zzd() != null) {
                        zzfen zzfenVarZzh = ((zzdlz) zzevtVar.zzd()).zzh();
                        zzfenVarZzh.zzh(5);
                        zzfenVarZzh.zzb(zzbukVar.zza.f17838p);
                        zzfenVar = zzfenVarZzh;
                    } else {
                        zzfenVar = null;
                    }
                } else {
                    zzfenVar = null;
                }
                zzezr.zza(this.zza, zzbukVar.zza.f17828f);
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzif)).booleanValue() && zzbukVar.zza.f17828f) {
                    this.zzc.zzj().zzm(true);
                }
                zzeyv zzeyvVar = this.zzh;
                zzeyvVar.zzs(zzbukVar.zzb);
                zzeyvVar.zzr(new e4("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false));
                zzeyvVar.zzE(zzbukVar.zza);
                zzeyx zzeyxVarZzG = zzeyvVar.zzG();
                zzfec zzfecVarZzb = zzfeb.zzb(this.zza, zzfem.zzf(zzeyxVarZzG), 5, zzbukVar.zza);
                zzexo zzexoVar = new zzexo(null);
                zzexoVar.zza = zzeyxVarZzG;
                zzexoVar.zzb = null;
                zzfut zzfutVarZzc = this.zze.zzc(new zzevu(zzexoVar, null), new zzevs() { // from class: com.google.android.gms.internal.ads.zzexj
                    @Override // com.google.android.gms.internal.ads.zzevs
                    public final zzctv zza(zzevr zzevrVar) {
                        return this.zza.zzk(zzevrVar);
                    }
                }, null);
                this.zzi = zzfutVarZzc;
                zzfuj.zzq(zzfutVarZzc, new zzexm(this, zzeiqVar, zzfenVar, zzfecVarZzb, zzexoVar), this.zzb);
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void zzi() {
        this.zzd.zza(zzezx.zzd(6, null, null));
    }

    public final void zzj(int i10) {
        this.zzh.zzo().zza(i10);
    }
}
