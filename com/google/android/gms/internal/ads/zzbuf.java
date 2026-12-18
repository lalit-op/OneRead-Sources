package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.e2;
import wa.p0;
import wa.q0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbuf extends zzasw implements zzbug {
    public zzbuf() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        boolean zZzs;
        if (i10 == 1) {
            zzbuk zzbukVar = (zzbuk) zzasx.zza(parcel, zzbuk.CREATOR);
            zzasx.zzc(parcel);
            zzg(zzbukVar);
        } else if (i10 != 2) {
            zzbuj zzbuhVar = null;
            zzbue zzbueVar = null;
            q0 p0Var = null;
            if (i10 == 3) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                    zzbuhVar = iInterfaceQueryLocalInterface instanceof zzbuj ? (zzbuj) iInterfaceQueryLocalInterface : new zzbuh(strongBinder);
                }
                zzasx.zzc(parcel);
                zzo(zzbuhVar);
            } else {
                if (i10 != 34) {
                    switch (i10) {
                        case 5:
                            zZzs = zzs();
                            break;
                        case 6:
                            zzh();
                            break;
                        case 7:
                            zzj();
                            break;
                        case 8:
                            zze();
                            break;
                        case 9:
                            sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                            zzasx.zzc(parcel);
                            zzi(aVarR);
                            break;
                        case 10:
                            sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                            zzasx.zzc(parcel);
                            zzk(aVarR2);
                            break;
                        case 11:
                            sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                            zzasx.zzc(parcel);
                            zzf(aVarR3);
                            break;
                        case 12:
                            String strZzd = zzd();
                            parcel2.writeNoException();
                            parcel2.writeString(strZzd);
                            return true;
                        case 13:
                            String string = parcel.readString();
                            zzasx.zzc(parcel);
                            zzp(string);
                            break;
                        case 14:
                            IBinder strongBinder2 = parcel.readStrongBinder();
                            if (strongBinder2 != null) {
                                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                                p0Var = iInterfaceQueryLocalInterface2 instanceof q0 ? (q0) iInterfaceQueryLocalInterface2 : new p0(strongBinder2);
                            }
                            zzasx.zzc(parcel);
                            zzl(p0Var);
                            break;
                        case 15:
                            Bundle bundleZzb = zzb();
                            parcel2.writeNoException();
                            zzasx.zzf(parcel2, bundleZzb);
                            return true;
                        case 16:
                            IBinder strongBinder3 = parcel.readStrongBinder();
                            if (strongBinder3 != null) {
                                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                                zzbueVar = iInterfaceQueryLocalInterface3 instanceof zzbue ? (zzbue) iInterfaceQueryLocalInterface3 : new zzbue(strongBinder3);
                            }
                            zzasx.zzc(parcel);
                            zzu(zzbueVar);
                            break;
                        case 17:
                            parcel.readString();
                            zzasx.zzc(parcel);
                            break;
                        case 18:
                            sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                            zzasx.zzc(parcel);
                            zzr(aVarR4);
                            break;
                        case 19:
                            String string2 = parcel.readString();
                            zzasx.zzc(parcel);
                            zzm(string2);
                            break;
                        case 20:
                            zZzs = zzt();
                            break;
                        case 21:
                            e2 e2VarZzc = zzc();
                            parcel2.writeNoException();
                            zzasx.zzg(parcel2, e2VarZzc);
                            return true;
                        default:
                            return false;
                    }
                    parcel2.writeNoException();
                    zzasx.zzd(parcel2, zZzs);
                    return true;
                }
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzn(zZzh);
            }
        } else {
            zzq();
        }
        parcel2.writeNoException();
        return true;
    }
}
