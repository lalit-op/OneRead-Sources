package wd;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements zb.a<Void, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f18576a;

    public i(Callable callable) {
        this.f18576a = callable;
    }

    @Override // zb.a
    public final Object then(zb.g<Void> gVar) {
        return this.f18576a.call();
    }
}
