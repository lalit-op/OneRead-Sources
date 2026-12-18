package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import wa.k4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
final class zzeuy implements zzfbe {
    public final zzevs zza;
    public final zzevu zzb;
    public final z3 zzc;
    public final String zzd;
    public final Executor zze;
    public final k4 zzf;
    public final zzfat zzg;

    public zzeuy(zzevs zzevsVar, zzevu zzevuVar, z3 z3Var, String str, Executor executor, k4 k4Var, zzfat zzfatVar) {
        this.zza = zzevsVar;
        this.zzb = zzevuVar;
        this.zzc = z3Var;
        this.zzd = str;
        this.zze = executor;
        this.zzf = k4Var;
        this.zzg = zzfatVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final zzfat zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzfbe
    public final Executor zzb() {
        return this.zze;
    }
}
