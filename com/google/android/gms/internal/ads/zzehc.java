package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.l;
import java.util.Collections;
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
public final class zzehc extends m0 {
    private final Context zza;
    private final a0 zzb;
    private final zzeyx zzc;
    private final zzcok zzd;
    private final ViewGroup zze;

    public zzehc(Context context, a0 a0Var, zzeyx zzeyxVar, zzcok zzcokVar) {
        this.zza = context;
        this.zzb = a0Var;
        this.zzc = zzeyxVar;
        this.zzd = zzcokVar;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        View viewZzc = zzcokVar.zzc();
        h1 h1Var = q.B.f17160c;
        frameLayout.addView(viewZzc, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(zzg().f17661c);
        frameLayout.setMinimumWidth(zzg().f17663f);
        this.zze = frameLayout;
    }

    @Override // wa.n0
    public final void zzA() {
        this.zzd.zzg();
    }

    @Override // wa.n0
    public final void zzB() {
        l.d("destroy must be called on the main UI thread.");
        this.zzd.zzm().zzc(null);
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
        zzbza.zzi("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
        zzbza.zzi("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzE(q0 q0Var) {
        zzbza.zzi("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzF(e4 e4Var) {
        l.d("setAdSize must be called on the main UI thread.");
        zzcok zzcokVar = this.zzd;
        if (zzcokVar != null) {
            zzcokVar.zzh(this.zze, e4Var);
        }
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
        zzeib zzeibVar = this.zzc.zzc;
        if (zzeibVar != null) {
            zzeibVar.zzi(u0Var);
        }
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
    public final void zzN(boolean z10) {
        zzbza.zzi("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzO(zzbbp zzbbpVar) {
        zzbza.zzi("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjJ)).booleanValue()) {
            zzbza.zzi("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
            return;
        }
        zzeib zzeibVar = this.zzc.zzc;
        if (zzeibVar != null) {
            zzeibVar.zzg(x1Var);
        }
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
    public final void zzU(t3 t3Var) {
        zzbza.zzi("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final void zzW(sb.a aVar) {
    }

    @Override // wa.n0
    public final void zzX() {
    }

    @Override // wa.n0
    public final boolean zzY() {
        return false;
    }

    @Override // wa.n0
    public final boolean zzZ() {
        return false;
    }

    @Override // wa.n0
    public final boolean zzaa(z3 z3Var) {
        zzbza.zzi("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // wa.n0
    public final void zzab(y0 y0Var) {
        zzbza.zzi("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // wa.n0
    public final Bundle zzd() {
        zzbza.zzi("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // wa.n0
    public final e4 zzg() {
        l.d("getAdSize must be called on the main UI thread.");
        return zzezb.zza(this.zza, Collections.singletonList(this.zzd.zze()));
    }

    @Override // wa.n0
    public final a0 zzi() {
        return this.zzb;
    }

    @Override // wa.n0
    public final u0 zzj() {
        return this.zzc.zzn;
    }

    @Override // wa.n0
    public final e2 zzk() {
        return this.zzd.zzl();
    }

    @Override // wa.n0
    public final h2 zzl() {
        return this.zzd.zzd();
    }

    @Override // wa.n0
    public final sb.a zzn() {
        return new sb.b(this.zze);
    }

    @Override // wa.n0
    public final String zzr() {
        return this.zzc.zzf;
    }

    @Override // wa.n0
    public final String zzs() {
        if (this.zzd.zzl() != null) {
            return this.zzd.zzl().zzg();
        }
        return null;
    }

    @Override // wa.n0
    public final String zzt() {
        if (this.zzd.zzl() != null) {
            return this.zzd.zzl().zzg();
        }
        return null;
    }

    @Override // wa.n0
    public final void zzx() {
        l.d("destroy must be called on the main UI thread.");
        this.zzd.zzb();
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
    }

    @Override // wa.n0
    public final void zzz() {
        l.d("destroy must be called on the main UI thread.");
        this.zzd.zzm().zzb(null);
    }
}
