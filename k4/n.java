package k4;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class n<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<T> f13251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m4.a<T> f13252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f13253c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m4.a f13254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f13255b;

        public a(m4.a aVar, Object obj) {
            this.f13254a = aVar;
            this.f13255b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f13254a.accept(this.f13255b);
        }
    }

    public n(Handler handler, h hVar, i iVar) {
        this.f13251a = hVar;
        this.f13252b = iVar;
        this.f13253c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tCall;
        try {
            tCall = this.f13251a.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f13253c.post(new a(this.f13252b, tCall));
    }
}
