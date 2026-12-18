package i6;

import java.util.concurrent.Executor;
import p8.l;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12378c;
    public final Object d;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f12376a = obj;
        this.f12377b = obj2;
        this.f12378c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ h(Throwable th2, ee.b bVar) {
        this.f12376a = th2.getLocalizedMessage();
        this.f12377b = th2.getClass().getName();
        this.f12378c = bVar.d(th2.getStackTrace());
        Throwable cause = th2.getCause();
        this.d = cause != null ? new h(cause, bVar) : null;
    }

    @Override // dh.a
    public final Object get() {
        return new p8.k((Executor) ((dh.a) this.f12376a).get(), (q8.d) ((dh.a) this.f12377b).get(), (l) ((dh.a) this.f12378c).get(), (r8.a) ((dh.a) this.d).get());
    }
}
