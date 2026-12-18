package wa;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends zzasv implements a2 {
    public y1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // wa.a2
    public final void zze(String str, sb.a aVar, sb.a aVar2) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        zzbh(1, parcelZza);
    }
}
