package c7;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5027c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f5028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f5029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a7.b f5030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Class<?>, a7.h<?>> f5031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a7.e f5032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5033j;

    public h(Object obj, a7.b bVar, int i10, int i11, w7.b bVar2, Class cls, Class cls2, a7.e eVar) {
        a.m.q(obj);
        this.f5026b = obj;
        if (bVar == null) {
            throw new NullPointerException("Signature must not be null");
        }
        this.f5030g = bVar;
        this.f5027c = i10;
        this.d = i11;
        a.m.q(bVar2);
        this.f5031h = bVar2;
        if (cls == null) {
            throw new NullPointerException("Resource class must not be null");
        }
        this.f5028e = cls;
        if (cls2 == null) {
            throw new NullPointerException("Transcode class must not be null");
        }
        this.f5029f = cls2;
        a.m.q(eVar);
        this.f5032i = eVar;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5026b.equals(hVar.f5026b) && this.f5030g.equals(hVar.f5030g) && this.d == hVar.d && this.f5027c == hVar.f5027c && this.f5031h.equals(hVar.f5031h) && this.f5028e.equals(hVar.f5028e) && this.f5029f.equals(hVar.f5029f) && this.f5032i.equals(hVar.f5032i);
    }

    @Override // a7.b
    public final int hashCode() {
        if (this.f5033j == 0) {
            int iHashCode = this.f5026b.hashCode();
            this.f5033j = iHashCode;
            int iHashCode2 = ((((this.f5030g.hashCode() + (iHashCode * 31)) * 31) + this.f5027c) * 31) + this.d;
            this.f5033j = iHashCode2;
            int iHashCode3 = this.f5031h.hashCode() + (iHashCode2 * 31);
            this.f5033j = iHashCode3;
            int iHashCode4 = this.f5028e.hashCode() + (iHashCode3 * 31);
            this.f5033j = iHashCode4;
            int iHashCode5 = this.f5029f.hashCode() + (iHashCode4 * 31);
            this.f5033j = iHashCode5;
            this.f5033j = this.f5032i.hashCode() + (iHashCode5 * 31);
        }
        return this.f5033j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f5026b + ", width=" + this.f5027c + ", height=" + this.d + ", resourceClass=" + this.f5028e + ", transcodeClass=" + this.f5029f + ", signature=" + this.f5030g + ", hashCode=" + this.f5033j + ", transformations=" + this.f5031h + ", options=" + this.f5032i + '}';
    }
}
