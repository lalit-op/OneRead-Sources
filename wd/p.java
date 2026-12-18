package wd;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.b f18598c;

    public p(com.google.firebase.crashlytics.internal.common.b bVar, long j10, String str) {
        this.f18598c = bVar;
        this.f18596a = j10;
        this.f18597b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        com.google.firebase.crashlytics.internal.common.b bVar = this.f18598c;
        com.google.firebase.crashlytics.internal.common.c cVar = bVar.f8424m;
        if (cVar != null && cVar.f8432e.get()) {
            return null;
        }
        bVar.f8420i.f18778b.e(this.f18596a, this.f18597b);
        return null;
    }
}
