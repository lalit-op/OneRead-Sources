package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
final class zzflv extends zzfml {
    final /* synthetic */ zzfme zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzfmc zzc;
    final /* synthetic */ h zzd;
    final /* synthetic */ zzflx zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzflv(zzflx zzflxVar, h hVar, zzfme zzfmeVar, int i10, zzfmc zzfmcVar, h hVar2) {
        super(hVar);
        this.zze = zzflxVar;
        this.zza = zzfmeVar;
        this.zzb = i10;
        this.zzc = zzfmcVar;
        this.zzd = hVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfmh] */
    @Override // com.google.android.gms.internal.ads.zzfml
    public final void zza() {
        try {
            ?? Zze = this.zze.zza.zze();
            zzfme zzfmeVar = this.zza;
            String str = this.zze.zzd;
            int i10 = this.zzb;
            Bundle bundle = new Bundle();
            bundle.putString("sessionToken", zzfmeVar.zzb());
            bundle.putInt("displayMode", i10);
            bundle.putString("callerPackage", str);
            bundle.putString("appId", zzfmeVar.zza());
            Zze.zzg(bundle, new zzflw(this.zze, this.zzc));
        } catch (RemoteException e4) {
            zzflx.zzb.zzb(e4, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(this.zzb), this.zze.zzd);
            this.zzd.c(new RuntimeException(e4));
        }
    }
}
