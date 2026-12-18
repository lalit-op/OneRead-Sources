package com.google.android.gms.internal.ads;

import a.i;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;
import wa.e4;
import wa.g2;
import wa.h2;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbng extends zzasv implements zzbni {
    public zzbng(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzA(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(28, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzB(z3 z3Var, String str, String str2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzC(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(32, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzD(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzE() {
        zzbh(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzF() {
        zzbh(9, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzG(boolean z10) {
        Parcel parcelZza = zza();
        zzasx.zzd(parcelZza, z10);
        zzbh(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzH(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(39, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzI() {
        zzbh(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzJ(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(37, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzK(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(30, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzL() {
        zzbh(12, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final boolean zzM() {
        Parcel parcelZzbg = zzbg(22, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final boolean zzN() {
        Parcel parcelZzbg = zzbg(13, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnq zzO() {
        zzbnq zzbnqVar;
        Parcel parcelZzbg = zzbg(15, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbnqVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            zzbnqVar = iInterfaceQueryLocalInterface instanceof zzbnq ? (zzbnq) iInterfaceQueryLocalInterface : new zzbnq(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbnqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnr zzP() {
        zzbnr zzbnrVar;
        Parcel parcelZzbg = zzbg(16, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbnrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            zzbnrVar = iInterfaceQueryLocalInterface instanceof zzbnr ? (zzbnr) iInterfaceQueryLocalInterface : new zzbnr(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbnrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zze() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final Bundle zzg() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final h2 zzh() {
        Parcel parcelZzbg = zzbg(26, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzber zzi() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbno zzj() {
        zzbno zzbnmVar;
        Parcel parcelZzbg = zzbg(36, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbnmVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            zzbnmVar = iInterfaceQueryLocalInterface instanceof zzbno ? (zzbno) iInterfaceQueryLocalInterface : new zzbnm(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbnmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbnu zzk() {
        zzbnu zzbnsVar;
        Parcel parcelZzbg = zzbg(27, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbnsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            zzbnsVar = iInterfaceQueryLocalInterface instanceof zzbnu ? (zzbnu) iInterfaceQueryLocalInterface : new zzbns(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbnsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbpq zzl() {
        Parcel parcelZzbg = zzbg(33, zza());
        zzbpq zzbpqVar = (zzbpq) zzasx.zza(parcelZzbg, zzbpq.CREATOR);
        parcelZzbg.recycle();
        return zzbpqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final zzbpq zzm() {
        Parcel parcelZzbg = zzbg(34, zza());
        zzbpq zzbpqVar = (zzbpq) zzasx.zza(parcelZzbg, zzbpq.CREATOR);
        parcelZzbg.recycle();
        return zzbpqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final sb.a zzn() {
        return i.k(zzbg(2, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzo() {
        zzbh(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzp(sb.a aVar, z3 z3Var, String str, zzbuo zzbuoVar, String str2) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(null);
        zzasx.zzg(parcelZza, zzbuoVar);
        parcelZza.writeString(str2);
        zzbh(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzq(sb.a aVar, zzbjp zzbjpVar, List list) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbjpVar);
        parcelZza.writeTypedList(list);
        zzbh(31, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzr(sb.a aVar, zzbuo zzbuoVar, List list) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbuoVar);
        parcelZza.writeStringList(list);
        zzbh(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzs(z3 z3Var, String str) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        zzbh(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzt(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(38, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzu(sb.a aVar, e4 e4Var, z3 z3Var, String str, zzbnl zzbnlVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzv(sb.a aVar, e4 e4Var, z3 z3Var, String str, String str2, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzw(sb.a aVar, e4 e4Var, z3 z3Var, String str, String str2, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(35, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzx(sb.a aVar, z3 z3Var, String str, zzbnl zzbnlVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzy(sb.a aVar, z3 z3Var, String str, String str2, zzbnl zzbnlVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzbh(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbni
    public final void zzz(sb.a aVar, z3 z3Var, String str, String str2, zzbnl zzbnlVar, zzbdl zzbdlVar, List list) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, z3Var);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzasx.zzg(parcelZza, zzbnlVar);
        zzasx.zze(parcelZza, zzbdlVar);
        parcelZza.writeStringList(list);
        zzbh(14, parcelZza);
    }
}
