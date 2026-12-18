package qe;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import ne.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final long d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f15643e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f15644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15646c;

    public a() {
        if (rb.a.A == null) {
            Pattern pattern = j.f14888c;
            rb.a.A = new rb.a();
        }
        rb.a aVar = rb.a.A;
        if (j.d == null) {
            j.d = new j(aVar);
        }
        this.f15644a = j.d;
    }

    public final synchronized long a(int i10) {
        try {
            if (!(i10 == 429 || (i10 >= 500 && i10 < 600))) {
                return d;
            }
            double dPow = Math.pow(2.0d, this.f15646c);
            this.f15644a.getClass();
            return (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f15643e);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    public final synchronized boolean b() {
        boolean z10;
        if (this.f15646c != 0) {
            this.f15644a.f14889a.getClass();
            if (System.currentTimeMillis() > this.f15645b) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return z10;
    }

    public final synchronized void c() {
        this.f15646c = 0;
    }

    public final synchronized void d(int i10) {
        try {
            if ((i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404) {
                c();
                return;
            }
            this.f15646c++;
            long jA = a(i10);
            this.f15644a.f14889a.getClass();
            this.f15645b = System.currentTimeMillis() + jA;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
