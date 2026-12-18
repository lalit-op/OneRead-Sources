package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import wa.n0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfg extends zzasv implements zzbfi {
    public zzbfg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbfi
    public final void zze(n0 n0Var, sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, n0Var);
        zzasx.zzg(parcelZza, aVar);
        zzbh(1, parcelZza);
    }
}
