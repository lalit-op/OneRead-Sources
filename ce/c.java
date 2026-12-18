package ce;

import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.r;
import com.google.android.datatransport.Priority;
import g8.d;
import j8.i;
import j8.j;
import j8.l;
import j8.t;
import j8.v;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import wd.z;
import yd.b0;
import zb.h;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f5112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f5113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5114c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f5116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f5117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d<b0> f5118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f5119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f5121k;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z f5122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h<z> f5123b;

        public a(z zVar, h hVar) {
            this.f5122a = zVar;
            this.f5123b = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            z zVar = this.f5122a;
            cVar.b(zVar, this.f5123b);
            ((AtomicInteger) cVar.f5119i.f2474b).set(0);
            double dMin = Math.min(3600000.0d, Math.pow(cVar.f5113b, cVar.a()) * (60000.0d / cVar.f5112a));
            String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + zVar.c();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            try {
                Thread.sleep((long) dMin);
            } catch (InterruptedException unused) {
            }
        }
    }

    public c(t tVar, de.b bVar, r rVar) {
        double d = bVar.d;
        long j10 = ((long) bVar.f10397f) * 1000;
        this.f5112a = d;
        this.f5113b = bVar.f10396e;
        this.f5114c = j10;
        this.f5118h = tVar;
        this.f5119i = rVar;
        this.d = SystemClock.elapsedRealtime();
        int i10 = (int) d;
        this.f5115e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f5116f = arrayBlockingQueue;
        this.f5117g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f5120j = 0;
        this.f5121k = 0L;
    }

    public final int a() {
        if (this.f5121k == 0) {
            this.f5121k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f5121k) / this.f5114c);
        int iMin = this.f5116f.size() == this.f5115e ? Math.min(100, this.f5120j + iCurrentTimeMillis) : Math.max(0, this.f5120j - iCurrentTimeMillis);
        if (this.f5120j != iMin) {
            this.f5120j = iMin;
            this.f5121k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(z zVar, h<z> hVar) {
        String str = "Sending report through Google DataTransport: " + zVar.c();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        boolean z10 = SystemClock.elapsedRealtime() - this.d < 2000;
        g8.a aVar = new g8.a(zVar.a(), Priority.HIGHEST);
        b bVar = new b(this, hVar, z10, zVar);
        t tVar = (t) this.f5118h;
        j8.r rVar = tVar.f12974a;
        if (rVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        String str2 = tVar.f12975b;
        if (str2 == null) {
            throw new NullPointerException("Null transportName");
        }
        a5.c cVar = tVar.d;
        if (cVar == null) {
            throw new NullPointerException("Null transformer");
        }
        g8.b bVar2 = tVar.f12976c;
        if (bVar2 == null) {
            throw new NullPointerException("Null encoding");
        }
        i iVar = new i(rVar, str2, aVar, cVar, bVar2);
        v vVar = (v) tVar.f12977e;
        vVar.getClass();
        g8.c<?> cVar2 = iVar.f12952c;
        j jVarE = iVar.f12950a.e(cVar2.c());
        j8.h.a aVar2 = new j8.h.a();
        aVar2.f12949f = new HashMap();
        aVar2.d = Long.valueOf(vVar.f12979a.a());
        aVar2.f12948e = Long.valueOf(vVar.f12980b.a());
        aVar2.d(iVar.f12951b);
        aVar2.c(new l(iVar.f12953e, (byte[]) iVar.d.apply(cVar2.b())));
        aVar2.f12946b = cVar2.a();
        vVar.f12981c.a(aVar2.b(), jVarE, bVar);
    }
}
