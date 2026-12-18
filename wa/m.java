package wa;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbsh;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class m extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f17713c;

    public m(q qVar, Context context) {
        this.f17713c = qVar;
        this.f17712b = context;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17712b, "mobile_ads_settings");
        return new h3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.zzg(new sb.b(this.f17712b), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final Object c() {
        Context context = this.f17712b;
        zzbar.zzc(context);
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzjb)).booleanValue();
        q qVar = this.f17713c;
        if (zBooleanValue) {
            try {
                sb.b bVar = new sb.b(context);
                i1 i1Var = (i1) zzbze.zzb(context, "com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl", a0.a.E0);
                Parcel parcelZza = i1Var.zza();
                zzasx.zzg(parcelZza, bVar);
                parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZzbg = i1Var.zzbg(1, parcelZza);
                IBinder strongBinder = parcelZzbg.readStrongBinder();
                parcelZzbg.recycle();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                    return iInterfaceQueryLocalInterface instanceof h1 ? (h1) iInterfaceQueryLocalInterface : new f1(strongBinder);
                }
            } catch (RemoteException | zzbzd | NullPointerException e4) {
                zzbsh zzbshVarZza = zzbsf.zza(context);
                qVar.f17761h = zzbshVarZza;
                zzbshVarZza.zzf(e4, "ClientApiBroker.getMobileAdsSettingsManager");
            }
        } else {
            c3 c3Var = (c3) qVar.f17757c;
            c3Var.getClass();
            try {
                sb.b bVar2 = new sb.b(context);
                i1 i1Var2 = (i1) c3Var.getRemoteCreatorInstance(context);
                Parcel parcelZza2 = i1Var2.zza();
                zzasx.zzg(parcelZza2, bVar2);
                parcelZza2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZzbg2 = i1Var2.zzbg(1, parcelZza2);
                IBinder strongBinder2 = parcelZzbg2.readStrongBinder();
                parcelZzbg2.recycle();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                    return iInterfaceQueryLocalInterface2 instanceof h1 ? (h1) iInterfaceQueryLocalInterface2 : new f1(strongBinder2);
                }
            } catch (RemoteException | RemoteCreator.RemoteCreatorException e10) {
                zzbza.zzk("Could not get remote MobileAdsSettingManager.", e10);
            }
        }
        return null;
    }
}
