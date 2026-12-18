package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgde {
    private static final zzgde zza = new zzgde();
    private final AtomicReference zzb = new AtomicReference(new zzgdx(new zzgdt(), null));

    public static zzgde zza() {
        return zza;
    }

    public final Class zzb(Class cls) {
        return ((zzgdx) this.zzb.get()).zza(cls);
    }

    public final Object zzc(zzfvx zzfvxVar, Class cls) {
        return ((zzgdx) this.zzb.get()).zzb(zzfvxVar, cls);
    }

    public final Object zzd(zzfxb zzfxbVar, Class cls) {
        return ((zzgdx) this.zzb.get()).zzc(zzfxbVar, cls);
    }

    public final synchronized void zze(zzgdr zzgdrVar) {
        zzgdt zzgdtVar = new zzgdt((zzgdx) this.zzb.get());
        zzgdtVar.zza(zzgdrVar);
        this.zzb.set(new zzgdx(zzgdtVar, null));
    }

    public final synchronized void zzf(zzfxc zzfxcVar) {
        zzgdt zzgdtVar = new zzgdt((zzgdx) this.zzb.get());
        zzgdtVar.zzb(zzfxcVar);
        this.zzb.set(new zzgdx(zzgdtVar, null));
    }
}
