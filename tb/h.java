package tb;

import a.i;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public final class h extends zza {
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final sb.a I(sb.b bVar, String str, int i10, sb.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i10);
        zzc.zzf(parcelZza, bVar2);
        return i.k(zzB(3, parcelZza));
    }

    public final sb.a r(sb.b bVar, String str, int i10, sb.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i10);
        zzc.zzf(parcelZza, bVar2);
        return i.k(zzB(2, parcelZza));
    }
}
