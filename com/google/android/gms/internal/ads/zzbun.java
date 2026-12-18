package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbun extends zzasw implements zzbuo {
    public zzbun() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static zzbuo zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof zzbuo ? (zzbuo) iInterfaceQueryLocalInterface : new zzbum(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 1:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzl(aVarR);
                break;
            case 2:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzasx.zzc(parcel);
                zzk(aVarR2, i12);
                break;
            case 3:
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzi(aVarR3);
                break;
            case 4:
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzj(aVarR4);
                break;
            case 5:
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzo(aVarR5);
                break;
            case 6:
                sb.a aVarR6 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzf(aVarR6);
                break;
            case 7:
                sb.a aVarR7 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbup zzbupVar = (zzbup) zzasx.zza(parcel, zzbup.CREATOR);
                zzasx.zzc(parcel);
                zzm(aVarR7, zzbupVar);
                break;
            case 8:
                sb.a aVarR8 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zze(aVarR8);
                break;
            case 9:
                sb.a aVarR9 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzasx.zzc(parcel);
                zzg(aVarR9, i13);
                break;
            case 10:
                sb.a aVarR10 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzh(aVarR10);
                break;
            case 11:
                sb.a aVarR11 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzn(aVarR11);
                break;
            case 12:
                zzasx.zzc(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
