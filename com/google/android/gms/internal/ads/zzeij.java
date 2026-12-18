package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.l;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.a0;
import wa.b1;
import wa.d0;
import wa.e2;
import wa.e4;
import wa.h2;
import wa.k4;
import wa.l2;
import wa.m0;
import wa.q0;
import wa.t3;
import wa.u;
import wa.u0;
import wa.x;
import wa.x1;
import wa.y0;
import wa.z3;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeij extends m0 {
    private final e4 zza;
    private final Context zzb;
    private final zzewf zzc;
    private final String zzd;
    private final zzbzg zze;
    private final zzeib zzf;
    private final zzexf zzg;
    private final zzapw zzh;

    @GuardedBy("this")
    private zzdcv zzi;

    @GuardedBy("this")
    private boolean zzj = ((Boolean) u.d.f17802c.zzb(zzbar.zzaA)).booleanValue();

    public zzeij(Context context, e4 e4Var, String str, zzewf zzewfVar, zzeib zzeibVar, zzexf zzexfVar, zzbzg zzbzgVar, zzapw zzapwVar) {
        this.zza = e4Var;
        this.zzd = str;
        this.zzb = context;
        this.zzc = zzewfVar;
        this.zzf = zzeibVar;
        this.zzg = zzexfVar;
        this.zze = zzbzgVar;
        this.zzh = zzapwVar;
    }

    private final synchronized boolean zze() {
        zzdcv zzdcvVar = this.zzi;
        return (zzdcvVar == null || zzdcvVar.zza()) ? false : true;
    }

    @Override // wa.n0
    public final void zzA() {
    }

    @Override // wa.n0
    public final synchronized void zzB() {
        l.d("resume must be called on the main UI thread.");
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar != null) {
            zzdcvVar.zzm().zzc(null);
        }
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
        l.d("setAdListener must be called on the main UI thread.");
        this.zzf.zze(a0Var);
    }

    @Override // wa.n0
    public final void zzE(q0 q0Var) {
        l.d("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // wa.n0
    public final void zzF(e4 e4Var) {
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
        l.d("setAppEventListener must be called on the main UI thread.");
        this.zzf.zzi(u0Var);
    }

    @Override // wa.n0
    public final void zzH(zzavb zzavbVar) {
    }

    @Override // wa.n0
    public final void zzI(k4 k4Var) {
    }

    @Override // wa.n0
    public final void zzJ(b1 b1Var) {
        this.zzf.zzt(b1Var);
    }

    @Override // wa.n0
    public final void zzK(l2 l2Var) {
    }

    @Override // wa.n0
    public final synchronized void zzL(boolean z10) {
        l.d("setImmersiveMode must be called on the main UI thread.");
        this.zzj = z10;
    }

    @Override // wa.n0
    public final void zzM(zzbrl zzbrlVar) {
    }

    @Override // wa.n0
    public final void zzN(boolean z10) {
    }

    @Override // wa.n0
    public final synchronized void zzO(zzbbp zzbbpVar) {
        l.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.zzc.zzi(zzbbpVar);
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
        l.d("setPaidEventListener must be called on the main UI thread.");
        this.zzf.zzg(x1Var);
    }

    @Override // wa.n0
    public final void zzQ(zzbro zzbroVar, String str) {
    }

    @Override // wa.n0
    public final void zzR(String str) {
    }

    @Override // wa.n0
    public final void zzS(zzbuj zzbujVar) {
        this.zzg.zzf(zzbujVar);
    }

    @Override // wa.n0
    public final void zzT(String str) {
    }

    @Override // wa.n0
    public final void zzU(t3 t3Var) {
    }

    @Override // wa.n0
    public final synchronized void zzW(sb.a aVar) {
        if (this.zzi == null) {
            zzbza.zzj("Interstitial can not be shown before loaded.");
            this.zzf.zzk(zzezx.zzd(9, null, null));
            return;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzcn)).booleanValue()) {
            this.zzh.zzc().zzn(new Throwable().getStackTrace());
        }
        this.zzi.zzc(this.zzj, (Activity) sb.b.I(aVar));
    }

    @Override // wa.n0
    public final synchronized void zzX() {
        l.d("showInterstitial must be called on the main UI thread.");
        if (this.zzi == null) {
            zzbza.zzj("Interstitial can not be shown before loaded.");
            this.zzf.zzk(zzezx.zzd(9, null, null));
        } else {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzcn)).booleanValue()) {
                this.zzh.zzc().zzn(new Throwable().getStackTrace());
            }
            this.zzi.zzc(this.zzj, null);
        }
    }

    @Override // wa.n0
    public final synchronized boolean zzY() {
        return this.zzc.zza();
    }

    @Override // wa.n0
    public final synchronized boolean zzZ() {
        l.d("isLoaded must be called on the main UI thread.");
        return zze();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    @Override // wa.n0
    public final synchronized boolean zzaa(z3 z3Var) {
        boolean z10;
        if (((Boolean) zzbci.zzi.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (this.zze.zzc < ((Integer) u.d.f17802c.zzb(zzbar.zzjx)).intValue() || !z10) {
            l.d("loadAd must be called on the main UI thread.");
        }
        h1 h1Var = q.B.f17160c;
        if (h1.c(this.zzb) && z3Var.f17841s == null) {
            zzbza.zzg("Failed to load the ad because app ID is missing.");
            zzeib zzeibVar = this.zzf;
            if (zzeibVar != null) {
                zzeibVar.zza(zzezx.zzd(4, null, null));
            }
            return false;
        }
        if (zze()) {
            return false;
        }
        zzezr.zza(this.zzb, z3Var.f17828f);
        this.zzi = null;
        return this.zzc.zzb(z3Var, this.zzd, new zzevy(this.zza), new zzeii(this));
    }

    @Override // wa.n0
    public final void zzab(y0 y0Var) {
    }

    @Override // wa.n0
    public final Bundle zzd() {
        l.d("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // wa.n0
    public final e4 zzg() {
        return null;
    }

    @Override // wa.n0
    public final a0 zzi() {
        return this.zzf.zzc();
    }

    @Override // wa.n0
    public final u0 zzj() {
        return this.zzf.zzd();
    }

    @Override // wa.n0
    public final synchronized e2 zzk() {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzgp)).booleanValue()) {
            return null;
        }
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar == null) {
            return null;
        }
        return zzdcvVar.zzl();
    }

    @Override // wa.n0
    public final h2 zzl() {
        return null;
    }

    @Override // wa.n0
    public final sb.a zzn() {
        return null;
    }

    @Override // wa.n0
    public final synchronized String zzr() {
        return this.zzd;
    }

    @Override // wa.n0
    public final synchronized String zzs() {
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar == null || zzdcvVar.zzl() == null) {
            return null;
        }
        return zzdcvVar.zzl().zzg();
    }

    @Override // wa.n0
    public final synchronized String zzt() {
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar == null || zzdcvVar.zzl() == null) {
            return null;
        }
        return zzdcvVar.zzl().zzg();
    }

    @Override // wa.n0
    public final synchronized void zzx() {
        l.d("destroy must be called on the main UI thread.");
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar != null) {
            zzdcvVar.zzm().zza(null);
        }
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
        this.zzf.zzf(d0Var);
        zzaa(z3Var);
    }

    @Override // wa.n0
    public final synchronized void zzz() {
        l.d("pause must be called on the main UI thread.");
        zzdcv zzdcvVar = this.zzi;
        if (zzdcvVar != null) {
            zzdcvVar.zzm().zzb(null);
        }
    }
}
