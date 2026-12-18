package a8;

import a8.j.a;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class j<T extends a> extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<T> f191a;

    public interface a {
        void F();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(T t) {
        Context contextK;
        this.f191a = new WeakReference<>(t);
        if (t instanceof Context) {
            new WeakReference((Context) t);
        } else {
            if (!(t instanceof Fragment) || (contextK = ((Fragment) t).K()) == null) {
                return;
            }
            new WeakReference(contextK);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        T t = this.f191a.get();
        if (t != null) {
            try {
                t.F();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
