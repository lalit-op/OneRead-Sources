package wb;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f18246a;

    public p(q qVar) {
        this.f18246a = qVar.f18268a.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18246a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f18246a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
