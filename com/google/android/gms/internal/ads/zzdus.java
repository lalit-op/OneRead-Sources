package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import ya.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdus extends zzbti {
    final /* synthetic */ zzdut zza;

    public zzdus(zzdut zzdutVar) {
        this.zza = zzdutVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zze(u uVar) {
        zzbzs zzbzsVar = this.zza.zza;
        uVar.getClass();
        zzbzsVar.zze(new com.google.android.gms.ads.internal.util.zzay(uVar.f19224a, uVar.f19225b));
    }

    @Override // com.google.android.gms.internal.ads.zzbtj
    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza.zza.zzd(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
    }
}
