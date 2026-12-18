package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.k;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbua extends zzbuc {
    private final String zza;
    private final int zzb;

    public zzbua(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzbua)) {
            zzbua zzbuaVar = (zzbua) obj;
            if (k.a(this.zza, zzbuaVar.zza) && k.a(Integer.valueOf(this.zzb), Integer.valueOf(zzbuaVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbud
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbud
    public final String zzc() {
        return this.zza;
    }
}
