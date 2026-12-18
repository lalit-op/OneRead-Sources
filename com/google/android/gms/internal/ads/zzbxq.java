package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbxq extends zzasw implements zzbxr {
    public zzbxq() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public static zzbxr zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        return iInterfaceQueryLocalInterface instanceof zzbxr ? (zzbxr) iInterfaceQueryLocalInterface : new zzbxp(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        zzbxo zzbxmVar = null;
        switch (i10) {
            case 1:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbxv zzbxvVar = (zzbxv) zzasx.zza(parcel, zzbxv.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    zzbxmVar = iInterfaceQueryLocalInterface instanceof zzbxo ? (zzbxo) iInterfaceQueryLocalInterface : new zzbxm(strongBinder);
                }
                zzasx.zzc(parcel);
                zze(aVarR, zzbxvVar, zzbxmVar);
                parcel2.writeNoException();
                return true;
            case 2:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzj(aVarR2);
                parcel2.writeNoException();
                return true;
            case 3:
                sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            case 4:
                sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                zzasx.zzg(parcel2, null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbrr zzbrrVarZzb = zzbrq.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzl(arrayListCreateTypedArrayList, aVarR3, zzbrrVarZzb);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbrr zzbrrVarZzb2 = zzbrq.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzk(arrayListCreateTypedArrayList2, aVarR4, zzbrrVarZzb2);
                parcel2.writeNoException();
                return true;
            case 7:
                zzbsa zzbsaVar = (zzbsa) zzasx.zza(parcel, zzbsa.CREATOR);
                zzasx.zzc(parcel);
                zzf(zzbsaVar);
                parcel2.writeNoException();
                return true;
            case 8:
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzi(aVarR5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                sb.a aVarR6 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbrr zzbrrVarZzb3 = zzbrq.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzh(arrayListCreateTypedArrayList3, aVarR6, zzbrrVarZzb3);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                sb.a aVarR7 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbrr zzbrrVarZzb4 = zzbrq.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzg(arrayListCreateTypedArrayList4, aVarR7, zzbrrVarZzb4);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
