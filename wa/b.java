package wa;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbqz;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbsh;
import com.google.android.gms.internal.ads.zzbzd;
import com.google.android.gms.internal.ads.zzbze;

/* JADX INFO: loaded from: classes.dex */
public final class b extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f17644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f17645c;

    public b(q qVar, Activity activity) {
        this.f17645c = qVar;
        this.f17644b = activity;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17644b, "ad_overlay");
        return null;
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.zzm(new sb.b(this.f17644b));
    }

    @Override // wa.r
    public final Object c() {
        Activity activity = this.f17644b;
        zzbar.zzc(activity);
        boolean zBooleanValue = ((Boolean) u.d.f17802c.zzb(zzbar.zzjb)).booleanValue();
        q qVar = this.f17645c;
        if (!zBooleanValue) {
            return ((zzbqz) qVar.f17759f).zza(activity);
        }
        try {
            return zzbrb.zzF(((zzbrf) zzbze.zzb(activity, "com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl", n4.f17730a)).zze(new sb.b(activity)));
        } catch (RemoteException | zzbzd | NullPointerException e4) {
            qVar.f17761h = zzbsf.zza(activity.getApplicationContext());
            ((zzbsh) qVar.f17761h).zzf(e4, "ClientApiBroker.createAdOverlay");
            return null;
        }
    }
}
