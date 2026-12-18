package com.google.android.gms.internal.ads;

import a.i;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdz extends zzasv implements zzbeb {
    public zzbdz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final sb.a zzb(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        return i.k(zzbg(2, parcelZza));
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzbs(String str, sb.a aVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, aVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzbt(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzbu(zzbdu zzbduVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbduVar);
        zzbh(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzbv(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzbw(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzc() {
        zzbh(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zzd(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbeb
    public final void zze(sb.a aVar, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeInt(i10);
        zzbh(5, parcelZza);
    }
}
