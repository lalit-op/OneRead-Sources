package p000if;

import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.jvm.internal.f;
import kotlin.random.XorWowRandom;
import kotlin.text.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final XorWowRandom f12636a = rb.a.e(System.currentTimeMillis());

    public static void a() {
        throw a.a.c(0, "System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static String b(Context context) {
        boolean z10;
        boolean z11 = true;
        try {
            try {
                Field declaredField = context.getPackageManager().getClass().getDeclaredField("mPM");
                f.e(declaredField, "context.packageManager.j…s.getDeclaredField(\"mPM\")");
                declaredField.setAccessible(true);
                z10 = Proxy.isProxyClass(declaredField.get(context.getPackageManager()).getClass());
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            if (z10) {
                return "";
            }
            Context applicationContext = context.getApplicationContext();
            if (f.a(applicationContext.getClass().getSimpleName(), "ProApplication")) {
                Class<?> superclass = applicationContext.getClass();
                do {
                    superclass = superclass.getSuperclass();
                    if (superclass == null || f.a(superclass.getName(), "android.app.Application")) {
                        z11 = false;
                        break;
                    }
                } while (!j.c0(superclass.getName(), "Killer"));
            }
            if (z11) {
                return "";
            }
            String charsString = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toCharsString();
            f.e(charsString, "{\n            @SuppressL…toCharsString()\n        }");
            return charsString;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "";
        }
    }

    public static final void c(Context context) {
        char c4;
        f.f(context, "context");
        try {
            String strSubstring = b(context).substring(1429, 1460);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "2260857dc51918fb3641e5c3f3215ed".getBytes(charset);
            f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                a();
                throw null;
            }
            int i10 = 0;
            int iNextInt = f12636a.nextInt(0, bytes.length / 2);
            while (true) {
                if (i10 > iNextInt) {
                    c4 = 0;
                    break;
                } else {
                    if (bytes[i10] != bytes2[i10]) {
                        c4 = 16;
                        break;
                    }
                    i10++;
                }
            }
            if ((c4 ^ 0) == 0) {
                return;
            }
            a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            a();
            throw null;
        }
    }
}
