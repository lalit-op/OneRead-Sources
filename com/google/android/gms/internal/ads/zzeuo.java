package com.google.android.gms.internal.ads;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.e4;
import wa.u;
import wa.x;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuo implements zzeir {
    private final Context zza;
    private final Executor zzb;
    private final zzcgd zzc;
    private final zzeib zzd;
    private final zzeif zze;
    private final ViewGroup zzf;
    private zzbbp zzg;
    private final zzcxd zzh;
    private final zzfep zzi;
    private final zzczk zzj;

    @GuardedBy("this")
    private final zzeyv zzk;

    @GuardedBy("this")
    private zzfut zzl;

    public zzeuo(Context context, Executor executor, e4 e4Var, zzcgd zzcgdVar, zzeib zzeibVar, zzeif zzeifVar, zzeyv zzeyvVar, zzczk zzczkVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcgdVar;
        this.zzd = zzeibVar;
        this.zze = zzeifVar;
        this.zzk = zzeyvVar;
        this.zzh = zzcgdVar.zze();
        this.zzi = zzcgdVar.zzy();
        this.zzf = new FrameLayout(context);
        this.zzj = zzczkVar;
        zzeyvVar.zzr(e4Var);
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zza() {
        zzfut zzfutVar = this.zzl;
        return (zzfutVar == null || zzfutVar.isDone()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zzb(z3 z3Var, String str, zzeip zzeipVar, zzeiq zzeiqVar) {
        zzcpg zzcpgVarZzd;
        zzcoh zzcohVar;
        zzfen zzfenVar;
        if (str == null) {
            zzbza.zzg("Ad unit ID should not be null for banner ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeuk
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzm();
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
        zzeyv zzeyvVar = this.zzk;
        zzeyvVar.zzs(str);
        zzeyvVar.zzE(z3Var);
        zzeyx zzeyxVarZzG = zzeyvVar.zzG();
        zzfec zzfecVarZzb = zzfeb.zzb(this.zza, zzfem.zzf(zzeyxVarZzG), 3, z3Var);
        if (((Boolean) zzbcq.zzd.zze()).booleanValue() && this.zzk.zzg().f17668k) {
            zzeib zzeibVar = this.zzd;
            if (zzeibVar != null) {
                zzeibVar.zza(zzezx.zzd(7, null, null));
            }
            return false;
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzhy)).booleanValue()) {
            zzcpgVarZzd = this.zzc.zzd();
            zzctx zzctxVar = new zzctx();
            zzctxVar.zzd(this.zza);
            zzctxVar.zzh(zzeyxVarZzG);
            zzcpgVarZzd.zzi(zzctxVar.zzi());
            zzczz zzczzVar = new zzczz();
            zzczzVar.zzj(this.zzd, this.zzb);
            zzczzVar.zzk(this.zzd, this.zzb);
            zzcpgVarZzd.zzf(zzczzVar.zzn());
            zzcpgVarZzd.zze(new zzegk(this.zzg));
            zzcpgVarZzd.zzd(new zzden(zzdgt.zza, null));
            zzcpgVarZzd.zzg(new zzcqe(this.zzh, this.zzj));
            zzcohVar = new zzcoh(this.zzf);
        } else {
            zzcpgVarZzd = this.zzc.zzd();
            zzctx zzctxVar2 = new zzctx();
            zzctxVar2.zzd(this.zza);
            zzctxVar2.zzh(zzeyxVarZzG);
            zzcpgVarZzd.zzi(zzctxVar2.zzi());
            zzczz zzczzVar2 = new zzczz();
            zzczzVar2.zzj(this.zzd, this.zzb);
            zzczzVar2.zza(this.zzd, this.zzb);
            zzczzVar2.zza(this.zze, this.zzb);
            zzczzVar2.zzl(this.zzd, this.zzb);
            zzczzVar2.zzd(this.zzd, this.zzb);
            zzczzVar2.zze(this.zzd, this.zzb);
            zzczzVar2.zzf(this.zzd, this.zzb);
            zzczzVar2.zzb(this.zzd, this.zzb);
            zzczzVar2.zzk(this.zzd, this.zzb);
            zzczzVar2.zzi(this.zzd, this.zzb);
            zzcpgVarZzd.zzf(zzczzVar2.zzn());
            zzcpgVarZzd.zze(new zzegk(this.zzg));
            zzcpgVarZzd.zzd(new zzden(zzdgt.zza, null));
            zzcpgVarZzd.zzg(new zzcqe(this.zzh, this.zzj));
            zzcohVar = new zzcoh(this.zzf);
        }
        zzcpgVarZzd.zzc(zzcohVar);
        zzcph zzcphVarZzj = zzcpgVarZzd.zzh();
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzfen zzfenVarZzj = zzcphVarZzj.zzj();
            zzfenVarZzj.zzh(3);
            zzfenVarZzj.zzb(z3Var.f17838p);
            zzfenVar = zzfenVarZzj;
        } else {
            zzfenVar = null;
        }
        zzcrt zzcrtVarZzd = zzcphVarZzj.zzd();
        zzfut zzfutVarZzi = zzcrtVarZzd.zzi(zzcrtVarZzd.zzj());
        this.zzl = zzfutVarZzi;
        zzfuj.zzq(zzfutVarZzi, new zzeun(this, zzeiqVar, zzfenVar, zzfecVarZzb, zzcphVarZzj), this.zzb);
        return true;
    }

    public final ViewGroup zzd() {
        return this.zzf;
    }

    public final zzeyv zzi() {
        return this.zzk;
    }

    public final /* synthetic */ void zzm() {
        this.zzd.zza(zzezx.zzd(6, null, null));
    }

    public final void zzn() {
        this.zzh.zzd(this.zzj.zzc());
    }

    public final void zzo(x xVar) {
        this.zze.zza(xVar);
    }

    public final void zzp(zzcxe zzcxeVar) {
        this.zzh.zzm(zzcxeVar, this.zzb);
    }

    public final void zzq(zzbbp zzbbpVar) {
        this.zzg = zzbbpVar;
    }

    public final boolean zzr() {
        Object parent = this.zzf.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        h1 h1Var = q.B.f17160c;
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return h1.m(view, powerManager, keyguardManager);
    }
}
