package i5;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f12370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f12371b;

    @SuppressLint({"NewApi"})
    public static boolean a() {
        try {
            if (f12371b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f12371b == null) {
                f12370a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f12371b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f12371b.invoke(null, Long.valueOf(f12370a))).booleanValue();
        } catch (Exception e4) {
            if (!(e4 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e4);
                return false;
            }
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
