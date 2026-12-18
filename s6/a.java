package s6;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16013c;
    public final ArrayList<u6.a> d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<Activity> f16015f;

    public final void a(u6.a aVar) {
        f.f(aVar, fd.b.t("HmkddABuP3I=", "Wp0vbmR7"));
        ArrayList<u6.a> arrayList = this.d;
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    public abstract String b();

    public final boolean c(Context context) {
        f.f(context, fd.b.t("JW8hdDF4dA==", "cCFOTHUl"));
        if (this.f16013c == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        long jAbs = Math.abs(jCurrentTimeMillis - this.f16013c);
        r6.a.f15750c.a();
        fd.b.t("UW8mdBN4dA==", "tV2HvX33");
        return jAbs > 1800000;
    }

    public final void d(boolean z10) {
        Iterator<u6.a> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().e(z10);
        }
    }

    public final void e(String str, boolean z10) {
        f.f(str, fd.b.t("H3Nn", "6puu2awQ"));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append(fd.b.t("dGErICZoWHdVZCA=", "u1TOU7TM"));
        sb2.append(z10);
        sb2.append('!');
        if (str.length() > 0) {
            str = fd.b.t("TmM7dStlSCA=", "HtnZXr2i").concat(str);
        }
        sb2.append(str);
        a0.a.v(sb2.toString());
    }

    public final void f(u6.b bVar) {
        f.f(bVar, fd.b.t("CGk+dAFuKHI=", "fw6YIoAA"));
        this.d.remove(bVar);
    }
}
