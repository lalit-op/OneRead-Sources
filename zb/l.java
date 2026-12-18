package zb;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public final class l<T> implements e, d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f19914a = new CountDownLatch(1);

    @Override // zb.b
    public final void b() {
        this.f19914a.countDown();
    }

    @Override // zb.d
    public final void onFailure(Exception exc) {
        this.f19914a.countDown();
    }

    @Override // zb.e
    public final void onSuccess(T t) {
        this.f19914a.countDown();
    }
}
