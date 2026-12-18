package i8;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<i> f12408a;

    public c(ArrayList arrayList) {
        this.f12408a = arrayList;
    }

    @Override // i8.g
    public final List<i> a() {
        return this.f12408a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return this.f12408a.equals(((g) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f12408a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f12408a + "}";
    }
}
