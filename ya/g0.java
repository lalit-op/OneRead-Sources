package ya;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends zzasw implements h0 {
    public g0() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            zzasx.zzc(parcel);
            boolean zZzf = zzf(aVarR, string, string2);
            parcel2.writeNoException();
            zzasx.zzd(parcel2, zZzf);
        } else {
            if (i10 != 2) {
                return false;
            }
            sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
            zzasx.zzc(parcel);
            zze(aVarR2);
            parcel2.writeNoException();
        }
        return true;
    }
}
