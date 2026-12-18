package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbum extends zzasv implements zzbuo {
    public zzbum(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zze(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzf(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzg(sb.a aVar, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeInt(i10);
        zzbh(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzh(sb.a aVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzi(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzj(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzk(sb.a aVar, int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzl(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzm(sb.a aVar, zzbup zzbupVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, zzbupVar);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzn(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuo
    public final void zzo(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(5, parcelZza);
    }
}
