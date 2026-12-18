package com.my.target;

import android.content.Context;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.mediation.AdNetworkConfig;
import com.my.target.mediation.MediationAdConfig;
import com.my.target.mediation.MediationAdapter;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q4<T extends MediationAdapter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f9692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y4.a f9693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o4 f9694c;
    public T d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<Context> f9695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w7 f9696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q4<T>.b f9697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y4 f9699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9700j;

    public static class a implements MediationAdConfig {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9703c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map<String, String> f9704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final MyTargetPrivacy f9705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AdNetworkConfig f9706g;

        public a(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, AdNetworkConfig adNetworkConfig) {
            this.f9701a = str;
            this.f9702b = str2;
            this.f9704e = map;
            this.d = i10;
            this.f9703c = i11;
            this.f9705f = myTargetPrivacy;
            this.f9706g = adNetworkConfig;
        }

        public static a a(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, AdNetworkConfig adNetworkConfig) {
            return new a(str, str2, map, i10, i11, myTargetPrivacy, adNetworkConfig);
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public AdNetworkConfig getAdNetworkConfig() {
            return this.f9706g;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public int getAge() {
            return this.d;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public int getGender() {
            return this.f9703c;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public String getPayload() {
            return this.f9702b;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public String getPlacementId() {
            return this.f9701a;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public MyTargetPrivacy getPrivacy() {
            return this.f9705f;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public Map<String, String> getServerParams() {
            return this.f9704e;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public boolean isUserAgeRestricted() {
            return this.f9705f.userAgeRestricted;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public boolean isUserConsent() {
            Boolean bool = this.f9705f.userConsent;
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.my.target.mediation.MediationAdConfig
        public boolean isUserConsentSpecified() {
            return this.f9705f.userConsent != null;
        }
    }

    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f9707a;

        public b(p4 p4Var) {
            this.f9707a = p4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            c9.a("MediationEngine: Timeout for " + this.f9707a.b() + " ad network");
            Context contextL = q4.this.l();
            if (contextL != null) {
                q4.this.a(this.f9707a, "networkTimeout", contextL);
            }
            q4.this.a(this.f9707a, false);
        }
    }

    public q4(o4 o4Var, j jVar, y4.a aVar) {
        this.f9694c = o4Var;
        this.f9692a = jVar;
        this.f9693b = aVar;
    }

    public final T a(p4 p4Var) {
        return "myTarget".equals(p4Var.b()) ? (T) k() : (T) a(p4Var.a());
    }

    public final T a(String str) {
        try {
            return (T) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th2) {
            c9.b("MediationEngine: Error – " + th2.toString());
            return null;
        }
    }

    public abstract void a(T t, p4 p4Var, Context context);

    public void a(p4 p4Var, String str, Context context) {
        y8.a(p4Var.h().b(str), context);
    }

    public void a(p4 p4Var, boolean z10) {
        q4<T>.b bVar = this.f9697g;
        if (bVar == null || bVar.f9707a != p4Var) {
            return;
        }
        Context contextL = l();
        y4 y4Var = this.f9699i;
        if (y4Var != null && contextL != null) {
            y4Var.b();
            this.f9699i.b(contextL);
        }
        w7 w7Var = this.f9696f;
        if (w7Var != null) {
            w7Var.b(this.f9697g);
            this.f9696f.close();
            this.f9696f = null;
        }
        this.f9697g = null;
        if (!z10) {
            m();
            return;
        }
        this.f9698h = p4Var.b();
        this.f9700j = p4Var.f();
        if (contextL != null) {
            a(p4Var, "networkFilled", contextL);
        }
    }

    public abstract boolean a(MediationAdapter mediationAdapter);

    public void b(Context context) {
        this.f9695e = new WeakReference<>(context);
        m();
    }

    public String c() {
        return this.f9698h;
    }

    public float d() {
        return this.f9700j;
    }

    public abstract void j();

    public abstract T k();

    public Context l() {
        WeakReference<Context> weakReference = this.f9695e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void m() {
        T t = this.d;
        if (t != null) {
            try {
                t.destroy();
            } catch (Throwable th2) {
                c9.b("MediationEngine: Error - " + th2.toString());
            }
            this.d = null;
        }
        Context contextL = l();
        if (contextL == null) {
            c9.b("MediationEngine: Can't configure next ad network, context is null");
            return;
        }
        p4 p4VarD = this.f9694c.d();
        if (p4VarD == null) {
            c9.a("MediationEngine: No ad networks available");
            j();
            return;
        }
        c9.a("MediationEngine: Prepare adapter for " + p4VarD.b() + " ad network");
        T t10 = (T) a(p4VarD);
        this.d = t10;
        if (t10 == null || !a(t10)) {
            c9.b("MediationEngine: Can't create adapter, class " + p4VarD.a() + " not found or invalid");
            a(p4VarD, "networkAdapterInvalid", contextL);
            m();
            return;
        }
        c9.a("MediationEngine: Adapter created");
        this.f9699i = this.f9693b.a(p4VarD.b(), p4VarD.f());
        w7 w7Var = this.f9696f;
        if (w7Var != null) {
            w7Var.close();
        }
        int i10 = p4VarD.i();
        if (i10 > 0) {
            this.f9697g = new b(p4VarD);
            w7 w7VarA = w7.a(i10);
            this.f9696f = w7VarA;
            w7VarA.a(this.f9697g);
        } else {
            this.f9697g = null;
        }
        a(p4VarD, "networkRequested", contextL);
        a(this.d, p4VarD, contextL);
    }
}
