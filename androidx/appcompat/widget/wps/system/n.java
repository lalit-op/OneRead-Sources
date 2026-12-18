package androidx.appcompat.widget.wps.system;

import android.app.ProgressDialog;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f2836a;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Message f2837a;

        public a(Message message) {
            this.f2837a = message;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            try {
                nVar.f2836a.f2848f.getClass();
                nVar.f2836a.getClass();
                p.G(nVar.f2836a, this.f2837a.obj);
            } catch (Exception e4) {
                nVar.f2836a.f2855m.c().a(true, e4);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Message f2839a;

        public b(Message message) {
            this.f2839a = message;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = n.this;
            p pVar = nVar.f2836a;
            ProgressDialog progressDialog = pVar.f2852j;
            if (progressDialog != null) {
                progressDialog.dismiss();
                pVar.f2852j = null;
            }
            n nVar2 = pVar.f2853k;
            if (nVar2 != null) {
                nVar2.removeCallbacksAndMessages(null);
            }
            Message message = this.f2839a;
            if (message.obj instanceof Throwable) {
                nVar.f2836a.f2855m.c().a(true, (Throwable) message.obj);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = n.this.f2836a;
            ProgressDialog progressDialog = pVar.f2852j;
            if (progressDialog != null) {
                progressDialog.dismiss();
                pVar.f2852j = null;
            }
            n nVar = pVar.f2853k;
            if (nVar != null) {
                nVar.removeCallbacksAndMessages(null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Looper looper) {
        super(looper);
        this.f2836a = pVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Runnable aVar;
        p pVar = this.f2836a;
        if (pVar.f2845b) {
            return;
        }
        int i10 = message.what;
        if (i10 == 0) {
            aVar = new a(message);
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    pVar.f2848f.getClass();
                    pVar.getClass();
                    return;
                } else if (i10 == 3) {
                    post(new c());
                    return;
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    pVar.f2850h = (k) message.obj;
                    return;
                }
            }
            aVar = new b(message);
        }
        post(aVar);
    }
}
