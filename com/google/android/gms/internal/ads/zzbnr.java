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
public final class zzbnr extends zzasv {
    public zzbnr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    public final Bundle zze() {
        Parcel parcelZzbg = zzbg(13, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    public final h2 zzf() {
        Parcel parcelZzbg = zzbg(16, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    public final zzbdp zzg() {
        Parcel parcelZzbg = zzbg(19, zza());
        zzbdp zzbdpVarZzj = zzbdo.zzj(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdpVarZzj;
    }

    public final zzbdx zzh() {
        Parcel parcelZzbg = zzbg(5, zza());
        zzbdx zzbdxVarZzg = zzbdw.zzg(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbdxVarZzg;
    }

    public final sb.a zzi() {
        return i.k(zzbg(15, zza()));
    }

    public final sb.a zzj() {
        return i.k(zzbg(20, zza()));
    }

    public final sb.a zzk() {
        return i.k(zzbg(21, zza()));
    }

    public final String zzl() {
        Parcel parcelZzbg = zzbg(7, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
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

    public final List zzp() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList arrayListZzb = zzasx.zzb(parcelZzbg);
        parcelZzbg.recycle();
        return arrayListZzb;
    }

    public final void zzq(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(9, parcelZza);
    }

    public final void zzr() {
        zzbh(8, zza());
    }

    public final void zzs(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(10, parcelZza);
    }

    public final void zzt(sb.a aVar, sb.a aVar2, sb.a aVar3) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        zzasx.zzg(parcelZza, aVar3);
        zzbh(22, parcelZza);
    }

    public final void zzu(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(14, parcelZza);
    }

    public final boolean zzv() {
        Parcel parcelZzbg = zzbg(12, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    public final boolean zzw() {
        Parcel parcelZzbg = zzbg(11, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
