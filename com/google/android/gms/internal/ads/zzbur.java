package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbur extends zzasv implements zzbut {
    public zzbur(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzbut
    public final int zze() {
        Parcel parcelZzbg = zzbg(2, zza());
        int i10 = parcelZzbg.readInt();
        parcelZzbg.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzbut
    public final String zzf() {
        Parcel parcelZzbg = zzbg(1, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }
}
