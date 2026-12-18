package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbnk extends zzasw implements zzbnl {
    public zzbnk() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zzbnl zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof zzbnl ? (zzbnl) iInterfaceQueryLocalInterface : new zzbnj(iBinder);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 1:
                zze();
                parcel2.writeNoException();
                return true;
            case 2:
                zzf();
                parcel2.writeNoException();
                return true;
            case 3:
                int i12 = parcel.readInt();
                zzasx.zzc(parcel);
                zzg(i12);
                parcel2.writeNoException();
                return true;
            case 4:
                zzn();
                parcel2.writeNoException();
                return true;
            case 5:
                zzp();
                parcel2.writeNoException();
                return true;
            case 6:
                zzo();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                    if (iInterfaceQueryLocalInterface instanceof zzbnp) {
                    }
                }
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 8:
                zzm();
                parcel2.writeNoException();
                return true;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                zzq(string, string2);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbeq.zzb(parcel.readStrongBinder());
                parcel.readString();
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 11:
                zzv();
                parcel2.writeNoException();
                return true;
            case 12:
                parcel.readString();
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 13:
                zzy();
                parcel2.writeNoException();
                return true;
            case 14:
                zzbup zzbupVar = (zzbup) zzasx.zza(parcel, zzbup.CREATOR);
                zzasx.zzc(parcel);
                zzs(zzbupVar);
                parcel2.writeNoException();
                return true;
            case 15:
                zzw();
                parcel2.writeNoException();
                return true;
            case 16:
                zzbut zzbutVarZzb = zzbus.zzb(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzt(zzbutVarZzb);
                parcel2.writeNoException();
                return true;
            case 17:
                int i13 = parcel.readInt();
                zzasx.zzc(parcel);
                zzj(i13);
                parcel2.writeNoException();
                return true;
            case 18:
                zzu();
                parcel2.writeNoException();
                return true;
            case 19:
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                return true;
            case 20:
                zzx();
                parcel2.writeNoException();
                return true;
            case 21:
                String string3 = parcel.readString();
                zzasx.zzc(parcel);
                zzl(string3);
                parcel2.writeNoException();
                return true;
            case 22:
                int i14 = parcel.readInt();
                String string4 = parcel.readString();
                zzasx.zzc(parcel);
                zzi(i14, string4);
                parcel2.writeNoException();
                return true;
            case 23:
                r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
                zzasx.zzc(parcel);
                zzh(r2Var);
                parcel2.writeNoException();
                return true;
            case 24:
                r2 r2Var2 = (r2) zzasx.zza(parcel, r2.CREATOR);
                zzasx.zzc(parcel);
                zzk(r2Var2);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
