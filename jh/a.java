package jh;

import kotlin.random.Random;
import nh.b;

/* JADX INFO: loaded from: classes2.dex */
public class a extends ih.a {

    /* JADX INFO: renamed from: jh.a$a, reason: collision with other inner class name */
    public static final class C0142a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Integer f13181a;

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
            f13181a = num2;
        }
    }

    @Override // hh.a
    public final Random b() {
        Integer num = C0142a.f13181a;
        return num == null || num.intValue() >= 24 ? new oh.a() : new b();
    }
}
