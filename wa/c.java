package wa;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class c extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbnf f17649c;

    public c(Context context, zzbnc zzbncVar) {
        this.f17648b = context;
        this.f17649c = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17648b, "out_of_context_tester");
        return null;
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        Context context = this.f17648b;
        sb.b bVar = new sb.b(context);
        zzbar.zzc(context);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziC)).booleanValue()) {
            return x0Var.A(bVar, this.f17649c, ModuleDescriptor.MODULE_VERSION);
        }
        return null;
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.f17648b;
        sb.b bVar = new sb.b(context);
        zzbar.zzc(context);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zziC)).booleanValue()) {
            try {
                return ((b2) zzbze.zzb(context, "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl", a0.b.P)).r(bVar, this.f17649c);
            } catch (RemoteException | zzbzd | NullPointerException e4) {
                zzbsf.zza(context).zzf(e4, "ClientApiBroker.getOutOfContextTester");
            }
        }
        return null;
    }
}
