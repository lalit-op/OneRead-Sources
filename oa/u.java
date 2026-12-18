package oa;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbza;
import mb.a0;
import mb.d0;
import wa.n0;
import wa.s2;
import wb.i3;
import wb.k4;
import wb.l4;
import wb.m5;
import wb.o7;
import wb.v3;
import wb.w3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15077b;

    public /* synthetic */ u(Object obj, int i10) {
        this.f15076a = i10;
        this.f15077b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15076a;
        Object obj = this.f15077b;
        switch (i10) {
            case 0:
                BaseAdView baseAdView = (BaseAdView) obj;
                try {
                    s2 s2Var = baseAdView.f7019a;
                    s2Var.getClass();
                    try {
                        n0 n0Var = s2Var.f17785i;
                        if (n0Var != null) {
                            n0Var.zzx();
                        }
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                        return;
                    }
                } catch (IllegalStateException e10) {
                    zzbsf.zza(baseAdView.getContext()).zzf(e10, "BaseAdView.destroy");
                    return;
                }
                zzbsf.zza(baseAdView.getContext()).zzf(e10, "BaseAdView.destroy");
                break;
            case 1:
                ((a0) obj).e();
                break;
            case 2:
                ((d0) ((mb.n0) obj).f14532g).b(new lb.b(4));
                break;
            default:
                o7 o7Var = ((m5) obj).f18179n;
                l4 l4Var = o7Var.f18245a;
                k4 k4Var = l4Var.f18132j;
                l4.g(k4Var);
                k4Var.b();
                if (o7Var.b()) {
                    boolean zC = o7Var.c();
                    m5 m5Var = l4Var.f18138p;
                    w3 w3Var = l4Var.f18130h;
                    if (zC) {
                        l4.e(w3Var);
                        w3Var.f18436u.b(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        l4.f(m5Var);
                        m5Var.j(bundle, "auto", "_cmpx");
                    } else {
                        l4.e(w3Var);
                        v3 v3Var = w3Var.f18436u;
                        String strA = v3Var.a();
                        if (TextUtils.isEmpty(strA)) {
                            i3 i3Var = l4Var.f18131i;
                            l4.g(i3Var);
                            i3Var.f18036g.a("Cache still valid but referrer not found");
                        } else {
                            long jA = w3Var.f18437v.a() / 3600000;
                            Uri uri = Uri.parse(strA);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", (jA - 1) * 3600000);
                            Object obj2 = pair.first;
                            String str2 = obj2 == null ? "app" : (String) obj2;
                            l4.f(m5Var);
                            m5Var.j((Bundle) pair.second, str2, "_cmp");
                        }
                        v3Var.b(null);
                    }
                    l4.e(w3Var);
                    w3Var.f18437v.b(0L);
                    break;
                }
                break;
        }
    }
}
