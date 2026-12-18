package wa;

import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f17658a;

    public /* synthetic */ e3(f3 f3Var) {
        this.f17658a = f3Var;
    }

    @Override // wa.g0
    public final String zze() {
        return null;
    }

    @Override // wa.g0
    public final String zzf() {
        return null;
    }

    @Override // wa.g0
    public final void zzg(z3 z3Var) {
        zzh(z3Var, 1);
    }

    @Override // wa.g0
    public final void zzh(z3 z3Var, int i10) {
        zzbza.zzg("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        zzbyt.zza.post(new d3(this, 0));
    }

    @Override // wa.g0
    public final boolean zzi() {
        return false;
    }
}
