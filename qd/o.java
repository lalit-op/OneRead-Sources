package qd;

/* JADX INFO: loaded from: classes2.dex */
public final class o<T> implements me.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f15628c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f15629a = f15628c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile me.b<T> f15630b;

    public o(me.b<T> bVar) {
        this.f15630b = bVar;
    }

    @Override // me.b
    public final T get() {
        T t = (T) this.f15629a;
        Object obj = f15628c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f15629a;
                if (t == obj) {
                    t = this.f15630b.get();
                    this.f15629a = t;
                    this.f15630b = null;
                }
            }
        }
        return t;
    }
}
