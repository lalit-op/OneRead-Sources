package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13577a = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = a0.a.f79v0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.j
    public final Object a(Object obj) {
        boolean z10;
        Object obj2 = this._consensus;
        xg.b bVar = a0.a.f79v0;
        if (obj2 == bVar) {
            xg.b bVarC = c(obj);
            obj2 = this._consensus;
            if (obj2 == bVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13577a;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, bVar, bVarC)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != bVar) {
                        z10 = false;
                        break;
                    }
                }
                obj2 = z10 ? bVarC : this._consensus;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t, Object obj);

    public abstract xg.b c(Object obj);
}
