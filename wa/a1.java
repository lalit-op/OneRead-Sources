package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 extends zzasw implements b1 {
    public a1() {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            r2 r2Var = (r2) zzasx.zza(parcel, r2.CREATOR);
            zzasx.zzc(parcel);
            ((v) this).zzd(r2Var);
        } else if (i10 == 2) {
            ((v) this).zzf();
        } else if (i10 == 3) {
            ((v) this).zzc();
        } else if (i10 == 4) {
            ((v) this).zze();
        } else {
            if (i10 != 5) {
                return false;
            }
            ((v) this).zzb();
        }
        parcel2.writeNoException();
        return true;
    }
}
