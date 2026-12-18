package com.google.android.gms.internal.ads;

import android.content.Context;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbwk {
    private Context zza;
    private qb.c zzb;
    private z0 zzc;
    private zzbxf zzd;

    private zzbwk() {
    }

    public /* synthetic */ zzbwk(zzbwj zzbwjVar) {
    }

    public final zzbwk zza(z0 z0Var) {
        this.zzc = z0Var;
        return this;
    }

    public final zzbwk zzb(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public final zzbwk zzc(qb.c cVar) {
        cVar.getClass();
        this.zzb = cVar;
        return this;
    }

    public final zzbwk zzd(zzbxf zzbxfVar) {
        this.zzd = zzbxfVar;
        return this;
    }

    public final zzbxg zze() {
        zzgxg.zzc(this.zza, Context.class);
        zzgxg.zzc(this.zzb, qb.c.class);
        zzgxg.zzc(this.zzc, z0.class);
        zzgxg.zzc(this.zzd, zzbxf.class);
        return new zzbwm(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
