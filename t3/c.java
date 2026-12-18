package t3;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g<Object, Object> {
    public final /* synthetic */ d d;

    public c(d dVar) {
        this.d = dVar;
    }

    @Override // t3.g
    public final void a() {
        this.d.clear();
    }

    @Override // t3.g
    public final Object b(int i10, int i11) {
        return this.d.f16188b[i10];
    }

    @Override // t3.g
    public final Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // t3.g
    public final int d() {
        return this.d.f16189c;
    }

    @Override // t3.g
    public final int e(Object obj) {
        return this.d.indexOf(obj);
    }

    @Override // t3.g
    public final int f(Object obj) {
        return this.d.indexOf(obj);
    }

    @Override // t3.g
    public final void g(Object obj, Object obj2) {
        this.d.add(obj);
    }

    @Override // t3.g
    public final void h(int i10) {
        this.d.e(i10);
    }

    @Override // t3.g
    public final Object i(int i10, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
