package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;
import wa.j1;
import wa.k1;
import wa.n1;
import wa.w1;
import wa.x1;
import wa.y2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbft extends zzasw implements zzbfu {
    public zzbft() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZzq;
        List listZzu;
        IInterface iInterfaceZzk;
        boolean zZzI;
        zzbfr zzbfpVar = null;
        k1 j1Var = null;
        switch (i10) {
            case 2:
                strZzq = zzq();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 3:
                listZzu = zzu();
                parcel2.writeNoException();
                parcel2.writeList(listZzu);
                return true;
            case 4:
                strZzq = zzo();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 5:
                iInterfaceZzk = zzk();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 6:
                strZzq = zzp();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 7:
                strZzq = zzn();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 8:
                double dZze = zze();
                parcel2.writeNoException();
                parcel2.writeDouble(dZze);
                return true;
            case 9:
                strZzq = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 10:
                strZzq = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 11:
                iInterfaceZzk = zzh();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 12:
                strZzq = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzq);
                return true;
            case 13:
                zzx();
                parcel2.writeNoException();
                return true;
            case 14:
                iInterfaceZzk = zzi();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 15:
                Bundle bundle = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzz(bundle);
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zZzI = zzI(bundle2);
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzI);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzB(bundle3);
                parcel2.writeNoException();
                return true;
            case 18:
                iInterfaceZzk = zzm();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 19:
                iInterfaceZzk = zzl();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 20:
                Bundle bundleZzf = zzf();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, bundleZzf);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    zzbfpVar = iInterfaceQueryLocalInterface instanceof zzbfr ? (zzbfr) iInterfaceQueryLocalInterface : new zzbfp(strongBinder);
                }
                zzasx.zzc(parcel);
                zzF(zzbfpVar);
                parcel2.writeNoException();
                return true;
            case 22:
                zzw();
                parcel2.writeNoException();
                return true;
            case 23:
                listZzu = zzv();
                parcel2.writeNoException();
                parcel2.writeList(listZzu);
                return true;
            case 24:
                zZzI = zzH();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzI);
                return true;
            case 25:
                n1 n1VarR = y2.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzy(n1VarR);
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    j1Var = iInterfaceQueryLocalInterface2 instanceof k1 ? (k1) iInterfaceQueryLocalInterface2 : new j1(strongBinder2);
                }
                zzasx.zzc(parcel);
                zzD(j1Var);
                parcel2.writeNoException();
                return true;
            case 27:
                zzC();
                parcel2.writeNoException();
                return true;
            case 28:
                zzA();
                parcel2.writeNoException();
                return true;
            case 29:
                iInterfaceZzk = zzj();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 30:
                zZzI = zzG();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzI);
                return true;
            case 31:
                iInterfaceZzk = zzg();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzk);
                return true;
            case 32:
                x1 x1VarR = w1.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzE(x1VarR);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
