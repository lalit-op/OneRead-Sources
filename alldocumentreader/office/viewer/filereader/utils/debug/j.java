package alldocumentreader.office.viewer.filereader.utils.debug;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile j f1006m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f1008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1009c;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f999f = fd.b.t("AHAvXw1vZA==", "kLjN1BYE");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f1000g = fd.b.t("FnAMXwxoKHMkaWw=", "00fvgWAm");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f1001h = fd.b.t("FnAHXwtsKnZz", "glYte0sj");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f1002i = fd.b.t("AHAvXwVzKGc=", "1NIGMBc2");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f1003j = fd.b.t("K3AwXw9zdA==", "37OYb3eJ");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f1004k = fd.b.t("AHAhXwlzPmR0", "co8WUPv8");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f1005l = fd.b.t("FnACXwhzPmR0", "0A5Gfola");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f998e = new a();

    public static final class a {
        public final j a(Context context) {
            kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "GO1xXa81"));
            j jVar = j.f1006m;
            if (jVar == null) {
                synchronized (this) {
                    jVar = j.f1006m;
                    if (jVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        kotlin.jvm.internal.f.e(applicationContext, fd.b.t("EW8AdAB4Li4xcAhsOmMJdFpvXEMsbjllFnQ=", "nQMW5FCD"));
                        jVar = new j(applicationContext);
                        j.f1006m = jVar;
                    }
                }
            }
            return jVar;
        }
    }

    public j(Context context) {
        fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "otDga8Nj");
        this.f1007a = context;
    }

    public final boolean a() {
        if (this.f1008b == null) {
            this.f1008b = Boolean.valueOf(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(this.f1007a).a(f1000g, true));
        }
        Boolean bool = this.f1008b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
