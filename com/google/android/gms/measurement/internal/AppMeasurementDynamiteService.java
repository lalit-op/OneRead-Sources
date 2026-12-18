package com.google.android.gms.measurement.internal;

import a.m;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.ads.ADRequestList;
import com.google.android.gms.ads.nonagon.signalgeneration.c0;
import com.google.android.gms.ads.nonagon.signalgeneration.o;
import com.google.android.gms.ads.nonagon.signalgeneration.u;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzcb;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.internal.measurement.zzck;
import com.google.android.gms.internal.measurement.zzcl;
import fb.f;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import mb.j0;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import sb.a;
import t3.b;
import wa.p2;
import wa.t2;
import wa.u2;
import wb.a5;
import wb.d5;
import wb.g5;
import wb.h5;
import wb.i3;
import wb.k4;
import wb.k7;
import wb.l4;
import wb.l5;
import wb.l6;
import wb.l7;
import wb.m5;
import wb.p3;
import wb.q;
import wb.s;
import wb.s5;
import wb.w5;
import wb.z4;

/* JADX INFO: loaded from: classes2.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzcb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l4 f7387a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f7388b = new b();

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(String str, long j10) {
        zzb();
        this.f7387a.i().c(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.g(bundle, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.c();
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new j0(3, m5Var, null));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(String str, long j10) {
        zzb();
        this.f7387a.i().e(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(zzcf zzcfVar) {
        zzb();
        k7 k7Var = this.f7387a.f18134l;
        l4.e(k7Var);
        long jH0 = k7Var.h0();
        zzb();
        k7 k7Var2 = this.f7387a.f18134l;
        l4.e(k7Var2);
        k7Var2.A(zzcfVar, jH0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(zzcf zzcfVar) {
        zzb();
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        k4Var.k(new u2(3, this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        r(m5Var.v(), zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) {
        zzb();
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        k4Var.k(new u(this, zzcfVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        w5 w5Var = m5Var.f18367a.f18137o;
        l4.f(w5Var);
        s5 s5Var = w5Var.f18440c;
        r(s5Var != null ? s5Var.f18308b : null, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        w5 w5Var = m5Var.f18367a.f18137o;
        l4.f(w5Var);
        s5 s5Var = w5Var.f18440c;
        r(s5Var != null ? s5Var.f18307a : null, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l4 l4Var = m5Var.f18367a;
        String strU0 = l4Var.f18125b;
        if (strU0 == null) {
            try {
                strU0 = m.U0(l4Var.f18124a, l4Var.f18141s);
            } catch (IllegalStateException e4) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.b(e4, "getGoogleAppId failed with exception");
                strU0 = null;
            }
        }
        r(strU0, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String str, zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l.e(str);
        m5Var.f18367a.getClass();
        zzb();
        k7 k7Var = this.f7387a.f18134l;
        l4.e(k7Var);
        k7Var.z(zzcfVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getSessionId(zzcf zzcfVar) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new c0(m5Var, zzcfVar, 3));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(zzcf zzcfVar, int i10) {
        zzb();
        if (i10 == 0) {
            k7 k7Var = this.f7387a.f18134l;
            l4.e(k7Var);
            m5 m5Var = this.f7387a.f18138p;
            l4.f(m5Var);
            AtomicReference atomicReference = new AtomicReference();
            k4 k4Var = m5Var.f18367a.f18132j;
            l4.g(k4Var);
            k7Var.B((String) k4Var.h(atomicReference, 15000L, "String test flag value", new t2(5, m5Var, atomicReference)), zzcfVar);
            return;
        }
        int i11 = 1;
        if (i10 == 1) {
            k7 k7Var2 = this.f7387a.f18134l;
            l4.e(k7Var2);
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            k4 k4Var2 = m5Var2.f18367a.f18132j;
            l4.g(k4Var2);
            k7Var2.A(zzcfVar, ((Long) k4Var2.h(atomicReference2, 15000L, "long test flag value", new h5(m5Var2, atomicReference2, i11))).longValue());
            return;
        }
        if (i10 == 2) {
            k7 k7Var3 = this.f7387a.f18134l;
            l4.e(k7Var3);
            m5 m5Var3 = this.f7387a.f18138p;
            l4.f(m5Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            k4 k4Var3 = m5Var3.f18367a.f18132j;
            l4.g(k4Var3);
            double dDoubleValue = ((Double) k4Var3.h(atomicReference3, 15000L, "double test flag value", new c0(m5Var3, atomicReference3, 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble(ADRequestList.ORDER_R, dDoubleValue);
            try {
                zzcfVar.zze(bundle);
                return;
            } catch (RemoteException e4) {
                i3 i3Var = k7Var3.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.b(e4, "Error returning double value to wrapper");
                return;
            }
        }
        if (i10 == 3) {
            k7 k7Var4 = this.f7387a.f18134l;
            l4.e(k7Var4);
            m5 m5Var4 = this.f7387a.f18138p;
            l4.f(m5Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            k4 k4Var4 = m5Var4.f18367a.f18132j;
            l4.g(k4Var4);
            k7Var4.z(zzcfVar, ((Integer) k4Var4.h(atomicReference4, 15000L, "int test flag value", new p2(m5Var4, atomicReference4, 3))).intValue());
            return;
        }
        if (i10 != 4) {
            return;
        }
        k7 k7Var5 = this.f7387a.f18134l;
        l4.e(k7Var5);
        m5 m5Var5 = this.f7387a.f18138p;
        l4.f(m5Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        k4 k4Var5 = m5Var5.f18367a.f18132j;
        l4.g(k4Var5);
        k7Var5.v(zzcfVar, ((Boolean) k4Var5.h(atomicReference5, 15000L, "boolean test flag value", new h5(m5Var5, atomicReference5, 0))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String str, String str2, boolean z10, zzcf zzcfVar) {
        zzb();
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        k4Var.k(new l6(this, zzcfVar, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(Map map) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(a aVar, zzcl zzclVar, long j10) {
        l4 l4Var = this.f7387a;
        if (l4Var == null) {
            Context context = (Context) sb.b.I(aVar);
            l.h(context);
            this.f7387a = l4.o(context, zzclVar, Long.valueOf(j10));
        } else {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(zzcf zzcfVar) {
        zzb();
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        k4Var.k(new o(this, zzcfVar, 5));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.i(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j10) {
        zzb();
        l.e(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        s sVar = new s(str2, new q(bundle), "app", j10);
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        k4Var.k(new f(this, zzcfVar, sVar, str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int i10, String str, a aVar, a aVar2, a aVar3) {
        zzb();
        Object objI = aVar == null ? null : sb.b.I(aVar);
        Object objI2 = aVar2 == null ? null : sb.b.I(aVar2);
        Object objI3 = aVar3 != null ? sb.b.I(aVar3) : null;
        i3 i3Var = this.f7387a.f18131i;
        l4.g(i3Var);
        i3Var.q(i10, true, false, str, objI, objI2, objI3);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(a aVar, Bundle bundle, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l5 l5Var = m5Var.f18169c;
        if (l5Var != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
            l5Var.onActivityCreated((Activity) sb.b.I(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(a aVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l5 l5Var = m5Var.f18169c;
        if (l5Var != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
            l5Var.onActivityDestroyed((Activity) sb.b.I(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(a aVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l5 l5Var = m5Var.f18169c;
        if (l5Var != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
            l5Var.onActivityPaused((Activity) sb.b.I(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(a aVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l5 l5Var = m5Var.f18169c;
        if (l5Var != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
            l5Var.onActivityResumed((Activity) sb.b.I(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(a aVar, zzcf zzcfVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l5 l5Var = m5Var.f18169c;
        Bundle bundle = new Bundle();
        if (l5Var != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
            l5Var.onActivitySaveInstanceState((Activity) sb.b.I(aVar), bundle);
        }
        try {
            zzcfVar.zze(bundle);
        } catch (RemoteException e4) {
            i3 i3Var = this.f7387a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(a aVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        if (m5Var.f18169c != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(a aVar, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        if (m5Var.f18169c != null) {
            m5 m5Var2 = this.f7387a.f18138p;
            l4.f(m5Var2);
            m5Var2.h();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle bundle, zzcf zzcfVar, long j10) {
        zzb();
        zzcfVar.zze(null);
    }

    public final void r(String str, zzcf zzcfVar) {
        zzb();
        k7 k7Var = this.f7387a.f18134l;
        l4.e(k7Var);
        k7Var.B(str, zzcfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(zzci zzciVar) {
        Object l7Var;
        zzb();
        synchronized (this.f7388b) {
            l7Var = (a5) this.f7388b.getOrDefault(Integer.valueOf(zzciVar.zzd()), null);
            if (l7Var == null) {
                l7Var = new l7(this, zzciVar);
                this.f7388b.put(Integer.valueOf(zzciVar.zzd()), l7Var);
            }
        }
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.c();
        if (m5Var.f18170e.add(l7Var)) {
            return;
        }
        i3 i3Var = m5Var.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18038i.a("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.f18172g.set(null);
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new g5(m5Var, j10, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(Bundle bundle, long j10) {
        zzb();
        if (bundle == null) {
            i3 i3Var = this.f7387a.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Conditional user property must not be null");
        } else {
            m5 m5Var = this.f7387a.f18138p;
            l4.f(m5Var);
            m5Var.n(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(final Bundle bundle, final long j10) {
        zzb();
        final m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.l(new Runnable() { // from class: wb.c5
            @Override // java.lang.Runnable
            public final void run() {
                m5 m5Var2 = m5Var;
                if (TextUtils.isEmpty(m5Var2.f18367a.l().i())) {
                    m5Var2.o(bundle, 0, j10);
                    return;
                }
                i3 i3Var = m5Var2.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18040k.a("Using developer consent only; google app id found");
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(Bundle bundle, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.o(bundle, -20, j10);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (r0 <= 100) goto L35;
     */
    @Override // com.google.android.gms.internal.measurement.zzcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setCurrentScreen(sb.a r3, java.lang.String r4, java.lang.String r5, long r6) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreen(sb.a, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean z10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.c();
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new p3(1, m5Var, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(Bundle bundle) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new p2(2, m5Var, bundle2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setEventInterceptor(zzci zzciVar) {
        zzb();
        t2.f fVar = new t2.f(3, this, zzciVar);
        k4 k4Var = this.f7387a.f18132j;
        l4.g(k4Var);
        if (!k4Var.m()) {
            k4 k4Var2 = this.f7387a.f18132j;
            l4.g(k4Var2);
            k4Var2.k(new t2(7, this, fVar));
            return;
        }
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.b();
        m5Var.c();
        z4 z4Var = m5Var.d;
        if (fVar != z4Var) {
            l.j("EventInterceptor already set.", z4Var == null);
        }
        m5Var.d = fVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(zzck zzckVar) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean z10, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        Boolean boolValueOf = Boolean.valueOf(z10);
        m5Var.c();
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new j0(3, m5Var, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long j10) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        k4 k4Var = m5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new d5(m5Var, j10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(String str, long j10) {
        zzb();
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        l4 l4Var = m5Var.f18367a;
        if (str != null && TextUtils.isEmpty(str)) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.a("User ID must be non-empty or null");
        } else {
            k4 k4Var = l4Var.f18132j;
            l4.g(k4Var);
            k4Var.k(new c0(2, m5Var, str));
            m5Var.r(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(String str, String str2, a aVar, boolean z10, long j10) {
        zzb();
        Object objI = sb.b.I(aVar);
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.r(str, str2, objI, z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(zzci zzciVar) {
        Object l7Var;
        zzb();
        synchronized (this.f7388b) {
            l7Var = (a5) this.f7388b.remove(Integer.valueOf(zzciVar.zzd()));
        }
        if (l7Var == null) {
            l7Var = new l7(this, zzciVar);
        }
        m5 m5Var = this.f7387a.f18138p;
        l4.f(m5Var);
        m5Var.c();
        if (m5Var.f18170e.remove(l7Var)) {
            return;
        }
        i3 i3Var = m5Var.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18038i.a("OnEventListener had not been registered");
    }

    @EnsuresNonNull({"scion"})
    public final void zzb() {
        if (this.f7387a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }
}
