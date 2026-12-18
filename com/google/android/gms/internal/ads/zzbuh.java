package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbuh extends zzasv implements zzbuj {
    public zzbuh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zze(zzbud zzbudVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbudVar);
        zzbh(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzf() {
        zzbh(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzg(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzh() {
        zzbh(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzi() {
        zzbh(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzj() {
        zzbh(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzk() {
        zzbh(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzl() {
        zzbh(3, zza());
    }
}
