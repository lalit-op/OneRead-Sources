package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbux extends zzasv implements zzbuz {
    public zzbux(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zze() {
        zzbh(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzf() {
        zzbh(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzg() {
        zzbh(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzh(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzi(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzj() {
        zzbh(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuz
    public final void zzk(zzbut zzbutVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbutVar);
        zzbh(3, parcelZza);
    }
}
