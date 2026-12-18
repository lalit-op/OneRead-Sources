package r6;

import android.content.Context;
import com.drojian.pdfscanner.baselib.utils.d;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f15751e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Long f15753b;
    public static final String d = fd.b.t("E2QxcAlfNnM2dA==", "bMsglS8B");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0186a f15750c = new C0186a();

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    public static final class C0186a {
        public final a a() {
            a aVar = a.f15751e;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.f15751e;
                    if (aVar == null) {
                        aVar = new a();
                        a.f15751e = aVar;
                    }
                }
            }
            return aVar;
        }
    }

    public final long a(Context context) {
        f.f(context, fd.b.t("Em8vdDJ4dA==", "BQqAW62w"));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        if (this.f15753b == null) {
            this.f15753b = Long.valueOf(d.f5680b.a(context).c(0L, d));
        }
        Long l10 = this.f15753b;
        f.c(l10);
        return Math.abs(jCurrentTimeMillis - l10.longValue());
    }

    public final boolean b(Context context) {
        f.f(context, fd.b.t("IG8GdFx4dA==", "cmCh9qxI"));
        return a(context) < this.f15752a;
    }
}
