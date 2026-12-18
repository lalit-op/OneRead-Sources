package com.google.android.gms.internal.ads;

import a.i;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import wa.g2;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbep extends zzasv implements zzber {
    public zzbep(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final h2 zze() {
        Parcel parcelZzbg = zzbg(7, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final zzbdu zzf() {
        zzbdu zzbdsVar;
        Parcel parcelZzbg = zzbg(16, zza());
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

    @Override // com.google.android.gms.internal.ads.zzber
    public final zzbdx zzg(String str) {
        zzbdx zzbdvVar;
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbg = zzbg(2, parcelZza);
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

    @Override // com.google.android.gms.internal.ads.zzber
    public final sb.a zzh() {
        return i.k(zzbg(9, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final String zzi() {
        Parcel parcelZzbg = zzbg(4, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final String zzj(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        Parcel parcelZzbg = zzbg(1, parcelZza);
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final List zzk() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList<String> arrayListCreateStringArrayList = parcelZzbg.createStringArrayList();
        parcelZzbg.recycle();
        return arrayListCreateStringArrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzl() {
        zzbh(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzm() {
        zzbh(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzn(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbh(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzo() {
        zzbh(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final void zzp(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzq() {
        Parcel parcelZzbg = zzbg(12, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzr(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        Parcel parcelZzbg = zzbg(10, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzber
    public final boolean zzs() {
        Parcel parcelZzbg = zzbg(13, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
