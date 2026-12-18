package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgrn implements zzgru {
    private final zzgru[] zza;

    public zzgrn(zzgru... zzgruVarArr) {
        this.zza = zzgruVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgru
    public final zzgrt zzb(Class cls) {
        zzgru[] zzgruVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            zzgru zzgruVar = zzgruVarArr[i10];
            if (zzgruVar.zzc(cls)) {
                return zzgruVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzgru
    public final boolean zzc(Class cls) {
        zzgru[] zzgruVarArr = this.zza;
        for (int i10 = 0; i10 < 2; i10++) {
            if (zzgruVarArr[i10].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
