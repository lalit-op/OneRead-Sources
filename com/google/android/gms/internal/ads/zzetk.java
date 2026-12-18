package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.l;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import wa.e4;
import wa.k4;
import wa.u;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzetk implements zzeir {
    protected final zzcgd zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzeua zzd;
    private final zzevt zze;
    private final zzbzg zzf;
    private final ViewGroup zzg;
    private final zzfep zzh;

    @GuardedBy("this")
    private final zzeyv zzi;

    @GuardedBy("this")
    @Nullable
    private zzfut zzj;

    public zzetk(Context context, Executor executor, zzcgd zzcgdVar, zzevt zzevtVar, zzeua zzeuaVar, zzeyv zzeyvVar, zzbzg zzbzgVar) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcgdVar;
        this.zze = zzevtVar;
        this.zzd = zzeuaVar;
        this.zzi = zzeyvVar;
        this.zzf = zzbzgVar;
        this.zzg = new FrameLayout(context);
        this.zzh = zzcgdVar.zzy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzctv zzm(zzevr zzevrVar) {
        zzetj zzetjVar = (zzetj) zzevrVar;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzhz)).booleanValue()) {
            zzcoh zzcohVar = new zzcoh(this.zzg);
            zzctx zzctxVar = new zzctx();
            zzctxVar.zzd(this.zzb);
            zzctxVar.zzh(zzetjVar.zza);
            zzctz zzctzVarZzi = zzctxVar.zzi();
            zzczz zzczzVar = new zzczz();
            zzczzVar.zzc(this.zzd, this.zzc);
            zzczzVar.zzl(this.zzd, this.zzc);
            return zze(zzcohVar, zzctzVarZzi, zzczzVar.zzn());
        }
        zzeua zzeuaVarZzi = zzeua.zzi(this.zzd);
        zzczz zzczzVar2 = new zzczz();
        zzczzVar2.zzb(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzg(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzh(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzi(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzc(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzl(zzeuaVarZzi, this.zzc);
        zzczzVar2.zzm(zzeuaVarZzi);
        zzcoh zzcohVar2 = new zzcoh(this.zzg);
        zzctx zzctxVar2 = new zzctx();
        zzctxVar2.zzd(this.zzb);
        zzctxVar2.zzh(zzetjVar.zza);
        return zze(zzcohVar2, zzctxVar2.zzi(), zzczzVar2.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzeir
    public final boolean zza() {
        zzfut zzfutVar = this.zzj;
        return (zzfutVar == null || zzfutVar.isDone()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    @Override // com.google.android.gms.internal.ads.zzeir
    public final synchronized boolean zzb(z3 z3Var, String str, zzeip zzeipVar, zzeiq zzeiqVar) {
        boolean z10;
        zzfen zzfenVarZzh;
        if (((Boolean) zzbci.zzd.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        int i10 = this.zzf.zzc;
        zzbaj zzbajVar = zzbar.zzjx;
        u uVar = u.d;
        if (i10 < ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue() || !z10) {
            l.d("loadAd must be called on the main UI thread.");
        }
        if (str == null) {
            zzbza.zzg("Ad unit ID should not be null for app open ad.");
            this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzete
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzk();
                }
            });
            return false;
        }
        if (this.zzj != null) {
            return false;
        }
        if (((Boolean) zzbcd.zzc.zze()).booleanValue()) {
            zzevt zzevtVar = this.zze;
            if (zzevtVar.zzd() != null) {
                zzfenVarZzh = ((zzcnu) zzevtVar.zzd()).zzh();
                zzfenVarZzh.zzh(7);
                zzfenVarZzh.zzb(z3Var.f17838p);
            } else {
                zzfenVarZzh = null;
            }
        } else {
            zzfenVarZzh = null;
        }
        zzezr.zza(this.zzb, z3Var.f17828f);
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzif)).booleanValue() && z3Var.f17828f) {
            this.zza.zzj().zzm(true);
        }
        zzeyv zzeyvVar = this.zzi;
        zzeyvVar.zzs(str);
        zzeyvVar.zzr(e4.s());
        zzeyvVar.zzE(z3Var);
        zzeyx zzeyxVarZzG = zzeyvVar.zzG();
        zzfec zzfecVarZzb = zzfeb.zzb(this.zzb, zzfem.zzf(zzeyxVarZzG), 7, z3Var);
        zzetj zzetjVar = new zzetj(null);
        zzetjVar.zza = zzeyxVarZzG;
        zzfut zzfutVarZzc = this.zze.zzc(new zzevu(zzetjVar, null), new zzevs() { // from class: com.google.android.gms.internal.ads.zzetf
            @Override // com.google.android.gms.internal.ads.zzevs
            public final zzctv zza(zzevr zzevrVar) {
                return this.zza.zzm(zzevrVar);
            }
        }, null);
        this.zzj = zzfutVarZzc;
        zzfuj.zzq(zzfutVarZzc, new zzeth(this, zzeiqVar, zzfenVarZzh, zzfecVarZzb, zzetjVar), this.zzc);
        return true;
    }

    public abstract zzctv zze(zzcoh zzcohVar, zzctz zzctzVar, zzdab zzdabVar);

    public final /* synthetic */ void zzk() {
        this.zzd.zza(zzezx.zzd(6, null, null));
    }

    public final void zzl(k4 k4Var) {
        this.zzi.zzt(k4Var);
    }
}
