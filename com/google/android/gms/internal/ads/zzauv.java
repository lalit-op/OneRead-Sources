package com.google.android.gms.internal.ads;

import oa.i;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauv extends zzave {
    private i zza;

    @Override // com.google.android.gms.internal.ads.zzavf
    public final void zzb() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavf
    public final void zzc() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdDismissedFullScreenContent();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavf
    public final void zzd(r2 r2Var) {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdFailedToShowFullScreenContent(r2Var.s());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavf
    public final void zze() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdImpression();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzavf
    public final void zzf() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdShowedFullScreenContent();
        }
    }

    public final void zzg(i iVar) {
        this.zza = iVar;
    }
}
