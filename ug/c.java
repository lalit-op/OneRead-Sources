package ug;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f16781a;

    public c(b bVar) {
        this.f16781a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f16781a;
        if (bVar.isShowing()) {
            bVar.dismiss();
        }
    }
}
