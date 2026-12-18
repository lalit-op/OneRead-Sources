package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;

/* JADX INFO: loaded from: classes.dex */
public final class y2 extends zzasw implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17819b;

    public y2(String str, String str2) {
        super("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        this.f17818a = str;
        this.f17819b = str2;
    }

    public static n1 r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        return iInterfaceQueryLocalInterface instanceof n1 ? (n1) iInterfaceQueryLocalInterface : new m1(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str;
        if (i10 == 1) {
            parcel2.writeNoException();
            str = this.f17818a;
        } else {
            if (i10 != 2) {
                return false;
            }
            parcel2.writeNoException();
            str = this.f17819b;
        }
        parcel2.writeString(str);
        return true;
    }

    @Override // wa.n1
    public final String zze() {
        return this.f17818a;
    }

    @Override // wa.n1
    public final String zzf() {
        return this.f17819b;
    }
}
