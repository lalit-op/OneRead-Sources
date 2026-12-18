package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqt extends zzasv implements zzbqv {
    public zzbqt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zze(Intent intent) {
        Parcel parcelZza = zza();
        zzasx.zze(parcelZza, intent);
        zzbh(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zzf() {
        zzbh(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final void zzg(sb.a aVar, String str, String str2) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzbh(2, parcelZza);
    }
}
