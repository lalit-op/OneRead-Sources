package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbra extends zzasv implements zzbrc {
    public zzbra(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final boolean zzE() {
        Parcel parcelZzbg = zzbg(11, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzg(int i10, int i11, Intent intent) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        parcelZza.writeInt(i11);
        zzasx.zze(parcelZza, intent);
        zzbh(12, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzh() {
        zzbh(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzj(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzk(Bundle bundle) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, bundle);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzl() {
        zzbh(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzn() {
        zzbh(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzo() {
        zzbh(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzp() {
        zzbh(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzq(Bundle bundle) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, bundle);
        Parcel parcelZzbg = zzbg(6, parcelZza);
        if (parcelZzbg.readInt() != 0) {
            bundle.readFromParcel(parcelZzbg);
        }
        parcelZzbg.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzr() {
        zzbh(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzs() {
        zzbh(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzt() {
        zzbh(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrc
    public final void zzv() {
        zzbh(9, zza());
    }
}
