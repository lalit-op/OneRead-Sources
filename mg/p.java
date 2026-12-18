package mg;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f14614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rg.c.a f14615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f14616c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            q qVar = pVar.f14616c;
            rg.c.a aVar = pVar.f14615b;
            synchronized (qVar.f15883a) {
                if (!qVar.f14633u) {
                    qVar.t = true;
                    if (aVar != null) {
                        ((s6.b) aVar).f(false);
                    }
                    fd.b.C().getClass();
                    fd.b.O("AdmobOpenAd:onAdFailedToShowFullScreenContent:timeout");
                }
            }
        }
    }

    public p(q qVar, Activity activity, s6.b bVar) {
        this.f14616c = qVar;
        this.f14614a = activity;
        this.f14615b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(2000L);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        this.f14614a.runOnUiThread(new a());
    }
}
