package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.common.internal.l;
import java.util.concurrent.atomic.AtomicBoolean;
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
import xa.k;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeui extends m0 implements k, zzaus {

    @GuardedBy("this")
    protected zzcoe zza;
    private final zzcgd zzb;
    private final Context zzc;
    private final String zze;
    private final zzeuc zzf;
    private final zzeua zzg;
    private final zzbzg zzh;

    @GuardedBy("this")
    private zzcns zzj;
    private AtomicBoolean zzd = new AtomicBoolean();

    @GuardedBy("this")
    private long zzi = -1;

    public zzeui(zzcgd zzcgdVar, Context context, String str, zzeuc zzeucVar, zzeua zzeuaVar, zzbzg zzbzgVar) {
        this.zzb = zzcgdVar;
        this.zzc = context;
        this.zze = str;
        this.zzf = zzeucVar;
        this.zzg = zzeuaVar;
        this.zzh = zzbzgVar;
        zzeuaVar.zzn(this);
    }

    private final synchronized void zzp(int i10) {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzg.zzj();
            zzcns zzcnsVar = this.zzj;
            if (zzcnsVar != null) {
                q.B.f17162f.zze(zzcnsVar);
            }
            if (this.zza != null) {
                long jElapsedRealtime = -1;
                if (this.zzi != -1) {
                    q.B.f17166j.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime() - this.zzi;
                }
                this.zza.zze(jElapsedRealtime, i10);
            }
            zzx();
        }
    }

    @Override // wa.n0
    public final synchronized void zzA() {
    }

    @Override // wa.n0
    public final synchronized void zzB() {
        l.d("resume must be called on the main UI thread.");
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
    }

    @Override // wa.n0
    public final void zzE(q0 q0Var) {
    }

    @Override // wa.n0
    public final synchronized void zzF(e4 e4Var) {
        l.d("setAdSize must be called on the main UI thread.");
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
    }

    @Override // wa.n0
    public final void zzH(zzavb zzavbVar) {
        this.zzg.zzp(zzavbVar);
    }

    @Override // wa.n0
    public final void zzI(k4 k4Var) {
        this.zzf.zzl(k4Var);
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
    }

    @Override // wa.n0
    public final synchronized void zzO(zzbbp zzbbpVar) {
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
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
    }

    @Override // wa.n0
    public final void zzW(sb.a aVar) {
    }

    @Override // wa.n0
    public final synchronized void zzX() {
    }

    @Override // wa.n0
    public final synchronized boolean zzY() {
        return this.zzf.zza();
    }

    @Override // wa.n0
    public final boolean zzZ() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaus
    public final void zza() {
        zzp(3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    @Override // wa.n0
    public final synchronized boolean zzaa(z3 z3Var) {
        boolean z10;
        if (((Boolean) zzbci.zzd.zze()).booleanValue()) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjw)).booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (this.zzh.zzc < ((Integer) u.d.f17802c.zzb(zzbar.zzjx)).intValue() || !z10) {
            l.d("loadAd must be called on the main UI thread.");
        }
        h1 h1Var = q.B.f17160c;
        if (h1.c(this.zzc) && z3Var.f17841s == null) {
            zzbza.zzg("Failed to load the ad because app ID is missing.");
            this.zzg.zza(zzezx.zzd(4, null, null));
            return false;
        }
        if (zzY()) {
            return false;
        }
        this.zzd = new AtomicBoolean();
        return this.zzf.zzb(z3Var, this.zze, new zzeug(this), new zzeuh(this));
    }

    @Override // wa.n0
    public final synchronized void zzab(y0 y0Var) {
    }

    @Override // xa.k
    public final synchronized void zzb() {
        if (this.zza == null) {
            return;
        }
        q qVar = q.B;
        qVar.f17166j.getClass();
        this.zzi = SystemClock.elapsedRealtime();
        int iZza = this.zza.zza();
        if (iZza <= 0) {
            return;
        }
        zzcns zzcnsVar = new zzcns(this.zzb.zzB(), qVar.f17166j);
        this.zzj = zzcnsVar;
        zzcnsVar.zzd(iZza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzeuf
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzo();
            }
        });
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
    }

    @Override // wa.n0
    public final Bundle zzd() {
        return new Bundle();
    }

    @Override // xa.k
    public final synchronized void zze() {
        zzcoe zzcoeVar = this.zza;
        if (zzcoeVar != null) {
            q.B.f17166j.getClass();
            zzcoeVar.zze(SystemClock.elapsedRealtime() - this.zzi, 1);
        }
    }

    @Override // xa.k
    public final void zzf(int i10) {
        int i11;
        if (i10 == 0) {
            throw null;
        }
        int i12 = i10 - 1;
        if (i12 == 0) {
            zzp(2);
            return;
        }
        if (i12 != 1) {
            i11 = i12 != 2 ? 6 : 3;
        } else {
            i11 = 4;
        }
        zzp(i11);
    }

    @Override // wa.n0
    public final synchronized e4 zzg() {
        return null;
    }

    @Override // wa.n0
    public final a0 zzi() {
        return null;
    }

    @Override // wa.n0
    public final u0 zzj() {
        return null;
    }

    @Override // wa.n0
    public final synchronized e2 zzk() {
        return null;
    }

    @Override // wa.n0
    public final synchronized h2 zzl() {
        return null;
    }

    public final /* synthetic */ void zzm() {
        zzp(5);
    }

    @Override // wa.n0
    public final sb.a zzn() {
        return null;
    }

    public final void zzo() {
        this.zzb.zzA().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeue
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzm();
            }
        });
    }

    @Override // wa.n0
    public final synchronized String zzr() {
        return this.zze;
    }

    @Override // wa.n0
    public final synchronized String zzs() {
        return null;
    }

    @Override // wa.n0
    public final synchronized String zzt() {
        return null;
    }

    @Override // wa.n0
    public final synchronized void zzx() {
        l.d("destroy must be called on the main UI thread.");
        zzcoe zzcoeVar = this.zza;
        if (zzcoeVar != null) {
            zzcoeVar.zzb();
        }
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
    }

    @Override // wa.n0
    public final synchronized void zzz() {
        l.d("pause must be called on the main UI thread.");
    }
}
