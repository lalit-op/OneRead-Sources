package hh;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.f;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: hh.a$a, reason: collision with other inner class name */
    public static final class C0130a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f12244a;

        /* JADX WARN: Code duplicated, block: B:13:0x0035  */
        static {
            Method method;
            boolean z10;
            Method[] throwableMethods = Throwable.class.getMethods();
            f.e(throwableMethods, "throwableMethods");
            int length = throwableMethods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    break;
                }
                Method method2 = throwableMethods[i10];
                if (f.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    f.e(parameterTypes, "it.parameterTypes");
                    z10 = f.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class);
                }
                if (z10) {
                    method = method2;
                    break;
                }
                i10++;
            }
            f12244a = method;
            int length2 = throwableMethods.length;
            for (int i11 = 0; i11 < length2 && !f.a(throwableMethods[i11].getName(), "getSuppressed"); i11++) {
            }
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        f.f(cause, "cause");
        f.f(exception, "exception");
        Method method = C0130a.f12244a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public Random b() {
        return new nh.b();
    }
}
