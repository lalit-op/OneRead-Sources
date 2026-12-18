package p0;

import java.util.HashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Long> f15133a = new HashMap<>();

    public static void a(String fileName) {
        f.f(fileName, "fileName");
        HashMap<String, Long> map = f15133a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        map.put(fileName, Long.valueOf(jCurrentTimeMillis + 8000));
    }
}
