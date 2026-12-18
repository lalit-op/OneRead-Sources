package hf;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.fragment.app.e;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.f;
import kotlin.random.XorWowRandom;
import kotlin.text.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final XorWowRandom f12242a = rb.a.e(System.currentTimeMillis());

    public static void a() {
        throw a.a.c(0, "System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static String b(e eVar) {
        boolean z10;
        boolean z11 = true;
        try {
            try {
                Field declaredField = eVar.getPackageManager().getClass().getDeclaredField("mPM");
                f.e(declaredField, "context.packageManager.j…s.getDeclaredField(\"mPM\")");
                declaredField.setAccessible(true);
                z10 = Proxy.isProxyClass(declaredField.get(eVar.getPackageManager()).getClass());
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            if (z10) {
                return "";
            }
            Context applicationContext = eVar.getApplicationContext();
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
            String charsString = eVar.getPackageManager().getPackageInfo(eVar.getPackageName(), 64).signatures[0].toCharsString();
            f.e(charsString, "{\n            @SuppressL…toCharsString()\n        }");
            return charsString;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "";
        }
    }
}
