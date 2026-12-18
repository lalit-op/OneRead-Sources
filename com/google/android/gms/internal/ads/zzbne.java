package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbne extends zzasw implements zzbnf {
    public zzbne() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbnf zzf(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzbnf ? (zzbnf) iInterfaceQueryLocalInterface : new zzbnd(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzb;
        boolean zZze;
        if (i10 != 1) {
            if (i10 == 2) {
                String string = parcel.readString();
                zzasx.zzc(parcel);
                zZze = zze(string);
            } else if (i10 == 3) {
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                iInterfaceZzb = zzc(string2);
            } else {
                if (i10 != 4) {
                    return false;
                }
                String string3 = parcel.readString();
                zzasx.zzc(parcel);
                zZze = zzd(string3);
            }
            parcel2.writeNoException();
            zzasx.zzd(parcel2, zZze);
            return true;
        }
        String string4 = parcel.readString();
        zzasx.zzc(parcel);
        iInterfaceZzb = zzb(string4);
        parcel2.writeNoException();
        zzasx.zzg(parcel2, iInterfaceZzb);
        return true;
    }
}
