package y8;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f19027c = new v(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19029b;

    public v(long j10, long j11) {
        this.f19028a = j10;
        this.f19029b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        return this.f19028a == vVar.f19028a && this.f19029b == vVar.f19029b;
    }

    public final int hashCode() {
        return (((int) this.f19028a) * 31) + ((int) this.f19029b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(this.f19028a);
        sb2.append(", position=");
        sb2.append(this.f19029b);
        sb2.append("]");
        return sb2.toString();
    }
}
