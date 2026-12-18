package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbou extends zzasv implements zzbow {
    public zzbou(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zze(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString("Adapter returned null.");
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zzf(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zzg(zzbnu zzbnuVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbnuVar);
        zzbh(1, parcelZza);
    }
}
