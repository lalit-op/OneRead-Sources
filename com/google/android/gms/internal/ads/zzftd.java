package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzftd extends zzftf {
    public zzftd(zzfut zzfutVar, zzftq zzftqVar) {
        super(zzfutVar, zzftqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzftf
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) {
        zzftq zzftqVar = (zzftq) obj;
        zzfut zzfutVarZza = zzftqVar.zza(obj2);
        zzfnu.zzd(zzfutVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzftqVar);
        return zzfutVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzftf
    public final /* synthetic */ void zzg(Object obj) {
        zzt((zzfut) obj);
    }
}
