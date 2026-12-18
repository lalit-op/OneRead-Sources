package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbuy extends zzasw implements zzbuz {
    public zzbuy() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzbut zzburVar;
        switch (i10) {
            case 1:
                zzj();
                break;
            case 2:
                zzg();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzburVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    zzburVar = iInterfaceQueryLocalInterface instanceof zzbut ? (zzbut) iInterfaceQueryLocalInterface : new zzbur(strongBinder);
                }
                zzasx.zzc(parcel);
                zzk(zzburVar);
                break;
            case 4:
                int i12 = parcel.readInt();
                zzasx.zzc(parcel);
                zzh(i12);
                break;
            case 5:
                r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
                zzasx.zzc(parcel);
                zzi(r2Var);
                break;
            case 6:
                zzf();
                break;
            case 7:
                zze();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
