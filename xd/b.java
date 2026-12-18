package xd;

import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18773a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18774b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18775c;

    public b(int i10) {
        this.f18775c = i10;
    }

    public static String b(int i10, String str) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i10 ? strTrim.substring(0, i10) : strTrim;
    }

    public final synchronized Map<String, String> a() {
        return Collections.unmodifiableMap(new HashMap(this.f18773a));
    }

    public final synchronized boolean c(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strB = b(this.f18775c, str);
            if (this.f18773a.size() >= this.f18774b && !this.f18773a.containsKey(strB)) {
                Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f18774b, null);
                return false;
            }
            String strB2 = b(this.f18775c, str2);
            String str3 = (String) this.f18773a.get(strB);
            if (str3 == null) {
                zEquals = strB2 == null;
            } else {
                zEquals = str3.equals(strB2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f18773a;
            if (str2 == null) {
                strB2 = "";
            }
            map.put(strB, strB2);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d(Map<String, String> map) {
        int i10 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strB = b(this.f18775c, key);
            if (this.f18773a.size() < this.f18774b || this.f18773a.containsKey(strB)) {
                String value = entry.getValue();
                this.f18773a.put(strB, value == null ? "" : b(this.f18775c, value));
            } else {
                i10++;
            }
        }
        if (i10 > 0) {
            Log.w("FirebaseCrashlytics", "Ignored " + i10 + " entries when adding custom keys. Maximum allowable: " + this.f18774b, null);
        }
    }
}
