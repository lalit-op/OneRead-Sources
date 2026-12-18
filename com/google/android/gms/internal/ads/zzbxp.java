package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbxp extends zzasv implements zzbxr {
    public zzbxp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zze(sb.a aVar, zzbxv zzbxvVar, zzbxo zzbxoVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, zzbxvVar);
        zzasx.zzg(parcelZza, zzbxoVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzf(zzbsa zzbsaVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzbsaVar);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzg(List list, sb.a aVar, zzbrr zzbrrVar) {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbrrVar);
        zzbh(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzh(List list, sb.a aVar, zzbrr zzbrrVar) {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbrrVar);
        zzbh(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzi(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzj(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzk(List list, sb.a aVar, zzbrr zzbrrVar) {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbrrVar);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbxr
    public final void zzl(List list, sb.a aVar, zzbrr zzbrrVar) {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbrrVar);
        zzbh(5, parcelZza);
    }
}
