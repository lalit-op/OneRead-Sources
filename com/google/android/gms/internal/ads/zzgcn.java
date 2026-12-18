package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgcn {
    private final zzgoj zza;
    private final Class zzb;

    public /* synthetic */ zzgcn(zzgoj zzgojVar, Class cls, zzgcm zzgcmVar) {
        this.zza = zzgojVar;
        this.zzb = cls;
    }

    public static zzgcn zzb(zzgcl zzgclVar, zzgoj zzgojVar, Class cls) {
        return new zzgck(zzgojVar, cls, zzgclVar);
    }

    public abstract zzfvx zza(zzgeb zzgebVar, @Nullable zzfxg zzfxgVar);

    public final zzgoj zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
