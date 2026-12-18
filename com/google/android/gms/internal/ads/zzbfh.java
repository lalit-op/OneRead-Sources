package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.m0;
import wa.n0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbfh extends zzasw implements zzbfi {
    public zzbfh() {
        super("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    public static zzbfi zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
        return iInterfaceQueryLocalInterface instanceof zzbfi ? (zzbfi) iInterfaceQueryLocalInterface : new zzbfg(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        n0 n0VarZzac = m0.zzac(parcel.readStrongBinder());
        sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
        zzasx.zzc(parcel);
        zze(n0VarZzac, aVarR);
        parcel2.writeNoException();
        return true;
    }
}
