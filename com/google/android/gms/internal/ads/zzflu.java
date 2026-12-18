package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
final class zzflu extends zzfml {
    final /* synthetic */ zzflo zza;
    final /* synthetic */ zzfmc zzb;
    final /* synthetic */ h zzc;
    final /* synthetic */ zzflx zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflu(zzflx zzflxVar, h hVar, zzflo zzfloVar, zzfmc zzfmcVar, h hVar2) {
        super(hVar);
        this.zzd = zzflxVar;
        this.zza = zzfloVar;
        this.zzb = zzfmcVar;
        this.zzc = hVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfmh] */
    @Override // com.google.android.gms.internal.ads.zzfml
    public final void zza() {
        try {
            ?? Zze = this.zzd.zza.zze();
            zzflo zzfloVar = this.zza;
            String str = this.zzd.zzd;
            Bundle bundle = new Bundle();
            bundle.putString("sessionToken", zzfloVar.zzb());
            bundle.putString("callerPackage", str);
            bundle.putString("appId", zzfloVar.zza());
            Zze.zze(bundle, new zzflw(this.zzd, this.zzb));
        } catch (RemoteException e4) {
            zzflx.zzb.zzb(e4, "dismiss overlay display from: %s", this.zzd.zzd);
            this.zzc.c(new RuntimeException(e4));
        }
    }
}
