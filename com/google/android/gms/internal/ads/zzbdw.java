package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbdw extends zzasw implements zzbdx {
    public zzbdw() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public static zzbdx zzg(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof zzbdx ? (zzbdx) iInterfaceQueryLocalInterface : new zzbdv(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        int iZzd;
        if (i10 == 1) {
            sb.a aVarZzf = zzf();
            parcel2.writeNoException();
            zzasx.zzg(parcel2, aVarZzf);
        } else if (i10 == 2) {
            Uri uriZze = zze();
            parcel2.writeNoException();
            zzasx.zzf(parcel2, uriZze);
        } else if (i10 != 3) {
            if (i10 == 4) {
                iZzd = zzd();
            } else {
                if (i10 != 5) {
                    return false;
                }
                iZzd = zzc();
            }
            parcel2.writeNoException();
            parcel2.writeInt(iZzd);
        } else {
            double dZzb = zzb();
            parcel2.writeNoException();
            parcel2.writeDouble(dZzb);
        }
        return true;
    }
}
