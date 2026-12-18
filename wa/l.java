package wa;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbsh;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class l extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17709c;
    public final /* synthetic */ zzbnf d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f17710e;

    public l(q qVar, Context context, String str, zzbnc zzbncVar) {
        this.f17710e = qVar;
        this.f17708b = context;
        this.f17709c = str;
        this.d = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17708b, "native_ad");
        return new f3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.y(new sb.b(this.f17708b), this.f17709c, this.d, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.f17708b;
        zzbar.zzc(context);
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzjb)).booleanValue();
        zzbnf zzbnfVar = this.d;
        String str = this.f17709c;
        q qVar = this.f17710e;
        if (zBooleanValue) {
            try {
                IBinder iBinderZze = ((k0) zzbze.zzb(context, "com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl", k.f17703a)).zze(new sb.b(context), str, zzbnfVar, ModuleDescriptor.MODULE_VERSION);
                if (iBinderZze == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface instanceof j0 ? (j0) iInterfaceQueryLocalInterface : new h0(iBinderZze);
            } catch (RemoteException | zzbzd | NullPointerException e4) {
                qVar.f17761h = zzbsf.zza(context);
                ((zzbsh) qVar.f17761h).zzf(e4, "ClientApiBroker.createAdLoaderBuilder");
                return null;
            }
        }
        x3 x3Var = (x3) qVar.f17756b;
        x3Var.getClass();
        try {
            IBinder iBinderZze2 = ((k0) x3Var.getRemoteCreatorInstance(context)).zze(new sb.b(context), str, zzbnfVar, ModuleDescriptor.MODULE_VERSION);
            if (iBinderZze2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = iBinderZze2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface2 instanceof j0 ? (j0) iInterfaceQueryLocalInterface2 : new h0(iBinderZze2);
        } catch (RemoteException | RemoteCreator.RemoteCreatorException e10) {
            zzbza.zzk("Could not create remote builder for AdLoader.", e10);
            return null;
        }
    }
}
