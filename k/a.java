package k;

import android.app.Activity;
import android.content.Context;
import com.drojian.pdfscanner.baselib.utils.d;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile a f13186i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f13188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f13189c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f13182e = fd.b.t("NmIHcwFk", "4pFXe9BG");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f13183f = fd.b.t("O2JmaTh0", "qZK9Vc4U");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f13184g = fd.b.t("AmIxZhBfM291", "Rd98qw5u");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13185h = fd.b.t("AmkxYRF0", "pYsOaX9j");
    public static final C0143a d = new C0143a();

    /* JADX INFO: renamed from: k.a$a, reason: collision with other inner class name */
    public static final class C0143a {
        public final a a(Context context) {
            f.f(context, fd.b.t("EW8AdAB4dA==", "5PwuJ1sC"));
            a aVar = a.f13186i;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.f13186i;
                    if (aVar == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, fd.b.t("EW8AdAB4Li4xcAhsOmMJdFpvXEMsbjllAHQ=", "xMmhd35H"));
                        aVar = new a(applicationContext);
                        a.f13186i = aVar;
                    }
                }
            }
            return aVar;
        }
    }

    public a(Context context) {
        fd.b.t("BXA9bA1jLHRZbyNDO24+ZR50", "gQxIUyu8");
        this.f13187a = context;
    }

    public static boolean b(Activity activity) {
        f.f(activity, fd.b.t("WGNAaUVpAHk=", "d1943tKK"));
        fd.b.t("KWM4aQBpA3k=", "ECHLvw9v");
        return (activity.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final int a() {
        return d.f5680b.a(this.f13187a).b(0, f13185h);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047 A[PHI: r0
  0x0047: PHI (r0v7 java.lang.Boolean) = (r0v6 java.lang.Boolean), (r0v15 java.lang.Boolean) binds: [B:12:0x0034, B:15:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r0
  0x0027: PHI (r0v3 java.lang.Boolean) = (r0v2 java.lang.Boolean), (r0v19 java.lang.Boolean) binds: [B:3:0x0014, B:6:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean c(Activity activity) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        f.f(activity, fd.b.t("BWM5aRJpOXk=", "MdYz6Ltj"));
        Boolean boolValueOf = this.f13189c;
        d.a aVar = d.f5680b;
        String str = f13184g;
        Context context = this.f13187a;
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            boolValueOf = Boolean.valueOf(aVar.a(context).a(str, false));
            this.f13189c = boolValueOf;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            return false;
        }
        Boolean boolValueOf2 = this.f13188b;
        String str2 = f13182e;
        if (boolValueOf2 != null) {
            zBooleanValue2 = boolValueOf2.booleanValue();
        } else {
            boolValueOf2 = Boolean.valueOf(aVar.a(context).a(str2, false));
            this.f13188b = boolValueOf2;
            if (boolValueOf2 != null) {
                zBooleanValue2 = boolValueOf2.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
        }
        if (zBooleanValue2) {
            return false;
        }
        int i10 = s.a.f15898n;
        s.a.C0191a.a(activity, new b()).show();
        this.f13188b = Boolean.TRUE;
        d.e(aVar.a(context), str2, true);
        this.f13189c = Boolean.FALSE;
        d.e(aVar.a(context), str, false);
        return true;
    }
}
