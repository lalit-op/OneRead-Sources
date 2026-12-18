package wa;

import android.os.IInterface;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements zzbzc, wb.u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k f17703a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ k f17704b = new k();

    @Override // wb.u2
    public Object zza() {
        List list = wb.w2.f18376a;
        return Long.valueOf(zzoj.zzf());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        return iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new k0(obj);
    }
}
