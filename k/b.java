package k;

import android.os.IInterface;
import b0.i;
import com.google.android.gms.internal.ads.zzbzc;
import com.google.android.gms.internal.measurement.zzoj;
import java.util.List;
import wa.o0;
import wb.u2;
import wb.w2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s.a.b, zzbzc, u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b f13190a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ b f13191b = new b();

    @Override // s.a.b
    public void b() {
        i.z(2);
    }

    @Override // s.a.b
    public void onCancel() {
    }

    @Override // wb.u2
    public Object zza() {
        List list = w2.f18376a;
        return Long.valueOf(zzoj.zzb());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbzc
    public Object zza(Object obj) {
        if (obj == 0) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof o0 ? (o0) iInterfaceQueryLocalInterface : new o0(obj);
    }
}
