package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3886b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f3887c;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f3888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lifecycle.Event f3889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3890c = false;

        public a(g gVar, Lifecycle.Event event) {
            this.f3888a = gVar;
            this.f3889b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f3890c) {
                return;
            }
            this.f3888a.e(this.f3889b);
            this.f3890c = true;
        }
    }

    public n(f fVar) {
        this.f3885a = new g(fVar);
    }

    public final void a(Lifecycle.Event event) {
        a aVar = this.f3887c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f3885a, event);
        this.f3887c = aVar2;
        this.f3886b.postAtFrontOfQueue(aVar2);
    }
}
