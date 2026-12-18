package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
final class zzbtt implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbtv zzb;

    public zzbtt(zzbtv zzbtvVar, Context context) {
        this.zzb = zzbtvVar;
        this.zza = context;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x003d  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzbts zzbtsVarZza;
        zzbtu zzbtuVar = (zzbtu) this.zzb.zza.get(this.zza);
        if (zzbtuVar != null) {
            long jLongValue = ((Long) zzbca.zza.zze()).longValue() + zzbtuVar.zza;
            q.B.f17166j.getClass();
            if (jLongValue < System.currentTimeMillis()) {
                zzbtsVarZza = new zzbtr(this.zza).zza();
            } else {
                zzbtsVarZza = new zzbtr(this.zza, zzbtuVar.zzb).zza();
            }
        } else {
            zzbtsVarZza = new zzbtr(this.zza).zza();
        }
        zzbtv zzbtvVar = this.zzb;
        zzbtvVar.zza.put(this.zza, new zzbtu(zzbtvVar, zzbtsVarZza));
        return zzbtsVarZza;
    }
}
