package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbsy extends zzasw implements zzbsz {
    public zzbsy() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzbtj zzbthVar = null;
        if (i10 != 1) {
            if (i10 == 2) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    if (iInterfaceQueryLocalInterface instanceof zzbta) {
                    }
                }
                zzasx.zzc(parcel);
            } else if (i10 == 4) {
                zzbtn zzbtnVar = (zzbtn) zzasx.zza(parcel, zzbtn.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbthVar = iInterfaceQueryLocalInterface2 instanceof zzbtj ? (zzbtj) iInterfaceQueryLocalInterface2 : new zzbth(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzg(zzbtnVar, zzbthVar);
            } else if (i10 == 5) {
                zzbtn zzbtnVar2 = (zzbtn) zzasx.zza(parcel, zzbtn.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbthVar = iInterfaceQueryLocalInterface3 instanceof zzbtj ? (zzbtj) iInterfaceQueryLocalInterface3 : new zzbth(strongBinder3);
                }
                zzasx.zzc(parcel);
                zzf(zzbtnVar2, zzbthVar);
            } else if (i10 == 6) {
                zzbtn zzbtnVar3 = (zzbtn) zzasx.zza(parcel, zzbtn.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbthVar = iInterfaceQueryLocalInterface4 instanceof zzbtj ? (zzbtj) iInterfaceQueryLocalInterface4 : new zzbth(strongBinder4);
                }
                zzasx.zzc(parcel);
                zze(zzbtnVar3, zzbthVar);
            } else {
                if (i10 != 7) {
                    return false;
                }
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    zzbthVar = iInterfaceQueryLocalInterface5 instanceof zzbtj ? (zzbtj) iInterfaceQueryLocalInterface5 : new zzbth(strongBinder5);
                }
                zzasx.zzc(parcel);
                zzh(string, zzbthVar);
            }
            parcel2.writeNoException();
        } else {
            zzasx.zzc(parcel);
            parcel2.writeNoException();
            zzasx.zzf(parcel2, null);
        }
        return true;
    }
}
