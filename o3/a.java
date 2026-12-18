package o3;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<K, b.c<K, V>> f14953e = new HashMap<>();

    @Override // o3.b
    public final b.c<K, V> a(K k10) {
        return this.f14953e.get(k10);
    }

    @Override // o3.b
    public final V b(K k10) {
        V v10 = (V) super.b(k10);
        this.f14953e.remove(k10);
        return v10;
    }

    public final V c(K k10, V v10) {
        b.c<K, V> cVarA = a(k10);
        if (cVarA != null) {
            return cVarA.f14958b;
        }
        HashMap<K, b.c<K, V>> map = this.f14953e;
        b.c<K, V> cVar = new b.c<>(k10, v10);
        this.d++;
        b.c<K, V> cVar2 = this.f14955b;
        if (cVar2 == null) {
            this.f14954a = cVar;
        } else {
            cVar2.f14959c = cVar;
            cVar.d = cVar2;
        }
        this.f14955b = cVar;
        map.put(k10, cVar);
        return null;
    }
}
