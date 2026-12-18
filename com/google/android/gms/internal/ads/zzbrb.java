package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbrb extends zzasw implements zzbrc {
    public zzbrb() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    public static zzbrc zzF(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
        return iInterfaceQueryLocalInterface instanceof zzbrc ? (zzbrc) iInterfaceQueryLocalInterface : new zzbra(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 1:
                Bundle bundle = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzk(bundle);
                break;
            case 2:
                break;
            case 3:
                zzr();
                break;
            case 4:
                zzp();
                break;
            case 5:
                zzn();
                break;
            case 6:
                Bundle bundle2 = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzq(bundle2);
                parcel2.writeNoException();
                zzasx.zzf(parcel2, bundle2);
                return true;
            case 7:
                zzs();
                break;
            case 8:
                zzl();
                break;
            case 9:
                zzv();
                break;
            case 10:
                zzh();
                break;
            case 11:
                boolean zZzE = zzE();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzE);
                return true;
            case 12:
                parcel.readInt();
                parcel.readInt();
                zzasx.zzc(parcel);
                break;
            case 13:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzj(aVarR);
                break;
            case 14:
                zzt();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
