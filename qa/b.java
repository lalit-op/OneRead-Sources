package qa;

import android.content.Context;
import com.google.android.gms.internal.ads.zzavg;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbvq;
import oa.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f15521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15522c;
    public final /* synthetic */ e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oa.c f15523e;

    public /* synthetic */ b(Context context, String str, e eVar, oa.c cVar, int i10) {
        this.f15520a = i10;
        this.f15521b = context;
        this.f15522c = str;
        this.d = eVar;
        this.f15523e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15520a;
        oa.c cVar = this.f15523e;
        e eVar = this.d;
        switch (i10) {
            case 0:
                Context context = this.f15521b;
                try {
                    new zzavg(context, this.f15522c, eVar.f15034a, 3, (a.AbstractC0181a) cVar).zza();
                } catch (IllegalStateException e4) {
                    zzbsf.zza(context).zzf(e4, "AppOpenAd.load");
                }
                break;
            default:
                Context context2 = this.f15521b;
                try {
                    new zzbvq(context2, this.f15522c).zza(eVar.f15034a, (gb.b) cVar);
                } catch (IllegalStateException e10) {
                    zzbsf.zza(context2).zzf(e10, "RewardedInterstitialAd.load");
                    return;
                }
                break;
        }
    }
}
