package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import wa.e4;
import wa.u;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewf implements zzeir {
    private final Context zza;
    private final Executor zzb;
    private final zzcgd zzc;
    private final zzeib zzd;
    private final zzexf zze;
    private zzbbp zzf;
    private final zzfep zzg;

    @GuardedBy("this")
    private final zzeyv zzh;

    @GuardedBy("this")
    private zzfut zzi;

    public zzewf(Context context, Executor executor, zzcgd zzcgdVar, zzeib zzeibVar, zzexf zzexfVar, zzeyv zzeyvVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcgdVar;
        this.zzd = zzeibVar;
        this.zzh = zzeyvVar;
        this.zze = zzexfVar;
        this.zzg = zzcgdVar.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zza() {
        zzfut zzfutVar = this.zzi;
        return (zzfutVar == null || zzfutVar.isDone()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zzb(z3 z3Var, String str, zzeip zzeipVar, zzeiq zzeiqVar) {
        zzddw zzddwVarZzf;
        zzfen zzfenVar;
        if (str == null) {
            zzbza.zzg("Ad unit ID should not be null for interstitial ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzevz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzh();
                }
            });
            return false;
        }
        if (zza()) {
            return false;
        }
        zzbaj zzbajVar = zzbar.zzif;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && z3Var.f17828f) {
            this.zzc.zzj().zzm(true);
        }
        e4 e4Var = ((zzevy) zzeipVar).zza;
        zzeyv zzeyvVar = this.zzh;
        zzeyvVar.zzs(str);
        zzeyvVar.zzr(e4Var);
        zzeyvVar.zzE(z3Var);
        zzeyx zzeyxVarZzG = zzeyvVar.zzG();
        zzfec zzfecVarZzb = zzfeb.zzb(this.zza, zzfem.zzf(zzeyxVarZzG), 4, z3Var);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzhA)).booleanValue()) {
            zzddv zzddvVarZzf = this.zzc.zzf();
            zzctx zzctxVar = new zzctx();
            zzctxVar.zzd(this.zza);
            zzctxVar.zzh(zzeyxVarZzG);
            zzddvVarZzf.zze(zzctxVar.zzi());
            zzczz zzczzVar = new zzczz();
            zzczzVar.zzj(this.zzd, this.zzb);
            zzczzVar.zzk(this.zzd, this.zzb);
            zzddvVarZzf.zzd(zzczzVar.zzn());
            zzddvVarZzf.zzc(new zzegk(this.zzf));
            zzddwVarZzf = zzddvVarZzf.zzh();
        } else {
            zzczz zzczzVar2 = new zzczz();
            zzexf zzexfVar = this.zze;
            if (zzexfVar != null) {
                zzczzVar2.zze(zzexfVar, this.zzb);
                zzczzVar2.zzf(this.zze, this.zzb);
                zzczzVar2.zzb(this.zze, this.zzb);
            }
            zzddv zzddvVarZzf2 = this.zzc.zzf();
            zzctx zzctxVar2 = new zzctx();
            zzctxVar2.zzd(this.zza);
            zzctxVar2.zzh(zzeyxVarZzG);
            zzddvVarZzf2.zze(zzctxVar2.zzi());
            zzczzVar2.zzj(this.zzd, this.zzb);
            zzczzVar2.zze(this.zzd, this.zzb);
            zzczzVar2.zzf(this.zzd, this.zzb);
            zzczzVar2.zzb(this.zzd, this.zzb);
            zzczzVar2.zza(this.zzd, this.zzb);
            zzczzVar2.zzl(this.zzd, this.zzb);
            zzczzVar2.zzk(this.zzd, this.zzb);
            zzczzVar2.zzi(this.zzd, this.zzb);
            zzczzVar2.zzc(this.zzd, this.zzb);
            zzddvVarZzf2.zzd(zzczzVar2.zzn());
            zzddvVarZzf2.zzc(new zzegk(this.zzf));
            zzddwVarZzf = zzddvVarZzf2.zzh();
        }
        zzddw zzddwVar = zzddwVarZzf;
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzfen zzfenVarZzf = zzddwVar.zzf();
            zzfenVarZzf.zzh(4);
            zzfenVarZzf.zzb(z3Var.f17838p);
            zzfenVar = zzfenVarZzf;
        } else {
            zzfenVar = null;
        }
        zzcrt zzcrtVarZza = zzddwVar.zza();
        zzfut zzfutVarZzi = zzcrtVarZza.zzi(zzcrtVarZza.zzj());
        this.zzi = zzfutVarZzi;
        zzfuj.zzq(zzfutVarZzi, new zzewe(this, zzeiqVar, zzfenVar, zzfecVarZzb, zzddwVar), this.zzb);
        return true;
    }

    public final /* synthetic */ void zzh() {
        this.zzd.zza(zzezx.zzd(6, null, null));
    }

    public final void zzi(zzbbp zzbbpVar) {
        this.zzf = zzbbpVar;
    }
}
