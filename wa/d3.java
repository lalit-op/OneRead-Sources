package wa;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.ads.zzbjs;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.measurement.zzql;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import wb.k7;
import wb.m5;
import wb.p5;
import wb.q5;
import wb.r6;
import wb.u6;
import wb.w5;

/* JADX INFO: loaded from: classes.dex */
public final class d3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17654b;

    public /* synthetic */ d3(Object obj, int i10) {
        this.f17653a = i10;
        this.f17654b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pair pair;
        String str;
        wb.g3 g3Var;
        NetworkInfo activeNetworkInfo;
        URL url;
        int i10 = this.f17653a;
        Object obj = this.f17654b;
        switch (i10) {
            case 0:
                a0 a0Var = ((e3) obj).f17658a.f17675a;
                if (a0Var != null) {
                    try {
                        a0Var.zze(1);
                    } catch (RemoteException e4) {
                        zzbza.zzk("Could not notify onAdFailedToLoad event.", e4);
                        return;
                    }
                }
                break;
            case 1:
                zzbjs zzbjsVar = ((h3) obj).f17688a;
                if (zzbjsVar != null) {
                    try {
                        zzbjsVar.zzb(Collections.emptyList());
                    } catch (RemoteException e10) {
                        zzbza.zzk("Could not notify onComplete event.", e10);
                        return;
                    }
                }
                break;
            case 2:
                ((com.google.android.gms.ads.internal.overlay.b) obj).zzc();
                break;
            case 3:
                ya.v vVar = (ya.v) obj;
                vVar.zzb = Thread.currentThread();
                vVar.zza();
                break;
            case 4:
                BaseAdView baseAdView = (BaseAdView) obj;
                try {
                    s2 s2Var = baseAdView.f7019a;
                    s2Var.getClass();
                    try {
                        n0 n0Var = s2Var.f17785i;
                        if (n0Var != null) {
                            n0Var.zzz();
                        }
                    } catch (RemoteException e11) {
                        zzbza.zzl("#007 Could not call remote method.", e11);
                        return;
                    }
                } catch (IllegalStateException e12) {
                    zzbsf.zza(baseAdView.getContext()).zzf(e12, "BaseAdView.pause");
                    return;
                }
                zzbsf.zza(baseAdView.getContext()).zzf(e12, "BaseAdView.pause");
                break;
            case 5:
                m5 m5Var = (m5) obj;
                m5Var.b();
                wb.l4 l4Var = m5Var.f18367a;
                wb.w3 w3Var = l4Var.f18130h;
                wb.l4.e(w3Var);
                boolean zB = w3Var.f18434r.b();
                wb.i3 i3Var = l4Var.f18131i;
                if (!zB) {
                    wb.w3 w3Var2 = l4Var.f18130h;
                    wb.l4.e(w3Var2);
                    long jA = w3Var2.f18435s.a();
                    wb.t3 t3Var = w3Var2.f18435s;
                    t3Var.b(1 + jA);
                    if (jA < 5) {
                        wb.k4 k4Var = l4Var.f18132j;
                        wb.l4.g(k4Var);
                        k4Var.b();
                        q5 q5Var = l4Var.f18140r;
                        wb.l4.g(q5Var);
                        wb.l4.g(q5Var);
                        String strH = l4Var.l().h();
                        w3Var2.b();
                        wb.l4 l4Var2 = w3Var2.f18367a;
                        l4Var2.f18136n.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String str2 = w3Var2.f18423g;
                        if (str2 == null || jElapsedRealtime >= w3Var2.f18425i) {
                            w3Var2.f18425i = l4Var2.f18129g.h(strH, wb.w2.f18378b) + jElapsedRealtime;
                            try {
                                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(l4Var2.f18124a);
                                w3Var2.f18423g = "";
                                String id2 = advertisingIdInfo.getId();
                                if (id2 != null) {
                                    w3Var2.f18423g = id2;
                                }
                                w3Var2.f18424h = advertisingIdInfo.isLimitAdTrackingEnabled();
                            } catch (Exception e13) {
                                wb.i3 i3Var2 = l4Var2.f18131i;
                                wb.l4.g(i3Var2);
                                i3Var2.f18042m.b(e13, "Unable to get advertising id");
                                w3Var2.f18423g = "";
                            }
                            pair = new Pair(w3Var2.f18423g, Boolean.valueOf(w3Var2.f18424h));
                        } else {
                            pair = new Pair(str2, Boolean.valueOf(w3Var2.f18424h));
                        }
                        Boolean boolJ = l4Var.f18129g.j("google_analytics_adid_collection_enabled");
                        if (!(boolJ == null || boolJ.booleanValue()) || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
                            wb.l4.g(i3Var);
                            str = "ADID unavailable to retrieve Deferred Deep Link. Skipping";
                            g3Var = i3Var.f18042m;
                        } else {
                            wb.l4.g(q5Var);
                            q5Var.e();
                            wb.l4 l4Var3 = q5Var.f18367a;
                            ConnectivityManager connectivityManager = (ConnectivityManager) l4Var3.f18124a.getSystemService("connectivity");
                            if (connectivityManager != null) {
                                try {
                                    activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                } catch (SecurityException unused) {
                                    activeNetworkInfo = null;
                                }
                            } else {
                                activeNetworkInfo = null;
                            }
                            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                                k7 k7Var = l4Var.f18134l;
                                wb.l4.e(k7Var);
                                l4Var.l().f18367a.f18129g.g();
                                String str3 = (String) pair.first;
                                long jA2 = t3Var.a() - 1;
                                wb.l4 l4Var4 = k7Var.f18367a;
                                try {
                                    com.google.android.gms.common.internal.l.e(str3);
                                    com.google.android.gms.common.internal.l.e(strH);
                                    String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 77000L, Integer.valueOf(k7Var.f0())), str3, strH, Long.valueOf(jA2));
                                    if (strH.equals(l4Var4.f18129g.c("debug.deferred.deeplink"))) {
                                        strConcat = strConcat.concat("&ddl_test=1");
                                    }
                                    url = new URL(strConcat);
                                } catch (IllegalArgumentException | MalformedURLException e14) {
                                    wb.i3 i3Var3 = l4Var4.f18131i;
                                    wb.l4.g(i3Var3);
                                    i3Var3.f18035f.b(e14.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                                    url = null;
                                }
                                if (url != null) {
                                    wb.l4.g(q5Var);
                                    k2.c cVar = new k2.c(l4Var);
                                    q5Var.b();
                                    q5Var.e();
                                    wb.k4 k4Var2 = l4Var3.f18132j;
                                    wb.l4.g(k4Var2);
                                    k4Var2.j(new p5(q5Var, strH, url, cVar));
                                }
                            } else {
                                wb.l4.g(i3Var);
                                str = "Network is not available for Deferred Deep Link request. Skipping";
                                g3Var = i3Var.f18038i;
                            }
                        }
                        g3Var.a(str);
                    } else {
                        wb.l4.g(i3Var);
                        i3Var.f18038i.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        w3Var2.f18434r.a(true);
                    }
                } else {
                    wb.l4.g(i3Var);
                    i3Var.f18042m.a("Deferred Deep Link already retrieved. Not fetching again.");
                }
                break;
            case 6:
                w5 w5Var = (w5) obj;
                w5Var.f18441e = w5Var.f18446j;
                break;
            default:
                r6 r6Var = (r6) obj;
                a5.l lVar = r6Var.f18294c;
                long j10 = r6Var.f18292a;
                ((u6) lVar.f129b).b();
                wb.i3 i3Var4 = ((u6) lVar.f129b).f18367a.f18131i;
                wb.l4.g(i3Var4);
                i3Var4.f18042m.a("Application going to the background");
                wb.w3 w3Var3 = ((u6) lVar.f129b).f18367a.f18130h;
                wb.l4.e(w3Var3);
                w3Var3.f18433q.a(true);
                if (!((u6) lVar.f129b).f18367a.f18129g.l()) {
                    ((u6) lVar.f129b).f18351e.f18314c.a();
                    ((u6) lVar.f129b).f18351e.a(r6Var.f18293b, false, false);
                }
                zzql.zzc();
                boolean zK = ((u6) lVar.f129b).f18367a.f18129g.k(null, wb.w2.f18413v0);
                wb.l4 l4Var5 = ((u6) lVar.f129b).f18367a;
                if (!zK) {
                    m5 m5Var2 = l4Var5.f18138p;
                    wb.l4.f(m5Var2);
                    m5Var2.k("auto", "_ab", new Bundle(), j10);
                } else {
                    wb.i3 i3Var5 = l4Var5.f18131i;
                    wb.l4.g(i3Var5);
                    i3Var5.f18041l.b(Long.valueOf(j10), "Application backgrounded at: timestamp_millis");
                }
                break;
        }
    }
}
