package wd;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f18575a;

    public h(q qVar) {
        this.f18575a = qVar;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        this.f18575a.run();
        return null;
    }
}
