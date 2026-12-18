package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbeg extends zzasw implements zzbeh {
    public zzbeg() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    public static zzbeh zze(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
        return iInterfaceQueryLocalInterface instanceof zzbeh ? (zzbeh) iInterfaceQueryLocalInterface : new zzbef(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            zzasx.zzc(parcel);
            zzc(aVarR);
        } else if (i10 == 2) {
            zzd();
        } else {
            if (i10 != 3) {
                return false;
            }
            sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            zzasx.zzc(parcel);
            zzb(aVarR2);
        }
        parcel2.writeNoException();
        return true;
    }
}
