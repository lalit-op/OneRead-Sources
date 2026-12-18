package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import ya.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdwy extends zzbtf {
    final /* synthetic */ zzdwz zza;

    public zzdwy(zzdwz zzdwzVar) {
        this.zza = zzdwzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtg
    public final void zze(u uVar) {
        zzbzs zzbzsVar = this.zza.zza;
        uVar.getClass();
        zzbzsVar.zze(new com.google.android.gms.ads.internal.util.zzay(uVar.f19224a, uVar.f19225b));
    }

    @Override // com.google.android.gms.internal.ads.zzbtg
    public final void zzf(ParcelFileDescriptor parcelFileDescriptor) {
        this.zza.zza.zzd(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
    }
}
