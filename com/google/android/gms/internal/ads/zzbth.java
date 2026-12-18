package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import ya.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbth extends zzasv implements zzbtj {
    public zzbth(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zze(u uVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, uVar);
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, parcelFileDescriptor);
        zzbh(1, parcelZza);
    }
}
