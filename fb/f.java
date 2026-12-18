package fb;

import android.content.Context;
import com.google.android.gms.ads.nonagon.signalgeneration.y;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbvf;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import wb.i3;
import wb.j6;
import wb.k7;
import wb.l4;
import wb.s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11308a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11310c;
    public final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11311e;

    public /* synthetic */ f(Context context, String str, oa.e eVar, d dVar) {
        this.f11310c = context;
        this.f11309b = str;
        this.d = eVar;
        this.f11311e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11308a;
        Object obj = this.f11311e;
        Object obj2 = this.d;
        String str = this.f11309b;
        Object obj3 = this.f11310c;
        switch (i10) {
            case 0:
                Context context = (Context) obj3;
                try {
                    new zzbvf(context, str).zza(((oa.e) obj2).f15034a, (d) obj);
                } catch (IllegalStateException e4) {
                    zzbsf.zza(context).zzf(e4, "RewardedAd.load");
                }
                break;
            default:
                j6 j6VarP = ((AppMeasurementDynamiteService) obj).f7387a.p();
                zzcf zzcfVar = (zzcf) obj3;
                s sVar = (s) obj2;
                j6VarP.b();
                j6VarP.c();
                l4 l4Var = j6VarP.f18367a;
                k7 k7Var = l4Var.f18134l;
                l4.e(k7Var);
                k7Var.getClass();
                if (lb.f.f13924b.c(k7Var.f18367a.f18124a, 12451000) == 0) {
                    j6VarP.o(new y(j6VarP, sVar, str, zzcfVar));
                } else {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18038i.a("Not bundling data. Service unavailable or out of date");
                    k7 k7Var2 = l4Var.f18134l;
                    l4.e(k7Var2);
                    k7Var2.y(zzcfVar, new byte[0]);
                }
                break;
        }
    }

    public f(AppMeasurementDynamiteService appMeasurementDynamiteService, zzcf zzcfVar, s sVar, String str) {
        this.f11311e = appMeasurementDynamiteService;
        this.f11310c = zzcfVar;
        this.d = sVar;
        this.f11309b = str;
    }
}
