package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbnt extends zzasw implements zzbnu {
    public zzbnt() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    public static zzbnu zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        return iInterfaceQueryLocalInterface instanceof zzbnu ? (zzbnu) iInterfaceQueryLocalInterface : new zzbns(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZzs;
        IInterface iInterfaceZzl;
        boolean zZzB;
        float fZzf;
        switch (i10) {
            case 2:
                strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 3:
                List listZzv = zzv();
                parcel2.writeNoException();
                parcel2.writeList(listZzv);
                return true;
            case 4:
                strZzs = zzq();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 5:
                iInterfaceZzl = zzl();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 6:
                strZzs = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 7:
                strZzs = zzp();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 8:
                double dZze = zze();
                parcel2.writeNoException();
                parcel2.writeDouble(dZze);
                return true;
            case 9:
                strZzs = zzu();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 10:
                strZzs = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 11:
                iInterfaceZzl = zzj();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 12:
                parcel2.writeNoException();
                iInterfaceZzl = null;
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 13:
                iInterfaceZzl = zzm();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 14:
                iInterfaceZzl = zzn();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 15:
                iInterfaceZzl = zzo();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzl);
                return true;
            case 16:
                Bundle bundleZzi = zzi();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, bundleZzi);
                return true;
            case 17:
                zZzB = zzB();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzB);
                return true;
            case 18:
                zZzB = zzA();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzB);
                return true;
            case 19:
                zzx();
                parcel2.writeNoException();
                return true;
            case 20:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzw(aVarR);
                parcel2.writeNoException();
                return true;
            case 21:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzy(aVarR2, aVarR3, aVarR4);
                parcel2.writeNoException();
                return true;
            case 22:
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzz(aVarR5);
                parcel2.writeNoException();
                return true;
            case 23:
                fZzf = zzf();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzf);
                return true;
            case 24:
                fZzf = zzh();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzf);
                return true;
            case 25:
                fZzf = zzg();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzf);
                return true;
            default:
                return false;
        }
    }
}
