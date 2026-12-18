package tb;

import a.i;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public final class g extends zza {
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final sb.a I(sb.b bVar, String str, int i10, sb.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i10);
        zzc.zzf(parcelZza, bVar2);
        return i.k(zzB(8, parcelZza));
    }

    public final sb.a J(sb.b bVar, String str, int i10) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i10);
        return i.k(zzB(4, parcelZza));
    }

    public final sb.a K(sb.b bVar, String str, boolean z10, long j10) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        zzc.zzc(parcelZza, z10);
        parcelZza.writeLong(j10);
        return i.k(zzB(7, parcelZza));
    }

    public final sb.a r(sb.b bVar, String str, int i10) {
        Parcel parcelZza = zza();
        zzc.zzf(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i10);
        return i.k(zzB(2, parcelZza));
    }
}
