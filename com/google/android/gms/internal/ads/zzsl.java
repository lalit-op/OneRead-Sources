package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzsl extends zzsg {
    public static final Object zzd = new Object();
    private final Object zze;
    private final Object zzf;

    private zzsl(zzcn zzcnVar, Object obj, Object obj2) {
        super(zzcnVar);
        this.zze = obj;
        this.zzf = obj2;
    }

    public static zzsl zzq(zzbg zzbgVar) {
        return new zzsl(new zzsm(zzbgVar), zzcm.zza, zzd);
    }

    public static zzsl zzr(zzcn zzcnVar, Object obj, Object obj2) {
        return new zzsl(zzcnVar, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzsg, com.google.android.gms.internal.ads.zzcn
    public final int zza(Object obj) {
        Object obj2;
        zzcn zzcnVar = this.zzc;
        if (zzd.equals(obj) && (obj2 = this.zzf) != null) {
            obj = obj2;
        }
        return zzcnVar.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzsg, com.google.android.gms.internal.ads.zzcn
    public final zzck zzd(int i10, zzck zzckVar, boolean z10) {
        this.zzc.zzd(i10, zzckVar, z10);
        if (zzew.zzU(zzckVar.zzc, this.zzf) && z10) {
            zzckVar.zzc = zzd;
        }
        return zzckVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsg, com.google.android.gms.internal.ads.zzcn
    public final zzcm zze(int i10, zzcm zzcmVar, long j10) {
        this.zzc.zze(i10, zzcmVar, j10);
        if (zzew.zzU(zzcmVar.zzc, this.zze)) {
            zzcmVar.zzc = zzcm.zza;
        }
        return zzcmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsg, com.google.android.gms.internal.ads.zzcn
    public final Object zzf(int i10) {
        Object objZzf = this.zzc.zzf(i10);
        return zzew.zzU(objZzf, this.zzf) ? zzd : objZzf;
    }

    public final zzsl zzp(zzcn zzcnVar) {
        return new zzsl(zzcnVar, this.zze, this.zzf);
    }
}
