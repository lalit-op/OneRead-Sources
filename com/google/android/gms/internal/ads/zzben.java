package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzben extends zzasw implements zzbeo {
    public zzben() {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZzg;
        String strZzk;
        switch (i10) {
            case 2:
                iInterfaceZzg = zzg();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 3:
                strZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 4:
                List listZzm = zzm();
                parcel2.writeNoException();
                parcel2.writeList(listZzm);
                return true;
            case 5:
                strZzk = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 6:
                iInterfaceZzg = zze();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 7:
                strZzk = zzj();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 8:
                strZzk = zzh();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            case 9:
                Bundle bundleZzb = zzb();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, bundleZzb);
                return true;
            case 10:
                zzn();
                parcel2.writeNoException();
                return true;
            case 11:
                iInterfaceZzg = zzc();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 12:
                Bundle bundle = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzo(bundle);
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                boolean zZzq = zzq(bundle2);
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzq);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) zzasx.zza(parcel, Bundle.CREATOR);
                zzasx.zzc(parcel);
                zzp(bundle3);
                parcel2.writeNoException();
                return true;
            case 15:
                iInterfaceZzg = zzd();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 16:
                iInterfaceZzg = zzf();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, iInterfaceZzg);
                return true;
            case 17:
                strZzk = zzl();
                parcel2.writeNoException();
                parcel2.writeString(strZzk);
                return true;
            default:
                return false;
        }
    }
}
