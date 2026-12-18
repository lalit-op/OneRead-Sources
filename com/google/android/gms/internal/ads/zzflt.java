package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
final class zzflt extends zzfml {
    final /* synthetic */ zzflz zza;
    final /* synthetic */ zzfmc zzb;
    final /* synthetic */ h zzc;
    final /* synthetic */ zzflx zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflt(zzflx zzflxVar, h hVar, zzflz zzflzVar, zzfmc zzfmcVar, h hVar2) {
        super(hVar);
        this.zzd = zzflxVar;
        this.zza = zzflzVar;
        this.zzb = zzfmcVar;
        this.zzc = hVar2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfmh] */
    @Override // com.google.android.gms.internal.ads.zzfml
    public final void zza() {
        try {
            ?? Zze = this.zzd.zza.zze();
            zzflx zzflxVar = this.zzd;
            String str = zzflxVar.zzd;
            zzflz zzflzVar = this.zza;
            String str2 = zzflxVar.zzd;
            Bundle bundle = new Bundle();
            bundle.putBinder("windowToken", zzflzVar.zze());
            bundle.putString("adFieldEnifd", zzflzVar.zzf());
            bundle.putInt("layoutGravity", zzflzVar.zzc());
            bundle.putFloat("layoutVerticalMargin", zzflzVar.zza());
            bundle.putInt("displayMode", 0);
            bundle.putInt("windowWidthPx", zzflzVar.zzd());
            bundle.putBoolean("stableSessionToken", false);
            bundle.putString("callerPackage", str2);
            if (zzflzVar.zzg() != null) {
                bundle.putString("appId", zzflzVar.zzg());
            }
            Zze.zzf(str, bundle, new zzflw(this.zzd, this.zzb));
        } catch (RemoteException e4) {
            zzflx.zzb.zzb(e4, "show overlay display from: %s", this.zzd.zzd);
            this.zzc.c(new RuntimeException(e4));
        }
    }
}
