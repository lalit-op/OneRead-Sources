package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbnf;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 extends zzasw implements e1 {
    public d1() {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    public static e1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        return iInterfaceQueryLocalInterface instanceof e1 ? (e1) iInterfaceQueryLocalInterface : new c1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            z2 liteSdkVersion = getLiteSdkVersion();
            parcel2.writeNoException();
            zzasx.zzf(parcel2, liteSdkVersion);
        } else {
            if (i10 != 2) {
                return false;
            }
            zzbnf adapterCreator = getAdapterCreator();
            parcel2.writeNoException();
            zzasx.zzg(parcel2, adapterCreator);
        }
        return true;
    }
}
