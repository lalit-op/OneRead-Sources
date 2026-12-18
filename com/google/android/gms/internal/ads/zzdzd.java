package com.google.android.gms.internal.ads;

import wa.r2;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzd implements zzcwc, zzcur {
    private static final Object zza = new Object();
    private static int zzb;
    private final z0 zzc;
    private final zzdzn zzd;

    public zzdzd(zzdzn zzdznVar, z0 z0Var) {
        this.zzd = zzdznVar;
        this.zzc = z0Var;
    }

    private final void zzb(boolean z10) {
        int i10;
        int iIntValue;
        zzbaj zzbajVar = zzbar.zzfL;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && !this.zzc.zzP()) {
            Object obj = zza;
            synchronized (obj) {
                i10 = zzb;
                iIntValue = ((Integer) uVar.f17802c.zzb(zzbar.zzfM)).intValue();
            }
            if (i10 >= iIntValue) {
                return;
            }
            this.zzd.zzd(z10);
            synchronized (obj) {
                zzb++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcur
    public final void zza(r2 r2Var) {
        zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcwc
    public final void zzn() {
        zzb(true);
    }
}
