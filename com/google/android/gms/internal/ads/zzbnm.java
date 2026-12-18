package com.google.android.gms.internal.ads;

import a.i;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbnm extends zzasv implements zzbno {
    public zzbnm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbno
    public final sb.a zze() {
        return i.k(zzbg(1, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbno
    public final boolean zzf() {
        Parcel parcelZzbg = zzbg(2, zza());
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
