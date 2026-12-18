package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnj extends zzasv implements zzbnl {
    public zzbnj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zze() {
        zzbh(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzf() {
        zzbh(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzg(int i10) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzh(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzi(int i10, String str) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i10);
        parcelZza.writeString(str);
        zzbh(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzj(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzk(r2 r2Var) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, r2Var);
        zzbh(24, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzl(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbh(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzm() {
        zzbh(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzn() {
        zzbh(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzo() {
        zzbh(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzp() {
        zzbh(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzq(String str, String str2) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzbh(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzr(zzber zzberVar, String str) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzberVar);
        parcelZza.writeString(str);
        zzbh(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzs(zzbup zzbupVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzt(zzbut zzbutVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbutVar);
        zzbh(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzu() {
        zzbh(18, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzv() {
        zzbh(11, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzw() {
        zzbh(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzx() {
        zzbh(20, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnl
    public final void zzy() {
        zzbh(13, zza());
    }
}
