package com.google.android.gms.internal.ads;

import a.i;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import wa.d2;
import wa.e2;
import wa.g2;
import wa.h2;
import wa.k1;
import wa.n1;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfs extends zzasv implements zzbfu {
    public zzbfs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzA() {
        zzbh(28, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzB(Bundle bundle) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, bundle);
        zzbh(17, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzC() {
        zzbh(27, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzD(k1 k1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, k1Var);
        zzbh(26, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzE(x1 x1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, x1Var);
        zzbh(32, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzF(zzbfr zzbfrVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbfrVar);
        zzbh(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final boolean zzG() {
        Parcel parcelZzbg = zzbg(30, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final boolean zzH() {
        Parcel parcelZzbg = zzbg(24, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final boolean zzI(Bundle bundle) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, bundle);
        Parcel parcelZzbg = zzbg(16, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final double zze() {
        Parcel parcelZzbg = zzbg(8, zza());
        double d = parcelZzbg.readDouble();
        parcelZzbg.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final Bundle zzf() {
        Parcel parcelZzbg = zzbg(20, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final e2 zzg() {
        Parcel parcelZzbg = zzbg(31, zza());
        e2 e2VarZzb = d2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return e2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final h2 zzh() {
        Parcel parcelZzbg = zzbg(11, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final zzbdp zzi() {
        zzbdp zzbdnVar;
        Parcel parcelZzbg = zzbg(14, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbdnVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zzbdnVar = iInterfaceQueryLocalInterface instanceof zzbdp ? (zzbdp) iInterfaceQueryLocalInterface : new zzbdn(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbdnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final zzbdu zzj() {
        zzbdu zzbdsVar;
        Parcel parcelZzbg = zzbg(29, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbdsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            zzbdsVar = iInterfaceQueryLocalInterface instanceof zzbdu ? (zzbdu) iInterfaceQueryLocalInterface : new zzbds(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbdsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final zzbdx zzk() {
        zzbdx zzbdvVar;
        Parcel parcelZzbg = zzbg(5, zza());
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            zzbdvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzbdvVar = iInterfaceQueryLocalInterface instanceof zzbdx ? (zzbdx) iInterfaceQueryLocalInterface : new zzbdv(strongBinder);
        }
        parcelZzbg.recycle();
        return zzbdvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final sb.a zzl() {
        return i.k(zzbg(19, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final sb.a zzm() {
        return i.k(zzbg(18, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzn() {
        Parcel parcelZzbg = zzbg(7, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzo() {
        Parcel parcelZzbg = zzbg(4, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzp() {
        Parcel parcelZzbg = zzbg(6, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzq() {
        Parcel parcelZzbg = zzbg(2, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzr() {
        Parcel parcelZzbg = zzbg(12, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzs() {
        Parcel parcelZzbg = zzbg(10, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final String zzt() {
        Parcel parcelZzbg = zzbg(9, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final List zzu() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList arrayListZzb = zzasx.zzb(parcelZzbg);
        parcelZzbg.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final List zzv() {
        Parcel parcelZzbg = zzbg(23, zza());
        ArrayList arrayListZzb = zzasx.zzb(parcelZzbg);
        parcelZzbg.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzw() {
        zzbh(22, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzx() {
        zzbh(13, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzy(n1 n1Var) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, n1Var);
        zzbh(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbfu
    public final void zzz(Bundle bundle) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, bundle);
        zzbh(15, parcelZza);
    }
}
