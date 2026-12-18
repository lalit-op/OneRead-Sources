package y0;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends T> f18829a;

    public a(Class<? extends T> cls) {
        this.f18829a = cls;
    }

    @Override // y0.b
    public final T a() {
        return this.f18829a.newInstance();
    }
}
