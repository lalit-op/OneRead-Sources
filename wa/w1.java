package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 extends zzasw implements x1 {
    public w1() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static x1 r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return iInterfaceQueryLocalInterface instanceof x1 ? (x1) iInterfaceQueryLocalInterface : new v1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        g4 g4Var = (g4) zzasx.zza(parcel, g4.CREATOR);
        zzasx.zzc(parcel);
        ((n3) this).s(g4Var);
        parcel2.writeNoException();
        return true;
    }
}
