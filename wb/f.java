package wb;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends v4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f17965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f17966c;
    public Boolean d;

    public f(l4 l4Var) {
        super(l4Var);
        this.f17966c = a0.a.F0;
    }

    public final String c(String str) {
        i3 i3Var;
        String str2;
        l4 l4Var = this.f18367a;
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            com.google.android.gms.common.internal.l.h(str3);
            return str3;
        } catch (ClassNotFoundException e4) {
            e = e4;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "Could not find SystemProperties class";
            i3Var.f18035f.b(e, str2);
            return "";
        } catch (IllegalAccessException e10) {
            e = e10;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "Could not access SystemProperties.get()";
            i3Var.f18035f.b(e, str2);
            return "";
        } catch (NoSuchMethodException e11) {
            e = e11;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "Could not find SystemProperties.get() method";
            i3Var.f18035f.b(e, str2);
            return "";
        } catch (InvocationTargetException e12) {
            e = e12;
            i3Var = l4Var.f18131i;
            l4.g(i3Var);
            str2 = "SystemProperties.get() threw an exception";
            i3Var.f18035f.b(e, str2);
            return "";
        }
    }

    public final int e(String str, v2 v2Var) {
        if (str != null) {
            String strD = this.f17966c.d(str, v2Var.f18359a);
            if (!TextUtils.isEmpty(strD)) {
                try {
                    return ((Integer) v2Var.a(Integer.valueOf(Integer.parseInt(strD)))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return ((Integer) v2Var.a(null)).intValue();
    }

    public final int f(String str, v2 v2Var, int i10, int i11) {
        return Math.max(Math.min(e(str, v2Var), i11), i10);
    }

    public final void g() {
        this.f18367a.getClass();
    }

    public final long h(String str, v2 v2Var) {
        if (str != null) {
            String strD = this.f17966c.d(str, v2Var.f18359a);
            if (!TextUtils.isEmpty(strD)) {
                try {
                    return ((Long) v2Var.a(Long.valueOf(Long.parseLong(strD)))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return ((Long) v2Var.a(null)).longValue();
    }

    public final Bundle i() {
        l4 l4Var = this.f18367a;
        try {
            if (l4Var.f18124a.getPackageManager() == null) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = rb.c.a(l4Var.f18124a).a(128, l4Var.f18124a.getPackageName());
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e4) {
            i3 i3Var3 = l4Var.f18131i;
            l4.g(i3Var3);
            i3Var3.f18035f.b(e4, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean j(String str) {
        com.google.android.gms.common.internal.l.e(str);
        Bundle bundleI = i();
        if (bundleI != null) {
            if (bundleI.containsKey(str)) {
                return Boolean.valueOf(bundleI.getBoolean(str));
            }
            return null;
        }
        i3 i3Var = this.f18367a.f18131i;
        l4.g(i3Var);
        i3Var.f18035f.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    public final boolean k(String str, v2 v2Var) {
        Object objA;
        if (str == null) {
            objA = v2Var.a(null);
        } else {
            String strD = this.f17966c.d(str, v2Var.f18359a);
            if (TextUtils.isEmpty(strD)) {
                objA = v2Var.a(null);
            } else {
                objA = v2Var.a(Boolean.valueOf("1".equals(strD)));
            }
        }
        return ((Boolean) objA).booleanValue();
    }

    public final boolean l() {
        Boolean boolJ = j("google_analytics_automatic_screen_reporting_enabled");
        return boolJ == null || boolJ.booleanValue();
    }

    public final boolean m() {
        this.f18367a.getClass();
        Boolean boolJ = j("firebase_analytics_collection_deactivated");
        return boolJ != null && boolJ.booleanValue();
    }

    public final boolean n(String str) {
        return "1".equals(this.f17966c.d(str, "measurement.event_sampling_enabled"));
    }

    public final boolean o() {
        if (this.f17965b == null) {
            Boolean boolJ = j("app_measurement_lite");
            this.f17965b = boolJ;
            if (boolJ == null) {
                this.f17965b = Boolean.FALSE;
            }
        }
        return this.f17965b.booleanValue() || !this.f18367a.f18127e;
    }
}
