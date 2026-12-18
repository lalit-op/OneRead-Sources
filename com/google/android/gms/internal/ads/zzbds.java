package com.google.android.gms.internal.ads;

import a.i;
import android.os.IBinder;
import android.os.Parcel;
import wa.g2;
import wa.h2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbds extends zzasv implements zzbdu {
    public zzbds(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zze() {
        Parcel parcelZzbg = zzbg(2, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zzf() {
        Parcel parcelZzbg = zzbg(6, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final float zzg() {
        Parcel parcelZzbg = zzbg(5, zza());
        float f10 = parcelZzbg.readFloat();
        parcelZzbg.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final h2 zzh() {
        Parcel parcelZzbg = zzbg(7, zza());
        h2 h2VarZzb = g2.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return h2VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final sb.a zzi() {
        return i.k(zzbg(4, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final void zzj(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final boolean zzk() {
        Parcel parcelZzbg = zzbg(8, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzbdu
    public final void zzl(zzbff zzbffVar) {
        throw null;
    }
}
