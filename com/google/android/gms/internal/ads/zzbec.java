package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbec extends zzasv implements zzbee {
    public zzbec(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final IBinder zze(sb.a aVar, sb.a aVar2, sb.a aVar3, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        zzasx.zzg(parcelZza, aVar3);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(1, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        parcelZzbg.recycle();
        return strongBinder;
    }
}
