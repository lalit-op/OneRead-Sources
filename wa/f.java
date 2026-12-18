package wa;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbij;
import com.google.android.gms.internal.ads.zzbis;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbnf f17674c;
    public final /* synthetic */ sa.b d;

    public f(Context context, zzbnc zzbncVar, sa.b bVar) {
        this.f17673b = context;
        this.f17674c = zzbncVar;
        this.d = bVar;
    }

    @Override // wa.r
    public final /* synthetic */ Object a() {
        return new zzbiw();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.w(new sb.b(this.f17673b), this.f17674c, ModuleDescriptor.MODULE_VERSION, new zzbij(this.d));
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.f17673b;
        try {
            return ((zzbis) zzbze.zzb(context, "com.google.android.gms.ads.DynamiteH5AdsManagerCreatorImpl", fd.b.f11342p)).zze(new sb.b(context), this.f17674c, ModuleDescriptor.MODULE_VERSION, new zzbij(this.d));
        } catch (RemoteException | zzbzd | NullPointerException unused) {
            return null;
        }
    }
}
