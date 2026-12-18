package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdf extends zzasv {
    public zzbdf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    public final void zze(zzbsm zzbsmVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbsmVar);
        zzbh(1, parcelZza);
    }
}
