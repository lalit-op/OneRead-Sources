package wd;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.b f18603b;

    public r(com.google.firebase.crashlytics.internal.common.b bVar, String str) {
        this.f18603b = bVar;
        this.f18602a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        com.google.firebase.crashlytics.internal.common.b.a(this.f18603b, this.f18602a);
        return null;
    }
}
