package ih;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public class a extends hh.a {

    /* JADX INFO: renamed from: ih.a$a, reason: collision with other inner class name */
    public static final class C0134a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Integer f12638a;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null) {
                if (num.intValue() > 0) {
                    num2 = num;
                }
            }
            f12638a = num2;
        }
    }

    @Override // hh.a
    public final void a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        f.f(cause, "cause");
        f.f(exception, "exception");
        Integer num = C0134a.f12638a;
        if (num == null || num.intValue() >= 19) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
