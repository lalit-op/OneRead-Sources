package v8;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17056a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17057b = 0.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f17056a == kVar.f17056a && Float.compare(kVar.f17057b, this.f17057b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f17057b) + ((527 + this.f17056a) * 31);
    }
}
