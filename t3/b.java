package t3;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> extends h<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f16180h;

    public b() {
    }

    public b(int i10) {
        super(i10);
    }

    public b(b bVar) {
        super(bVar);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f16180h == null) {
            this.f16180h = new a(this);
        }
        a aVar = this.f16180h;
        if (aVar.f16194a == null) {
            aVar.f16194a = new g.b();
        }
        return aVar.f16194a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.f16180h == null) {
            this.f16180h = new a(this);
        }
        a aVar = this.f16180h;
        if (aVar.f16195b == null) {
            aVar.f16195b = new g.c();
        }
        return aVar.f16195b;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f16212c);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.f16180h == null) {
            this.f16180h = new a(this);
        }
        a aVar = this.f16180h;
        if (aVar.f16196c == null) {
            aVar.f16196c = new g.e();
        }
        return aVar.f16196c;
    }
}
