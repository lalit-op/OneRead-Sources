package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzasy extends zzasv implements zzata {
    public zzasy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zze(sb.a aVar, String str) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString("GMA_SDK");
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zzf() {
        zzbh(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zzg(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zzh(int[] iArr) {
        Parcel parcelZza = zza();
        parcelZza.writeIntArray(null);
        zzbh(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zzi(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(0);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzata
    public final void zzj(byte[] bArr) {
        Parcel parcelZza = zza();
        parcelZza.writeByteArray(bArr);
        zzbh(5, parcelZza);
    }
}
