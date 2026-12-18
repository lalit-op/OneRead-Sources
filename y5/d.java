package y5;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f18877b;

    public d(String str, long j10) {
        this.f18876a = str;
        this.f18877b = Long.valueOf(j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.f18876a.equals(dVar.f18876a)) {
            return false;
        }
        Long l10 = dVar.f18877b;
        Long l11 = this.f18877b;
        if (l11 != null) {
            return l11.equals(l10);
        }
        return l10 == null;
    }

    public final int hashCode() {
        int iHashCode = this.f18876a.hashCode() * 31;
        Long l10 = this.f18877b;
        return iHashCode + (l10 != null ? l10.hashCode() : 0);
    }
}
