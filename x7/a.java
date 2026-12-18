package x7;

import android.util.Log;
import m4.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0217a f18727a = new C0217a();

    /* JADX INFO: renamed from: x7.a$a, reason: collision with other inner class name */
    public class C0217a implements e<Object> {
        @Override // x7.a.e
        public final void a(Object obj) {
        }
    }

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements m4.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f18728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f18729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final m4.d<T> f18730c;

        public c(f fVar, b bVar, e eVar) {
            this.f18730c = fVar;
            this.f18728a = bVar;
            this.f18729b = eVar;
        }

        @Override // m4.d
        public final boolean a(T t) {
            if (t instanceof d) {
                ((d) t).e().f18731a = true;
            }
            this.f18729b.a(t);
            return this.f18730c.a(t);
        }

        @Override // m4.d
        public final T b() {
            T tB = this.f18730c.b();
            if (tB == null) {
                tB = this.f18728a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof d) {
                ((d) tB).e().f18731a = false;
            }
            return tB;
        }
    }

    public interface d {
        x7.d.a e();
    }

    public interface e<T> {
        void a(T t);
    }

    public static c a(int i10, b bVar) {
        return new c(new f(i10), bVar, f18727a);
    }
}
