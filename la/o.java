package la;

import android.os.Handler;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public interface o {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f13898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f13899b;

        public a(Handler handler, d0.b bVar) {
            this.f13898a = handler;
            this.f13899b = bVar;
        }

        public final void a(w8.e eVar) {
            synchronized (eVar) {
            }
            Handler handler = this.f13898a;
            if (handler != null) {
                handler.post(new a.b(6, this, eVar));
            }
        }
    }

    void b(String str);

    void c(int i10, long j10);

    void f(w8.e eVar);

    void g(int i10, long j10);

    void h(long j10, String str, long j11);

    void j(w8.e eVar);

    void n(Exception exc);

    void onVideoSizeChanged(p pVar);

    void p(long j10, Object obj);

    @Deprecated
    void r();

    void t(j0 j0Var, w8.g gVar);
}
