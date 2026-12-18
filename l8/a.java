package l8;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements dh.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f13795c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile dh.a<T> f13796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f13797b = f13795c;

    public a(b bVar) {
        this.f13796a = bVar;
    }

    public static dh.a a(b bVar) {
        return bVar instanceof a ? bVar : new a(bVar);
    }

    @Override // dh.a
    public final T get() {
        T t = (T) this.f13797b;
        Object obj = f13795c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f13797b;
                if (t == obj) {
                    t = this.f13796a.get();
                    Object obj2 = this.f13797b;
                    if ((obj2 != obj) && obj2 != t) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + t + ". This is likely due to a circular dependency.");
                    }
                    this.f13797b = t;
                    this.f13796a = null;
                }
            }
        }
        return t;
    }
}
