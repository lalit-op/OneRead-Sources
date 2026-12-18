package t3;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g<Object, Object> {
    public final /* synthetic */ b d;

    public a(b bVar) {
        this.d = bVar;
    }

    @Override // t3.g
    public final void a() {
        this.d.clear();
    }

    @Override // t3.g
    public final Object b(int i10, int i11) {
        return this.d.f16211b[(i10 << 1) + i11];
    }

    @Override // t3.g
    public final Map<Object, Object> c() {
        return this.d;
    }

    @Override // t3.g
    public final int d() {
        return this.d.f16212c;
    }

    @Override // t3.g
    public final int e(Object obj) {
        return this.d.e(obj);
    }

    @Override // t3.g
    public final int f(Object obj) {
        return this.d.g(obj);
    }

    @Override // t3.g
    public final void g(Object obj, Object obj2) {
        this.d.put(obj, obj2);
    }

    @Override // t3.g
    public final void h(int i10) {
        this.d.j(i10);
    }

    @Override // t3.g
    public final Object i(int i10, Object obj) {
        return this.d.k(i10, obj);
    }
}
