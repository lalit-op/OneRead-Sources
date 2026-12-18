package j4;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f12758a;

    public e(LocaleList localeList) {
        this.f12758a = localeList;
    }

    @Override // j4.d
    public final Object a() {
        return this.f12758a;
    }

    public final boolean equals(Object obj) {
        return this.f12758a.equals(((d) obj).a());
    }

    @Override // j4.d
    public final Locale get() {
        return this.f12758a.get(0);
    }

    public final int hashCode() {
        return this.f12758a.hashCode();
    }

    public final String toString() {
        return this.f12758a.toString();
    }
}
