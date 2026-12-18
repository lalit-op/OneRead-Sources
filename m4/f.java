package m4;

/* JADX INFO: loaded from: classes.dex */
public final class f<T> extends e {
    public final Object d;

    public f(int i10) {
        super(i10);
        this.d = new Object();
    }

    @Override // m4.e, m4.d
    public final boolean a(T t) {
        boolean zA;
        synchronized (this.d) {
            zA = super.a(t);
        }
        return zA;
    }

    @Override // m4.e, m4.d
    public final T b() {
        T t;
        synchronized (this.d) {
            t = (T) super.b();
        }
        return t;
    }
}
