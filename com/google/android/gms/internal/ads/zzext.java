package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.l;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.e2;
import wa.u;
import wa.u1;
import wa.x1;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzext extends zzbuv {
    private final zzexp zza;
    private final zzexf zzb;
    private final String zzc;
    private final zzeyp zzd;
    private final Context zze;
    private final zzbzg zzf;
    private final zzapw zzg;

    @GuardedBy("this")
    private zzdlu zzh;

    @GuardedBy("this")
    private boolean zzi = ((Boolean) u.d.f17802c.zzb(zzbar.zzaA)).booleanValue();

    public zzext(String str, zzexp zzexpVar, Context context, zzexf zzexfVar, zzeyp zzeypVar, zzbzg zzbzgVar, zzapw zzapwVar) {
        this.zzc = str;
        this.zza = zzexpVar;
        this.zzb = zzexfVar;
        this.zzd = zzeypVar;
        this.zze = context;
        this.zzf = zzbzgVar;
        this.zzg = zzapwVar;
    }

    private final synchronized void zzu(z3 z3Var, zzbvd zzbvdVar, int i10) {
        boolean z10 = false;
        if (((Boolean) zzbci.zzl.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                z10 = true;
            }
        }
        if (this.zzf.zzc < ((Integer) u.d.f17802c.zzb(zzbar.zzjx)).intValue() || !z10) {
            l.d("#008 Must be called on the main UI thread.");
        }
        this.zzb.zze(zzbvdVar);
        h1 h1Var = q.B.f17160c;
        if (h1.c(this.zze) && z3Var.f17841s == null) {
            zzbza.zzg("Failed to load the ad because app ID is missing.");
            this.zzb.zza(zzezx.zzd(4, null, null));
            return;
        }
        if (this.zzh != null) {
            return;
        }
        zzexh zzexhVar = new zzexh(null);
        this.zza.zzj(i10);
        this.zza.zzb(z3Var, this.zzc, zzexhVar, new zzexs(this));
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final Bundle zzb() {
        l.d("#008 Must be called on the main UI thread.");
        zzdlu zzdluVar = this.zzh;
        return zzdluVar != null ? zzdluVar.zza() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final e2 zzc() {
        zzdlu zzdluVar;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzgp)).booleanValue() && (zzdluVar = this.zzh) != null) {
            return zzdluVar.zzl();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final zzbut zzd() {
        l.d("#008 Must be called on the main UI thread.");
        zzdlu zzdluVar = this.zzh;
        if (zzdluVar != null) {
            return zzdluVar.zzc();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized String zze() {
        zzdlu zzdluVar = this.zzh;
        if (zzdluVar == null || zzdluVar.zzl() == null) {
            return null;
        }
        return zzdluVar.zzl().zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzf(z3 z3Var, zzbvd zzbvdVar) {
        zzu(z3Var, zzbvdVar, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzg(z3 z3Var, zzbvd zzbvdVar) {
        zzu(z3Var, zzbvdVar, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzh(boolean z10) {
        l.d("setImmersiveMode must be called on the main UI thread.");
        this.zzi = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzi(u1 u1Var) {
        if (u1Var == null) {
            this.zzb.zzb(null);
        } else {
            this.zzb.zzb(new zzexr(this, u1Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzj(x1 x1Var) {
        l.d("setOnPaidEventListener must be called on the main UI thread.");
        this.zzb.zzc(x1Var);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzk(zzbuz zzbuzVar) {
        l.d("#008 Must be called on the main UI thread.");
        this.zzb.zzd(zzbuzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzl(zzbvk zzbvkVar) {
        l.d("#008 Must be called on the main UI thread.");
        zzeyp zzeypVar = this.zzd;
        zzeypVar.zza = zzbvkVar.zza;
        zzeypVar.zzb = zzbvkVar.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzm(sb.a aVar) {
        zzn(aVar, this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final synchronized void zzn(sb.a aVar, boolean z10) {
        l.d("#008 Must be called on the main UI thread.");
        if (this.zzh == null) {
            zzbza.zzj("Rewarded can not be shown before loaded");
            this.zzb.zzk(zzezx.zzd(9, null, null));
            return;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcn)).booleanValue()) {
            this.zzg.zzc().zzn(new Throwable().getStackTrace());
        }
        this.zzh.zzh(z10, (Activity) sb.b.I(aVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final boolean zzo() {
        l.d("#008 Must be called on the main UI thread.");
        zzdlu zzdluVar = this.zzh;
        return (zzdluVar == null || zzdluVar.zzf()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzp(zzbve zzbveVar) {
        l.d("#008 Must be called on the main UI thread.");
        this.zzb.zzi(zzbveVar);
    }
}
