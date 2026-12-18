package ka;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @Pure
    public static String a(String str, Throwable th2) {
        boolean z10;
        String strReplace;
        if (th2 == null) {
            strReplace = null;
        } else {
            Throwable cause = th2;
            while (true) {
                if (cause == null) {
                    z10 = false;
                    break;
                }
                if (cause instanceof UnknownHostException) {
                    z10 = true;
                    break;
                }
                cause = cause.getCause();
            }
            strReplace = z10 ? "UnknownHostException (no network)" : Log.getStackTraceString(th2).trim().replace("\t", "    ");
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace2 = strReplace.replace("\n", "\n  ");
        StringBuilder sb2 = new StringBuilder(a.j.f(strReplace2, strValueOf.length() + 4));
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace2);
        sb2.append('\n');
        return sb2.toString();
    }

    @Pure
    public static void b(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    @Pure
    public static void c(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    @Pure
    public static void d(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Pure
    public static void e(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    @EnsuresNonNull({"#1"})
    @Pure
    public static void f(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    @Pure
    public static void g(String str, String str2, Throwable th2) {
        Log.e(str, a(str2, th2));
    }

    @Pure
    public static void h(String str, Exception exc) {
        Log.i("BundleUtil", a(str, exc));
    }

    @Pure
    public static void i(String str, String str2, Exception exc) {
        Log.w(str, a(str2, exc));
    }
}
