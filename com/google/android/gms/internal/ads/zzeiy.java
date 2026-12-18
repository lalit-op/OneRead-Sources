package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import wa.u0;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeiy implements zzeir {

    @GuardedBy("this")
    private final zzeyv zza;
    private final zzcgd zzb;
    private final Context zzc;
    private final zzeio zzd;
    private final zzfep zze;

    @GuardedBy("this")
    private zzcra zzf;

    public zzeiy(zzcgd zzcgdVar, Context context, zzeio zzeioVar, zzeyv zzeyvVar) {
        this.zzb = zzcgdVar;
        this.zzc = context;
        this.zzd = zzeioVar;
        this.zza = zzeyvVar;
        this.zze = zzcgdVar.zzy();
        zzeyvVar.zzu(zzeioVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zza() {
        zzcra zzcraVar = this.zzf;
        return zzcraVar != null && zzcraVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zzb(z3 z3Var, String str, zzeip zzeipVar, zzeiq zzeiqVar) {
        zzfen zzfenVar;
        Executor executorZzA;
        Runnable runnable;
        h1 h1Var = q.B.f17160c;
        if (h1.c(this.zzc) && z3Var.f17841s == null) {
            zzbza.zzg("Failed to load the ad because app ID is missing.");
            executorZzA = this.zzb.zzA();
            runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzeit
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzf();
                }
            };
        } else {
            if (str != null) {
                zzezr.zza(this.zzc, z3Var.f17828f);
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzif)).booleanValue() && z3Var.f17828f) {
                    this.zzb.zzj().zzm(true);
                }
                int i10 = ((zzeis) zzeipVar).zza;
                zzeyv zzeyvVar = this.zza;
                zzeyvVar.zzE(z3Var);
                zzeyvVar.zzz(i10);
                zzeyx zzeyxVarZzG = zzeyvVar.zzG();
                zzfec zzfecVarZzb = zzfeb.zzb(this.zzc, zzfem.zzf(zzeyxVarZzG), 8, z3Var);
                u0 u0Var = zzeyxVarZzG.zzn;
                if (u0Var != null) {
                    this.zzd.zzd().zzi(u0Var);
                }
                zzder zzderVarZzg = this.zzb.zzg();
                zzctx zzctxVar = new zzctx();
                zzctxVar.zzd(this.zzc);
                zzctxVar.zzh(zzeyxVarZzG);
                zzderVarZzg.zzf(zzctxVar.zzi());
                zzczz zzczzVar = new zzczz();
                zzczzVar.zzk(this.zzd.zzd(), this.zzb.zzA());
                zzderVarZzg.zze(zzczzVar.zzn());
                zzderVarZzg.zzd(this.zzd.zzc());
                zzderVarZzg.zzc(new zzcoh(null));
                zzdes zzdesVarZzg = zzderVarZzg.zzg();
                if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
                    zzfen zzfenVarZzf = zzdesVarZzg.zzf();
                    zzfenVarZzf.zzh(8);
                    zzfenVarZzf.zzb(z3Var.f17838p);
                    zzfenVar = zzfenVarZzf;
                } else {
                    zzfenVar = null;
                }
                this.zzb.zzw().zzc(1);
                zzfuu zzfuuVar = zzbzn.zza;
                zzgxg.zzb(zzfuuVar);
                ScheduledExecutorService scheduledExecutorServiceZzB = this.zzb.zzB();
                zzcrt zzcrtVarZza = zzdesVarZzg.zza();
                zzcra zzcraVar = new zzcra(zzfuuVar, scheduledExecutorServiceZzB, zzcrtVarZza.zzi(zzcrtVarZza.zzj()));
                this.zzf = zzcraVar;
                zzcraVar.zze(new zzeix(this, zzeiqVar, zzfenVar, zzfecVarZzb, zzdesVarZzg));
                return true;
            }
            zzbza.zzg("Ad unit ID should not be null for NativeAdLoader.");
            executorZzA = this.zzb.zzA();
            runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzeiu
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzg();
                }
            };
        }
        executorZzA.execute(runnable);
        return false;
    }

    public final /* synthetic */ void zzf() {
        this.zzd.zza().zza(zzezx.zzd(4, null, null));
    }

    public final /* synthetic */ void zzg() {
        this.zzd.zza().zza(zzezx.zzd(6, null, null));
    }
}
