package wa;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbea;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbfw;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbsh;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class o extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f17732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f17733c;
    public final /* synthetic */ Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f17734e;

    public o(q qVar, FrameLayout frameLayout, FrameLayout frameLayout2, Context context) {
        this.f17734e = qVar;
        this.f17732b = frameLayout;
        this.f17733c = frameLayout2;
        this.d = context;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.d, "native_ad_view_delegate");
        return new i3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.n(new sb.b(this.f17732b), new sb.b(this.f17733c));
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.d;
        zzbar.zzc(context);
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzjb)).booleanValue();
        FrameLayout frameLayout = this.f17733c;
        FrameLayout frameLayout2 = this.f17732b;
        q qVar = this.f17734e;
        if (!zBooleanValue) {
            return ((zzbfw) qVar.d).zza(context, frameLayout2, frameLayout);
        }
        try {
            return zzbea.zzbx(((zzbee) zzbze.zzb(context, "com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl", n.f17715a)).zze(new sb.b(context), new sb.b(frameLayout2), new sb.b(frameLayout), ModuleDescriptor.MODULE_VERSION));
        } catch (RemoteException | zzbzd | NullPointerException e4) {
            qVar.f17761h = zzbsf.zza(context);
            ((zzbsh) qVar.f17761h).zzf(e4, "ClientApiBroker.createNativeAdViewDelegate");
            return null;
        }
    }
}
