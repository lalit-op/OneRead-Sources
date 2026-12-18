package wb;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzpb;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends w4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f18033c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f18034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g3 f18035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g3 f18036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g3 f18037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g3 f18038i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g3 f18039j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g3 f18040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g3 f18041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g3 f18042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g3 f18043n;

    public i3(l4 l4Var) {
        super(l4Var);
        this.f18033c = (char) 0;
        this.d = -1L;
        this.f18035f = new g3(this, 6, false, false);
        this.f18036g = new g3(this, 6, true, false);
        this.f18037h = new g3(this, 6, false, true);
        this.f18038i = new g3(this, 5, false, false);
        this.f18039j = new g3(this, 5, true, false);
        this.f18040k = new g3(this, 5, false, true);
        this.f18041l = new g3(this, 4, false, false);
        this.f18042m = new g3(this, 3, false, false);
        this.f18043n = new g3(this, 2, false, false);
    }

    public static h3 l(String str) {
        if (str == null) {
            return null;
        }
        return new h3(str);
    }

    public static String m(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String strN = n(obj, z10);
        String strN2 = n(obj2, z10);
        String strN3 = n(obj3, z10);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strN)) {
            sb2.append(str2);
            sb2.append(strN);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strN2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strN2);
        }
        if (!TextUtils.isEmpty(strN3)) {
            sb2.append(str3);
            sb2.append(strN3);
        }
        return sb2.toString();
    }

    public static String n(Object obj, boolean z10) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return obj.toString();
            }
            Long l10 = (Long) obj;
            long jAbs = Math.abs(l10.longValue());
            String string = obj.toString();
            if (jAbs < 100) {
                return string;
            }
            char cCharAt = string.charAt(0);
            String strValueOf = String.valueOf(Math.abs(l10.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb2 = new StringBuilder();
            String str = cCharAt == '-' ? "-" : "";
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof h3) {
                return ((h3) obj).f18022a;
            }
            return z10 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z10 ? th2.getClass().getName() : th2.toString());
        String strO = o(l4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && o(className).equals(strO)) {
                sb3.append(": ");
                sb3.append(stackTraceElement);
                break;
            }
        }
        return sb3.toString();
    }

    public static String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            return str.substring(0, iLastIndexOf);
        }
        zzpb.zzc();
        return ((Boolean) w2.f18409s0.a(null)).booleanValue() ? "" : str;
    }

    @Override // wb.w4
    public final boolean c() {
        return false;
    }

    public final g3 g() {
        return this.f18042m;
    }

    public final g3 h() {
        return this.f18035f;
    }

    public final g3 i() {
        return this.f18043n;
    }

    public final g3 j() {
        return this.f18038i;
    }

    public final g3 k() {
        return this.f18040k;
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    public final String p() {
        String str;
        synchronized (this) {
            try {
                if (this.f18034e == null) {
                    l4 l4Var = this.f18367a;
                    String str2 = l4Var.d;
                    if (str2 != null) {
                        this.f18034e = str2;
                    } else {
                        l4Var.f18129g.f18367a.getClass();
                        this.f18034e = "FA";
                    }
                }
                com.google.android.gms.common.internal.l.h(this.f18034e);
                str = this.f18034e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final void q(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        String strP;
        String str2;
        if (!z10 && Log.isLoggable(p(), i10)) {
            Log.println(i10, p(), m(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        com.google.android.gms.common.internal.l.h(str);
        k4 k4Var = this.f18367a.f18132j;
        if (k4Var == null) {
            strP = p();
            str2 = "Scheduler not set. Not logging error/warn";
        } else if (k4Var.f18439b) {
            k4Var.k(new f3(this, i10 >= 9 ? 8 : i10, str, obj, obj2, obj3));
            return;
        } else {
            strP = p();
            str2 = "Scheduler not initialized. Not logging error/warn";
        }
        Log.println(6, strP, str2);
    }
}
