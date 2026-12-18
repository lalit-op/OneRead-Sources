package h2;

import a7.e;
import a7.g;
import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import be.d;
import com.bumptech.glide.load.EncodeStrategy;
import com.google.android.gms.internal.ads.zzbys;
import f3.a0;
import f3.a1;
import f3.b0;
import f3.b1;
import f3.c0;
import f3.c1;
import f3.d1;
import f3.e1;
import f3.f0;
import f3.f1;
import f3.g0;
import f3.g1;
import f3.h0;
import f3.h1;
import f3.i;
import f3.i0;
import f3.i1;
import f3.j;
import f3.j1;
import f3.k;
import f3.k0;
import f3.k1;
import f3.l;
import f3.l1;
import f3.m1;
import f3.n;
import f3.n0;
import f3.n1;
import f3.o;
import f3.o1;
import f3.p1;
import f3.q1;
import f3.r0;
import f3.r1;
import f3.s;
import f3.s1;
import f3.t;
import f3.t0;
import f3.t1;
import f3.u;
import f3.u0;
import f3.u1;
import f3.v;
import f3.v0;
import f3.v1;
import f3.w;
import f3.w0;
import f3.w1;
import f3.x;
import f3.x0;
import f3.y;
import f3.y0;
import f3.y1;
import f3.z;
import f3.z0;
import g3.f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import va.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g, zzbys {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f11746c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11748b;

    public /* synthetic */ c() {
    }

    public c(int i10) {
        this.f11748b = new f(new int[0], -1);
        this.f11747a = new HashMap();
        c(new w(1));
        c(new w(0));
        c(new f1());
        c(new w0());
        c(new h1());
        c(new c1());
        c(new a1());
        c(new v1());
        c(new w1());
        c(new r1(1));
        c(new z(2));
        c(new r1(0));
        c(new n(2));
        c(new t1());
        c(new p1(1));
        c(new v(3));
        c(new q1(0));
        c(new o1(2));
        c(new v(4));
        c(new p1(2));
        c(new u1());
        c(new n0(2));
        c(new r0(1));
        c(new n0(1));
        c(new r0(0));
        c(new s1());
        c(new z(0));
        c(new x(2));
        c(new l1());
        c(new m1());
        c(new k1());
        c(new v(1));
        c(new r0(2));
        c(new b0(1));
        c(new o1(0));
        c(new u());
        c(new s());
        c(new v(0));
        c(new j());
        c(new y());
        c(new x(0));
        c(new j1());
        c(new k());
        c(new l(1));
        c(new t0());
        c(new v(2));
        c(new i1());
        c(new n(4));
        c(new c0());
        c(new n0(0));
        c(new l(0));
        c(new y0());
        c(new p1(0));
        c(new q1(1));
        c(new n(0));
        c(new f3.a(1));
        c(new n(1));
        c(new x(1));
        c(new r1(2));
        c(new z(1));
        c(new n(3));
        c(new n(5));
        c(new n1());
        c(new f3.a(0));
        c(new i0());
        c(new f0());
        c(new o());
        c(new y1());
        c(new a0());
        c(new g0());
        c(new h0());
        c(new u0());
        c(new d1());
        c(new e1());
        c(new v0());
        c(new g1());
        c(new b1());
        c(new z0());
        c(new x0());
        c(new t());
        c(new b0(0));
        c(new o1(1));
        c(new i());
        c(new k0());
    }

    public /* synthetic */ c(Context context) {
        com.google.android.gms.common.internal.l.h(context);
        Resources resources = context.getResources();
        this.f11747a = resources;
        this.f11748b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public static c f() {
        if (f11746c == null) {
            f11746c = new c();
        }
        return f11746c;
    }

    public final int a(String str) {
        if (((List) this.f11747a) == null) {
            this.f11747a = new ArrayList();
        }
        int iIndexOf = ((List) this.f11747a).indexOf(str);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        int size = ((List) this.f11747a).size();
        ((List) this.f11747a).add(str);
        return size;
    }

    @Override // a7.g
    public final EncodeStrategy b(e eVar) {
        return ((g) this.f11748b).b(eVar);
    }

    public final void c(e3.e eVar) {
        System.out.println("addTag==========");
        int i10 = eVar.f11437a;
        if (i10 != -1) {
            ((Map) this.f11747a).put(new Integer(i10), eVar);
        } else {
            this.f11748b = eVar;
        }
    }

    public final void d() {
        try {
            d dVar = (d) this.f11748b;
            String str = (String) this.f11747a;
            dVar.getClass();
            new File(dVar.f4785b, str).createNewFile();
        } catch (IOException e4) {
            Log.e("FirebaseCrashlytics", "Error creating marker: " + ((String) this.f11747a), e4);
        }
    }

    public final String e(String str) {
        int identifier = ((Resources) this.f11747a).getIdentifier(str, "string", (String) this.f11748b);
        if (identifier == 0) {
            return null;
        }
        return ((Resources) this.f11747a).getString(identifier);
    }

    public final String g() {
        return (String) this.f11747a;
    }

    public final Map h() {
        return (Map) this.f11748b;
    }

    @Override // a7.a
    public final boolean n(Object obj, File file, e eVar) {
        return ((g) this.f11748b).n(new j7.d(((BitmapDrawable) ((c7.l) obj).get()).getBitmap(), (d7.c) this.f11747a), file, eVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final boolean zza(String str) {
        Context context = (Context) this.f11747a;
        String str2 = (String) this.f11748b;
        ya.y0 y0Var = ya.h1.f19160i;
        ya.h1 h1Var = q.B.f17160c;
        ya.h1.g(context, str2, str);
        return true;
    }

    public /* synthetic */ c(Object obj, Object obj2) {
        this.f11747a = obj;
        this.f11748b = obj2;
    }
}
