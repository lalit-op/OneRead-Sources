package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfst extends zzfsv {
    public zzfst(zzfut zzfutVar, Class cls, zzftq zzftqVar) {
        super(zzfutVar, cls, zzftqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfsv
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Throwable th2) {
        zzftq zzftqVar = (zzftq) obj;
        zzfut zzfutVarZza = zzftqVar.zza(th2);
        zzfnu.zzd(zzfutVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzftqVar);
        return zzfutVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfsv
    public final /* synthetic */ void zzg(Object obj) {
        zzt((zzfut) obj);
    }
}
