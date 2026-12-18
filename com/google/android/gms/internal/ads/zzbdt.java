package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbdt extends zzasw implements zzbdu {
    public zzbdt() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        float fZze;
        IInterface iInterfaceZzi;
        zzbff zzbffVar;
        switch (i10) {
            case 2:
                fZze = zze();
                parcel2.writeNoException();
                parcel2.writeFloat(fZze);
                return true;
            case 3:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzj(aVarR);
                parcel2.writeNoException();
                return true;
            case 4:
                iInterfaceZzi = zzi();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzi);
                return true;
            case 5:
                fZze = zzg();
                parcel2.writeNoException();
                parcel2.writeFloat(fZze);
                return true;
            case 6:
                fZze = zzf();
                parcel2.writeNoException();
                parcel2.writeFloat(fZze);
                return true;
            case 7:
                iInterfaceZzi = zzh();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzi);
                return true;
            case 8:
                boolean zZzk = zzk();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzk);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbffVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    zzbffVar = iInterfaceQueryLocalInterface instanceof zzbff ? (zzbff) iInterfaceQueryLocalInterface : new zzbff(strongBinder);
                }
                zzasx.zzc(parcel);
                zzl(zzbffVar);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
