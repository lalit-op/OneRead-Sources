package r6;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.internal.f;
import s6.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f15755h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile c f15756i;

    public static final class a {
        public final c a() {
            c cVar = c.f15756i;
            if (cVar == null) {
                synchronized (this) {
                    cVar = c.f15756i;
                    if (cVar == null) {
                        cVar = new c();
                        c.f15756i = cVar;
                    }
                }
            }
            return cVar;
        }
    }

    @Override // s6.a
    public final String b() {
        return fd.b.t("JWQBbwNfHnBcYT5oEnUmbA==", "gfRJ6lZ3");
    }

    public final boolean i(Context context) {
        rg.c cVar;
        f.f(context, fd.b.t("B28jdAF4dA==", "8htO8DvR"));
        if (!this.f16011a || r6.a.f15750c.a().b(context)) {
            return false;
        }
        pg.b bVar = this.f16019g;
        return (bVar == null || (cVar = bVar.f15367e) == null) ? false : cVar.e();
    }

    public final void j(Activity activity) {
        f.f(activity, fd.b.t("BWM5aRJpOXk=", "6O64VCLD"));
        h(activity);
    }
}
