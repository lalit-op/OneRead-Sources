package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbet extends zzasv implements zzbev {
    public zzbet(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbev
    public final void zze(zzbem zzbemVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, zzbemVar);
        zzbh(1, parcelZza);
    }
}
