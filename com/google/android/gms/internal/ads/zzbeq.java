package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbeq extends zzasw implements zzber {
    public zzbeq() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzber zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        return iInterfaceQueryLocalInterface instanceof zzber ? (zzber) iInterfaceQueryLocalInterface : new zzbep(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZzj;
        IInterface iInterfaceZzg;
        boolean zZzr;
        switch (i10) {
            case 1:
                String string = parcel.readString();
                zzasx.zzc(parcel);
                strZzj = zzj(string);
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 2:
                String string2 = parcel.readString();
                zzasx.zzc(parcel);
                iInterfaceZzg = zzg(string2);
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 3:
                List<String> listZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeStringList(listZzk);
                return true;
            case 4:
                strZzj = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 5:
                String string3 = parcel.readString();
                zzasx.zzc(parcel);
                zzn(string3);
                parcel2.writeNoException();
                return true;
            case 6:
                zzo();
                parcel2.writeNoException();
                return true;
            case 7:
                iInterfaceZzg = zze();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 8:
                zzl();
                parcel2.writeNoException();
                return true;
            case 9:
                iInterfaceZzg = zzh();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 10:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zZzr = zzr(aVarR);
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzr);
                return true;
            case 11:
                parcel2.writeNoException();
                iInterfaceZzg = null;
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 12:
                zZzr = zzq();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzr);
                return true;
            case 13:
                zZzr = zzs();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzr);
                return true;
            case 14:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzp(aVarR2);
                parcel2.writeNoException();
                return true;
            case 15:
                zzm();
                parcel2.writeNoException();
                return true;
            case 16:
                iInterfaceZzg = zzf();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            default:
                return false;
        }
    }
}
