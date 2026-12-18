package s6;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.firebase.storage.n;
import com.google.firebase.storage.q;
import com.my.target.a6;
import com.my.target.d2;
import com.my.target.d6;
import com.my.target.instreamads.InstreamAd;
import com.my.target.j2;
import com.my.target.n6;
import com.my.target.nativeads.NativeAd;
import com.my.target.o;
import j8.r;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import ka.l;
import ka.z;
import la.j;
import p8.i;
import p8.k;
import q8.p;
import w8.f;
import wd.i0;
import wd.j0;
import zb.g;
import zb.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements rg.c.a, r8.a.InterfaceC0188a, p.a, h0.e, l.a, y8.a.d, f.a, j.b.a, ud.a, zb.a, q.a, d2.a, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16017b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f16016a = i10;
        this.f16017b = obj;
    }

    @Override // y8.a.d
    public final long a(long j10) {
        y8.p pVar = (y8.p) this.f16017b;
        return z.i((j10 * ((long) pVar.f19005e)) / 1000000, 0L, pVar.f19010j - 1);
    }

    @Override // com.my.target.l.b
    public final void a(o oVar, String str) {
        int i10 = this.f16016a;
        Object obj = this.f16017b;
        switch (i10) {
            case 17:
                ((InstreamAd) obj).handleResult((j2) oVar, str);
                break;
            default:
                ((NativeAd) obj).handleResult((a6) oVar, str);
                break;
        }
    }

    @Override // com.my.target.d2.a
    public final void a(boolean z10) {
        int i10 = this.f16016a;
        Object obj = this.f16017b;
        switch (i10) {
            case 16:
                ((d6) obj).b(z10);
                break;
            default:
                ((n6) obj).a(z10);
                break;
        }
    }

    @Override // q8.p.a
    public final Object apply(Object obj) {
        p pVar = (p) this.f16017b;
        Cursor cursor = (Cursor) obj;
        g8.b bVar = p.f15492f;
        pVar.getClass();
        while (cursor.moveToNext()) {
            pVar.m(cursor.getInt(0), LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    @Override // com.google.firebase.storage.q.a
    public final void b(Object obj, n.a aVar) {
        n<?> nVar = (n) this.f16017b;
        HashMap<Integer, HashSet<Integer>> map = n.f8612j;
        nVar.getClass();
        com.google.firebase.storage.o.f8622c.b(nVar);
        ((zb.b) obj).b();
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        int i10 = this.f16016a;
        Object obj = this.f16017b;
        switch (i10) {
            case 1:
                return Integer.valueOf(((q8.d) obj).d());
            case 2:
                ((i) obj).f15281i.b();
                return null;
            default:
                k kVar = (k) obj;
                Iterator<r> it = kVar.f15291b.n().iterator();
                while (it.hasNext()) {
                    kVar.f15292c.a(it.next(), 1);
                }
                return null;
        }
    }

    public final void d(Display display) {
        long j10;
        j jVar = (j) this.f16017b;
        jVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            jVar.f13872k = refreshRate;
            j10 = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j10 = -9223372036854775807L;
            jVar.f13872k = -9223372036854775807L;
        }
        jVar.f13873l = j10;
    }

    @Override // ud.a
    public final void e(Bundle bundle) {
        ((sd.a) this.f16017b).f16066a.e(bundle);
    }

    public final void f(boolean z10) {
        d dVar = (d) this.f16017b;
        kotlin.jvm.internal.f.f(dVar, fd.b.t("BGgtc1Uw", "IQpDqjpF"));
        dVar.d(z10);
        dVar.e("", z10);
        if (z10) {
            WeakReference<Activity> weakReference = dVar.f16015f;
            Activity activity = weakReference != null ? weakReference.get() : null;
            if (activity != null) {
                r6.a aVarA = r6.a.f15750c.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = rb.a.f15849z;
                if (jCurrentTimeMillis <= j10) {
                    jCurrentTimeMillis = 1 + j10;
                }
                rb.a.f15849z = jCurrentTimeMillis;
                fd.b.t("EW8AdAB4dA==", "Rgl4YaNa");
                aVarA.f15753b = Long.valueOf(jCurrentTimeMillis);
                com.drojian.pdfscanner.baselib.utils.d.g(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(activity), r6.a.d, jCurrentTimeMillis);
            }
        }
        if (dVar.f16014e) {
            return;
        }
        dVar.f16019g = null;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        int i10 = this.f16016a;
        Object obj2 = this.f16017b;
        switch (i10) {
            case 6:
                int i11 = d0.f5956g0;
                ((z0.c) obj).onPlaybackParametersChanged(((x0) obj2).f6915n);
                break;
            case 7:
                ((z0.c) obj).onCues((List) obj2);
                break;
            default:
                ((u8.b) obj).b0();
                break;
        }
    }

    @Override // zb.a
    public final Object then(g gVar) {
        boolean z10;
        int i10 = this.f16016a;
        Object obj = this.f16017b;
        switch (i10) {
            case 13:
                ((i0) obj).getClass();
                if (gVar.o()) {
                    wd.z zVar = (wd.z) gVar.l();
                    a0.b bVar = a0.b.O;
                    bVar.h("Crashlytics report successfully enqueued to DataTransport: " + zVar.c());
                    File fileB = zVar.b();
                    if (fileB.delete()) {
                        bVar.h("Deleted report file: " + fileB.getPath());
                    } else {
                        bVar.x("Crashlytics could not delete report file: " + fileB.getPath(), null);
                    }
                    z10 = true;
                } else {
                    Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", gVar.k());
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                h hVar = (h) obj;
                ExecutorService executorService = j0.f18581a;
                if (gVar.o()) {
                    hVar.d(gVar.l());
                } else if (gVar.k() != null) {
                    hVar.c(gVar.k());
                }
                return null;
        }
    }
}
