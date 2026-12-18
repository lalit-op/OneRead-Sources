package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbox extends zzasv implements zzboz {
    public zzbox(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    public final void zze(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString("Adapter returned null.");
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    public final void zzf(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    public final void zzg() {
        zzbh(2, zza());
    }
}
