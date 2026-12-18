package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f3852i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3853a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3.b<Object, LiveData<T>.b> f3854b = new o3.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f3855c;
    public volatile Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3859h;

    public class LifecycleBoundObserver extends LiveData<T>.b implements d {
        public LifecycleBoundObserver() {
            throw null;
        }

        @Override // androidx.lifecycle.d
        public final void a(f fVar, Lifecycle.Event event) {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData.b
        public final boolean f() {
            throw null;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (LiveData.this.f3853a) {
                obj = LiveData.this.d;
                LiveData.this.d = LiveData.f3852i;
            }
            LiveData.this.c(obj);
        }
    }

    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3862b;

        public b() {
            throw null;
        }

        public final void e(boolean z10) {
            if (z10 == this.f3861a) {
                return;
            }
            this.f3861a = z10;
            throw null;
        }

        public abstract boolean f();
    }

    public LiveData() {
        Object obj = f3852i;
        this.d = obj;
        this.f3859h = new a();
        this.f3855c = obj;
        this.f3856e = -1;
    }

    public static void a(String str) {
        if (!n3.a.H().I()) {
            throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.b bVar) {
        if (this.f3857f) {
            this.f3858g = true;
            return;
        }
        this.f3857f = true;
        do {
            this.f3858g = false;
            if (bVar != null) {
                if (bVar.f3861a) {
                    if (bVar.f()) {
                        int i10 = bVar.f3862b;
                        int i11 = this.f3856e;
                        if (i10 < i11) {
                            bVar.f3862b = i11;
                            throw null;
                        }
                    } else {
                        bVar.e(false);
                    }
                }
                bVar = null;
            } else {
                o3.b<Object, LiveData<T>.b> bVar2 = this.f3854b;
                bVar2.getClass();
                o3.b.d dVar = new o3.b.d();
                bVar2.f14956c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b bVar3 = (b) ((Map.Entry) dVar.next()).getValue();
                    if (bVar3.f3861a) {
                        if (bVar3.f()) {
                            int i12 = bVar3.f3862b;
                            int i13 = this.f3856e;
                            if (i12 < i13) {
                                bVar3.f3862b = i13;
                                throw null;
                            }
                        } else {
                            bVar3.e(false);
                        }
                    }
                    if (this.f3858g) {
                        break;
                    }
                }
            }
        } while (this.f3858g);
        this.f3857f = false;
    }

    public abstract void c(T t);
}
