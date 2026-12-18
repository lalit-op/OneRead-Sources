package wa;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbqy;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class e extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbnf f17657c;

    public e(Context context, zzbnc zzbncVar) {
        this.f17656b = context;
        this.f17657c = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.i(new sb.b(this.f17656b), this.f17657c, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.f17656b;
        try {
            return ((zzbqy) zzbze.zzb(context, "com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl", rb.a.Z)).zze(new sb.b(context), this.f17657c, ModuleDescriptor.MODULE_VERSION);
        } catch (RemoteException | zzbzd | NullPointerException unused) {
            return null;
        }
    }
}
