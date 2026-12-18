package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjs extends zzasv implements zzfju {
    public zzfjs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zze(sb.a aVar, String str, String str2) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        parcelZza.writeString(null);
        zzbh(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zzf() {
        zzbh(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zzg(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zzh(int[] iArr) {
        Parcel parcelZza = zza();
        parcelZza.writeIntArray(null);
        zzbh(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zzi(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    public final void zzj(byte[] bArr) {
        Parcel parcelZza = zza();
        parcelZza.writeByteArray(bArr);
        zzbh(5, parcelZza);
    }
}
