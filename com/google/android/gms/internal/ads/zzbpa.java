package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import wa.e4;
import wa.g2;
import wa.h2;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpa extends zzasv implements zzbpc {
    public zzbpa(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final h2 zze() {
        Parcel parcelZzbg = zzbg(5, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final zzbpq zzf() {
        Parcel parcelZzbg = zzbg(2, zza());
        zzbpq zzbpqVar = (zzbpq) zzasx.zza(parcelZzbg, zzbpq.CREATOR);
        parcelZzbg.recycle();
        return zzbpqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final zzbpq zzg() {
        Parcel parcelZzbg = zzbg(3, zza());
        zzbpq zzbpqVar = (zzbpq) zzasx.zza(parcelZzbg, zzbpq.CREATOR);
        parcelZzbg.recycle();
        return zzbpqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzh(sb.a aVar, String str, Bundle bundle, Bundle bundle2, e4 e4Var, zzbpf zzbpfVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        zzasx.zze(parcelZza, bundle);
        zzasx.zze(parcelZza, bundle2);
        zzasx.zze(parcelZza, e4Var);
        zzasx.zzg(parcelZza, zzbpfVar);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzi(String str, String str2, z3 z3Var, sb.a aVar, zzbon zzbonVar, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbonVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzj(String str, String str2, z3 z3Var, sb.a aVar, zzboq zzboqVar, zzbnl zzbnlVar, e4 e4Var) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzboqVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzasx.zze(parcelZza, e4Var);
        zzbh(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzk(String str, String str2, z3 z3Var, sb.a aVar, zzboq zzboqVar, zzbnl zzbnlVar, e4 e4Var) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzboqVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzasx.zze(parcelZza, e4Var);
        zzbh(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzl(String str, String str2, z3 z3Var, sb.a aVar, zzbot zzbotVar, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbotVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzm(String str, String str2, z3 z3Var, sb.a aVar, zzbow zzbowVar, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbowVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(18, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzn(String str, String str2, z3 z3Var, sb.a aVar, zzbow zzbowVar, zzbnl zzbnlVar, zzbdl zzbdlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbowVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzasx.zze(parcelZza, zzbdlVar);
        zzbh(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzo(String str, String str2, z3 z3Var, sb.a aVar, zzboz zzbozVar, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbozVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzp(String str, String str2, z3 z3Var, sb.a aVar, zzboz zzbozVar, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zze(parcelZza, z3Var);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbozVar);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void zzq(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbh(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzr(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        Parcel parcelZzbg = zzbg(24, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzs(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        Parcel parcelZzbg = zzbg(15, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final boolean zzt(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        Parcel parcelZzbg = zzbg(17, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
