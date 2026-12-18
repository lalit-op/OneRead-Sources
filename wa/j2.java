package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class j2 extends zzasw implements k2 {
    public j2() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            ((s3) this).zzi();
        } else if (i10 == 2) {
            ((s3) this).zzh();
        } else if (i10 == 3) {
            ((s3) this).zzg();
        } else if (i10 == 4) {
            ((s3) this).zze();
        } else {
            if (i10 != 5) {
                return false;
            }
            boolean zZzh = zzasx.zzh(parcel);
            zzasx.zzc(parcel);
            ((s3) this).zzf(zZzh);
        }
        parcel2.writeNoException();
        return true;
    }
}
