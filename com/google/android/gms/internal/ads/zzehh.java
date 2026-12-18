package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;
import java.util.Collections;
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
public final class zzehh extends m0 implements zzcxe {
    private final Context zza;
    private final zzeuo zzb;
    private final String zzc;
    private final zzeib zzd;
    private e4 zze;

    @GuardedBy("this")
    private final zzeyv zzf;
    private final zzbzg zzg;

    @GuardedBy("this")
    private zzcok zzh;

    public zzehh(Context context, e4 e4Var, String str, zzeuo zzeuoVar, zzeib zzeibVar, zzbzg zzbzgVar) {
        this.zza = context;
        this.zzb = zzeuoVar;
        this.zze = e4Var;
        this.zzc = str;
        this.zzd = zzeibVar;
        this.zzf = zzeuoVar.zzi();
        this.zzg = zzbzgVar;
        zzeuoVar.zzp(this);
    }

    private final synchronized void zze(e4 e4Var) {
        this.zzf.zzr(e4Var);
        this.zzf.zzw(this.zze.f17671n);
    }

    private final synchronized boolean zzf(z3 z3Var) {
        if (zzh()) {
            l.d("loadAd must be called on the main UI thread.");
        }
        h1 h1Var = q.B.f17160c;
        if (!h1.c(this.zza) || z3Var.f17841s != null) {
            zzezr.zza(this.zza, z3Var.f17828f);
            return this.zzb.zzb(z3Var, this.zzc, null, new zzehg(this));
        }
        zzbza.zzg("Failed to load the ad because app ID is missing.");
        zzeib zzeibVar = this.zzd;
        if (zzeibVar != null) {
            zzeibVar.zza(zzezx.zzd(4, null, null));
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    private final boolean zzh() {
        boolean z10;
        if (((Boolean) zzbci.zzf.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return this.zzg.zzc < ((Integer) u.d.f17802c.zzb(zzbar.zzjx)).intValue() || !z10;
    }

    @Override // wa.n0
    public final synchronized void zzA() {
        l.d("recordManualImpression must be called on the main UI thread.");
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            zzcokVar.zzg();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0035 A[Catch: all -> 0x004a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003a, B:12:0x003e, B:9:0x0035), top: B:20:0x0001 }] */
    @Override // wa.n0
    public final synchronized void zzB() {
        if (((Boolean) zzbci.zzh.zze()).booleanValue()) {
            zzbaj zzbajVar = zzbar.zzjs;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                if (this.zzg.zzc < ((Integer) uVar.f17802c.zzb(zzbar.zzjy)).intValue()) {
                    l.d("resume must be called on the main UI thread.");
                }
            } else {
                l.d("resume must be called on the main UI thread.");
            }
        } else {
            l.d("resume must be called on the main UI thread.");
        }
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            zzcokVar.zzm().zzc(null);
        }
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
        if (zzh()) {
            l.d("setAdListener must be called on the main UI thread.");
        }
        this.zzb.zzo(xVar);
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
        if (zzh()) {
            l.d("setAdListener must be called on the main UI thread.");
        }
        this.zzd.zze(a0Var);
    }

    @Override // wa.n0
    public final void zzE(q0 q0Var) {
        l.d("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // wa.n0
    public final synchronized void zzF(e4 e4Var) {
        l.d("setAdSize must be called on the main UI thread.");
        this.zzf.zzr(e4Var);
        this.zze = e4Var;
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            zzcokVar.zzh(this.zzb.zzd(), e4Var);
        }
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
        if (zzh()) {
            l.d("setAppEventListener must be called on the main UI thread.");
        }
        this.zzd.zzi(u0Var);
    }

    @Override // wa.n0
    public final void zzH(zzavb zzavbVar) {
    }

    @Override // wa.n0
    public final void zzI(k4 k4Var) {
    }

    @Override // wa.n0
    public final void zzJ(b1 b1Var) {
    }

    @Override // wa.n0
    public final void zzK(l2 l2Var) {
    }

    @Override // wa.n0
    public final void zzL(boolean z10) {
    }

    @Override // wa.n0
    public final void zzM(zzbrl zzbrlVar) {
    }

    @Override // wa.n0
    public final synchronized void zzN(boolean z10) {
        if (zzh()) {
            l.d("setManualImpressionsEnabled must be called from the main thread.");
        }
        this.zzf.zzy(z10);
    }

    @Override // wa.n0
    public final synchronized void zzO(zzbbp zzbbpVar) {
        l.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.zzb.zzq(zzbbpVar);
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
        if (zzh()) {
            l.d("setPaidEventListener must be called on the main UI thread.");
        }
        this.zzd.zzg(x1Var);
    }

    @Override // wa.n0
    public final void zzQ(zzbro zzbroVar, String str) {
    }

    @Override // wa.n0
    public final void zzR(String str) {
    }

    @Override // wa.n0
    public final void zzS(zzbuj zzbujVar) {
    }

    @Override // wa.n0
    public final void zzT(String str) {
    }

    @Override // wa.n0
    public final synchronized void zzU(t3 t3Var) {
        if (zzh()) {
            l.d("setVideoOptions must be called on the main UI thread.");
        }
        this.zzf.zzF(t3Var);
    }

    @Override // wa.n0
    public final void zzW(sb.a aVar) {
    }

    @Override // wa.n0
    public final void zzX() {
    }

    @Override // wa.n0
    public final synchronized boolean zzY() {
        return this.zzb.zza();
    }

    @Override // wa.n0
    public final boolean zzZ() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcxe
    public final synchronized void zza() {
        if (!this.zzb.zzr()) {
            this.zzb.zzn();
            return;
        }
        e4 e4VarZzg = this.zzf.zzg();
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null && zzcokVar.zzf() != null && this.zzf.zzO()) {
            e4VarZzg = zzezb.zza(this.zza, Collections.singletonList(this.zzh.zzf()));
        }
        zze(e4VarZzg);
        try {
            zzf(this.zzf.zze());
        } catch (RemoteException unused) {
            zzbza.zzj("Failed to refresh the banner ad.");
        }
    }

    @Override // wa.n0
    public final synchronized boolean zzaa(z3 z3Var) {
        zze(this.zze);
        return zzf(z3Var);
    }

    @Override // wa.n0
    public final synchronized void zzab(y0 y0Var) {
        l.d("setCorrelationIdProvider must be called on the main UI thread");
        this.zzf.zzQ(y0Var);
    }

    @Override // wa.n0
    public final Bundle zzd() {
        l.d("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // wa.n0
    public final synchronized e4 zzg() {
        l.d("getAdSize must be called on the main UI thread.");
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            return zzezb.zza(this.zza, Collections.singletonList(zzcokVar.zze()));
        }
        return this.zzf.zzg();
    }

    @Override // wa.n0
    public final a0 zzi() {
        return this.zzd.zzc();
    }

    @Override // wa.n0
    public final u0 zzj() {
        return this.zzd.zzd();
    }

    @Override // wa.n0
    public final synchronized e2 zzk() {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzgp)).booleanValue()) {
            return null;
        }
        zzcok zzcokVar = this.zzh;
        if (zzcokVar == null) {
            return null;
        }
        return zzcokVar.zzl();
    }

    @Override // wa.n0
    public final synchronized h2 zzl() {
        l.d("getVideoController must be called from the main thread.");
        zzcok zzcokVar = this.zzh;
        if (zzcokVar == null) {
            return null;
        }
        return zzcokVar.zzd();
    }

    @Override // wa.n0
    public final sb.a zzn() {
        if (zzh()) {
            l.d("getAdFrame must be called on the main UI thread.");
        }
        return new sb.b(this.zzb.zzd());
    }

    @Override // wa.n0
    public final synchronized String zzr() {
        return this.zzc;
    }

    @Override // wa.n0
    public final synchronized String zzs() {
        zzcok zzcokVar = this.zzh;
        if (zzcokVar == null || zzcokVar.zzl() == null) {
            return null;
        }
        return zzcokVar.zzl().zzg();
    }

    @Override // wa.n0
    public final synchronized String zzt() {
        zzcok zzcokVar = this.zzh;
        if (zzcokVar == null || zzcokVar.zzl() == null) {
            return null;
        }
        return zzcokVar.zzl().zzg();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0035 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003a, B:12:0x003e, B:9:0x0035), top: B:20:0x0001 }] */
    @Override // wa.n0
    public final synchronized void zzx() {
        if (((Boolean) zzbci.zze.zze()).booleanValue()) {
            zzbaj zzbajVar = zzbar.zzjt;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                if (this.zzg.zzc < ((Integer) uVar.f17802c.zzb(zzbar.zzjy)).intValue()) {
                    l.d("destroy must be called on the main UI thread.");
                }
            } else {
                l.d("destroy must be called on the main UI thread.");
            }
        } else {
            l.d("destroy must be called on the main UI thread.");
        }
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            zzcokVar.zzb();
        }
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0035 A[Catch: all -> 0x004a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:10:0x003a, B:12:0x003e, B:9:0x0035), top: B:20:0x0001 }] */
    @Override // wa.n0
    public final synchronized void zzz() {
        if (((Boolean) zzbci.zzg.zze()).booleanValue()) {
            zzbaj zzbajVar = zzbar.zzju;
            u uVar = u.d;
            if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                if (this.zzg.zzc < ((Integer) uVar.f17802c.zzb(zzbar.zzjy)).intValue()) {
                    l.d("pause must be called on the main UI thread.");
                }
            } else {
                l.d("pause must be called on the main UI thread.");
            }
        } else {
            l.d("pause must be called on the main UI thread.");
        }
        zzcok zzcokVar = this.zzh;
        if (zzcokVar != null) {
            zzcokVar.zzm().zzb(null);
        }
    }
}
