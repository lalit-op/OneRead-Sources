package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbea extends zzasw implements zzbeb {
    public zzbea() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    public static zzbeb zzbx(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
        return iInterfaceQueryLocalInterface instanceof zzbeb ? (zzbeb) iInterfaceQueryLocalInterface : new zzbdz(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzbdu zzbdsVar;
        switch (i10) {
            case 1:
                String string = parcel.readString();
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzbs(string, aVarR);
                break;
            case 2:
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                sb.a aVarZzb = zzb(string2);
                parcel2.writeNoException();
                zzasx.zzg(parcel2, aVarZzb);
                return true;
            case 3:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzbw(aVarR2);
                break;
            case 4:
                zzc();
                break;
            case 5:
                sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                parcel.readInt();
                zzasx.zzc(parcel);
                break;
            case 6:
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzbt(aVarR3);
                break;
            case 7:
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzd(aVarR4);
                break;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzbdsVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    zzbdsVar = iInterfaceQueryLocalInterface instanceof zzbdu ? (zzbdu) iInterfaceQueryLocalInterface : new zzbds(strongBinder);
                }
                zzasx.zzc(parcel);
                zzbu(zzbdsVar);
                break;
            case 9:
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzbv(aVarR5);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
