package wb;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzos;
import com.google.android.gms.internal.measurement.zzpe;
import com.google.android.gms.internal.measurement.zzqr;
import com.google.android.gms.measurement.internal.zzah;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class m5 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l5 f18169c;
    public z4 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f18170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f18172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f18173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f18174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f18176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o7 f18179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18180o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c2.a f18181p;

    public m5(l4 l4Var) {
        super(l4Var);
        this.f18170e = new CopyOnWriteArraySet();
        this.f18173h = new Object();
        this.f18180o = true;
        this.f18181p = new c2.a(this);
        this.f18172g = new AtomicReference();
        this.f18174i = new g(null, null);
        this.f18175j = 100;
        this.f18177l = -1L;
        this.f18178m = 100;
        this.f18176k = new AtomicLong(0L);
        this.f18179n = new o7(l4Var);
    }

    public static /* bridge */ /* synthetic */ void w(m5 m5Var, g gVar, g gVar2) {
        boolean z10;
        zzah[] zzahVarArr = {zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE};
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                z10 = false;
                break;
            }
            zzah zzahVar = zzahVarArr[i10];
            if (!gVar2.f(zzahVar) && gVar.f(zzahVar)) {
                z10 = true;
                break;
            }
            i10++;
        }
        boolean zG = gVar.g(gVar2, zzah.ANALYTICS_STORAGE, zzah.AD_STORAGE);
        if (z10 || zG) {
            m5Var.f18367a.l().j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:24:0x008d  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void x(m5 m5Var, g gVar, int i10, long j10, boolean z10, boolean z11) {
        w3 w3Var;
        i3 i3Var;
        String str;
        j6 j6VarP;
        Object obj;
        m5Var.b();
        m5Var.c();
        long j11 = m5Var.f18177l;
        l4 l4Var = m5Var.f18367a;
        if (j10 <= j11) {
            int i11 = m5Var.f18178m;
            g gVar2 = g.f17994b;
            if (i11 <= i10) {
                i3Var = l4Var.f18131i;
                l4.g(i3Var);
                str = "Dropped out-of-date consent setting, proposed settings";
                obj = gVar;
            } else {
                w3Var = l4Var.f18130h;
                l4.e(w3Var);
                w3Var.b();
                if (w3Var.n(i10)) {
                    SharedPreferences.Editor editorEdit = w3Var.g().edit();
                    editorEdit.putString("consent_settings", gVar.e());
                    editorEdit.putInt("consent_source", i10);
                    editorEdit.apply();
                    m5Var.f18177l = j10;
                    m5Var.f18178m = i10;
                    j6VarP = l4Var.p();
                    j6VarP.b();
                    j6VarP.c();
                    if (z10) {
                        l4 l4Var2 = j6VarP.f18367a;
                        l4Var2.getClass();
                        l4Var2.m().h();
                    }
                    if (j6VarP.j()) {
                        j6VarP.o(new mb.j0(5, j6VarP, j6VarP.l(false)));
                    }
                    if (z11) {
                        l4Var.p().s(new AtomicReference());
                        return;
                    }
                    return;
                }
                i3Var = l4Var.f18131i;
                l4.g(i3Var);
                Integer numValueOf = Integer.valueOf(i10);
                str = "Lower precedence consent source ignored, proposed source";
                obj = numValueOf;
            }
        } else {
            w3Var = l4Var.f18130h;
            l4.e(w3Var);
            w3Var.b();
            if (w3Var.n(i10)) {
                SharedPreferences.Editor editorEdit2 = w3Var.g().edit();
                editorEdit2.putString("consent_settings", gVar.e());
                editorEdit2.putInt("consent_source", i10);
                editorEdit2.apply();
                m5Var.f18177l = j10;
                m5Var.f18178m = i10;
                j6VarP = l4Var.p();
                j6VarP.b();
                j6VarP.c();
                if (z10) {
                    l4 l4Var3 = j6VarP.f18367a;
                    l4Var3.getClass();
                    l4Var3.m().h();
                }
                if (j6VarP.j()) {
                    j6VarP.o(new mb.j0(5, j6VarP, j6VarP.l(false)));
                }
                if (z11) {
                    l4Var.p().s(new AtomicReference());
                    return;
                }
                return;
            }
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            Integer numValueOf2 = Integer.valueOf(i10);
            str = "Lower precedence consent source ignored, proposed source";
            obj = numValueOf2;
        }
        i3Var.f18041l.b(obj, str);
    }

    @Override // wb.n3
    public final boolean f() {
        return false;
    }

    public final void g(Bundle bundle, String str, String str2) {
        l4 l4Var = this.f18367a;
        l4Var.f18136n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.google.android.gms.common.internal.l.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.k(new wa.t2(4, this, bundle2));
    }

    public final void h() {
        l4 l4Var = this.f18367a;
        if (!(l4Var.f18124a.getApplicationContext() instanceof Application) || this.f18169c == null) {
            return;
        }
        ((Application) l4Var.f18124a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f18169c);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x010a A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:50:0x00c4, B:52:0x00c8, B:53:0x00d3, B:83:0x0172, B:54:0x00d8, B:56:0x00e2, B:58:0x00e8, B:60:0x00f3, B:61:0x0106, B:62:0x010a, B:64:0x0112, B:66:0x0118, B:68:0x0123, B:70:0x0139, B:72:0x013d, B:76:0x014b, B:79:0x0153, B:82:0x0165, B:87:0x0176), top: B:103:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0112 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:50:0x00c4, B:52:0x00c8, B:53:0x00d3, B:83:0x0172, B:54:0x00d8, B:56:0x00e2, B:58:0x00e8, B:60:0x00f3, B:61:0x0106, B:62:0x010a, B:64:0x0112, B:66:0x0118, B:68:0x0123, B:70:0x0139, B:72:0x013d, B:76:0x014b, B:79:0x0153, B:82:0x0165, B:87:0x0176), top: B:103:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0118 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:50:0x00c4, B:52:0x00c8, B:53:0x00d3, B:83:0x0172, B:54:0x00d8, B:56:0x00e2, B:58:0x00e8, B:60:0x00f3, B:61:0x0106, B:62:0x010a, B:64:0x0112, B:66:0x0118, B:68:0x0123, B:70:0x0139, B:72:0x013d, B:76:0x014b, B:79:0x0153, B:82:0x0165, B:87:0x0176), top: B:103:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0139 A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:50:0x00c4, B:52:0x00c8, B:53:0x00d3, B:83:0x0172, B:54:0x00d8, B:56:0x00e2, B:58:0x00e8, B:60:0x00f3, B:61:0x0106, B:62:0x010a, B:64:0x0112, B:66:0x0118, B:68:0x0123, B:70:0x0139, B:72:0x013d, B:76:0x014b, B:79:0x0153, B:82:0x0165, B:87:0x0176), top: B:103:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x013d A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:50:0x00c4, B:52:0x00c8, B:53:0x00d3, B:83:0x0172, B:54:0x00d8, B:56:0x00e2, B:58:0x00e8, B:60:0x00f3, B:61:0x0106, B:62:0x010a, B:64:0x0112, B:66:0x0118, B:68:0x0123, B:70:0x0139, B:72:0x013d, B:76:0x014b, B:79:0x0153, B:82:0x0165, B:87:0x0176), top: B:103:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0146  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x0185  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:0x018b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0195  */
    /* JADX WARN: Code duplicated, block: B:98:0x0198  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0121, code lost:
    
        if (r6 > 100) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(java.lang.String r21, java.lang.String r22, android.os.Bundle r23, boolean r24, boolean r25, long r26) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.m5.i(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    public final void j(Bundle bundle, String str, String str2) {
        b();
        this.f18367a.f18136n.getClass();
        k(str, str2, bundle, System.currentTimeMillis());
    }

    public final void k(String str, String str2, Bundle bundle, long j10) {
        b();
        l(str, str2, j10, bundle, true, this.d == null || k7.P(str2), true, null);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0389  */
    /* JADX WARN: Code duplicated, block: B:144:0x03af  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x03db  */
    /* JADX WARN: Code duplicated, block: B:154:0x03df  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x0402  */
    /* JADX WARN: Code duplicated, block: B:166:0x040a  */
    /* JADX WARN: Code duplicated, block: B:167:0x040f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0419  */
    /* JADX WARN: Code duplicated, block: B:173:0x045f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0470  */
    /* JADX WARN: Code duplicated, block: B:177:0x0483  */
    /* JADX WARN: Code duplicated, block: B:180:0x0491 A[LOOP:2: B:178:0x048b->B:180:0x0491, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x04a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    public final void l(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        char c4;
        boolean z13;
        boolean z14;
        w3 w3Var;
        long j11;
        long j12;
        ArrayList arrayList;
        int size;
        int i10;
        int i11;
        Bundle bundleJ0;
        String str4;
        Bundle bundle2;
        c3 c3VarM;
        byte[] bArrMarshall;
        boolean zJ;
        boolean z15;
        Iterator it;
        String str5;
        Object obj;
        Bundle[] bundleArr;
        Object[] array;
        int i12;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.h(bundle);
        b();
        c();
        l4 l4Var = this.f18367a;
        boolean zC = l4Var.c();
        i3 i3Var = l4Var.f18131i;
        if (!zC) {
            l4.g(i3Var);
            i3Var.f18042m.a("Event not sent since app measurement is disabled");
            return;
        }
        List list = l4Var.l().f17856i;
        if (list != null && !list.contains(str2)) {
            l4.g(i3Var);
            i3Var.f18042m.c(str2, "Dropping non-safelisted event. event name, origin", str);
            return;
        }
        if (!this.f18171f) {
            this.f18171f = true;
            try {
                boolean z16 = l4Var.f18127e;
                Context context = l4Var.f18124a;
                try {
                    (!z16 ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e4) {
                    l4.g(i3Var);
                    i3Var.f18038i.b(e4, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                l4.g(i3Var);
                i3Var.f18041l.a("Tag Manager is not found and thus will not be used");
            }
        }
        boolean zEquals = "_cmp".equals(str2);
        qb.e eVar = l4Var.f18136n;
        if (zEquals && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            eVar.getClass();
            c4 = 0;
            z13 = true;
            s(System.currentTimeMillis(), string, "auto", "_lgclid");
        } else {
            c4 = 0;
            z13 = true;
        }
        w3 w3Var2 = l4Var.f18130h;
        k7 k7Var = l4Var.f18134l;
        if (z10 && (k7.f18109h[c4].equals(str2) ^ z13)) {
            l4.e(k7Var);
            l4.e(w3Var2);
            k7Var.q(bundle, w3Var2.f18438w.a());
        }
        c2.a aVar = this.f18181p;
        d3 d3Var = l4Var.f18135m;
        if (!z12 && !"_iap".equals(str2)) {
            l4.e(k7Var);
            if (!k7Var.K("event", str2)) {
                i12 = 2;
            } else if (k7Var.H("event", a0.b.Y, a0.b.Z, str2)) {
                k7Var.f18367a.getClass();
                if (k7Var.E(40, "event", str2)) {
                    i12 = 0;
                } else {
                    i12 = 2;
                }
            } else {
                i12 = 13;
            }
            if (i12 != 0) {
                l4.g(i3Var);
                i3Var.f18037h.b(d3Var.d(str2), "Invalid public event name. Event will not be logged (FE)");
                l4.e(k7Var);
                k7Var.getClass();
                String strJ = k7.j(40, str2, z13);
                int length = str2 != null ? str2.length() : 0;
                l4.e(k7Var);
                k7Var.getClass();
                k7.t(aVar, null, i12, "_ev", strJ, length);
                return;
            }
        }
        w5 w5Var = l4Var.f18137o;
        l4.f(w5Var);
        s5 s5VarI = w5Var.i(false);
        if (s5VarI != null && !bundle.containsKey("_sc")) {
            s5VarI.d = z13;
        }
        k7.p(s5VarI, bundle, z10 && !z12);
        boolean zEquals2 = "am".equals(str);
        boolean zP = k7.P(str2);
        if (!z10 || this.d == null || zP) {
            z14 = zEquals2;
        } else {
            if (!zEquals2) {
                l4.g(i3Var);
                i3Var.f18042m.c(d3Var.d(str2), "Passing event to registered event handler (FE)", d3Var.b(bundle));
                com.google.android.gms.common.internal.l.h(this.d);
                ((t2.f) this.d).c(str, str2, bundle, j10);
                return;
            }
            z14 = true;
        }
        if (l4Var.d()) {
            l4.e(k7Var);
            int iB0 = k7Var.b0(str2);
            if (iB0 != 0) {
                l4.g(i3Var);
                i3Var.f18037h.b(d3Var.d(str2), "Invalid event name. Event will not be logged (FE)");
                l4.e(k7Var);
                k7Var.getClass();
                String strJ2 = k7.j(40, str2, true);
                int length2 = str2 != null ? str2.length() : 0;
                l4.e(k7Var);
                k7Var.getClass();
                k7.t(aVar, str3, iB0, "_ev", strJ2, length2);
                return;
            }
            String str6 = "_o";
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
            l4.e(k7Var);
            Bundle bundleK0 = k7Var.k0(str2, bundle, listUnmodifiableList, z12);
            com.google.android.gms.common.internal.l.h(bundleK0);
            l4.f(w5Var);
            s5 s5VarI2 = w5Var.i(false);
            u6 u6Var = l4Var.f18133k;
            boolean z17 = z14;
            if (s5VarI2 == null || !"_ae".equals(str2)) {
                w3Var = w3Var2;
            } else {
                l4.f(u6Var);
                s6 s6Var = u6Var.f18351e;
                s6Var.d.f18367a.f18136n.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                w3Var = w3Var2;
                long j13 = jElapsedRealtime - s6Var.f18313b;
                s6Var.f18313b = jElapsedRealtime;
                if (j13 > 0) {
                    l4.e(k7Var);
                    k7Var.n(bundleK0, j13);
                }
            }
            zzos.zzc();
            if (l4Var.f18129g.k(null, w2.f18383e0)) {
                if (!"auto".equals(str) && "_ssr".equals(str2)) {
                    l4.e(k7Var);
                    String string2 = bundleK0.getString("_ffr");
                    int i13 = qb.k.f15536a;
                    if (string2 == null || string2.trim().isEmpty()) {
                        string2 = null;
                    } else if (string2 != null) {
                        string2 = string2.trim();
                    }
                    w3 w3Var3 = k7Var.f18367a.f18130h;
                    l4.e(w3Var3);
                    String strA = w3Var3.t.a();
                    boolean z18 = string2 == strA || (string2 != null && string2.equals(strA));
                    l4 l4Var2 = k7Var.f18367a;
                    if (z18) {
                        i3 i3Var2 = l4Var2.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18042m.a("Not logging duplicate session_start_with_rollout event");
                        return;
                    } else {
                        w3 w3Var4 = l4Var2.f18130h;
                        l4.e(w3Var4);
                        w3Var4.t.b(string2);
                    }
                } else if ("_ae".equals(str2)) {
                    l4.e(k7Var);
                    w3 w3Var5 = k7Var.f18367a.f18130h;
                    l4.e(w3Var5);
                    String strA2 = w3Var5.t.a();
                    if (!TextUtils.isEmpty(strA2)) {
                        bundleK0.putString("_ffr", strA2);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleK0);
            l4.e(w3Var);
            w3 w3Var6 = w3Var;
            if (w3Var6.f18430n.a() > 0) {
                l4.e(w3Var6);
                if (w3Var6.m(j10)) {
                    l4.e(w3Var6);
                    if (w3Var6.f18433q.b()) {
                        l4.g(i3Var);
                        i3Var.f18043n.a("Current session is expired, remove the session number, ID, and engagement time");
                        eVar.getClass();
                        j11 = j10;
                        s(System.currentTimeMillis(), null, "auto", "_sid");
                        eVar.getClass();
                        s(System.currentTimeMillis(), null, "auto", "_sno");
                        eVar.getClass();
                        s(System.currentTimeMillis(), null, "auto", "_se");
                        l4.e(w3Var6);
                        j12 = 0;
                        w3Var6.f18431o.b(0L);
                    }
                    if (bundleK0.getLong("extend_session", j12) == 1) {
                        l4.g(i3Var);
                        i3Var.f18043n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                        l4.f(u6Var);
                        u6Var.d.b(j11, true);
                    }
                    arrayList = new ArrayList(bundleK0.keySet());
                    Collections.sort(arrayList);
                    size = arrayList.size();
                    for (i10 = 0; i10 < size; i10++) {
                        str5 = (String) arrayList.get(i10);
                        if (str5 != null) {
                            l4.e(k7Var);
                            obj = bundleK0.get(str5);
                            if (obj instanceof Bundle) {
                                bundleArr = new Bundle[]{(Bundle) obj};
                            } else {
                                if (obj instanceof Parcelable[]) {
                                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                                    array = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                                } else if (obj instanceof ArrayList) {
                                    ArrayList arrayList3 = (ArrayList) obj;
                                    array = arrayList3.toArray(new Bundle[arrayList3.size()]);
                                } else {
                                    bundleArr = null;
                                }
                                bundleArr = (Bundle[]) array;
                            }
                            if (bundleArr != null) {
                                bundleK0.putParcelableArray(str5, bundleArr);
                            }
                        }
                    }
                    i11 = 0;
                    while (i11 < arrayList2.size()) {
                        bundleJ0 = (Bundle) arrayList2.get(i11);
                        if (i11 != 0) {
                            str4 = "_ep";
                        } else {
                            str4 = str2;
                        }
                        String str7 = str6;
                        bundleJ0.putString(str7, str);
                        if (z11) {
                            l4.e(k7Var);
                            bundleJ0 = k7Var.j0(bundleJ0);
                        }
                        bundle2 = bundleJ0;
                        ArrayList arrayList4 = arrayList2;
                        s sVar = new s(str4, new q(bundle2), str, j10);
                        j6 j6VarP = l4Var.p();
                        j6VarP.getClass();
                        j6VarP.b();
                        j6VarP.c();
                        l4 l4Var3 = j6VarP.f18367a;
                        l4Var3.getClass();
                        c3VarM = l4Var3.m();
                        c3VarM.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        t.a(sVar, parcelObtain, 0);
                        bArrMarshall = parcelObtain.marshall();
                        parcelObtain.recycle();
                        if (bArrMarshall.length > 131072) {
                            i3 i3Var3 = c3VarM.f18367a.f18131i;
                            l4.g(i3Var3);
                            i3Var3.f18036g.a("Event is too long for local database. Sending event directly to service");
                            z15 = true;
                            zJ = false;
                        } else {
                            zJ = c3VarM.j(0, bArrMarshall);
                            z15 = true;
                        }
                        j6VarP.o(new d6(j6VarP, j6VarP.l(z15), zJ, sVar));
                        if (!z17) {
                            it = this.f18170e.iterator();
                            while (it.hasNext()) {
                                ((a5) it.next()).a(str, str2, new Bundle(bundle2), j10);
                            }
                        }
                        i11++;
                        arrayList2 = arrayList4;
                        str6 = str7;
                    }
                    l4.f(w5Var);
                    if (w5Var.i(false) == null && "_ae".equals(str2)) {
                        l4.f(u6Var);
                        eVar.getClass();
                        u6Var.f18351e.a(SystemClock.elapsedRealtime(), true, true);
                        return;
                    }
                }
                j11 = j10;
            } else {
                j11 = j10;
            }
            j12 = 0;
            if (bundleK0.getLong("extend_session", j12) == 1) {
                l4.g(i3Var);
                i3Var.f18043n.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                l4.f(u6Var);
                u6Var.d.b(j11, true);
            }
            arrayList = new ArrayList(bundleK0.keySet());
            Collections.sort(arrayList);
            size = arrayList.size();
            while (i10 < size) {
                str5 = (String) arrayList.get(i10);
                if (str5 != null) {
                    l4.e(k7Var);
                    obj = bundleK0.get(str5);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else {
                        if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                            array = Arrays.copyOf(parcelableArr2, parcelableArr2.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList5 = (ArrayList) obj;
                            array = arrayList5.toArray(new Bundle[arrayList5.size()]);
                        } else {
                            bundleArr = null;
                        }
                        bundleArr = (Bundle[]) array;
                    }
                    if (bundleArr != null) {
                        bundleK0.putParcelableArray(str5, bundleArr);
                    }
                }
            }
            i11 = 0;
            while (i11 < arrayList2.size()) {
                bundleJ0 = (Bundle) arrayList2.get(i11);
                if (i11 != 0) {
                    str4 = "_ep";
                } else {
                    str4 = str2;
                }
                String str8 = str6;
                bundleJ0.putString(str8, str);
                if (z11) {
                    l4.e(k7Var);
                    bundleJ0 = k7Var.j0(bundleJ0);
                }
                bundle2 = bundleJ0;
                ArrayList arrayList6 = arrayList2;
                s sVar2 = new s(str4, new q(bundle2), str, j10);
                j6 j6VarP2 = l4Var.p();
                j6VarP2.getClass();
                j6VarP2.b();
                j6VarP2.c();
                l4 l4Var4 = j6VarP2.f18367a;
                l4Var4.getClass();
                c3VarM = l4Var4.m();
                c3VarM.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                t.a(sVar2, parcelObtain2, 0);
                bArrMarshall = parcelObtain2.marshall();
                parcelObtain2.recycle();
                if (bArrMarshall.length > 131072) {
                    i3 i3Var4 = c3VarM.f18367a.f18131i;
                    l4.g(i3Var4);
                    i3Var4.f18036g.a("Event is too long for local database. Sending event directly to service");
                    z15 = true;
                    zJ = false;
                } else {
                    zJ = c3VarM.j(0, bArrMarshall);
                    z15 = true;
                }
                j6VarP2.o(new d6(j6VarP2, j6VarP2.l(z15), zJ, sVar2));
                if (!z17) {
                    it = this.f18170e.iterator();
                    while (it.hasNext()) {
                        ((a5) it.next()).a(str, str2, new Bundle(bundle2), j10);
                    }
                }
                i11++;
                arrayList2 = arrayList6;
                str6 = str8;
            }
            l4.f(w5Var);
            if (w5Var.i(false) == null) {
            }
        }
    }

    public final void m(long j10, boolean z10) {
        b();
        c();
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.a("Resetting analytics data (FE)");
        u6 u6Var = l4Var.f18133k;
        l4.f(u6Var);
        u6Var.b();
        s6 s6Var = u6Var.f18351e;
        s6Var.f18314c.a();
        s6Var.f18312a = 0L;
        s6Var.f18313b = 0L;
        zzqr.zzc();
        v2 v2Var = w2.f18395k0;
        f fVar = l4Var.f18129g;
        if (fVar.k(null, v2Var)) {
            l4Var.l().j();
        }
        boolean zC = l4Var.c();
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        w3Var.f18421e.b(j10);
        l4 l4Var2 = w3Var.f18367a;
        w3 w3Var2 = l4Var2.f18130h;
        l4.e(w3Var2);
        if (!TextUtils.isEmpty(w3Var2.t.a())) {
            w3Var.t.b(null);
        }
        zzpe.zzc();
        v2 v2Var2 = w2.f18385f0;
        f fVar2 = l4Var2.f18129g;
        if (fVar2.k(null, v2Var2)) {
            w3Var.f18430n.b(0L);
        }
        w3Var.f18431o.b(0L);
        if (!fVar2.m()) {
            w3Var.l(!zC);
        }
        w3Var.f18436u.b(null);
        w3Var.f18437v.b(0L);
        w3Var.f18438w.b(null);
        if (z10) {
            j6 j6VarP = l4Var.p();
            j6VarP.b();
            j6VarP.c();
            m7 m7VarL = j6VarP.l(false);
            l4 l4Var3 = j6VarP.f18367a;
            l4Var3.getClass();
            l4Var3.m().h();
            j6VarP.o(new wa.u2(4, j6VarP, m7VarL));
        }
        zzpe.zzc();
        if (fVar.k(null, v2Var2)) {
            l4.f(u6Var);
            u6Var.d.a();
        }
        this.f18180o = !zC;
    }

    public final void n(Bundle bundle, long j10) {
        com.google.android.gms.common.internal.l.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        boolean zIsEmpty = TextUtils.isEmpty(bundle2.getString("app_id"));
        l4 l4Var = this.f18367a;
        if (!zIsEmpty) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        a0.a.S(bundle2, "app_id", String.class, null);
        a0.a.S(bundle2, "origin", String.class, null);
        a0.a.S(bundle2, "name", String.class, null);
        a0.a.S(bundle2, "value", Object.class, null);
        a0.a.S(bundle2, "trigger_event_name", String.class, null);
        a0.a.S(bundle2, "trigger_timeout", Long.class, 0L);
        a0.a.S(bundle2, "timed_out_event_name", String.class, null);
        a0.a.S(bundle2, "timed_out_event_params", Bundle.class, null);
        a0.a.S(bundle2, "triggered_event_name", String.class, null);
        a0.a.S(bundle2, "triggered_event_params", Bundle.class, null);
        a0.a.S(bundle2, "time_to_live", Long.class, 0L);
        a0.a.S(bundle2, "expired_event_name", String.class, null);
        a0.a.S(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.l.e(bundle2.getString("name"));
        com.google.android.gms.common.internal.l.e(bundle2.getString("origin"));
        com.google.android.gms.common.internal.l.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        k7 k7Var = l4Var.f18134l;
        l4.e(k7Var);
        int iE0 = k7Var.e0(string);
        d3 d3Var = l4Var.f18135m;
        i3 i3Var2 = l4Var.f18131i;
        if (iE0 != 0) {
            l4.g(i3Var2);
            i3Var2.f18035f.b(d3Var.f(string), "Invalid conditional user property name");
            return;
        }
        k7 k7Var2 = l4Var.f18134l;
        l4.e(k7Var2);
        if (k7Var2.a0(obj, string) != 0) {
            l4.g(i3Var2);
            i3Var2.f18035f.c(d3Var.f(string), "Invalid conditional user property value", obj);
            return;
        }
        l4.e(k7Var2);
        Object objH = k7Var2.h(obj, string);
        if (objH == null) {
            l4.g(i3Var2);
            i3Var2.f18035f.c(d3Var.f(string), "Unable to normalize conditional user property value", obj);
            return;
        }
        a0.a.U(bundle2, objH);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            l4.g(i3Var2);
            i3Var2.f18035f.c(d3Var.f(string), "Invalid conditional user property timeout", Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            k4 k4Var = l4Var.f18132j;
            l4.g(k4Var);
            k4Var.k(new mb.j0(2, this, bundle2));
        } else {
            l4.g(i3Var2);
            i3Var2.f18035f.c(d3Var.f(string), "Invalid conditional user property time to live", Long.valueOf(j12));
        }
    }

    public final void o(Bundle bundle, int i10, long j10) {
        Object obj;
        String string;
        c();
        g gVar = g.f17994b;
        zzah[] zzahVarArrValues = zzah.values();
        int length = zzahVarArrValues.length;
        int i11 = 0;
        while (true) {
            obj = null;
            if (i11 >= length) {
                break;
            }
            zzah zzahVar = zzahVarArrValues[i11];
            if (bundle.containsKey(zzahVar.zzd) && (string = bundle.getString(zzahVar.zzd)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i11++;
        }
        if (obj != null) {
            l4 l4Var = this.f18367a;
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18040k.b(obj, "Ignoring invalid consent setting");
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18040k.a("Valid consent values are 'granted', 'denied'");
        }
        p(g.a(bundle), i10, j10);
    }

    public final void p(g gVar, int i10, long j10) {
        g gVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        g gVarD = gVar;
        c();
        if (i10 != -10 && ((Boolean) gVarD.f17995a.get(zzah.AD_STORAGE)) == null && ((Boolean) gVarD.f17995a.get(zzah.ANALYTICS_STORAGE)) == null) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18040k.a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f18173h) {
            try {
                gVar2 = this.f18174i;
                int i11 = this.f18175j;
                g gVar3 = g.f17994b;
                z10 = true;
                z11 = false;
                if (i10 <= i11) {
                    boolean zG = gVarD.g(gVar2, (zzah[]) gVarD.f17995a.keySet().toArray(new zzah[0]));
                    zzah zzahVar = zzah.ANALYTICS_STORAGE;
                    if (gVarD.f(zzahVar) && !this.f18174i.f(zzahVar)) {
                        z11 = true;
                    }
                    gVarD = gVarD.d(this.f18174i);
                    this.f18174i = gVarD;
                    this.f18175j = i10;
                    z12 = z11;
                    z11 = zG;
                } else {
                    z10 = false;
                    z12 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z10) {
            i3 i3Var2 = this.f18367a.f18131i;
            l4.g(i3Var2);
            i3Var2.f18041l.b(gVarD, "Ignoring lower-priority consent settings, proposed settings");
            return;
        }
        long andIncrement = this.f18176k.getAndIncrement();
        if (z11) {
            this.f18172g.set(null);
            k4 k4Var = this.f18367a.f18132j;
            l4.g(k4Var);
            k4Var.l(new j5(this, gVarD, j10, i10, andIncrement, z12, gVar2));
            return;
        }
        k5 k5Var = new k5(this, gVarD, i10, andIncrement, z12, gVar2);
        if (i10 == 30 || i10 == -10) {
            k4 k4Var2 = this.f18367a.f18132j;
            l4.g(k4Var2);
            k4Var2.l(k5Var);
        } else {
            k4 k4Var3 = this.f18367a.f18132j;
            l4.g(k4Var3);
            k4Var3.k(k5Var);
        }
    }

    public final void q(g gVar) {
        b();
        boolean z10 = (gVar.f(zzah.ANALYTICS_STORAGE) && gVar.f(zzah.AD_STORAGE)) || this.f18367a.p().j();
        l4 l4Var = this.f18367a;
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.b();
        if (z10 != l4Var.D) {
            l4 l4Var2 = this.f18367a;
            k4 k4Var2 = l4Var2.f18132j;
            l4.g(k4Var2);
            k4Var2.b();
            l4Var2.D = z10;
            w3 w3Var = this.f18367a.f18130h;
            l4.e(w3Var);
            w3Var.b();
            Boolean boolValueOf = w3Var.g().contains("measurement_enabled_from_api") ? Boolean.valueOf(w3Var.g().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z10 || boolValueOf == null || boolValueOf.booleanValue()) {
                t(Boolean.valueOf(z10), false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public final void r(String str, String str2, Object obj, boolean z10, long j10) {
        int iE0;
        int length;
        String str3;
        int i10;
        String str4;
        String str5;
        l4 l4Var = this.f18367a;
        if (z10) {
            k7 k7Var = l4Var.f18134l;
            l4.e(k7Var);
            iE0 = k7Var.e0(str2);
        } else {
            k7 k7Var2 = l4Var.f18134l;
            l4.e(k7Var2);
            if (!k7Var2.K("user property", str2)) {
                iE0 = 6;
            } else if (k7Var2.H("user property", rb.a.f15828b0, null, str2)) {
                k7Var2.f18367a.getClass();
                if (k7Var2.E(24, "user property", str2)) {
                    iE0 = 0;
                } else {
                    iE0 = 6;
                }
            } else {
                iE0 = 15;
            }
        }
        c2.a aVar = this.f18181p;
        if (iE0 != 0) {
            k7 k7Var3 = l4Var.f18134l;
            l4.e(k7Var3);
            k7Var3.getClass();
            String strJ = k7.j(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            k7 k7Var4 = l4Var.f18134l;
            l4.e(k7Var4);
            k7Var4.getClass();
            str3 = null;
            i10 = iE0;
            str4 = "_ev";
            str5 = strJ;
        } else {
            String str6 = str == null ? "app" : str;
            if (obj == null) {
                k4 k4Var = l4Var.f18132j;
                l4.g(k4Var);
                k4Var.k(new f5(this, str6, str2, null, j10, 0));
                return;
            }
            k7 k7Var5 = l4Var.f18134l;
            l4.e(k7Var5);
            int iA0 = k7Var5.a0(obj, str2);
            k7 k7Var6 = l4Var.f18134l;
            if (iA0 == 0) {
                l4.e(k7Var6);
                Object objH = k7Var6.h(obj, str2);
                if (objH != null) {
                    k4 k4Var2 = l4Var.f18132j;
                    l4.g(k4Var2);
                    k4Var2.k(new f5(this, str6, str2, objH, j10, 0));
                    return;
                }
                return;
            }
            l4.e(k7Var6);
            k7Var6.getClass();
            String strJ2 = k7.j(24, str2, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            l4.e(k7Var6);
            k7Var6.getClass();
            str3 = null;
            i10 = iA0;
            str4 = "_ev";
            str5 = strJ2;
        }
        k7.t(aVar, str3, i10, str4, str5, length);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    public final void s(long j10, Object obj, String str, String str2) {
        boolean zJ;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        boolean zEquals = "allow_personalized_ads".equals(str2);
        l4 l4Var = this.f18367a;
        if (zEquals) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    Long lValueOf = Long.valueOf(true != "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 0L : 1L);
                    w3 w3Var = l4Var.f18130h;
                    l4.e(w3Var);
                    w3Var.f18428l.b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                } else if (obj == null) {
                    w3 w3Var2 = l4Var.f18130h;
                    l4.e(w3Var2);
                    w3Var2.f18428l.b("unset");
                    obj = obj;
                }
                str2 = "_npa";
            } else if (obj == null) {
                w3 w3Var3 = l4Var.f18130h;
                l4.e(w3Var3);
                w3Var3.f18428l.b("unset");
                obj = obj;
                str2 = "_npa";
            }
        }
        Object obj2 = obj;
        String str4 = str2;
        if (!l4Var.c()) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.a("User property not set since app measurement is disabled");
            return;
        }
        if (l4Var.d()) {
            g7 g7Var = new g7(j10, obj2, str4, str);
            j6 j6VarP = l4Var.p();
            j6VarP.b();
            j6VarP.c();
            l4 l4Var2 = j6VarP.f18367a;
            l4Var2.getClass();
            c3 c3VarM = l4Var2.m();
            c3VarM.getClass();
            Parcel parcelObtain = Parcel.obtain();
            h7.a(g7Var, parcelObtain);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                i3 i3Var2 = c3VarM.f18367a.f18131i;
                l4.g(i3Var2);
                i3Var2.f18036g.a("User property too long for local database. Sending directly to service");
                zJ = false;
            } else {
                zJ = c3VarM.j(1, bArrMarshall);
            }
            j6VarP.o(new y5(j6VarP, j6VarP.l(true), zJ, g7Var));
        }
    }

    public final void t(Boolean bool, boolean z10) {
        b();
        c();
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18042m.b(bool, "Setting app measurement enabled (FE)");
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        w3Var.k(bool);
        if (z10) {
            w3 w3Var2 = l4Var.f18130h;
            l4.e(w3Var2);
            w3Var2.b();
            SharedPreferences.Editor editorEdit = w3Var2.g().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.b();
        if (l4Var.D || !(bool == null || bool.booleanValue())) {
            u();
        }
    }

    public final void u() {
        b();
        l4 l4Var = this.f18367a;
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        String strA = w3Var.f18428l.a();
        int i10 = 1;
        if (strA != null) {
            boolean zEquals = "unset".equals(strA);
            qb.e eVar = l4Var.f18136n;
            if (zEquals) {
                eVar.getClass();
                s(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strA) ? 0L : 1L);
                eVar.getClass();
                s(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        boolean zC = l4Var.c();
        i3 i3Var = l4Var.f18131i;
        if (!zC || !this.f18180o) {
            l4.g(i3Var);
            i3Var.f18042m.a("Updating Scion state (FE)");
            j6 j6VarP = l4Var.p();
            j6VarP.b();
            j6VarP.c();
            j6VarP.o(new z5(j6VarP, j6VarP.l(true), i10));
            return;
        }
        l4.g(i3Var);
        i3Var.f18042m.a("Recording app launch after enabling measurement for the first time (FE)");
        y();
        zzpe.zzc();
        if (l4Var.f18129g.k(null, w2.f18385f0)) {
            u6 u6Var = l4Var.f18133k;
            l4.f(u6Var);
            u6Var.d.a();
        }
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.k(new oa.u(this, 3));
    }

    public final String v() {
        return (String) this.f18172g.get();
    }

    public final void y() {
        b();
        c();
        l4 l4Var = this.f18367a;
        if (l4Var.d()) {
            v2 v2Var = w2.Z;
            f fVar = l4Var.f18129g;
            if (fVar.k(null, v2Var)) {
                fVar.f18367a.getClass();
                Boolean boolJ = fVar.j("google_analytics_deferred_deep_link_enabled");
                if (boolJ != null && boolJ.booleanValue()) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18042m.a("Deferred Deep Link feature enabled.");
                    k4 k4Var = l4Var.f18132j;
                    l4.g(k4Var);
                    k4Var.k(new wa.d3(this, 5));
                }
            }
            j6 j6VarP = l4Var.p();
            j6VarP.b();
            j6VarP.c();
            m7 m7VarL = j6VarP.l(true);
            j6VarP.f18367a.m().j(3, new byte[0]);
            j6VarP.o(new z5(j6VarP, m7VarL, 0));
            this.f18180o = false;
            w3 w3Var = l4Var.f18130h;
            l4.e(w3Var);
            w3Var.b();
            String string = w3Var.g().getString("previous_os_version", null);
            w3Var.f18367a.k().e();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = w3Var.g().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            l4Var.k().e();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            j(bundle, "auto", "_ou");
        }
    }
}
