package wa;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends zzasv implements e2 {
    public c2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    @Override // wa.e2
    public final Bundle zze() {
        Parcel parcelZzbg = zzbg(5, zza());
        Bundle bundle = (Bundle) zzasx.zza(parcelZzbg, Bundle.CREATOR);
        parcelZzbg.recycle();
        return bundle;
    }

    @Override // wa.e2
    public final i4 zzf() {
        Parcel parcelZzbg = zzbg(4, zza());
        i4 i4Var = (i4) zzasx.zza(parcelZzbg, i4.CREATOR);
        parcelZzbg.recycle();
        return i4Var;
    }

    @Override // wa.e2
    public final String zzg() {
        Parcel parcelZzbg = zzbg(1, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // wa.e2
    public final String zzh() {
        Parcel parcelZzbg = zzbg(6, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // wa.e2
    public final String zzi() {
        Parcel parcelZzbg = zzbg(2, zza());
        String string = parcelZzbg.readString();
        parcelZzbg.recycle();
        return string;
    }

    @Override // wa.e2
    public final List zzj() {
        Parcel parcelZzbg = zzbg(3, zza());
        ArrayList arrayListCreateTypedArrayList = parcelZzbg.createTypedArrayList(i4.CREATOR);
        parcelZzbg.recycle();
        return arrayListCreateTypedArrayList;
    }
}
