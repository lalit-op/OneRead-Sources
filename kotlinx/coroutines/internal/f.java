package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class f<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13587a = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new g(8, false);

    public final boolean a(E e4) {
        while (true) {
            g gVar = (g) this._cur;
            int iA = gVar.a(e4);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13587a;
                g<E> gVarE = gVar.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, gVarE) && atomicReferenceFieldUpdater.get(this) == gVar) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            g gVar = (g) this._cur;
            if (gVar.b()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13587a;
            g<E> gVarE = gVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, gVarE) && atomicReferenceFieldUpdater.get(this) == gVar) {
            }
        }
    }

    public final int c() {
        return ((g) this._cur).c();
    }

    public final E d() {
        while (true) {
            g gVar = (g) this._cur;
            E e4 = (E) gVar.f();
            if (e4 != g.f13590g) {
                return e4;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13587a;
            g<E> gVarE = gVar.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, gVarE) && atomicReferenceFieldUpdater.get(this) == gVar) {
            }
        }
    }
}
