package g7;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<n<Model, Data>> f11521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m4.d<List<Throwable>> f11522b;

    public static class a<Data> implements com.bumptech.glide.load.data.d<Data>, com.bumptech.glide.load.data.d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<com.bumptech.glide.load.data.d<Data>> f11523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final m4.d<List<Throwable>> f11524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11525c;
        public Priority d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public com.bumptech.glide.load.data.d.a<? super Data> f11526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<Throwable> f11527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11528g;

        public a(ArrayList arrayList, m4.d dVar) {
            this.f11524b = dVar;
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f11523a = arrayList;
            this.f11525c = 0;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return this.f11523a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            List<Throwable> list = this.f11527f;
            if (list != null) {
                this.f11524b.a(list);
            }
            this.f11527f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f11523a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void c(Exception exc) {
            List<Throwable> list = this.f11527f;
            a.m.q(list);
            list.add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
            this.f11528g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f11523a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final DataSource d() {
            return this.f11523a.get(0).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            this.d = priority;
            this.f11526e = aVar;
            this.f11527f = this.f11524b.b();
            this.f11523a.get(this.f11525c).e(priority, this);
            if (this.f11528g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public final void f(Data data) {
            if (data != null) {
                this.f11526e.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.f11528g) {
                return;
            }
            if (this.f11525c < this.f11523a.size() - 1) {
                this.f11525c++;
                e(this.d, this.f11526e);
            } else {
                a.m.q(this.f11527f);
                this.f11526e.c(new GlideException("Fetch failed", new ArrayList(this.f11527f)));
            }
        }
    }

    public q(ArrayList arrayList, m4.d dVar) {
        this.f11521a = arrayList;
        this.f11522b = dVar;
    }

    @Override // g7.n
    public final boolean a(Model model) {
        Iterator<n<Model, Data>> it = this.f11521a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // g7.n
    public final n.a<Data> b(Model model, int i10, int i11, a7.e eVar) {
        n.a<Data> aVarB;
        List<n<Model, Data>> list = this.f11521a;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        a7.b bVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n<Model, Data> nVar = list.get(i12);
            if (nVar.a(model) && (aVarB = nVar.b(model, i10, i11, eVar)) != null) {
                arrayList.add(aVarB.f11516c);
                bVar = aVarB.f11514a;
            }
        }
        if (arrayList.isEmpty() || bVar == null) {
            return null;
        }
        return new n.a<>(bVar, new a(arrayList, this.f11522b));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f11521a.toArray()) + '}';
    }
}
