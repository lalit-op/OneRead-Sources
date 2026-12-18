package ya;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends zzasv implements h0 {
    public f0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // ya.h0
    public final void zze(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzbh(2, parcelZza);
    }

    @Override // ya.h0
    public final boolean zzf(sb.a aVar, String str, String str2) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        Parcel parcelZzbg = zzbg(1, parcelZza);
        boolean zZzh = zzasx.zzh(parcelZzbg);
        parcelZzbg.recycle();
        return zZzh;
    }
}
