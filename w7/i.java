package w7;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f17573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f17574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class<?> f17575c;

    public i() {
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f17573a = cls;
        this.f17574b = cls2;
        this.f17575c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f17573a.equals(iVar.f17573a) && this.f17574b.equals(iVar.f17574b) && j.a(this.f17575c, iVar.f17575c);
    }

    public final int hashCode() {
        int iHashCode = (this.f17574b.hashCode() + (this.f17573a.hashCode() * 31)) * 31;
        Class<?> cls = this.f17575c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f17573a + ", second=" + this.f17574b + '}';
    }
}
