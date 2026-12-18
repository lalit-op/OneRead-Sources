package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzboo extends zzasv implements zzboq {
    public zzboo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zze(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString("Adapter returned null.");
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzf(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzg(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzboq
    public final void zzh(zzbno zzbnoVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbnoVar);
        zzbh(4, parcelZza);
    }
}
