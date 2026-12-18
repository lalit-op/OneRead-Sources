package z5;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19735g = p5.h.e("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.utils.futures.a<Void> f19736a = new androidx.work.impl.utils.futures.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f19737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y5.p f19738c;
    public final ListenableWorker d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p5.e f19739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a6.a f19740f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.a f19741a;

        public a(androidx.work.impl.utils.futures.a aVar) {
            this.f19741a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f19741a.k(n.this.d.getForegroundInfoAsync());
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.work.impl.utils.futures.a f19743a;

        public b(androidx.work.impl.utils.futures.a aVar) {
            this.f19743a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            try {
                p5.d dVar = (p5.d) this.f19743a.get();
                if (dVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", nVar.f19738c.f18896c));
                }
                p5.h hVarC = p5.h.c();
                String str = n.f19735g;
                Object[] objArr = new Object[1];
                y5.p pVar = nVar.f19738c;
                ListenableWorker listenableWorker = nVar.d;
                objArr[0] = pVar.f18896c;
                hVarC.a(str, String.format("Updating notification for %s", objArr), new Throwable[0]);
                listenableWorker.setRunInForeground(true);
                androidx.work.impl.utils.futures.a<Void> aVar = nVar.f19736a;
                p5.e eVar = nVar.f19739e;
                Context context = nVar.f19737b;
                UUID id2 = listenableWorker.getId();
                p pVar2 = (p) eVar;
                pVar2.getClass();
                androidx.work.impl.utils.futures.a aVar2 = new androidx.work.impl.utils.futures.a();
                ((a6.b) pVar2.f19749a).a(new o(pVar2, aVar2, id2, dVar, context));
                aVar.k(aVar2);
            } catch (Throwable th2) {
                nVar.f19736a.j(th2);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public n(Context context, y5.p pVar, ListenableWorker listenableWorker, p5.e eVar, a6.a aVar) {
        this.f19737b = context;
        this.f19738c = pVar;
        this.d = listenableWorker;
        this.f19739e = eVar;
        this.f19740f = aVar;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public final void run() {
        if (!this.f19738c.f18909q || j4.a.a()) {
            this.f19736a.i(null);
            return;
        }
        androidx.work.impl.utils.futures.a aVar = new androidx.work.impl.utils.futures.a();
        a6.b bVar = (a6.b) this.f19740f;
        bVar.f165c.execute(new a(aVar));
        aVar.a(new b(aVar), bVar.f165c);
    }
}
