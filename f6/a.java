package f6;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<K> f11058c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n6.c f11059e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11056a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11057b = false;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public A f11060f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11061g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11062h = -1.0f;

    /* JADX INFO: renamed from: f6.a$a, reason: collision with other inner class name */
    public interface InterfaceC0111a {
        void a();
    }

    public static final class b<T> implements c<T> {
        @Override // f6.a.c
        public final boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // f6.a.c
        public final n6.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // f6.a.c
        public final boolean c(float f10) {
            return false;
        }

        @Override // f6.a.c
        public final float d() {
            return 1.0f;
        }

        @Override // f6.a.c
        public final float e() {
            return 0.0f;
        }

        @Override // f6.a.c
        public final boolean isEmpty() {
            return true;
        }
    }

    public interface c<T> {
        boolean a(float f10);

        n6.a<T> b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    public static final class d<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends n6.a<T>> f11063a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n6.a<T> f11065c = null;
        public float d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n6.a<T> f11064b = f(0.0f);

        public d(List<? extends n6.a<T>> list) {
            this.f11063a = list;
        }

        @Override // f6.a.c
        public final boolean a(float f10) {
            n6.a<T> aVar = this.f11065c;
            n6.a<T> aVar2 = this.f11064b;
            if (aVar == aVar2 && this.d == f10) {
                return true;
            }
            this.f11065c = aVar2;
            this.d = f10;
            return false;
        }

        @Override // f6.a.c
        public final n6.a<T> b() {
            return this.f11064b;
        }

        @Override // f6.a.c
        public final boolean c(float f10) {
            n6.a<T> aVar = this.f11064b;
            if (f10 >= aVar.b() && f10 < aVar.a()) {
                return !this.f11064b.c();
            }
            this.f11064b = f(f10);
            return true;
        }

        @Override // f6.a.c
        public final float d() {
            List<? extends n6.a<T>> list = this.f11063a;
            return list.get(list.size() - 1).a();
        }

        @Override // f6.a.c
        public final float e() {
            return this.f11063a.get(0).b();
        }

        public final n6.a<T> f(float f10) {
            List<? extends n6.a<T>> list = this.f11063a;
            n6.a<T> aVar = list.get(list.size() - 1);
            if (f10 >= aVar.b()) {
                return aVar;
            }
            int size = list.size() - 2;
            while (true) {
                boolean z10 = false;
                if (size < 1) {
                    return list.get(0);
                }
                n6.a<T> aVar2 = list.get(size);
                if (this.f11064b != aVar2) {
                    if (f10 >= aVar2.b() && f10 < aVar2.a()) {
                        z10 = true;
                    }
                    if (z10) {
                        return aVar2;
                    }
                }
                size--;
            }
        }

        @Override // f6.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public static final class e<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n6.a<T> f11066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11067b = -1.0f;

        public e(List<? extends n6.a<T>> list) {
            this.f11066a = list.get(0);
        }

        @Override // f6.a.c
        public final boolean a(float f10) {
            if (this.f11067b == f10) {
                return true;
            }
            this.f11067b = f10;
            return false;
        }

        @Override // f6.a.c
        public final n6.a<T> b() {
            return this.f11066a;
        }

        @Override // f6.a.c
        public final boolean c(float f10) {
            return !this.f11066a.c();
        }

        @Override // f6.a.c
        public final float d() {
            return this.f11066a.a();
        }

        @Override // f6.a.c
        public final float e() {
            return this.f11066a.b();
        }

        @Override // f6.a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public a(List<? extends n6.a<K>> list) {
        c<K> eVar;
        if (list.isEmpty()) {
            eVar = new b<>();
        } else {
            eVar = list.size() == 1 ? new e<>(list) : new d<>(list);
        }
        this.f11058c = eVar;
    }

    public final void a(InterfaceC0111a interfaceC0111a) {
        this.f11056a.add(interfaceC0111a);
    }

    public final n6.a<K> b() {
        n6.a<K> aVarB = this.f11058c.b();
        fd.b.v();
        return aVarB;
    }

    public float c() {
        if (this.f11062h == -1.0f) {
            this.f11062h = this.f11058c.d();
        }
        return this.f11062h;
    }

    public final float d() {
        n6.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return aVarB.d.getInterpolation(e());
    }

    public final float e() {
        if (this.f11057b) {
            return 0.0f;
        }
        n6.a<K> aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public A f() {
        float fD = d();
        if (this.f11059e == null && this.f11058c.a(fD)) {
            return this.f11060f;
        }
        A aG = g(b(), fD);
        this.f11060f = aG;
        return aG;
    }

    public abstract A g(n6.a<K> aVar, float f10);

    public void h() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f11056a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((InterfaceC0111a) arrayList.get(i10)).a();
            i10++;
        }
    }

    public void i(float f10) {
        c<K> cVar = this.f11058c;
        if (cVar.isEmpty()) {
            return;
        }
        if (this.f11061g == -1.0f) {
            this.f11061g = cVar.e();
        }
        float f11 = this.f11061g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f11061g = cVar.e();
            }
            f10 = this.f11061g;
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.d) {
            return;
        }
        this.d = f10;
        if (cVar.c(f10)) {
            h();
        }
    }

    public final void j(n6.c cVar) {
        n6.c cVar2 = this.f11059e;
        if (cVar2 != null) {
            cVar2.f14796b = null;
        }
        this.f11059e = cVar;
        if (cVar != null) {
            cVar.f14796b = this;
        }
    }
}
