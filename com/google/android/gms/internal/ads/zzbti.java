package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import ya.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbti extends zzasw implements zzbtj {
    public zzbti() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzasx.zza(parcel, ParcelFileDescriptor.CREATOR);
            zzasx.zzc(parcel);
            zzf(parcelFileDescriptor);
        } else {
            if (i10 != 2) {
                return false;
            }
            u uVar = (u) zzasx.zza(parcel, u.CREATOR);
            zzasx.zzc(parcel);
            zze(uVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
