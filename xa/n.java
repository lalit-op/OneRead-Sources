package xa;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.zzcei;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.measurement.internal.zzah;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import mb.a1;
import wb.d7;
import wb.f4;
import wb.f7;
import wb.g3;
import wb.i3;
import wb.j6;
import wb.l4;
import wb.m5;
import wb.m7;
import wb.s;
import wb.u4;
import wb.w3;
import wb.z2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18761c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n(int i10, Object obj, Object obj2, Object obj3) {
        this.f18759a = i10;
        this.d = obj;
        this.f18761c = obj2;
        this.f18760b = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AtomicReference atomicReference;
        wb.q qVar;
        switch (this.f18759a) {
            case 0:
                o oVar = (o) this.f18761c;
                String str = (String) this.f18760b;
                Map map = (Map) this.d;
                zzcei zzceiVar = oVar.f18764c;
                if (zzceiVar != null) {
                    zzceiVar.zzd(str, map);
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.d;
                int i10 = a1Var.f14468b;
                Object obj = this.f18761c;
                if (i10 > 0) {
                    LifecycleCallback lifecycleCallback = (LifecycleCallback) obj;
                    Bundle bundle = a1Var.f14469c;
                    lifecycleCallback.d(bundle != null ? bundle.getBundle((String) this.f18760b) : null);
                }
                if (a1Var.f14468b >= 2) {
                    ((LifecycleCallback) obj).g();
                }
                if (a1Var.f14468b >= 3) {
                    ((LifecycleCallback) obj).e();
                }
                if (a1Var.f14468b >= 4) {
                    ((LifecycleCallback) obj).h();
                }
                if (a1Var.f14468b >= 5) {
                    ((LifecycleCallback) obj).getClass();
                    return;
                }
                return;
            case 2:
                u4 u4Var = (u4) this.d;
                s sVarT = (s) this.f18761c;
                u4Var.getClass();
                if ("_cmp".equals(sVarT.f18297a) && (qVar = sVarT.f18298b) != null && qVar.f18268a.size() != 0) {
                    String string = qVar.f18268a.getString("_cis");
                    if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                        u4Var.f18345a.zzaA().f18041l.b(sVarT.toString(), "Event has been filtered ");
                        sVarT = new s("_cmpx", sVarT.f18298b, sVarT.f18299c, sVarT.d);
                    }
                }
                String str2 = sVarT.f18297a;
                m7 m7Var = (m7) this.f18760b;
                d7 d7Var = u4Var.f18345a;
                f4 f4Var = d7Var.f17926a;
                f7 f7Var = d7Var.f17931g;
                d7.D(f4Var);
                if (f4Var.n(m7Var.f18187a)) {
                    g3 g3Var = d7Var.zzaA().f18043n;
                    String str3 = m7Var.f18187a;
                    g3Var.b(str3, "EES config found for");
                    f4 f4Var2 = d7Var.f17926a;
                    d7.D(f4Var2);
                    zzc zzcVar = TextUtils.isEmpty(str3) ? null : (zzc) f4Var2.f17980j.get(str3);
                    if (zzcVar != null) {
                        try {
                            d7.D(f7Var);
                            HashMap mapZ = f7.z(sVarT.f18298b.s(), true);
                            String strS0 = a.m.S0(str2, a0.b.f88a0, a0.b.Y);
                            if (strS0 == null) {
                                strS0 = str2;
                            }
                            if (zzcVar.zze(new zzaa(strS0, sVarT.d, mapZ))) {
                                if (zzcVar.zzg()) {
                                    d7Var.zzaA().f18043n.b(str2, "EES edited event");
                                    d7.D(f7Var);
                                    sVarT = f7.t(zzcVar.zza().zzb());
                                }
                                d7 d7Var2 = u4Var.f18345a;
                                d7Var2.b();
                                d7Var2.e(sVarT, m7Var);
                                if (zzcVar.zzf()) {
                                    for (zzaa zzaaVar : zzcVar.zza().zzc()) {
                                        d7Var.zzaA().f18043n.b(zzaaVar.zzd(), "EES logging created event");
                                        d7.D(f7Var);
                                        s sVarT2 = f7.t(zzaaVar);
                                        d7 d7Var3 = u4Var.f18345a;
                                        d7Var3.b();
                                        d7Var3.e(sVarT2, m7Var);
                                    }
                                    return;
                                }
                                return;
                            }
                        } catch (zzd unused) {
                            d7Var.zzaA().f18035f.c(m7Var.f18188b, "EES error. appId, eventName", str2);
                        }
                        d7Var.zzaA().f18043n.b(str2, "EES was not applied to event");
                    } else {
                        d7Var.zzaA().f18043n.b(str3, "EES not loaded for");
                    }
                }
                d7 d7Var4 = u4Var.f18345a;
                d7Var4.b();
                d7Var4.e(sVarT, m7Var);
                return;
            default:
                synchronized (((AtomicReference) this.f18761c)) {
                    try {
                        try {
                            w3 w3Var = ((j6) this.d).f18367a.f18130h;
                            l4.e(w3Var);
                            if (w3Var.i().f(zzah.ANALYTICS_STORAGE)) {
                                j6 j6Var = (j6) this.d;
                                z2 z2Var = j6Var.d;
                                if (z2Var == null) {
                                    i3 i3Var = j6Var.f18367a.f18131i;
                                    l4.g(i3Var);
                                    i3Var.f18035f.a("Failed to get app instance id");
                                    atomicReference = (AtomicReference) this.f18761c;
                                } else {
                                    com.google.android.gms.common.internal.l.h((m7) this.f18760b);
                                    ((AtomicReference) this.f18761c).set(z2Var.k((m7) this.f18760b));
                                    String str4 = (String) ((AtomicReference) this.f18761c).get();
                                    if (str4 != null) {
                                        m5 m5Var = ((j6) this.d).f18367a.f18138p;
                                        l4.f(m5Var);
                                        m5Var.f18172g.set(str4);
                                        w3 w3Var2 = ((j6) this.d).f18367a.f18130h;
                                        l4.e(w3Var2);
                                        w3Var2.f18422f.b(str4);
                                    }
                                    ((j6) this.d).n();
                                    atomicReference = (AtomicReference) this.f18761c;
                                }
                            } else {
                                i3 i3Var2 = ((j6) this.d).f18367a.f18131i;
                                l4.g(i3Var2);
                                i3Var2.f18040k.a("Analytics storage consent denied; will not get app instance id");
                                m5 m5Var2 = ((j6) this.d).f18367a.f18138p;
                                l4.f(m5Var2);
                                m5Var2.f18172g.set(null);
                                w3 w3Var3 = ((j6) this.d).f18367a.f18130h;
                                l4.e(w3Var3);
                                w3Var3.f18422f.b(null);
                                ((AtomicReference) this.f18761c).set(null);
                                atomicReference = (AtomicReference) this.f18761c;
                            }
                        } catch (RemoteException e4) {
                            i3 i3Var3 = ((j6) this.d).f18367a.f18131i;
                            l4.g(i3Var3);
                            i3Var3.f18035f.b(e4, "Failed to get app instance id");
                        }
                        atomicReference.notify();
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f18761c).notify();
                        throw th2;
                    }
                }
                return;
        }
    }

    public /* synthetic */ n(o oVar, String str, HashMap map) {
        this.f18759a = 0;
        this.f18761c = oVar;
        this.f18760b = str;
        this.d = map;
    }
}
