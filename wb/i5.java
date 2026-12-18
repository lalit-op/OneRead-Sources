package wb;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzqx;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class i5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18047a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f18048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18049c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f18051f;

    public i5(l5 l5Var, boolean z10, Uri uri, String str, String str2) {
        this.f18051f = l5Var;
        this.f18048b = z10;
        this.f18050e = uri;
        this.f18049c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleI0;
        int i10 = this.f18047a;
        Object obj = this.f18050e;
        Object obj2 = this.f18051f;
        switch (i10) {
            case 0:
                j6 j6VarP = ((m5) obj2).f18367a.p();
                String str = this.f18049c;
                String str2 = this.d;
                boolean z10 = this.f18048b;
                j6VarP.b();
                j6VarP.c();
                j6VarP.o(new x5(j6VarP, (AtomicReference) obj, str, str2, j6VarP.l(false), z10));
                break;
            default:
                Uri uri = (Uri) obj;
                String str3 = this.d;
                m5 m5Var = ((l5) obj2).f18147a;
                m5Var.b();
                l4 l4Var = m5Var.f18367a;
                try {
                    k7 k7Var = l4Var.f18134l;
                    l4.e(k7Var);
                    zzqx.zzc();
                    f fVar = l4Var.f18129g;
                    i3 i3Var = l4Var.f18131i;
                    v2 v2Var = w2.q0;
                    boolean zK = fVar.k(null, v2Var);
                    if (TextUtils.isEmpty(str3)) {
                        bundleI0 = null;
                    } else {
                        if (!str3.contains("gclid") && !str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_id") && !str3.contains("dclid") && !str3.contains("srsltid")) {
                            if (zK && str3.contains("sfmc_id")) {
                                zK = true;
                            }
                            i3 i3Var2 = k7Var.f18367a.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18042m.a("Activity created with data 'referrer' without required params");
                            bundleI0 = null;
                        }
                        bundleI0 = k7Var.i0(Uri.parse("https://google.com/search?".concat(str3)), zK);
                        if (bundleI0 != null) {
                            bundleI0.putString("_cis", "referrer");
                        }
                    }
                    f fVar2 = l4Var.f18129g;
                    o7 o7Var = m5Var.f18179n;
                    boolean z11 = this.f18048b;
                    String str4 = this.f18049c;
                    if (z11) {
                        k7 k7Var2 = l4Var.f18134l;
                        l4.e(k7Var2);
                        zzqx.zzc();
                        Bundle bundleI1 = k7Var2.i0(uri, fVar2.k(null, v2Var));
                        if (bundleI1 != null) {
                            bundleI1.putString("_cis", "intent");
                            if (!bundleI1.containsKey("gclid") && bundleI0 != null && bundleI0.containsKey("gclid")) {
                                bundleI1.putString("_cer", String.format("gclid=%s", bundleI0.getString("gclid")));
                            }
                            m5Var.j(bundleI1, str4, "_cmp");
                            o7Var.a(str4, bundleI1);
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        l4.g(i3Var);
                        i3Var.f18042m.b(str3, "Activity created with referrer");
                        if (fVar2.k(null, w2.f18377a0)) {
                            if (bundleI0 != null) {
                                m5Var.j(bundleI0, str4, "_cmp");
                                o7Var.a(str4, bundleI0);
                            } else {
                                l4.g(i3Var);
                                i3Var.f18042m.b(str3, "Referrer does not contain valid parameters");
                            }
                            l4Var.f18136n.getClass();
                            m5Var.r("auto", "_ldl", null, true, System.currentTimeMillis());
                        } else if (!str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                            l4.g(i3Var);
                            i3Var.f18042m.a("Activity created with data 'referrer' without required params");
                        } else if (!TextUtils.isEmpty(str3)) {
                            l4Var.f18136n.getClass();
                            m5Var.r("auto", "_ldl", str3, true, System.currentTimeMillis());
                        }
                    }
                } catch (RuntimeException e4) {
                    i3 i3Var3 = l4Var.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.b(e4, "Throwable caught in handleReferrerForOnActivityCreated");
                    return;
                }
                break;
        }
    }

    public i5(m5 m5Var, AtomicReference atomicReference, String str, String str2, boolean z10) {
        this.f18051f = m5Var;
        this.f18050e = atomicReference;
        this.f18049c = str;
        this.d = str2;
        this.f18048b = z10;
    }
}
