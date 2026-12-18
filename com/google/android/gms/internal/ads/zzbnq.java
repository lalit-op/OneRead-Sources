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
public final class zzbnq extends zzasv {
    public zzbnq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    public final double zze() {
        Parcel parcelZzbg = zzbg(7, zza());
        double d = parcelZzbg.readDouble();
        parcelZzbg.recycle();
        return d;
    }

    public final Bundle zzf() {
        Parcel parcelZzbg = zzbg(15, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    public final h2 zzg() {
        Parcel parcelZzbg = zzbg(17, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    public final zzbdp zzh() {
        Parcel parcelZzbg = zzbg(19, zza());
        zzbdp zzbdpVarZzj = zzbdo.zzj(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdpVarZzj;
    }

    public final zzbdx zzi() {
        Parcel parcelZzbg = zzbg(5, zza());
        zzbdx zzbdxVarZzg = zzbdw.zzg(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdxVarZzg;
    }

    public final sb.a zzj() {
        return i.k(zzbg(18, zza()));
    }

    public final sb.a zzk() {
        return i.k(zzbg(20, zza()));
    }

    public final sb.a zzl() {
        return i.k(zzbg(21, zza()));
    }

    public final String zzm() {
        Parcel parcelZzbg = zzbg(4, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    public final String zzn() {
        Parcel parcelZzbg = zzbg(6, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    public final String zzo() {
        Parcel parcelZzbg = zzbg(2, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    public final String zzp() {
        Parcel parcelZzbg = zzbg(9, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    public final String zzq() {
        Parcel parcelZzbg = zzbg(8, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    public final List zzr() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList arrayListZzb = zzasx.zzb(parcelZzbg);
        parcelZzbg.recycle();
        return arrayListZzb;
    }

    public final void zzs(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(11, parcelZza);
    }

    public final void zzt() {
        zzbh(10, zza());
    }

    public final void zzu(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(12, parcelZza);
    }

    public final void zzv(sb.a aVar, sb.a aVar2, sb.a aVar3) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        zzasx.zzg(parcelZza, aVar3);
        zzbh(22, parcelZza);
    }

    public final void zzw(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(16, parcelZza);
    }

    public final boolean zzx() {
        Parcel parcelZzbg = zzbg(14, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    public final boolean zzy() {
        Parcel parcelZzbg = zzbg(13, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
