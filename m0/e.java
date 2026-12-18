package m0;

import android.content.Context;
import android.os.Handler;
import androidx.appcompat.app.lf.BaseLoadFileRepo;
import java.util.ArrayList;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public interface e extends d {

    public static final class a {
        public static void a(e eVar, Long l10) {
            long jLongValue;
            try {
                eVar.C().removeCallbacks(eVar.p());
                if (l10 == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j10 = rb.a.f15849z;
                    if (jCurrentTimeMillis <= j10) {
                        jCurrentTimeMillis = 1 + j10;
                    }
                    rb.a.f15849z = jCurrentTimeMillis;
                    jLongValue = 3000 - (jCurrentTimeMillis - eVar.y());
                    if (jLongValue < 300) {
                        jLongValue = 300;
                    }
                } else {
                    jLongValue = l10.longValue();
                }
                eVar.C().postDelayed(eVar.p(), jLongValue);
            } catch (Throwable th2) {
                fd.b.P("lfvidup", th2);
            }
        }

        public static boolean b(e eVar) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            return jCurrentTimeMillis - eVar.y() > 3000;
        }

        public static void c(e eVar) {
            if (!eVar.u()) {
                eVar.t(true);
            } else if (b(eVar)) {
                a(eVar, 1000L);
            } else {
                a(eVar, null);
            }
        }

        public static void d(e listener, Context context) {
            f.f(context, "context");
            BaseLoadFileRepo baseLoadFileRepo = androidx.appcompat.app.lf.a.f1703b.a().f1705a;
            if (baseLoadFileRepo != null) {
                f.f(listener, "listener");
                ArrayList<d> arrayList = baseLoadFileRepo.f1702g;
                if (arrayList.contains(listener)) {
                    return;
                }
                arrayList.add(listener);
            }
        }

        public static void e(e listener, Context context) {
            f.f(context, "context");
            BaseLoadFileRepo baseLoadFileRepo = androidx.appcompat.app.lf.a.f1703b.a().f1705a;
            if (baseLoadFileRepo != null) {
                f.f(listener, "listener");
                baseLoadFileRepo.f1702g.remove(listener);
            }
        }

        public static void f(e eVar, Context context) {
            f.f(context, "context");
            BaseLoadFileRepo baseLoadFileRepo = androidx.appcompat.app.lf.a.f1703b.a().f1705a;
            if (baseLoadFileRepo != null) {
                baseLoadFileRepo.u();
            }
            if (eVar.D()) {
                eVar.t(false);
                if (b(eVar)) {
                    a(eVar, 1000L);
                } else {
                    a(eVar, null);
                }
            }
        }

        public static void g(e eVar) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            eVar.k(jCurrentTimeMillis);
            eVar.g();
        }
    }

    Handler C();

    boolean D();

    void G();

    void g();

    void k(long j10);

    Runnable p();

    void t(boolean z10);

    boolean u();

    long y();
}
