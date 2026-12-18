package androidx.appcompat.widget.wps.java.awt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2538c;
    public float d;

    public a() {
    }

    public a(float f10, float f11) {
        this.f2536a = f10;
        this.f2537b = f11;
        this.f2538c = 0.0f;
        this.d = 0.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return super.equals(obj);
        }
        a aVar = (a) obj;
        return this.f2536a == aVar.f2536a && this.f2537b == aVar.f2537b && this.f2538c == aVar.f2538c && this.d == aVar.d;
    }

    public final String toString() {
        return a.class.getName() + "[x=" + this.f2536a + ",y=" + this.f2537b + ",width=" + this.f2538c + ",height=" + this.d + "]";
    }
}
