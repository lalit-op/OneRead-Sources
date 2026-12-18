package g7;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a7.b f11514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<a7.b> f11515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f11516c;

        public a() {
            throw null;
        }

        public a(a7.b bVar, com.bumptech.glide.load.data.d<Data> dVar) {
            List<a7.b> listEmptyList = Collections.emptyList();
            a.m.q(bVar);
            this.f11514a = bVar;
            a.m.q(listEmptyList);
            this.f11515b = listEmptyList;
            a.m.q(dVar);
            this.f11516c = dVar;
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i10, int i11, a7.e eVar);
}
