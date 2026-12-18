package kotlin;

import eh.c;
import fd.b;
import java.io.Serializable;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
final class SynchronizedLazyImpl<T> implements c<T>, Serializable {
    private volatile Object _value;
    private lh.a<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(lh.a<? extends T> initializer, Object obj) {
        f.f(initializer, "initializer");
        this.initializer = initializer;
        this._value = b.f11334h;
        this.lock = obj == null ? this : obj;
    }

    public /* synthetic */ SynchronizedLazyImpl(lh.a aVar, Object obj, int i10, d dVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // eh.c
    public T getValue() {
        T tInvoke;
        T t = (T) this._value;
        b bVar = b.f11334h;
        if (t != bVar) {
            return t;
        }
        synchronized (this.lock) {
            tInvoke = (T) this._value;
            if (tInvoke == bVar) {
                lh.a<? extends T> aVar = this.initializer;
                f.c(aVar);
                tInvoke = aVar.invoke();
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }

    public boolean isInitialized() {
        return this._value != b.f11334h;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
