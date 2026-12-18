package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzczk implements zzcxj {
    private int zza = ((Integer) u.d.f17802c.zzb(zzbar.zzba)).intValue();

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final synchronized void zzb(zzeyo zzeyoVar) {
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbb)).booleanValue()) {
            try {
                this.zza = zzeyoVar.zzb.zzb.zzc;
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzbA(zzbtn zzbtnVar) {
    }

    public final synchronized int zzc() {
        return this.zza;
    }
}
