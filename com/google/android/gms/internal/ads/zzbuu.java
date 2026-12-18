package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.d2;
import wa.e2;
import wa.u1;
import wa.x1;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbuu extends zzasv implements zzbuw {
    public zzbuu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final Bundle zzb() {
        Parcel parcelZzbg = zzbg(9, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final e2 zzc() {
        Parcel parcelZzbg = zzbg(12, zza());
        e2 e2VarZzb = d2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return e2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final zzbut zzd() {
        zzbut zzburVar;
        Parcel parcelZzbg = zzbg(11, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzburVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
            zzburVar = iInterfaceQueryLocalInterface instanceof zzbut ? (zzbut) iInterfaceQueryLocalInterface : new zzbur(strongBinder);
        }
        parcelZzbg.recycle();
        return zzburVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final String zze() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzf(z3 z3Var, zzbvd zzbvdVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, zzbvdVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzg(z3 z3Var, zzbvd zzbvdVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, zzbvdVar);
        zzbh(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzh(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzi(u1 u1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, u1Var);
        zzbh(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzj(x1 x1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, x1Var);
        zzbh(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzk(zzbuz zzbuzVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbuzVar);
        zzbh(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzl(zzbvk zzbvkVar) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, zzbvkVar);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzm(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzn(sb.a aVar, boolean z10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final boolean zzo() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzp(zzbve zzbveVar) {
        throw null;
    }
}
