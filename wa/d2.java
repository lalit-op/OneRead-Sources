package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d2 extends zzasw implements e2 {
    public d2() {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    public static e2 zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        return iInterfaceQueryLocalInterface instanceof e2 ? (e2) iInterfaceQueryLocalInterface : new c2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZzg;
        Parcelable parcelableZzf;
        switch (i10) {
            case 1:
                strZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 2:
                strZzg = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            case 3:
                List listZzj = zzj();
                parcel2.writeNoException();
                parcel2.writeTypedList(listZzj);
                return true;
            case 4:
                parcelableZzf = zzf();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZzf);
                return true;
            case 5:
                parcelableZzf = zze();
                parcel2.writeNoException();
                zzasx.zzf(parcel2, parcelableZzf);
                return true;
            case 6:
                strZzg = zzh();
                parcel2.writeNoException();
                parcel2.writeString(strZzg);
                return true;
            default:
                return false;
        }
    }
}
