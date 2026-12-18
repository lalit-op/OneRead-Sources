package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.a0;
import wa.f0;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzehf extends f0 {
    private final zzeim zza;

    public zzehf(Context context, zzcgd zzcgdVar, zzeyv zzeyvVar, zzdgt zzdgtVar, a0 a0Var) {
        zzeio zzeioVar = new zzeio(zzdgtVar, zzcgdVar.zzx());
        zzeioVar.zze(a0Var);
        this.zza = new zzeim(new zzeiy(zzcgdVar, context, zzeioVar, zzeyvVar), zzeyvVar.zzI());
    }

    @Override // wa.g0
    public final synchronized String zze() {
        return this.zza.zza();
    }

    @Override // wa.g0
    public final synchronized String zzf() {
        return this.zza.zzb();
    }

    @Override // wa.g0
    public final void zzg(z3 z3Var) {
        this.zza.zzd(z3Var, 1);
    }

    @Override // wa.g0
    public final synchronized void zzh(z3 z3Var, int i10) {
        this.zza.zzd(z3Var, i10);
    }

    @Override // wa.g0
    public final synchronized boolean zzi() {
        return this.zza.zze();
    }
}
