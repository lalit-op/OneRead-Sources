package xd;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f18776c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be.d f18777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xd.a f18778b;

    public static final class a implements xd.a {
        @Override // xd.a
        public final void a() {
        }

        @Override // xd.a
        public final String b() {
            return null;
        }

        @Override // xd.a
        public final byte[] c() {
            return null;
        }

        @Override // xd.a
        public final void d() {
        }

        @Override // xd.a
        public final void e(long j10, String str) {
        }
    }

    public c(be.d dVar) {
        this.f18777a = dVar;
        this.f18778b = f18776c;
    }

    public c(be.d dVar, String str) {
        this(dVar);
        a(str);
    }

    public final void a(String str) {
        this.f18778b.a();
        this.f18778b = f18776c;
        if (str == null) {
            return;
        }
        this.f18778b = new g(this.f18777a.c(str, "userlog"));
    }
}
