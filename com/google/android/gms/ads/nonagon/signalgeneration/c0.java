package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzdlf;
import com.google.android.gms.internal.ads.zzfuj;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzqo;
import com.google.android.gms.measurement.internal.zzah;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import wb.a3;
import wb.i3;
import wb.k7;
import wb.l4;
import wb.m5;
import wb.u6;
import wb.v2;
import wb.w2;
import wb.w3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7125c;

    public /* synthetic */ c0(int i10, Object obj, Object obj2) {
        this.f7123a = i10;
        this.f7124b = obj;
        this.f7125c = obj2;
    }

    private final void a() {
        synchronized (((zb.s) this.f7125c).f19938b) {
            try {
                zb.e eVar = ((zb.s) this.f7125c).f19939c;
                if (eVar != null) {
                    eVar.onSuccess(((zb.g) this.f7124b).l());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        i3 i3Var;
        String str;
        Long lValueOf;
        Object obj;
        double dDoubleValue;
        boolean z10 = false;
        switch (this.f7123a) {
            case 0:
                c cVar = (c) this.f7124b;
                zzdlf[] zzdlfVarArr = (zzdlf[]) this.f7125c;
                cVar.getClass();
                zzdlf zzdlfVar = zzdlfVarArr[0];
                if (zzdlfVar != null) {
                    cVar.d.zzb(zzfuj.zzh(zzdlfVar));
                    return;
                }
                return;
            case 1:
                BaseAdView baseAdView = (BaseAdView) this.f7124b;
                try {
                    baseAdView.f7019a.c(((oa.e) this.f7125c).f15034a);
                    return;
                } catch (IllegalStateException e4) {
                    zzbsf.zza(baseAdView.getContext()).zzf(e4, "BaseAdView.loadAd");
                    return;
                }
            case 2:
                m5 m5Var = (m5) this.f7124b;
                String str2 = (String) this.f7125c;
                a3 a3VarL = m5Var.f18367a.l();
                String str3 = a3VarL.f17863p;
                if (str3 != null && !str3.equals(str2)) {
                    z10 = true;
                }
                a3VarL.f17863p = str2;
                if (z10) {
                    m5Var.f18367a.l().j();
                    return;
                }
                return;
            case 3:
                m5 m5Var2 = (m5) this.f7125c;
                u6 u6Var = m5Var2.f18367a.f18133k;
                l4.f(u6Var);
                zzqo.zzc();
                boolean zK = u6Var.f18367a.f18129g.k(null, w2.f18405p0);
                l4 l4Var = u6Var.f18367a;
                if (zK) {
                    w3 w3Var = l4Var.f18130h;
                    l4.e(w3Var);
                    if (w3Var.i().f(zzah.ANALYTICS_STORAGE)) {
                        w3 w3Var2 = l4Var.f18130h;
                        l4.e(w3Var2);
                        l4Var.f18136n.getClass();
                        if (w3Var2.m(System.currentTimeMillis())) {
                            lValueOf = null;
                        } else {
                            w3 w3Var3 = l4Var.f18130h;
                            l4.e(w3Var3);
                            if (w3Var3.f18431o.a() == 0) {
                                lValueOf = null;
                            } else {
                                w3 w3Var4 = l4Var.f18130h;
                                l4.e(w3Var4);
                                lValueOf = Long.valueOf(w3Var4.f18431o.a());
                            }
                        }
                    } else {
                        i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        str = "Analytics storage consent denied; will not get session id";
                    }
                    obj = this.f7124b;
                    if (lValueOf == null) {
                        k7 k7Var = m5Var2.f18367a.f18134l;
                        l4.e(k7Var);
                        k7Var.A((zzcf) obj, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            ((zzcf) obj).zze(null);
                            return;
                        } catch (RemoteException e10) {
                            i3 i3Var2 = m5Var2.f18367a.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18035f.b(e10, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                i3Var = l4Var.f18131i;
                l4.g(i3Var);
                str = "getSessionId has been disabled.";
                i3Var.f18040k.a(str);
                lValueOf = null;
                obj = this.f7124b;
                if (lValueOf == null) {
                    ((zzcf) obj).zze(null);
                    return;
                }
                k7 k7Var2 = m5Var2.f18367a.f18134l;
                l4.e(k7Var2);
                k7Var2.A((zzcf) obj, lValueOf.longValue());
                return;
            case 4:
                synchronized (((AtomicReference) this.f7124b)) {
                    try {
                        AtomicReference atomicReference = (AtomicReference) this.f7124b;
                        Object obj2 = this.f7125c;
                        wb.f fVar = ((m5) obj2).f18367a.f18129g;
                        String strH = ((m5) obj2).f18367a.l().h();
                        v2 v2Var = w2.P;
                        if (strH == null) {
                            fVar.getClass();
                        } else {
                            String strD = fVar.f17966c.d(strH, v2Var.f18359a);
                            if (!TextUtils.isEmpty(strD)) {
                                try {
                                    dDoubleValue = ((Double) v2Var.a(Double.valueOf(Double.parseDouble(strD)))).doubleValue();
                                } catch (NumberFormatException unused) {
                                    dDoubleValue = ((Double) v2Var.a(null)).doubleValue();
                                }
                                break;
                            }
                            atomicReference.set(Double.valueOf(dDoubleValue));
                            ((AtomicReference) this.f7124b).notify();
                        }
                        dDoubleValue = ((Double) v2Var.a(null)).doubleValue();
                        atomicReference.set(Double.valueOf(dDoubleValue));
                        ((AtomicReference) this.f7124b).notify();
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f7124b).notify();
                        throw th2;
                    }
                }
                return;
            case 5:
                a();
                return;
            default:
                Object obj3 = this.f7124b;
                try {
                    ((zb.x) obj3).s(((Callable) this.f7125c).call());
                    return;
                } catch (Exception e11) {
                    ((zb.x) obj3).r(e11);
                    return;
                } catch (Throwable th3) {
                    ((zb.x) obj3).r(new RuntimeException(th3));
                    return;
                }
        }
    }

    public /* synthetic */ c0(Object obj, Object obj2, int i10) {
        this.f7123a = i10;
        this.f7125c = obj;
        this.f7124b = obj2;
    }
}
