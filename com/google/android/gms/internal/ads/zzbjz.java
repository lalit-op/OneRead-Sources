package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbjz extends zzasw implements zzbka {
    public zzbjz() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzb;
        zzbkd zzbkbVar;
        if (i10 != 3) {
            if (i10 == 4) {
                zzd();
            } else if (i10 == 5) {
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbkbVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                    zzbkbVar = iInterfaceQueryLocalInterface instanceof zzbkd ? (zzbkd) iInterfaceQueryLocalInterface : new zzbkb(strongBinder);
                }
                zzasx.zzc(parcel);
                zzf(aVarR, zzbkbVar);
            } else if (i10 == 6) {
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zze(aVarR2);
            } else {
                if (i10 != 7) {
                    return false;
                }
                iInterfaceZzb = zzc();
            }
            parcel2.writeNoException();
            return true;
        }
        iInterfaceZzb = zzb();
        parcel2.writeNoException();
        zzasx.zzg(parcel2, iInterfaceZzb);
        return true;
    }
}
