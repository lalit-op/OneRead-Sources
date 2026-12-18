package kotlinx.coroutines.android;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private static volatile Choreographer choreographer;

    static {
        Object objM11constructorimpl;
        try {
            objM11constructorimpl = Result.m11constructorimpl(new d(a(Looper.getMainLooper())));
        } catch (Throwable th2) {
            objM11constructorimpl = Result.m11constructorimpl(rb.a.s(th2));
        }
        if (Result.m16isFailureimpl(objM11constructorimpl)) {
            objM11constructorimpl = null;
        }
    }

    public static final Handler a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }
}
