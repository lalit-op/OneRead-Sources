package wd;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ de.e f18609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f18610b;

    public v(w wVar, com.google.firebase.crashlytics.internal.settings.a aVar) {
        this.f18610b = wVar;
        this.f18609a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w.a(this.f18610b, this.f18609a);
    }
}
