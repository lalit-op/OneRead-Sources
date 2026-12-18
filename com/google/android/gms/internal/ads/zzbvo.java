package com.google.android.gms.internal.ads;

import oa.i;
import oa.o;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvo extends zzbuy {
    private i zza;
    private o zzb;

    public final void zzb(i iVar) {
        this.zza = iVar;
    }

    public final void zzc(o oVar) {
        this.zzb = oVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zze() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzf() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdImpression();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzg() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdDismissedFullScreenContent();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzh(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzi(r2 r2Var) {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdFailedToShowFullScreenContent(r2Var.s());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzj() {
        i iVar = this.zza;
        if (iVar != null) {
            iVar.onAdShowedFullScreenContent();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzk(zzbut zzbutVar) {
        o oVar = this.zzb;
        if (oVar != null) {
            oVar.onUserEarnedReward(new zzbvg(zzbutVar));
        }
    }
}
