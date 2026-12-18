package wc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f18527b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18528a = new Object();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            d dVar = d.this;
            b bVar = (b) message.obj;
            synchronized (dVar.f18528a) {
                try {
                    if (bVar == null) {
                        bVar.getClass();
                        throw null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    public static class b {
    }

    public d() {
        new Handler(Looper.getMainLooper(), new a());
    }

    public final void a() {
        synchronized (this.f18528a) {
        }
    }
}
