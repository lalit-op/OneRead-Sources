package c7;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5050b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((l) message.obj).b();
            return true;
        }
    }

    public final synchronized void a(l<?> lVar, boolean z10) {
        if (this.f5049a || z10) {
            this.f5050b.obtainMessage(1, lVar).sendToTarget();
        } else {
            this.f5049a = true;
            lVar.b();
            this.f5049a = false;
        }
    }
}
