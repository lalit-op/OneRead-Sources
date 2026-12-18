package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class g2 extends zzasw implements h2 {
    public g2() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static h2 zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        return iInterfaceQueryLocalInterface instanceof h2 ? (h2) iInterfaceQueryLocalInterface : new f2(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        boolean zZzq;
        float fZzg;
        k2 i2Var;
        switch (i10) {
            case 1:
                zzl();
                parcel2.writeNoException();
                return true;
            case 2:
                zzk();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzh = zzasx.zzh(parcel);
                zzasx.zzc(parcel);
                zzj(zZzh);
                parcel2.writeNoException();
                return true;
            case 4:
                zZzq = zzq();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzq);
                return true;
            case 5:
                int iZzh = zzh();
                parcel2.writeNoException();
                parcel2.writeInt(iZzh);
                return true;
            case 6:
                fZzg = zzg();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzg);
                return true;
            case 7:
                fZzg = zzf();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzg);
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    i2Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
                    i2Var = iInterfaceQueryLocalInterface instanceof k2 ? (k2) iInterfaceQueryLocalInterface : new i2(strongBinder);
                }
                zzasx.zzc(parcel);
                zzm(i2Var);
                parcel2.writeNoException();
                return true;
            case 9:
                fZzg = zze();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzg);
                return true;
            case 10:
                zZzq = zzp();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzq);
                return true;
            case 11:
                k2 k2VarZzi = zzi();
                parcel2.writeNoException();
                zzasx.zzg(parcel2, k2VarZzi);
                return true;
            case 12:
                zZzq = zzo();
                parcel2.writeNoException();
                zzasx.zzd(parcel2, zZzq);
                return true;
            case 13:
                zzn();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
