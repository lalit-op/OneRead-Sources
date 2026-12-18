package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcpp implements zzgwy {
    private final zzgxl zza;

    public zzcpp(zzgxl zzgxlVar) {
        this.zza = zzgxlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Boolean zzb() {
        boolean z10 = true;
        if (((zzcuf) this.zza).zza().zza() == null) {
            if (!((Boolean) u.d.f17802c.zzb(zzbar.zzfd)).booleanValue()) {
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
