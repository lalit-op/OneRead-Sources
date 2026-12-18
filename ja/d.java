package ja;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: ja.d$a$a, reason: collision with other inner class name */
        public static final class C0139a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CopyOnWriteArrayList<C0140a> f13033a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: ja.d$a$a$a, reason: collision with other inner class name */
            public static final class C0140a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Handler f13034a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final a f13035b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f13036c;

                public C0140a(Handler handler, u8.a aVar) {
                    this.f13034a = handler;
                    this.f13035b = aVar;
                }
            }

            public final void a(u8.a aVar) {
                CopyOnWriteArrayList<C0140a> copyOnWriteArrayList = this.f13033a;
                for (C0140a c0140a : copyOnWriteArrayList) {
                    if (c0140a.f13035b == aVar) {
                        c0140a.f13036c = true;
                        copyOnWriteArrayList.remove(c0140a);
                    }
                }
            }
        }

        void r(int i10, long j10, long j11);
    }

    void a(Handler handler, u8.a aVar);

    void b();

    void d(u8.a aVar);

    m f();

    long h();
}
