package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.Parcel;
import hb.c;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zza {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appset.internal.IAppSetService");
    }

    public final void zzc(c cVar, zzf zzfVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, cVar);
        zzc.zzc(parcelZza, zzfVar);
        zzb(1, parcelZza);
    }
}
