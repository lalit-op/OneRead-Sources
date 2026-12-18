package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.w1;
import wa.x1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaux extends zzasw implements zzauy {
    public zzaux() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZze;
        zzavf zzavdVar;
        switch (i10) {
            case 2:
                iInterfaceZze = zze();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZze);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                    if (iInterfaceQueryLocalInterface instanceof zzavc) {
                    }
                }
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zzavdVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    zzavdVar = iInterfaceQueryLocalInterface2 instanceof zzavf ? (zzavf) iInterfaceQueryLocalInterface2 : new zzavd(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzi(aVarR, zzavdVar);
                parcel2.writeNoException();
                return true;
            case 5:
                iInterfaceZze = zzf();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZze);
                return true;
            case 6:
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzg(zZzh);
                parcel2.writeNoException();
                return true;
            case 7:
                x1 x1VarR = w1.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzh(x1VarR);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
