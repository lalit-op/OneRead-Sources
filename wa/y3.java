package wa;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbsh;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends RemoteCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzbsh f17820a;

    public y3() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    public final n0 a(Context context, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        zzbar.zzc(context);
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjb)).booleanValue()) {
            try {
                IBinder iBinderR = ((o0) getRemoteCreatorInstance(context)).r(new sb.b(context), e4Var, str, zzbnfVar, i10);
                if (iBinderR == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinderR.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                return iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(iBinderR);
            } catch (RemoteException | RemoteCreator.RemoteCreatorException e4) {
                zzbza.zzf("Could not create remote AdManager.", e4);
                return null;
            }
        }
        try {
            IBinder iBinderR2 = ((o0) zzbze.zzb(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", k.b.f13190a)).r(new sb.b(context), e4Var, str, zzbnfVar, i10);
            if (iBinderR2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = iBinderR2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            return iInterfaceQueryLocalInterface2 instanceof n0 ? (n0) iInterfaceQueryLocalInterface2 : new l0(iBinderR2);
        } catch (RemoteException | zzbzd | NullPointerException e10) {
            zzbsh zzbshVarZza = zzbsf.zza(context);
            this.f17820a = zzbshVarZza;
            zzbshVarZza.zzf(e10, "AdManagerCreator.newAdManagerByDynamiteLoader");
            zzbza.zzl("#007 Could not call remote method.", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof o0 ? (o0) iInterfaceQueryLocalInterface : new o0(iBinder);
    }
}
