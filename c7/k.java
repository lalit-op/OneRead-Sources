package c7;

/* JADX INFO: loaded from: classes.dex */
public final class k<Z> implements l<Z>, x7.a.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x7.a.c f5037e = x7.a.a(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x7.d.a f5038a = new x7.d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l<Z> f5039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5040c;
    public boolean d;

    public class a implements x7.a.b<k<?>> {
        @Override // x7.a.b
        public final k<?> a() {
            return new k<>();
        }
    }

    public final synchronized void a() {
        this.f5038a.a();
        if (!this.f5040c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f5040c = false;
        if (this.d) {
            b();
        }
    }

    @Override // c7.l
    public final synchronized void b() {
        this.f5038a.a();
        this.d = true;
        if (!this.f5040c) {
            this.f5039b.b();
            this.f5039b = null;
            f5037e.a(this);
        }
    }

    @Override // c7.l
    public final Class<Z> c() {
        return this.f5039b.c();
    }

    @Override // x7.a.d
    public final x7.d.a e() {
        return this.f5038a;
    }

    @Override // c7.l
    public final Z get() {
        return this.f5039b.get();
    }

    @Override // c7.l
    public final int getSize() {
        return this.f5039b.getSize();
    }
}
