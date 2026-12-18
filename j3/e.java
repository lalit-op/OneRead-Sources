package j3;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.wp.control.Word;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.j;
import m3.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12741c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i2.g f12743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Word f12744g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f12739a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f12746i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rectangle f12745h = new Rectangle();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12747a;

        public a(String str) {
            this.f12747a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            long jB = eVar.f12744g.getHighlight().b();
            this.f12747a.getClass();
            e.e(eVar, jB);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            Word word = eVar.f12744g;
            if (word == null || word.getHighlight() == null) {
                return;
            }
            long jB = eVar.f12744g.getHighlight().b();
            eVar.f12742e.getClass();
            e.e(eVar, jB);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            Word word = eVar.f12744g;
            if (word == null || word.getHighlight() == null) {
                return;
            }
            long jB = eVar.f12744g.getHighlight().b();
            eVar.f12742e.getClass();
            e.e(eVar, jB);
        }
    }

    public e(Word word) {
        this.f12744g = word;
        new Rectangle();
    }

    public static void e(e eVar, long j10) {
        Rectangle rectangle = eVar.f12745h;
        Word word = eVar.f12744g;
        if (word != null) {
            try {
                if (word.getCurrentRootType() == 2 && word.getPrintWord() != null && word.getPrintWord().getListView() != null) {
                    j jVar = word.f2906p;
                    boolean z10 = true;
                    if (jVar != null) {
                        j2.e eVarD = jVar.t.d(j10);
                        while (eVarD != null && eVarD.getType() != 4) {
                            eVarD = eVarD.h();
                        }
                        if (eVarD != null) {
                            int i10 = ((k) eVarD).f14326q - 1;
                            eVar.f12741c = i10;
                            if (i10 != word.getCurrentPageNumber() - 1) {
                                word.d(eVar.f12741c, -1);
                                eVar.f12740b = true;
                            } else {
                                rectangle.setBounds(0, 0, 0, 0);
                                word.b(j10, rectangle);
                                rectangle.x -= eVarD.getX();
                                rectangle.f2535y -= eVarD.getY();
                                if (!word.getPrintWord().getListView().k(rectangle.x, rectangle.f2535y)) {
                                    word.getPrintWord().getListView().q(rectangle.x, rectangle.f2535y);
                                }
                            }
                            z10 = false;
                        }
                    }
                    if (z10) {
                        word.getPrintWord().getListView().postInvalidate();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        if (word.getControl() != null) {
            word.getControl().h(20, null);
        }
        if (word.getCurrentRootType() != 2) {
            word.getControl().h(536870922, null);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void a() {
        Word word = this.f12744g;
        try {
            this.f12742e = null;
            word.getHighlight().c();
            if (word.getPrintWord() == null || word.getPrintWord().getListView() == null) {
                return;
            }
            word.getPrintWord().getListView().postInvalidate();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void b() {
        this.f12746i.set(true);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[Catch: all -> 0x013d, TryCatch #0 {all -> 0x013d, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0025, B:12:0x002b, B:13:0x0039, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0062, B:24:0x006a, B:28:0x0077, B:47:0x00e2, B:32:0x0092, B:36:0x009a, B:38:0x00a7, B:40:0x00b5, B:42:0x00bd, B:46:0x00ca, B:50:0x00f2, B:51:0x0103, B:53:0x0119, B:55:0x0123, B:56:0x012a, B:57:0x0134), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009a A[Catch: all -> 0x013d, TryCatch #0 {all -> 0x013d, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0025, B:12:0x002b, B:13:0x0039, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0062, B:24:0x006a, B:28:0x0077, B:47:0x00e2, B:32:0x0092, B:36:0x009a, B:38:0x00a7, B:40:0x00b5, B:42:0x00bd, B:46:0x00ca, B:50:0x00f2, B:51:0x0103, B:53:0x0119, B:55:0x0123, B:56:0x012a, B:57:0x0134), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[Catch: all -> 0x013d, TryCatch #0 {all -> 0x013d, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0025, B:12:0x002b, B:13:0x0039, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0062, B:24:0x006a, B:28:0x0077, B:47:0x00e2, B:32:0x0092, B:36:0x009a, B:38:0x00a7, B:40:0x00b5, B:42:0x00bd, B:46:0x00ca, B:50:0x00f2, B:51:0x0103, B:53:0x0119, B:55:0x0123, B:56:0x012a, B:57:0x0134), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5 A[Catch: all -> 0x013d, TryCatch #0 {all -> 0x013d, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0025, B:12:0x002b, B:13:0x0039, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0062, B:24:0x006a, B:28:0x0077, B:47:0x00e2, B:32:0x0092, B:36:0x009a, B:38:0x00a7, B:40:0x00b5, B:42:0x00bd, B:46:0x00ca, B:50:0x00f2, B:51:0x0103, B:53:0x0119, B:55:0x0123, B:56:0x012a, B:57:0x0134), top: B:62:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2 A[Catch: all -> 0x013d, LOOP:0: B:13:0x0039->B:50:0x00f2, LOOP_END, TryCatch #0 {all -> 0x013d, blocks: (B:6:0x0013, B:8:0x001b, B:10:0x0025, B:12:0x002b, B:13:0x0039, B:15:0x003d, B:18:0x0044, B:20:0x0053, B:22:0x0062, B:24:0x006a, B:28:0x0077, B:47:0x00e2, B:32:0x0092, B:36:0x009a, B:38:0x00a7, B:40:0x00b5, B:42:0x00bd, B:46:0x00ca, B:50:0x00f2, B:51:0x0103, B:53:0x0119, B:55:0x0123, B:56:0x012a, B:57:0x0134), top: B:62:0x0013 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00ee -> B:49:0x00ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean c(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.e.c(java.lang.String):boolean");
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean d() {
        Word word;
        if (this.f12742e == null || (word = this.f12744g) == null || word.getHighlight() == null) {
            return false;
        }
        boolean zJ = word.getHighlight().j();
        this.f12739a.post(new b());
        return zJ;
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean f() {
        Word word;
        if (this.f12742e == null || (word = this.f12744g) == null || word.getHighlight() == null) {
            return false;
        }
        boolean next = word.getHighlight().next();
        this.f12739a.post(new c());
        return next;
    }
}
