package com.google.android.gms.internal.ads;

import wa.u;
import ya.x0;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbwf {
    private final qb.c zza;
    private final z0 zzb;
    private final zzbxf zzc;

    public zzbwf(qb.c cVar, z0 z0Var, zzbxf zzbxfVar) {
        this.zza = cVar;
        this.zzb = z0Var;
        this.zzc = zzbxfVar;
    }

    public final void zza() {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzao)).booleanValue()) {
            this.zzc.zzt();
        }
    }

    public final void zzb(int i10, long j10) {
        zzbaj zzbajVar = zzbar.zzan;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return;
        }
        if (j10 - this.zzb.zzf() < 0) {
            x0.a("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (((Boolean) uVar.f17802c.zzb(zzbar.zzao)).booleanValue()) {
            this.zzb.b(i10);
        } else {
            this.zzb.b(-1);
        }
        this.zzb.e(j10);
        zza();
    }
}
