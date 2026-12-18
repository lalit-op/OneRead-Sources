package com.google.android.gms.internal.ads;

import a.i;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import wa.g2;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbns extends zzasv implements zzbnu {
    public zzbns(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final boolean zzA() {
        Parcel parcelZzbg = zzbg(18, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final boolean zzB() {
        Parcel parcelZzbg = zzbg(17, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final double zze() {
        Parcel parcelZzbg = zzbg(8, zza());
        double d = parcelZzbg.readDouble();
        parcelZzbg.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzf() {
        Parcel parcelZzbg = zzbg(23, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzg() {
        Parcel parcelZzbg = zzbg(25, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final float zzh() {
        Parcel parcelZzbg = zzbg(24, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final Bundle zzi() {
        Parcel parcelZzbg = zzbg(16, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final h2 zzj() {
        Parcel parcelZzbg = zzbg(11, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final zzbdp zzk() {
        Parcel parcelZzbg = zzbg(12, zza());
        zzbdp zzbdpVarZzj = zzbdo.zzj(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdpVarZzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final zzbdx zzl() {
        Parcel parcelZzbg = zzbg(5, zza());
        zzbdx zzbdxVarZzg = zzbdw.zzg(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdxVarZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzm() {
        return i.k(zzbg(13, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzn() {
        return i.k(zzbg(14, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final sb.a zzo() {
        return i.k(zzbg(15, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzp() {
        Parcel parcelZzbg = zzbg(7, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzq() {
        Parcel parcelZzbg = zzbg(4, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzr() {
        Parcel parcelZzbg = zzbg(6, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzs() {
        Parcel parcelZzbg = zzbg(2, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzt() {
        Parcel parcelZzbg = zzbg(10, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final String zzu() {
        Parcel parcelZzbg = zzbg(9, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final List zzv() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList arrayListZzb = zzasx.zzb(parcelZzbg);
        parcelZzbg.recycle();
        return arrayListZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzw(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzx() {
        zzbh(19, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzy(sb.a aVar, sb.a aVar2, sb.a aVar3) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        zzasx.zzg(parcelZza, aVar3);
        zzbh(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzz(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(22, parcelZza);
    }
}
