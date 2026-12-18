package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcgn implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;

    public zzcgn(zzgxl zzgxlVar, zzgxl zzgxlVar2) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0039  */
    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        Set setEmptySet;
        zzdyn zzdynVar = (zzdyn) this.zza.zzb();
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        zzbaj zzbajVar = zzbar.zzbP;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            if (((Boolean) uVar.f17802c.zzb(zzbar.zzhS)).booleanValue()) {
                setEmptySet = Collections.singleton(new zzdbu(zzdynVar, zzfuuVar));
            } else {
                setEmptySet = Collections.emptySet();
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzgxg.zzb(setEmptySet);
        return setEmptySet;
    }
}
