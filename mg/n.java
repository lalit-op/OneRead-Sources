package mg;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f14608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f14609c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            q qVar = nVar.f14609c;
            Context context = nVar.f14607a;
            synchronized (qVar.f15883a) {
                if (!qVar.f14632s) {
                    qVar.f14631r = true;
                    rg.a.InterfaceC0190a interfaceC0190a = qVar.f14618e;
                    if (interfaceC0190a != null) {
                        ((pg.b.a) interfaceC0190a).d(context, new c2.e("AdmobOpenAd:onAppOpenAdFailedToLoad:timeout", 1));
                    }
                    fd.b.C().getClass();
                    fd.b.O("AdmobOpenAd:onAppOpenAdFailedToLoad:timeout");
                }
            }
        }
    }

    public n(q qVar, Context context, Activity activity) {
        this.f14609c = qVar;
        this.f14607a = context;
        this.f14608b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(tg.e.b(10, this.f14607a, this.f14609c.f14626m, "open_ad_timeout") * 1000);
            Activity activity = this.f14608b;
            if (activity != null) {
                activity.runOnUiThread(new a());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
