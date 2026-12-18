package androidx.appcompat.widget.wps.ss.control;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Message;
import android.widget.LinearLayout;
import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.i;
import androidx.appcompat.widget.wps.system.q;
import k2.d;
import n2.b;
import n2.e;
import w2.f;
import y2.c;

/* JADX INFO: loaded from: classes.dex */
public class Spreadsheet extends LinearLayout implements i, p2.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExcelView f2736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2738c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f2743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f2744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w2.g f2745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f2746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k2.c f2747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CalloutView f2748n;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Spreadsheet.this.f2743i.h(536870922, null);
        }
    }

    public Spreadsheet(WPSViewerActivity wPSViewerActivity, String str, e eVar, g gVar, ExcelView excelView) {
        super(wPSViewerActivity);
        this.f2739e = -1;
        this.f2736a = excelView;
        this.f2742h = str;
        setBackgroundColor(z0.c.f19624f ? -16777216 : -1);
        this.f2744j = eVar;
        this.f2743i = gVar;
        d dVar = new d(this, gVar);
        this.f2746l = dVar;
        this.f2747m = new k2.c((Object) this);
        setOnTouchListener(dVar);
        setLongClickable(true);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void a() {
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void b() {
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean c(String str) {
        n2.a aVar;
        w2.g gVar = this.f2745k;
        if (gVar.f17488r == null) {
            gVar.f17488r = new t2.c();
        }
        t2.c cVar = gVar.f17488r;
        n2.d dVar = gVar.f17472a;
        cVar.getClass();
        if (str == null || dVar == null) {
            aVar = null;
        } else {
            cVar.f16159a = dVar;
            cVar.f16160b = str;
            if (str.length() > 0) {
                int i10 = dVar.d;
                while (true) {
                    if (i10 <= dVar.f14677c) {
                        b bVarH = dVar.h(i10);
                        if (bVarH != null) {
                            int i11 = i10 == dVar.d ? dVar.f14678e : bVarH.f14667b;
                            while (true) {
                                if (i11 <= bVarH.f14668c) {
                                    n2.a aVarE = bVarH.e(i11, true);
                                    cVar.f16161c = aVarE;
                                    if (aVarE != null) {
                                        u2.a aVar2 = u2.a.f16410b;
                                        e eVar = dVar.f14675a;
                                        aVar2.getClass();
                                        String strF = u2.a.f(eVar, aVarE);
                                        if (strF == null || !strF.contains(str)) {
                                        }
                                    }
                                    i11++;
                                } else {
                                    continue;
                                }
                            }
                        }
                        i10++;
                    } else {
                        int i12 = dVar.f14676b;
                        while (true) {
                            if (i12 <= dVar.d) {
                                b bVarH2 = dVar.h(i12);
                                if (bVarH2 != null) {
                                    int i13 = bVarH2.f14667b;
                                    while (true) {
                                        if (i13 <= bVarH2.f14668c) {
                                            n2.a aVarE2 = bVarH2.e(i13, true);
                                            cVar.f16161c = aVarE2;
                                            if (aVarE2 != null) {
                                                u2.a aVar3 = u2.a.f16410b;
                                                e eVar2 = dVar.f14675a;
                                                aVar3.getClass();
                                                String strF2 = u2.a.f(eVar2, aVarE2);
                                                if (strF2 == null || !strF2.contains(str)) {
                                                }
                                            }
                                            i13++;
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                i12++;
                            } else {
                                aVar = null;
                            }
                        }
                    }
                    aVar = (n2.a) cVar.f16161c;
                }
            } else {
                aVar = null;
            }
        }
        if (aVar == null) {
            return false;
        }
        gVar.i(aVar);
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f2746l.c();
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean d() {
        n2.a aVarE;
        w2.g gVar = this.f2745k;
        t2.c cVar = gVar.f17488r;
        if (cVar != null) {
            n2.a aVar = (n2.a) cVar.f16161c;
            if (aVar == null || ((String) cVar.f16160b) == null || ((n2.d) cVar.f16159a) == null) {
                aVarE = null;
                break;
            }
            int i10 = aVar.f14662c;
            loop0: while (true) {
                n2.d dVar = (n2.d) cVar.f16159a;
                if (i10 < dVar.f14676b) {
                    aVarE = null;
                    break;
                }
                b bVarH = dVar.h(i10);
                if (bVarH != null) {
                    n2.a aVar2 = (n2.a) cVar.f16161c;
                    for (int i11 = i10 == aVar2.f14662c ? aVar2.d - 1 : bVarH.f14668c; i11 >= 0; i11--) {
                        aVarE = bVarH.e(i11, true);
                        if (aVarE != null) {
                            u2.a aVar3 = u2.a.f16410b;
                            e eVar = ((n2.d) cVar.f16159a).f14675a;
                            aVar3.getClass();
                            String strF = u2.a.f(eVar, aVarE);
                            if (strF != null && strF.contains((String) cVar.f16160b)) {
                                cVar.f16161c = aVarE;
                                break loop0;
                            }
                        }
                    }
                }
                i10--;
            }
            if (aVarE != null) {
                gVar.i(aVarE);
                return true;
            }
        }
        return false;
    }

    @Override // y2.c
    public final void e() {
        this.f2743i.h(536870922, null);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean f() {
        n2.a aVarE;
        w2.g gVar = this.f2745k;
        t2.c cVar = gVar.f17488r;
        if (cVar != null) {
            n2.a aVar = (n2.a) cVar.f16161c;
            if (aVar == null || ((String) cVar.f16160b) == null || ((n2.d) cVar.f16159a) == null) {
                aVarE = null;
                break;
            }
            int i10 = aVar.f14662c;
            loop0: while (true) {
                n2.d dVar = (n2.d) cVar.f16159a;
                if (i10 > dVar.f14677c) {
                    aVarE = null;
                    break;
                }
                b bVarH = dVar.h(i10);
                if (bVarH != null) {
                    n2.a aVar2 = (n2.a) cVar.f16161c;
                    for (int i11 = i10 == aVar2.f14662c ? aVar2.d + 1 : bVarH.f14667b; i11 <= bVarH.f14668c; i11++) {
                        aVarE = bVarH.e(i11, true);
                        if (aVarE != null) {
                            u2.a aVar3 = u2.a.f16410b;
                            e eVar = ((n2.d) cVar.f16159a).f14675a;
                            aVar3.getClass();
                            String strF = u2.a.f(eVar, aVarE);
                            if (strF != null && strF.contains((String) cVar.f16160b)) {
                                cVar.f16161c = aVarE;
                                break loop0;
                            }
                        }
                    }
                }
                i10++;
            }
            if (aVarE != null) {
                gVar.i(aVarE);
                return true;
            }
        }
        return false;
    }

    public final void g() {
        if (this.f2748n == null) {
            CalloutView calloutView = new CalloutView(getContext(), this.f2743i, this);
            this.f2748n = calloutView;
            calloutView.setIndex(this.f2740f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = 50;
            layoutParams.topMargin = 30;
            addView(this.f2748n, layoutParams);
        }
    }

    public String getActiveCellContent() {
        n2.a aVar = this.f2745k.f17472a.f14687n;
        if (aVar == null) {
            return "";
        }
        u2.a aVar2 = u2.a.f16410b;
        e eVar = this.f2744j;
        aVar2.getClass();
        return u2.a.f(eVar, aVar);
    }

    public t1.a getActiveCellHyperlink() {
        Object obj;
        n2.a aVar = this.f2745k.f17472a.f14687n;
        if (aVar == null) {
            return null;
        }
        Object obj2 = aVar.f14665g.f15381b.get((short) 3);
        if ((obj2 != null ? (t1.a) obj2 : null) == null || (obj = aVar.f14665g.f15381b.get((short) 3)) == null) {
            return null;
        }
        return (t1.a) obj;
    }

    public int getBottomBarHeight() {
        return this.f2736a.getBottomBarHeight();
    }

    public CalloutView getCalloutView() {
        g();
        return this.f2748n;
    }

    public g getControl() {
        return this.f2743i;
    }

    public int getCurrentSheetNumber() {
        return this.f2740f + 1;
    }

    public g2.d getEditor() {
        return this.f2747m;
    }

    public x2.b getEventManage() {
        return this.f2746l;
    }

    public String getFileName() {
        return this.f2742h;
    }

    public float getFitZoom() {
        return 1.0f;
    }

    public int getPageIndex() {
        return -1;
    }

    public int getSheetCount() {
        return this.f2744j.f14698c.size();
    }

    public w2.g getSheetView() {
        return this.f2745k;
    }

    public e getWorkbook() {
        return this.f2744j;
    }

    public float getZoom() {
        if (this.f2745k == null) {
            this.f2745k = new w2.g(this, this.f2744j.k(0));
        }
        return this.f2745k.f17475e;
    }

    public final void h(int i10) {
        if (this.f2740f == i10 || i10 >= getSheetCount()) {
            return;
        }
        n2.d dVarK = this.f2744j.k(i10);
        this.f2740f = i10;
        this.f2741g = dVarK.f14686m;
        this.f2743i.h(20, null);
        CalloutView calloutView = this.f2748n;
        if (calloutView != null) {
            calloutView.setIndex(this.f2740f);
        }
        i(dVarK);
    }

    public final void i(n2.d dVar) {
        try {
            this.f2746l.e();
            this.f2743i.i().getClass();
            this.f2743i.h(1073741824, this.f2742h + " : " + dVar.f14686m);
            x1.b.f18682h = dVar.f14684k == 0 ? Boolean.FALSE : Boolean.TRUE;
            w2.g gVar = this.f2745k;
            synchronized (gVar) {
                gVar.f17472a.m();
                gVar.f17472a = dVar;
                gVar.j();
                gVar.k();
                gVar.d.post(new f(gVar));
            }
            postInvalidate();
            if (dVar.j() != 2) {
                dVar.f14694v = this;
                this.f2743i.h(26, Boolean.TRUE);
                this.f2743i.h(536870921, null);
            } else {
                this.f2743i.h(26, Boolean.FALSE);
            }
            q qVar = this.f2744j.f14696a;
            if (qVar != null) {
                Message message = new Message();
                message.what = 0;
                message.obj = Integer.valueOf(this.f2740f);
                qVar.handleMessage(message);
            }
        } catch (Exception e4) {
            this.f2743i.c().c().a(false, e4);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2737b = true;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            try {
                this.f2745k.d(canvas);
                if (!this.f2743i.f()) {
                    this.f2743i.b();
                } else if (this.f2740f < this.f2744j.f14698c.size() - 1) {
                    while (this.f2745k.f17472a.j() != 2) {
                        try {
                            Thread.sleep(50L);
                        } catch (Exception unused) {
                        }
                    }
                    h(this.f2740f + 1);
                } else {
                    this.f2743i.h(22, Boolean.TRUE);
                }
                if (this.f2745k.f17472a.j() != 2) {
                    invalidate();
                }
                if (this.f2739e != this.f2740f) {
                    this.f2743i.i().getClass();
                    this.f2739e = this.f2740f;
                }
            } catch (Exception e4) {
                this.f2743i.c().c().a(false, e4);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f2737b) {
            this.f2737b = false;
            post(new a());
        }
    }

    public void setZoom(float f10) {
        if (this.f2745k == null) {
            this.f2745k = new w2.g(this, this.f2744j.k(0));
        }
        w2.g gVar = this.f2745k;
        synchronized (gVar) {
            gVar.n(f10, false);
            gVar.k();
        }
    }
}
