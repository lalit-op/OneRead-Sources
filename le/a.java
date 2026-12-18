package le;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f13957b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f13956a = str;
        this.f13957b = arrayList;
    }

    @Override // le.j
    public final List<String> a() {
        return this.f13957b;
    }

    @Override // le.j
    public final String b() {
        return this.f13956a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f13956a.equals(jVar.b()) && this.f13957b.equals(jVar.a());
    }

    public final int hashCode() {
        return ((this.f13956a.hashCode() ^ 1000003) * 1000003) ^ this.f13957b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f13956a + ", usedDates=" + this.f13957b + "}";
    }
}
