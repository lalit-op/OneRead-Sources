package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 extends zzasw implements a2 {
    public z1() {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        String string = parcel.readString();
        sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
        sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
        zzasx.zzc(parcel);
        zze(string, aVarR, aVarR2);
        parcel2.writeNoException();
        return true;
    }
}
