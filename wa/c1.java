package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbne;
import com.google.android.gms.internal.ads.zzbnf;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends zzasv implements e1 {
    public c1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // wa.e1
    public final zzbnf getAdapterCreator() {
        Parcel parcelZzbg = zzbg(2, zza());
        zzbnf zzbnfVarZzf = zzbne.zzf(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbnfVarZzf;
    }

    @Override // wa.e1
    public final z2 getLiteSdkVersion() {
        Parcel parcelZzbg = zzbg(1, zza());
        z2 z2Var = (z2) zzasx.zza(parcelZzbg, z2.CREATOR);
        parcelZzbg.recycle();
        return z2Var;
    }
}
