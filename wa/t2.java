package wa;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzdpd;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.concurrent.atomic.AtomicReference;
import wb.d7;
import wb.g7;
import wb.i6;
import wb.j6;
import wb.k7;
import wb.m5;
import wb.m7;
import wb.u4;
import wb.z4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17796c;

    public /* synthetic */ t2(int i10, Object obj, Object obj2) {
        this.f17794a = i10;
        this.f17796c = obj;
        this.f17795b = obj2;
    }

    private final void a() {
        String strD;
        synchronized (((AtomicReference) this.f17795b)) {
            try {
                try {
                    AtomicReference atomicReference = (AtomicReference) this.f17795b;
                    Object obj = this.f17796c;
                    wb.f fVar = ((m5) obj).f18367a.f18129g;
                    String strH = ((m5) obj).f18367a.l().h();
                    wb.v2 v2Var = wb.w2.M;
                    if (strH == null) {
                        fVar.getClass();
                        strD = null;
                    } else {
                        strD = fVar.f17966c.d(strH, v2Var.f18359a);
                    }
                    atomicReference.set((String) v2Var.a(strD));
                    ((AtomicReference) this.f17795b).notify();
                } catch (Throwable th2) {
                    ((AtomicReference) this.f17795b).notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        z4 z4Var;
        switch (this.f17794a) {
            case 0:
                w2 w2Var = (w2) this.f17795b;
                Context context = (Context) this.f17796c;
                synchronized (w2Var.f17813e) {
                    w2Var.d(context);
                    break;
                }
                return;
            case 1:
                com.google.android.gms.ads.nonagon.signalgeneration.c cVar = (com.google.android.gms.ads.nonagon.signalgeneration.c) this.f17795b;
                WebView webView = (WebView) this.f17796c;
                cVar.getClass();
                CookieManager cookieManagerH = va.q.B.f17161e.h();
                boolean zAcceptThirdPartyCookies = cookieManagerH != null ? cookieManagerH.acceptThirdPartyCookies(webView) : false;
                zzbaj zzbajVar = zzbar.zziK;
                u uVar = u.d;
                if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                    zzdpd zzdpdVar = cVar.f7103e;
                    Pair[] pairArr = new Pair[1];
                    pairArr[0] = new Pair("tpc", true != zAcceptThirdPartyCookies ? "0" : "1");
                    com.google.android.gms.ads.nonagon.signalgeneration.v.c(cVar.f7111m, zzdpdVar, "reg_wv", pairArr);
                }
                if (zAcceptThirdPartyCookies) {
                    Context context2 = cVar.f7101b;
                    String str = (String) uVar.f17802c.zzb(zzbar.zziM);
                    oa.e.a aVar = new oa.e.a();
                    aVar.f15035a.f17725j = "paw";
                    za.a.load(context2, str, new oa.e(aVar), new com.google.android.gms.ads.nonagon.signalgeneration.b());
                    return;
                }
                return;
            case 2:
                u4 u4Var = (u4) this.f17796c;
                u4Var.f18345a.b();
                wb.c cVar2 = (wb.c) this.f17795b;
                if (cVar2.f17893c.s() == null) {
                    d7 d7Var = u4Var.f18345a;
                    d7Var.getClass();
                    String str2 = cVar2.f17891a;
                    com.google.android.gms.common.internal.l.h(str2);
                    m7 m7VarU = d7Var.u(str2);
                    if (m7VarU != null) {
                        d7Var.j(cVar2, m7VarU);
                        return;
                    }
                    return;
                }
                d7 d7Var2 = u4Var.f18345a;
                d7Var2.getClass();
                String str3 = cVar2.f17891a;
                com.google.android.gms.common.internal.l.h(str3);
                m7 m7VarU2 = d7Var2.u(str3);
                if (m7VarU2 != null) {
                    d7Var2.m(cVar2, m7VarU2);
                    return;
                }
                return;
            case 3:
                u4 u4Var2 = (u4) this.f17796c;
                u4Var2.f18345a.b();
                d7 d7Var3 = u4Var2.f18345a;
                m7 m7Var = (m7) this.f17795b;
                d7Var3.zzaB().b();
                d7Var3.c();
                com.google.android.gms.common.internal.l.e(m7Var.f18187a);
                d7Var3.E(m7Var);
                return;
            case 4:
                m5 m5Var = (m5) this.f17796c;
                Bundle bundle = (Bundle) this.f17795b;
                m5Var.b();
                m5Var.c();
                com.google.android.gms.common.internal.l.h(bundle);
                String string = bundle.getString("name");
                com.google.android.gms.common.internal.l.e(string);
                wb.l4 l4Var = m5Var.f18367a;
                if (!l4Var.c()) {
                    wb.i3 i3Var = l4Var.f18131i;
                    wb.l4.g(i3Var);
                    i3Var.f18043n.a("Conditional property not cleared since app measurement is disabled");
                    return;
                } else {
                    g7 g7Var = new g7(0L, null, string, "");
                    try {
                        k7 k7Var = l4Var.f18134l;
                        wb.l4.e(k7Var);
                        bundle.getString("app_id");
                        l4Var.p().h(new wb.c(bundle.getString("app_id"), "", g7Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), k7Var.l0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
                        return;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
            case 5:
                a();
                return;
            case 6:
                j6.p(((i6) this.f17796c).f18054c, (ComponentName) this.f17795b);
                return;
            default:
                m5 m5Var2 = ((AppMeasurementDynamiteService) this.f17796c).f7387a.f18138p;
                wb.l4.f(m5Var2);
                t2.f fVar = (t2.f) this.f17795b;
                m5Var2.b();
                m5Var2.c();
                if (fVar != null && fVar != (z4Var = m5Var2.d)) {
                    com.google.android.gms.common.internal.l.j("EventInterceptor already set.", z4Var == null);
                }
                m5Var2.d = fVar;
                return;
        }
    }

    public /* synthetic */ t2(com.google.android.gms.ads.nonagon.signalgeneration.c cVar, WebView webView) {
        this.f17794a = 1;
        this.f17795b = cVar;
        this.f17796c = webView;
    }

    public /* synthetic */ t2(w2 w2Var, Context context) {
        this.f17794a = 0;
        this.f17795b = w2Var;
        this.f17796c = context;
    }
}
