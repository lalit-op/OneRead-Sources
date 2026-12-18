package com.google.android.gms.internal.ads;

import a.i;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbdv extends zzasv implements zzbdx {
    public zzbdv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    @Override // com.google.android.gms.internal.ads.zzbdx
    public final double zzb() {
        Parcel parcelZzbg = zzbg(3, zza());
        double d = parcelZzbg.readDouble();
        parcelZzbg.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbdx
    public final int zzc() {
        Parcel parcelZzbg = zzbg(5, zza());
        int i10 = parcelZzbg.readInt();
        parcelZzbg.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzbdx
    public final int zzd() {
        Parcel parcelZzbg = zzbg(4, zza());
        int i10 = parcelZzbg.readInt();
        parcelZzbg.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzbdx
    public final Uri zze() {
        Parcel parcelZzbg = zzbg(2, zza());
        Uri uri = (Uri) zzasx.zza(parcelZzbg, Uri.CREATOR);
        parcelZzbg.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbdx
    public final sb.a zzf() {
        return i.k(zzbg(1, zza()));
    }
}
