package t6;

import android.content.Context;
import fd.b;
import kotlin.jvm.internal.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0201a f16262c;
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f16264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f16265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f16266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f16267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f16268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f16269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f16270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f16271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f16272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f16273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f16274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f16275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f16276r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile a f16277s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f16279b;

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    public static final class C0201a {
        public final a a(Context context) {
            f.f(context, b.t("EW8AdAB4dA==", "RccO0ofX"));
            a aVar = a.f16277s;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.f16277s;
                    if (aVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, b.t("EW8AdAB4Li4xcAhsOmMJdFpvXEMsbjllNXQ=", "M3ZFgzaF"));
                        aVar = new a(applicationContext);
                        a.f16277s = aVar;
                    }
                }
            }
            return aVar;
        }
    }

    static {
        b.t("PyIsLQ0tJSIcIiwtPS04IkoiMC0rLRsiSyIDa1Vd", "yxYxguwr");
        b.t("GCILLSAtICIcIistMS1DInYiES0SLV4iXQ==", "iWCjBHxx");
        b.t("KSIPLQstMiJ8IhktPS0aIh8iVC0tLSUiXCISa1pd", "pdx0s4oi");
        b.t("PyIsLQotJSIcIiwtOi04IkoiMC0sLRsieCIma2dd", "JcQZTPE6");
        b.t("PyIsLRItJSIcIiwtIi04IkoiMC00LRsiaCIya0dd", "XzusDDez");
        b.t("P0ISTjtHAU9yQQEsdFIVTjlIGU0HLFNJGkcqTxdBFixESRJTNEwMU3gsbVILVhVVKEwZQwksU08aQidDHl8bUDRd", "AKmtEfUZ");
        d = b.t("FnAMXwxk", "xG1goOSV");
        f16263e = b.t("FnAdXwNhYw==", "V5Fk5TAR");
        f16264f = b.t("HHAEXyphYw==", "uJxwHPgY");
        f16265g = b.t("FnAdXwtiO2M=", "7BKEWcSZ");
        f16266h = b.t("FnAdXwZhYw==", "ex6vSLgs");
        f16267i = b.t("AHA+XxZ2LGM=", "JYdvr4Gd");
        f16268j = b.t("FnAMXwNzM3Ns", "bFWQh7af");
        f16269k = b.t("FnAdXwRwYw==", "aGECHSTb");
        f16270l = b.t("AHAhXwVsKHQ=", "eo1wC1rx");
        f16271m = b.t("FnACXwRyP3Q=", "5FIqEaDU");
        b.t("LXAEXyBzNnV0", "1qIhAX1l");
        f16272n = b.t("AHA+XwVjJ3M=", "ZClvYsfJ");
        b.t("FnAMXxBhKXQ=", "gHFFFxgS");
        f16273o = b.t("FnAdXxZzdA==", "Ugkyravt");
        f16274p = b.t("FnAdXxZsdA==", "MljQdwai");
        f16275q = b.t("FnACXwNhM3Q=", "twt20c7m");
        f16276r = b.t("AWY=", "3S6Jg6YH");
        f16262c = new C0201a();
    }

    public a(Context context) {
        b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "0rXtB9pN");
        this.f16278a = context;
    }

    public static void a() {
        r6.a.f15750c.a();
    }
}
