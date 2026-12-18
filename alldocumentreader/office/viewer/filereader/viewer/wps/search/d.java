package alldocumentreader.office.viewer.filereader.viewer.wps.search;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final eh.c f1574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final eh.c f1575c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a.h f1576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a.c f1577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f1582k;

    public d(WPSViewerActivity wPSViewerActivity) {
        kotlin.jvm.internal.f.f(wPSViewerActivity, fd.b.t("B28jdAF4dA==", "sIlyAMuG"));
        this.f1573a = fd.b.t("PWYIaQZlCWUxchtoB2Ebaw==", "uCqWlXA0");
        this.f1574b = kotlin.a.a(new lh.a<ExecutorService>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$searchThread$2
            @Override // lh.a
            public final ExecutorService invoke() {
                return Executors.newSingleThreadExecutor();
            }
        });
        this.f1575c = kotlin.a.a(new lh.a<Handler>() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$mainHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.f1576e = new a.h(this, 10);
        this.f1577f = new a.c(this, 13);
        this.f1580i = 200L;
        this.f1581j = 800L;
        this.f1582k = new AtomicLong(0L);
        wPSViewerActivity.getLifecycle().a(new androidx.lifecycle.e() { // from class: alldocumentreader.office.viewer.filereader.viewer.wps.search.OfficeSearchTask$1$1
            @l(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                d dVar = this.f1549a;
                Log.d(dVar.f1573a, fd.b.t("AGU+dBZveQ==", "JzigRf2j"));
                ((Handler) dVar.f1575c.getValue()).removeCallbacksAndMessages(null);
                dVar.f1578g = true;
            }
        });
    }

    public final void a(a aVar, lh.a aVar2) {
        this.d = true;
        ((Handler) this.f1575c.getValue()).postDelayed(this.f1576e, this.f1580i);
        this.f1579h = false;
        ((ExecutorService) this.f1574b.getValue()).execute(new b(0, this, aVar2, aVar));
    }
}
