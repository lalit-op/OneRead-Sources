package wa;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends zzasw implements g0 {
    public f0() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String strZze;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    boolean zZzi = zzi();
                    parcel2.writeNoException();
                    zzasx.zzd(parcel2, zZzi);
                } else if (i10 == 4) {
                    strZze = zzf();
                } else {
                    if (i10 != 5) {
                        return false;
                    }
                    z3 z3Var = (z3) zzasx.zza(parcel, z3.CREATOR);
                    int i12 = parcel.readInt();
                    zzasx.zzc(parcel);
                    zzh(z3Var, i12);
                }
                return true;
            }
            strZze = zze();
            parcel2.writeNoException();
            parcel2.writeString(strZze);
            return true;
        }
        z3 z3Var2 = (z3) zzasx.zza(parcel, z3.CREATOR);
        zzasx.zzc(parcel);
        zzg(z3Var2);
        parcel2.writeNoException();
        return true;
    }
}
