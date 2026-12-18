package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbje extends zzasv {
    public zzbje(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzbiy zzbiyVar, zzbjd zzbjdVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzbiyVar);
        zzasx.zzg(parcelZza, zzbjdVar);
        zzbi(2, parcelZza);
    }
}
