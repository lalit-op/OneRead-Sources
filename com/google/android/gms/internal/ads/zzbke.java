package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbke extends zzasv implements zzbkg {
    public zzbke(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbkg
    public final void zze(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkg
    public final void zzf(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkg
    public final void zzg(zzbka zzbkaVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbkaVar);
        zzbh(1, parcelZza);
    }
}
