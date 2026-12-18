package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzavs extends zzasv {
    public zzavs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzavq zzavqVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzavqVar);
        Parcel parcelZzbg = zzbg(3, parcelZza);
        long j10 = parcelZzbg.readLong();
        parcelZzbg.recycle();
        return j10;
    }

    public final zzavn zzf(zzavq zzavqVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzavqVar);
        Parcel parcelZzbg = zzbg(1, parcelZza);
        zzavn zzavnVar = (zzavn) zzasx.zza(parcelZzbg, zzavn.CREATOR);
        parcelZzbg.recycle();
        return zzavnVar;
    }

    public final zzavn zzg(zzavq zzavqVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzavqVar);
        Parcel parcelZzbg = zzbg(2, parcelZza);
        zzavn zzavnVar = (zzavn) zzasx.zza(parcelZzbg, zzavn.CREATOR);
        parcelZzbg.recycle();
        return zzavnVar;
    }
}
