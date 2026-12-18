package j8;

/* JADX INFO: loaded from: classes.dex */
public final class i extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f12950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g8.c<?> f12952c;
    public final a5.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g8.b f12953e;

    public i(r rVar, String str, g8.c cVar, a5.c cVar2, g8.b bVar) {
        this.f12950a = rVar;
        this.f12951b = str;
        this.f12952c = cVar;
        this.d = cVar2;
        this.f12953e = bVar;
    }

    @Override // j8.q
    public final g8.b a() {
        return this.f12953e;
    }

    @Override // j8.q
    public final g8.c<?> b() {
        return this.f12952c;
    }

    @Override // j8.q
    public final a5.c c() {
        return this.d;
    }

    @Override // j8.q
    public final r d() {
        return this.f12950a;
    }

    @Override // j8.q
    public final String e() {
        return this.f12951b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f12950a.equals(qVar.d()) && this.f12951b.equals(qVar.e()) && this.f12952c.equals(qVar.b()) && this.d.equals(qVar.c()) && this.f12953e.equals(qVar.a());
    }

    public final int hashCode() {
        return ((((((((this.f12950a.hashCode() ^ 1000003) * 1000003) ^ this.f12951b.hashCode()) * 1000003) ^ this.f12952c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f12953e.hashCode();
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.f12950a + ", transportName=" + this.f12951b + ", event=" + this.f12952c + ", transformer=" + this.d + ", encoding=" + this.f12953e + "}";
    }
}
