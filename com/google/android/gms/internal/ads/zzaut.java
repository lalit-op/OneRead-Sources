package com.google.android.gms.internal.ads;

import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaut extends zzava {
    private final qa.a.AbstractC0181a zza;
    private final String zzb;

    public zzaut(qa.a.AbstractC0181a abstractC0181a, String str) {
        this.zza = abstractC0181a;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzavb
    public final void zzb(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzavb
    public final void zzc(r2 r2Var) {
        if (this.zza != null) {
            this.zza.onAdFailedToLoad(r2Var.t());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavb
    public final void zzd(zzauy zzauyVar) {
        if (this.zza != null) {
            this.zza.onAdLoaded(new zzauu(zzauyVar, this.zzb));
        }
    }
}
