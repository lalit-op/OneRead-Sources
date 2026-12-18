package m4;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f14363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f14364b;

    public c(F f10, S s10) {
        this.f14363a = f10;
        this.f14364b = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equals(cVar.f14363a, this.f14363a) && Objects.equals(cVar.f14364b, this.f14364b);
    }

    public final int hashCode() {
        F f10 = this.f14363a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f14364b;
        return (s10 != null ? s10.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "Pair{" + this.f14363a + " " + this.f14364b + "}";
    }
}
