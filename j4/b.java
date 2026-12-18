package j4;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f12754b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12755a;

    static {
        a(new Locale[0]);
    }

    public b(d dVar) {
        this.f12755a = dVar;
    }

    public static b a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new b(new e(new LocaleList(localeArr))) : new b(new c(localeArr));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (this.f12755a.equals(((b) obj).f12755a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f12755a.hashCode();
    }

    public final String toString() {
        return this.f12755a.toString();
    }
}
