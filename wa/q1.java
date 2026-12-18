package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 extends zzasw implements s1 {
    public q1() {
        super("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
        zzasx.zzc(parcel);
        zze(r2Var);
        parcel2.writeNoException();
        return true;
    }
}
