package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbrq extends zzasw implements zzbrr {
    public zzbrq() {
        super("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    public static zzbrr zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        return iInterfaceQueryLocalInterface instanceof zzbrr ? (zzbrr) iInterfaceQueryLocalInterface : new zzbrp(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
            zzasx.zzc(parcel);
            zzf(arrayListCreateTypedArrayList);
        } else {
            if (i10 != 2) {
                return false;
            }
            String string = parcel.readString();
            zzasx.zzc(parcel);
            zze(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
