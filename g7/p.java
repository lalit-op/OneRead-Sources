package g7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f11518b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f11519a = new HashMap();

        /* JADX INFO: renamed from: g7.p$a$a, reason: collision with other inner class name */
        public static class C0123a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<n<Model, ?>> f11520a;

            public C0123a(List<n<Model, ?>> list) {
                this.f11520a = list;
            }
        }
    }

    public p(x7.a.c cVar) {
        r rVar = new r(cVar);
        this.f11518b = new a();
        this.f11517a = rVar;
    }

    public final synchronized ArrayList a(Class cls) {
        return this.f11517a.e(cls);
    }
}
