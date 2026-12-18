package g7;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
public final class u<Model> implements n<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u<?> f11544a = new u<>();

    public static class a<Model> implements o<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<?> f11545a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // g7.o
        public final n<Model, Model> b(r rVar) {
            return u.f11544a;
        }
    }

    public static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Model f11546a;

        public b(Model model) {
            this.f11546a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Model> a() {
            return (Class<Model>) this.f11546a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.f(this.f11546a);
        }
    }

    @Deprecated
    public u() {
    }

    @Override // g7.n
    public final boolean a(Model model) {
        return true;
    }

    @Override // g7.n
    public final n.a<Model> b(Model model, int i10, int i11, a7.e eVar) {
        return new n.a<>(new v7.b(model), new b(model));
    }
}
