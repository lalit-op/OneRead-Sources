package l;

import a.i;
import alldocumentreader.office.viewer.filereader.pages.FaqActivity;
import alldocumentreader.office.viewer.filereader.utils.debug.j;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.widget.StarCheckView;
import b0.p;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.f;
import w6.g;
import w6.h;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static volatile c J;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f13678s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f13685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f13686c;
    public Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f13687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f13688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f13689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f13690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f13691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f13692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f13693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f13694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f13695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f13696n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f13697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13698p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f13699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Long f13700r;
    public static final String t = fd.b.t("FGwSchFfIXNZcmQ=", "Uw6BJnjO");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f13679u = fd.b.t("AmwxchBfNnM5chxu", "lvuXx02S");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f13680v = fd.b.t("JmkacgVfHmlCdS50", "Z4VEpm7J");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f13681w = fd.b.t("AmkxchBfM3Ilc20=", "5680UEKO");
    public static final String x = fd.b.t("FGkSchFfJHJFc3M=", "ncBBx3bM");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f13682y = fd.b.t("FGkSchFfPnQ=", "wRKYzvcF");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f13683z = fd.b.t("AmkxchBfKXRp", "ak8NsQXX");
    public static final String A = fd.b.t("AmwxchBfNnN0", "g2Cq20oc");
    public static final String B = fd.b.t("AmwxchBfNmF0", "VMBiuraI");
    public static final String C = fd.b.t("JWk5ckxfbQ==", "WbUf9xL9");
    public static final String D = fd.b.t("AmkxchBfKXM=", "x0S1RbIp");
    public static final String E = fd.b.t("FGkSchFfImF0", "hbrQK8tP");
    public static final String F = fd.b.t("SWk6cgRfLmR0", "i89eqIZm");
    public static final String G = fd.b.t("BWk0cjhfJ2R0", "LQukMTq8");
    public static final String H = fd.b.t("AWkZckJfAWR0", "R2qF7dvA");
    public static final String I = fd.b.t("FGkScwV0", "tvmfYhMJ");

    public static final class a {
        public final c a(Context context) {
            f.f(context, fd.b.t("VW8YdD94dA==", "dq6vZsmf"));
            c cVar = c.J;
            if (cVar == null) {
                synchronized (this) {
                    cVar = c.J;
                    if (cVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, fd.b.t("EW8AdAB4Li4xcAhsOmMJdFpvXEMsbjllAXQ=", "y5oF6wEc"));
                        cVar = new c(applicationContext);
                        c.J = cVar;
                    }
                }
            }
            return cVar;
        }
    }

    public static final class b extends androidx.appcompat.widget.wps.system.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f13703c;

        public b(int i10, Activity activity) {
            this.f13702b = i10;
            this.f13703c = activity;
        }

        @Override // w6.i
        public final void a(int i10) {
            c cVar = c.this;
            cVar.f13699q = true;
            cVar.e(true);
            cVar.d = Integer.valueOf(i10);
            com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
            Context context = cVar.f13684a;
            aVar.a(context).f(i10, c.f13682y, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(context), c.B, jCurrentTimeMillis);
            a0.a.f57i0 = true;
            if (this.f13702b == 1) {
                cVar.u(cVar.l() | 32);
            }
        }

        @Override // w6.i
        public final void d() {
            c cVar = c.this;
            if (!cVar.f13699q) {
                k.a.C0143a c0143a = k.a.d;
                Activity activity = this.f13703c;
                c0143a.a(activity).c(activity);
            }
            cVar.f13699q = false;
        }

        @Override // w6.i
        public final void l(int i10) {
            int i11;
            c cVar = c.this;
            cVar.f13699q = true;
            cVar.e(false);
            cVar.d = Integer.valueOf(i10);
            com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
            Context context = cVar.f13684a;
            aVar.a(context).f(i10, c.f13682y, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(context), c.B, jCurrentTimeMillis);
            int i12 = this.f13702b;
            if (i12 == 1) {
                cVar.u(cVar.l() | 32);
            }
            if (i12 != 1) {
                i11 = 2;
                if (i12 != 2) {
                    i11 = 1;
                }
            } else {
                i11 = 3;
            }
            FaqActivity.f520q.getClass();
            FaqActivity.a.a(this.f13703c, i11, true);
        }
    }

    static {
        fd.b.t("FGkSchFfIWZWYw==", "BfZO38TN");
        f13678s = new a();
    }

    public c(Context context) {
        fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "8s5jm3tF");
        this.f13684a = context;
    }

    public static boolean p() {
        return !f.a(j.a.f12640j.a().f12650a, fd.b.t("MA==", "S2JCvdTe"));
    }

    public final void a() {
        Integer num = this.f13696n;
        String str = H;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        Context context = this.f13684a;
        if (num == null) {
            this.f13696n = Integer.valueOf(aVar.a(context).b(0, str));
        }
        Integer num2 = this.f13696n;
        int iIntValue = (num2 != null ? num2.intValue() : 0) + 1;
        aVar.a(context).f(iIntValue, str, false);
        this.f13696n = Integer.valueOf(iIntValue);
        if ((f() & 64) == 0) {
            s(f() | 64);
            j.f998e.a(context);
        }
    }

    public final void b() {
        int iH = h() + 1;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        Context context = this.f13684a;
        aVar.a(context).f(iH, F, false);
        this.f13694l = Integer.valueOf(iH);
        if (iH >= 3 && (k() & 2) == 0) {
            t(k() | 2);
            j.f998e.a(context);
        }
        if (iH < 1 || (f() & 2) != 0) {
            return;
        }
        s(f() | 2);
        j.f998e.a(context);
    }

    public final void c() {
        Integer num = this.f13697o;
        String str = I;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        Context context = this.f13684a;
        if (num == null) {
            this.f13697o = Integer.valueOf(aVar.a(context).b(0, str));
        }
        Integer num2 = this.f13697o;
        int iIntValue = (num2 != null ? num2.intValue() : 0) + 1;
        aVar.a(context).f(iIntValue, str, false);
        this.f13697o = Integer.valueOf(iIntValue);
        if ((f() & 128) == 0) {
            s(f() | 128);
            j.f998e.a(context);
        }
    }

    public final void d() {
        Integer num = this.f13695m;
        String str = G;
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        Context context = this.f13684a;
        if (num == null) {
            this.f13695m = Integer.valueOf(aVar.a(context).b(0, str));
        }
        Integer num2 = this.f13695m;
        int iIntValue = (num2 != null ? num2.intValue() : 0) + 1;
        aVar.a(context).f(iIntValue, str, false);
        this.f13695m = Integer.valueOf(iIntValue);
        if ((k() & 4) == 0) {
            t(k() | 4);
            j.f998e.a(context);
        }
    }

    public final void e(boolean z10) {
        String str;
        String str2;
        String strT;
        int i10 = this.f13698p;
        if (z10) {
            switch (i10) {
                case 1:
                    str = "A2EbZWdkLG5VXyVuNl9XaSxl";
                    str2 = "9eqo8Cxl";
                    break;
                case 2:
                    str = "AWE8ZTFkF25VXz53PF9XaSxl";
                    str2 = "HpsHnxG6";
                    break;
                case 3:
                    str = "FmE5ZTtkIm5VXzloJmUvXwBpIGU=";
                    str2 = "nZ3tUGVp";
                    break;
                case 4:
                    str = "FmE5ZTtkIm5VXytvIXIVZg92ZQ==";
                    str2 = "UcLjh6OZ";
                    break;
                case 5:
                    str = "FmE5ZTtkIm5VXytpImUVZg92ZQ==";
                    str2 = "GbOiBcBK";
                    break;
                case 6:
                    strT = fd.b.t("QWEQZRVkOG5VXzlpK19XaSxl", "VV3dJWA9");
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                default:
                    return;
            }
        } else {
            switch (i10) {
                case 1:
                    str = "BWEjZS5kN25VXyVuNl9ebmU=";
                    str2 = "iiwWqXJW";
                    break;
                case 2:
                    str = "FmE5ZTtkIm5VXzl3O18lbmU=";
                    str2 = "uveUbuiu";
                    break;
                case 3:
                    str = "AGEaZTpkNW41XwxoIWUNX1xuZQ==";
                    str2 = "Xduk1I0I";
                    break;
                case 4:
                    str = "FmE5ZTtkIm5VXytvIXIVbwhl";
                    str2 = "NVCNhTLC";
                    break;
                case 5:
                    str = "AGEaZTpkNW41Xx5pJWU3b11l";
                    str2 = "Uk10KEC6";
                    break;
                case 6:
                    str = "AGEaZTpkNW41XwtpK18HbmU=";
                    str2 = "5Gm1VzdJ";
                    break;
                default:
                    return;
            }
        }
        strT = fd.b.t(str, str2);
        i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "li5N9qb3", "AGEaZQ==", "r2lAKlJ5", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
    }

    public final int f() {
        if (this.f13691i == null) {
            this.f13691i = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, f13681w));
        }
        Integer num = this.f13691i;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int g() {
        if (this.f13692j == null) {
            this.f13692j = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, x));
        }
        Integer num = this.f13692j;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int h() {
        if (this.f13694l == null) {
            this.f13694l = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, F));
        }
        Integer num = this.f13694l;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int i() {
        if (this.f13687e == null) {
            this.f13687e = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, f13683z));
        }
        Integer num = this.f13687e;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int j() {
        if (this.f13686c == null) {
            this.f13686c = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, f13680v));
        }
        Integer num = this.f13686c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int k() {
        if (this.f13689g == null) {
            this.f13689g = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, C));
        }
        Integer num = this.f13689g;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int l() {
        if (this.f13690h == null) {
            this.f13690h = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(0, D));
        }
        Integer num = this.f13690h;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean m(int i10) {
        Context context = this.f13684a;
        if (a0.b.n(context) || !p() || j() > 1 || o()) {
            return false;
        }
        j.a aVar = j.f998e;
        if (aVar.a(context).a() && r()) {
            return false;
        }
        if (aVar.a(context).a() && q()) {
            return false;
        }
        if ((g() & i10) != 0) {
            return false;
        }
        return (i10 & f()) != 0;
    }

    public final boolean n(int i10) {
        Context context = this.f13684a;
        if (a0.b.n(context) || !p() || o()) {
            return false;
        }
        if (i() >= 3) {
            return false;
        }
        j.a aVar = j.f998e;
        if (aVar.a(context).a() && r()) {
            return false;
        }
        if (aVar.a(context).a() && q()) {
            return false;
        }
        if ((l() & i10) != 0) {
            return false;
        }
        return (i10 & k()) != 0;
    }

    public final boolean o() {
        if (this.d == null) {
            this.d = Integer.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).b(-1, f13682y));
        }
        Integer num = this.d;
        return num != null && num.intValue() == 5;
    }

    public final boolean q() {
        if (this.f13685b == null) {
            this.f13685b = Long.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).c(0L, f13679u));
        }
        Long l10 = this.f13685b;
        long jLongValue = l10 != null ? l10.longValue() : -1L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        return (jCurrentTimeMillis - jLongValue) / 3600000 < 24;
    }

    public final boolean r() {
        if (this.f13688f == null) {
            this.f13688f = Long.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).c(0L, A));
        }
        Long l10 = this.f13688f;
        long jLongValue = l10 != null ? l10.longValue() : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        return (jCurrentTimeMillis - jLongValue) / 3600000 < 24;
    }

    public final void s(int i10) {
        this.f13691i = Integer.valueOf(i10);
        com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).f(i10, f13681w, false);
    }

    public final void t(int i10) {
        this.f13689g = Integer.valueOf(i10);
        com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).f(i10, C, false);
    }

    public final void u(int i10) {
        this.f13690h = Integer.valueOf(i10);
        com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f13684a).f(i10, D, false);
    }

    public final void v(Activity activity, int i10) {
        Configuration configuration;
        StarCheckView starCheckView;
        f.f(activity, fd.b.t("E2MaaRNpLnk=", "3vTh0jIC"));
        b bVar = new b(i10, activity);
        boolean zP = p();
        fd.b.t("BWM5aRJpOXk=", "ho4CofMY");
        fd.b.t("HmkddABuP3I=", "wftzaTE9");
        ah.a aVar = new h(activity).f17550a;
        aVar.getClass();
        boolean z10 = false;
        aVar.f280h = false;
        q6.b bVar2 = new q6.b(bVar);
        w6.c cVar = new w6.c();
        if (!zP) {
            try {
                if (g.b(Locale.getDefault()) || ((configuration = activity.getResources().getConfiguration()) != null && g.b(configuration.locale))) {
                    z10 = true;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                return;
            }
        }
        if (z10) {
            return;
        }
        fd.b.t("JXA9UgV0KF9eZXc=", "6JInWG4Y");
        fd.b.t("N2gidw==", "voVmrP8d");
        ArrayList arrayList = new ArrayList();
        ch.a aVar2 = new ch.a(arrayList);
        cVar.f17542m = aVar2;
        p pVarD = cVar.d(activity, aVar, aVar2, bVar2);
        cVar.f17541l = pVarD;
        pVarD.setCanceledOnTouchOutside(aVar.f280h);
        if (!aVar.f274a || aVar.f275b) {
            arrayList.add(cVar.f17531a);
            arrayList.add(cVar.f17532b);
            arrayList.add(cVar.f17533c);
            arrayList.add(cVar.d);
            starCheckView = cVar.f17534e;
        } else {
            arrayList.add(cVar.f17534e);
            arrayList.add(cVar.d);
            arrayList.add(cVar.f17533c);
            arrayList.add(cVar.f17532b);
            starCheckView = cVar.f17531a;
        }
        arrayList.add(starCheckView);
        cVar.f17541l.setOnCancelListener(new w6.d(bVar2));
        cVar.f17539j.setOnClickListener(new w6.e(cVar, aVar, activity, bVar2));
        cVar.f17541l.setOnDismissListener(new w6.f(bVar2));
    }

    public final void w(int i10) {
        j.a aVar = j.f998e;
        Context context = this.f13684a;
        aVar.a(context);
        u(i10 | l());
        int i11 = i() + 1;
        this.f13687e = Integer.valueOf(i11);
        com.drojian.pdfscanner.baselib.utils.d.a aVar2 = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        aVar2.a(context).f(i11, f13683z, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        this.f13688f = Long.valueOf(jCurrentTimeMillis);
        com.drojian.pdfscanner.baselib.utils.d.g(aVar2.a(context), A, jCurrentTimeMillis);
    }
}
