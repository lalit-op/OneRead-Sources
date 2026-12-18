package og;

import a.j;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15096c;
    public b d;

    public d(String str, String str2, String adID) {
        f.f(adID, "adID");
        this.f15094a = str;
        this.f15095b = str2;
        this.f15096c = adID;
        this.d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f.a(this.f15094a, dVar.f15094a) && f.a(this.f15095b, dVar.f15095b) && f.a(this.f15096c, dVar.f15096c) && f.a(this.d, dVar.d);
    }

    public final int hashCode() {
        int iG = j.g(this.f15096c, j.g(this.f15095b, this.f15094a.hashCode() * 31, 31), 31);
        b bVar = this.d;
        return iG + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        return "AdInfo(adSource=" + this.f15094a + ", adType=" + this.f15095b + ", adID=" + this.f15096c + ", adOrder=" + this.d + ')';
    }
}
