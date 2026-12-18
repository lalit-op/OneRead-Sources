package kotlinx.coroutines.android;

import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.f f13541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f13542b;

    public c(g gVar, d dVar) {
        this.f13541a = gVar;
        this.f13542b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13541a.c(this.f13542b, eh.d.f10775a);
    }
}
