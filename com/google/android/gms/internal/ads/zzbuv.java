package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.t1;
import wa.u1;
import wa.w1;
import wa.x1;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbuv extends zzasw implements zzbuw {
    public zzbuv() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzbuw zzq(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof zzbuw ? (zzbuw) iInterfaceQueryLocalInterface : new zzbuu(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzd;
        zzbvd zzbvbVar = null;
        zzbvd zzbvbVar2 = null;
        u1 t1Var = null;
        zzbve zzbveVar = null;
        zzbuz zzbuxVar = null;
        switch (i10) {
            case 1:
                z3 z3Var = (z3) zzasx.zza(parcel, z3.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbvbVar = iInterfaceQueryLocalInterface instanceof zzbvd ? (zzbvd) iInterfaceQueryLocalInterface : new zzbvb(strongBinder);
                }
                zzasx.zzc(parcel);
                zzf(z3Var, zzbvbVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzbuxVar = iInterfaceQueryLocalInterface2 instanceof zzbuz ? (zzbuz) iInterfaceQueryLocalInterface2 : new zzbux(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzk(zzbuxVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzo = zzo();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzo);
                return true;
            case 4:
                String strZze = zze();
                parcel2.writeNoException();
                parcel2.writeString(strZze);
                return true;
            case 5:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzm(aVarR);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzbveVar = iInterfaceQueryLocalInterface3 instanceof zzbve ? (zzbve) iInterfaceQueryLocalInterface3 : new zzbve(strongBinder3);
                }
                zzasx.zzc(parcel);
                zzp(zzbveVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbvk zzbvkVar = (zzbvk) zzasx.zza(parcel, zzbvk.CREATOR);
                zzasx.zzc(parcel);
                zzl(zzbvkVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    t1Var = iInterfaceQueryLocalInterface4 instanceof u1 ? (u1) iInterfaceQueryLocalInterface4 : new t1(strongBinder4);
                }
                zzasx.zzc(parcel);
                zzi(t1Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleZzb = zzb();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, bundleZzb);
                return true;
            case 10:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzn(aVarR2, zZzh);
                parcel2.writeNoException();
                return true;
            case 11:
                iInterfaceZzd = zzd();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzd);
                return true;
            case 12:
                iInterfaceZzd = zzc();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzd);
                return true;
            case 13:
                x1 x1VarR = w1.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzj(x1VarR);
                parcel2.writeNoException();
                return true;
            case 14:
                z3 z3Var2 = (z3) zzasx.zza(parcel, z3.CREATOR);
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbvbVar2 = iInterfaceQueryLocalInterface5 instanceof zzbvd ? (zzbvd) iInterfaceQueryLocalInterface5 : new zzbvb(strongBinder5);
                }
                zzasx.zzc(parcel);
                zzg(z3Var2, zzbvbVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zZzh2 = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzh(zZzh2);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
