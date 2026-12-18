package w7;

/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends t3.b<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17557i;

    @Override // t3.h, java.util.Map
    public final void clear() {
        this.f17557i = 0;
        super.clear();
    }

    @Override // t3.h, java.util.Map
    public final int hashCode() {
        if (this.f17557i == 0) {
            this.f17557i = super.hashCode();
        }
        return this.f17557i;
    }

    @Override // t3.h
    public final void i(t3.h<? extends K, ? extends V> hVar) {
        this.f17557i = 0;
        super.i(hVar);
    }

    @Override // t3.h
    public final V j(int i10) {
        this.f17557i = 0;
        return (V) super.j(i10);
    }

    @Override // t3.h
    public final V k(int i10, V v10) {
        this.f17557i = 0;
        return (V) super.k(i10, v10);
    }

    @Override // t3.h, java.util.Map
    public final V put(K k10, V v10) {
        this.f17557i = 0;
        return (V) super.put(k10, v10);
    }
}
