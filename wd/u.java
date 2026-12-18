package wd;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Callable<zb.g<Void>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ de.e f18607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f18608b;

    public u(w wVar, com.google.firebase.crashlytics.internal.settings.a aVar) {
        this.f18608b = wVar;
        this.f18607a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final zb.g<Void> call() {
        return w.a(this.f18608b, this.f18607a);
    }
}
