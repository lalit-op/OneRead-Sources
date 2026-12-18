package wb;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzib;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
public final class l4 implements x4 {
    public static volatile l4 H;
    public volatile Boolean A;
    public final Boolean B;
    public final Boolean C;
    public volatile boolean D;
    public int E;
    public final long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18126c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fd.b f18128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f18129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w3 f18130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i3 f18131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k4 f18132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u6 f18133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k7 f18134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d3 f18135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final qb.e f18136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w5 f18137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m5 f18138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p1 f18139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q5 f18140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f18141s;
    public c3 t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j6 f18142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public m f18143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a3 f18144w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Boolean f18145y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f18146z;
    public boolean x = false;
    public final AtomicInteger F = new AtomicInteger(0);

    public l4(b5 b5Var) {
        g3 g3Var;
        String str;
        Bundle bundle;
        Context context = b5Var.f17876a;
        fd.b bVar = new fd.b(0);
        this.f18128f = bVar;
        a0.a.H0 = bVar;
        this.f18124a = context;
        this.f18125b = b5Var.f17877b;
        this.f18126c = b5Var.f17878c;
        this.d = b5Var.d;
        this.f18127e = b5Var.f17882h;
        this.A = b5Var.f17879e;
        this.f18141s = b5Var.f17884j;
        int i10 = 1;
        this.D = true;
        zzcl zzclVar = b5Var.f17881g;
        if (zzclVar != null && (bundle = zzclVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        zzib.zzd(context);
        this.f18136n = qb.e.f15528a;
        Long l10 = b5Var.f17883i;
        this.G = l10 != null ? l10.longValue() : System.currentTimeMillis();
        this.f18129g = new f(this);
        w3 w3Var = new w3(this);
        w3Var.f();
        this.f18130h = w3Var;
        i3 i3Var = new i3(this);
        i3Var.f();
        this.f18131i = i3Var;
        k7 k7Var = new k7(this);
        k7Var.f();
        this.f18134l = k7Var;
        this.f18135m = new d3(new r1.b(this));
        this.f18139q = new p1(this);
        w5 w5Var = new w5(this);
        w5Var.e();
        this.f18137o = w5Var;
        m5 m5Var = new m5(this);
        m5Var.e();
        this.f18138p = m5Var;
        u6 u6Var = new u6(this);
        u6Var.e();
        this.f18133k = u6Var;
        q5 q5Var = new q5(this);
        q5Var.f();
        this.f18140r = q5Var;
        k4 k4Var = new k4(this);
        k4Var.f();
        this.f18132j = k4Var;
        zzcl zzclVar2 = b5Var.f17881g;
        int i11 = (zzclVar2 == null || zzclVar2.zzb == 0) ? 1 : 0;
        if (context.getApplicationContext() instanceof Application) {
            f(m5Var);
            if (m5Var.f18367a.f18124a.getApplicationContext() instanceof Application) {
                Application application = (Application) m5Var.f18367a.f18124a.getApplicationContext();
                if (m5Var.f18169c == null) {
                    m5Var.f18169c = new l5(m5Var);
                }
                if (i11 != 0) {
                    application.unregisterActivityLifecycleCallbacks(m5Var.f18169c);
                    application.registerActivityLifecycleCallbacks(m5Var.f18169c);
                    i3 i3Var2 = m5Var.f18367a.f18131i;
                    g(i3Var2);
                    g3Var = i3Var2.f18043n;
                    str = "Registered activity lifecycle callback";
                }
            }
            k4Var.k(new wa.p2(this, b5Var, i10));
        }
        g(i3Var);
        g3Var = i3Var.f18038i;
        str = "Application context is not an Application";
        g3Var.a(str);
        k4Var.k(new wa.p2(this, b5Var, i10));
    }

    public static final void e(w4 w4Var) {
        if (w4Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void f(n3 n3Var) {
        if (n3Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!n3Var.f18218b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(n3Var.getClass())));
        }
    }

    public static final void g(w4 w4Var) {
        if (w4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!w4Var.f18439b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(w4Var.getClass())));
        }
    }

    public static l4 o(Context context, zzcl zzclVar, Long l10) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.zze == null || zzclVar.zzf == null)) {
            zzclVar = new zzcl(zzclVar.zza, zzclVar.zzb, zzclVar.zzc, zzclVar.zzd, null, null, zzclVar.zzg, null);
        }
        com.google.android.gms.common.internal.l.h(context);
        com.google.android.gms.common.internal.l.h(context.getApplicationContext());
        if (H == null) {
            synchronized (l4.class) {
                if (H == null) {
                    H = new l4(new b5(context, zzclVar, l10));
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.l.h(H);
            H.A = Boolean.valueOf(zzclVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.l.h(H);
        return H;
    }

    @Override // wb.x4
    @Pure
    public final fd.b a() {
        return this.f18128f;
    }

    public final void b() {
        this.F.incrementAndGet();
    }

    public final boolean c() {
        return h() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0034, please report this as an issue */
    public final boolean d() {
        k7 k7Var;
        boolean z10;
        Boolean boolValueOf;
        String strI;
        a3 a3VarL;
        boolean z11;
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        k4 k4Var = this.f18132j;
        g(k4Var);
        k4Var.b();
        Boolean bool = this.f18145y;
        qb.e eVar = this.f18136n;
        if (bool == null || this.f18146z == 0) {
            eVar.getClass();
            this.f18146z = SystemClock.elapsedRealtime();
            k7Var = this.f18134l;
            e(k7Var);
            if (k7Var.L("android.permission.INTERNET") || !k7Var.L("android.permission.ACCESS_NETWORK_STATE")) {
                z10 = false;
            } else {
                Context context = this.f18124a;
                if (rb.c.a(context).c() || this.f18129g.o() || (k7.R(context) && k7.S(context))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            boolValueOf = Boolean.valueOf(z10);
            this.f18145y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                strI = l().i();
                a3VarL = l();
                a3VarL.c();
                if (!k7Var.D(strI, a3VarL.f17860m)) {
                    a3 a3VarL2 = l();
                    a3VarL2.c();
                    z11 = TextUtils.isEmpty(a3VarL2.f17860m) ? false : true;
                }
                this.f18145y = Boolean.valueOf(z11);
            }
        } else if (!bool.booleanValue()) {
            eVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.f18146z) > 1000) {
                eVar.getClass();
                this.f18146z = SystemClock.elapsedRealtime();
                k7Var = this.f18134l;
                e(k7Var);
                if (k7Var.L("android.permission.INTERNET")) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                boolValueOf = Boolean.valueOf(z10);
                this.f18145y = boolValueOf;
                if (boolValueOf.booleanValue()) {
                    strI = l().i();
                    a3VarL = l();
                    a3VarL.c();
                    if (!k7Var.D(strI, a3VarL.f17860m)) {
                        a3 a3VarL3 = l();
                        a3VarL3.c();
                        if (TextUtils.isEmpty(a3VarL3.f17860m)) {
                        }
                    }
                    this.f18145y = Boolean.valueOf(z11);
                }
            }
        }
        return this.f18145y.booleanValue();
    }

    public final int h() {
        k4 k4Var = this.f18132j;
        g(k4Var);
        k4Var.b();
        if (this.f18129g.m()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        k4 k4Var2 = this.f18132j;
        g(k4Var2);
        k4Var2.b();
        if (!this.D) {
            return 8;
        }
        w3 w3Var = this.f18130h;
        e(w3Var);
        Boolean boolJ = w3Var.j();
        if (boolJ != null) {
            return boolJ.booleanValue() ? 0 : 3;
        }
        f fVar = this.f18129g;
        fd.b bVar = fVar.f18367a.f18128f;
        Boolean boolJ2 = fVar.j("firebase_analytics_collection_enabled");
        if (boolJ2 != null) {
            return boolJ2.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    @Pure
    public final p1 i() {
        p1 p1Var = this.f18139q;
        if (p1Var != null) {
            return p1Var;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final f j() {
        return this.f18129g;
    }

    @Pure
    public final m k() {
        g(this.f18143v);
        return this.f18143v;
    }

    @Pure
    public final a3 l() {
        f(this.f18144w);
        return this.f18144w;
    }

    @Pure
    public final c3 m() {
        f(this.t);
        return this.t;
    }

    @Pure
    public final d3 n() {
        return this.f18135m;
    }

    @Pure
    public final j6 p() {
        f(this.f18142u);
        return this.f18142u;
    }

    @Override // wb.x4
    @Pure
    public final i3 zzaA() {
        i3 i3Var = this.f18131i;
        g(i3Var);
        return i3Var;
    }

    @Override // wb.x4
    @Pure
    public final k4 zzaB() {
        k4 k4Var = this.f18132j;
        g(k4Var);
        return k4Var;
    }

    @Override // wb.x4
    @Pure
    public final Context zzaw() {
        return this.f18124a;
    }

    @Override // wb.x4
    @Pure
    public final qb.c zzax() {
        return this.f18136n;
    }
}
