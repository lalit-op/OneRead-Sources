package androidx.appcompat.widget.wps.pg.control;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import c2.d;
import i2.e;
import i2.i;
import i2.k;
import j2.h;
import java.util.ArrayList;
import m3.f;
import w1.l;
import w1.m;
import w1.n;
import z2.c;

/* JADX INFO: loaded from: classes.dex */
public class PGPrintMode extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f2717c;
    public final APageListView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f2718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2.c f2719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f2720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f2721h;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2722a;

        public a(APageListItem aPageListItem) {
            this.f2722a = aPageListItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b1.b bVarB;
            int iMin;
            int iMin2;
            z0.a aVar;
            Bitmap bitmapB;
            APageListItem aPageListItem = this.f2722a;
            PGPrintMode pGPrintMode = PGPrintMode.this;
            try {
                c2.f fVarB = pGPrintMode.f2718e.b(aPageListItem.getPageIndex());
                if (fVarB == null || (bVarB = pGPrintMode.getControl().b()) == null || (bitmapB = (aVar = (z0.a) bVarB).b((iMin = Math.min(pGPrintMode.getWidth(), aPageListItem.getWidth())), (iMin2 = Math.min(pGPrintMode.getHeight(), aPageListItem.getHeight())))) == null) {
                    return;
                }
                if (bitmapB.getWidth() == iMin && bitmapB.getHeight() == iMin2) {
                    Canvas canvas = new Canvas(bitmapB);
                    canvas.drawColor(-1);
                    float zoom = pGPrintMode.d.getZoom();
                    int left = aPageListItem.getLeft();
                    int top = aPageListItem.getTop();
                    canvas.translate(-(Math.max(left, 0) - left), -(Math.max(top, 0) - top));
                    e2.a.g().d(canvas, pGPrintMode.f2718e, pGPrintMode.f2719f, fVarB, zoom);
                    pGPrintMode.f2717c.c().b().a(canvas, aPageListItem.getPageIndex(), zoom);
                } else {
                    float fMin = Math.min(bitmapB.getWidth() / iMin, bitmapB.getHeight() / iMin2);
                    float zoom2 = pGPrintMode.d.getZoom() * fMin;
                    int left2 = (int) (aPageListItem.getLeft() * fMin);
                    int top2 = (int) (aPageListItem.getTop() * fMin);
                    Canvas canvas2 = new Canvas(bitmapB);
                    canvas2.drawColor(-1);
                    canvas2.translate(-(Math.max(left2, 0) - left2), -(Math.max(top2, 0) - top2));
                    e2.a.g().d(canvas2, pGPrintMode.f2718e, pGPrintMode.f2719f, fVarB, zoom2);
                    pGPrintMode.f2717c.c().b().a(canvas2, aPageListItem.getPageIndex(), zoom2);
                }
                aVar.a(bitmapB);
            } catch (Exception unused) {
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PGPrintMode pGPrintMode = PGPrintMode.this;
            f fVar = pGPrintMode.f2721h;
            if (fVar != null) {
                fVar.f14303s = false;
            }
            APageListItem currentPageView = pGPrintMode.d.getCurrentPageView();
            if (currentPageView != null) {
                currentPageView.invalidate();
            }
        }
    }

    public PGPrintMode(WPSViewerActivity wPSViewerActivity, g gVar, d dVar, b2.c cVar) {
        super(wPSViewerActivity);
        this.f2715a = new Handler(Looper.getMainLooper());
        this.f2716b = new b();
        this.f2720g = new Rect();
        this.f2717c = gVar;
        this.f2718e = dVar;
        this.f2719f = cVar;
        this.d = new APageListView(wPSViewerActivity, this);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.SANS_SERIF);
        paint.setTextSize(24.0f);
    }

    public PGPrintMode(Context context) {
        super(context);
        this.f2715a = new Handler(Looper.getMainLooper());
        this.f2716b = new b();
        this.f2720g = new Rect();
    }

    private float getLanFitZoom() {
        return this.d.t;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x010f  */
    @Override // z2.c
    public final boolean a(MotionEvent motionEvent, byte b10) {
        float f10;
        StringBuilder sb2;
        StringBuilder sb3;
        String string;
        w1.g gVar;
        n nVar;
        h hVar;
        i iVar;
        int iB;
        c2.f fVar;
        boolean z10;
        float f11 = 0.0f;
        g gVar2 = this.f2717c;
        APageListView aPageListView = this.d;
        if (aPageListView != null && b10 == 3 && motionEvent != null && motionEvent.getAction() == 1) {
            APageListItem currentPageView = aPageListView.getCurrentPageView();
            if (currentPageView != null) {
                float zoom = aPageListView.getZoom();
                int x = (int) ((motionEvent.getX() - currentPageView.getLeft()) / zoom);
                int y7 = (int) ((motionEvent.getY() - currentPageView.getTop()) / zoom);
                c2.f fVarB = this.f2718e.b(currentPageView.getPageIndex());
                if (fVarB == null) {
                    gVar = null;
                    break;
                }
                int size = fVarB.f4851e.size() - 1;
                loop0: while (true) {
                    if (size < 0) {
                        gVar = null;
                        break;
                    }
                    gVar = (w1.g) fVarB.f4851e.get(size);
                    Rectangle bounds = gVar.getBounds();
                    if (gVar.getType() != 6) {
                        fVar = fVarB;
                        if (bounds.contains(x, y7) && gVar.getType() == 1) {
                            break;
                        }
                        size--;
                        fVarB = fVar;
                        f11 = 0.0f;
                    } else {
                        m mVar = (m) gVar;
                        int length = mVar.f17428k.length;
                        int i10 = 0;
                        while (i10 < length) {
                            l[] lVarArr = mVar.f17428k;
                            l lVar = i10 >= lVarArr.length ? null : lVarArr[i10];
                            if (lVar != null) {
                                androidx.appcompat.widget.wps.java.awt.a aVar = lVar.f17426f;
                                float f12 = x;
                                float f13 = y7;
                                float f14 = aVar.f2538c;
                                float f15 = aVar.d;
                                if (f14 < f11 || f15 < f11) {
                                    z10 = false;
                                } else {
                                    float f16 = aVar.f2536a;
                                    if (f12 >= f16) {
                                        float f17 = aVar.f2537b;
                                        if (f13 < f17) {
                                            z10 = false;
                                        } else {
                                            float f18 = f14 + f16;
                                            float f19 = f15 + f17;
                                            if ((f18 < f16 || f18 > f12) && (f19 < f17 || f19 > f13)) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                        }
                                    } else {
                                        z10 = false;
                                    }
                                }
                                if (z10) {
                                    gVar = lVar.f17425e;
                                    break loop0;
                                }
                            }
                            i10++;
                            fVarB = fVarB;
                            f11 = 0.0f;
                        }
                        fVar = fVarB;
                        size--;
                        fVarB = fVar;
                        f11 = 0.0f;
                    }
                }
                if (gVar != null && gVar.getType() == 1 && (hVar = (nVar = (n) gVar).f17439m) != null) {
                    long jC = hVar.C(x - gVar.getBounds().x, y7 - gVar.getBounds().f2535y, false);
                    if (jC >= 0) {
                        k kVar = nVar.f17438l;
                        if (kVar == null || kVar.d == null) {
                            iVar = null;
                        } else {
                            i2.g gVarB = kVar.b(jC);
                            if (gVarB instanceof i) {
                                iVar = (i) gVarB;
                            } else {
                                iVar = null;
                            }
                        }
                        if (iVar != null) {
                            i2.g gVarC = iVar.d != null ? iVar.c(jC) : null;
                            if (gVarC != null) {
                                e eVar = ((i2.a) gVarC).f12266c;
                                if (eVar == null || (iB = ((i2.b) eVar).b((short) 12, true)) == Integer.MIN_VALUE) {
                                    iB = -1;
                                }
                                if (iB >= 0) {
                                    t1.a aVarD = (gVar2.c() == null || gVar2.c().d() == null) ? null : gVar2.c().d().d(iB);
                                    if (aVarD != null) {
                                        gVar2.h(536870920, aVarD);
                                        j2.e eVarV = hVar.v(jC, 7, false);
                                        if (eVarV == null || !(eVarV instanceof f)) {
                                            return true;
                                        }
                                        f fVar2 = this.f2721h;
                                        Handler handler = this.f2715a;
                                        b bVar = this.f2716b;
                                        if (fVar2 != null) {
                                            handler.removeCallbacks(bVar);
                                            this.f2721h.f14303s = false;
                                        }
                                        f fVar3 = (f) eVarV;
                                        fVar3.f14303s = true;
                                        this.f2721h = fVar3;
                                        handler.postDelayed(bVar, 400L);
                                        currentPageView.invalidate();
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) gVar2.i()).g();
        } else if (aPageListView != null && b10 == 8) {
            float zoom2 = aPageListView.getZoom();
            float f20 = aPageListView.f(1);
            Log.e("zoomscan", "***************" + zoom2 + "--" + f20);
            float f21 = 2.0f;
            if (aPageListView.getWidth() > aPageListView.getHeight()) {
                float f22 = zoom2 - 3.0f;
                if (Math.abs(f22) < 0.001d) {
                    aPageListView.r(getLanFitZoom());
                    sb3 = new StringBuilder("***************横屏--1--");
                    sb3.append(zoom2);
                    sb3.append("--");
                    sb3.append(f20);
                    string = sb3.toString();
                    Log.e("zoomscan", string);
                } else if (f22 > 0.0f) {
                    aPageListView.r(getLanFitZoom());
                } else {
                    if (zoom2 >= 2.0f) {
                        f21 = zoom2 < 3.0f ? 3.0f : zoom2;
                    }
                    f10 = f21 <= 3.0f ? f21 : 3.0f;
                    aPageListView.r(f10);
                    sb2 = new StringBuilder("***************横屏--2--");
                    sb2.append(zoom2);
                    sb2.append("--");
                    sb2.append(f20);
                    sb2.append("---");
                    sb2.append(f10);
                    string = sb2.toString();
                    Log.e("zoomscan", string);
                }
            } else {
                if (zoom2 >= f20 || Math.abs(zoom2 - f20) <= 0.001d) {
                    float f23 = zoom2 - 2.9f;
                    if (Math.abs(f23) < 0.001d) {
                        aPageListView.r(f20);
                        sb3 = new StringBuilder("***************竖屏--2--");
                    } else if (f23 > 0.0f) {
                        aPageListView.r(f20);
                    } else {
                        float f24 = ((2.9f - f20) / 2.0f) + f20;
                        if (zoom2 >= f24) {
                            f24 = zoom2 < 2.9f ? 2.9f : zoom2;
                        }
                        f10 = f24 <= 2.9f ? f24 : 2.9f;
                        aPageListView.r(f10);
                        sb2 = new StringBuilder("***************竖屏--3--");
                        sb2.append(zoom2);
                        sb2.append("--");
                        sb2.append(f20);
                        sb2.append("---");
                        sb2.append(f10);
                        string = sb2.toString();
                        Log.e("zoomscan", string);
                    }
                } else {
                    aPageListView.r(f20);
                    sb3 = new StringBuilder("***************竖屏--1--");
                }
                sb3.append(zoom2);
                sb3.append("--");
                sb3.append(f20);
                string = sb3.toString();
                Log.e("zoomscan", string);
            }
        }
        if (gVar2 == null || gVar2.i() == null) {
            return false;
        }
        gVar2.i().getClass();
        return false;
    }

    @Override // z2.c
    public final void b(APageListItem aPageListItem) {
    }

    @Override // z2.c
    public final APageListItem c(int i10) {
        Rect rectK = k(i10);
        return new PGPageListItem(this.d, this.f2717c, this.f2719f, rectK.width(), rectK.height());
    }

    @Override // z2.c
    public final void d() {
        this.f2717c.i().getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // z2.c
    public final boolean e() {
        return true;
    }

    @Override // z2.c
    public final void f() {
        this.f2717c.i().getClass();
    }

    @Override // z2.c
    public final void g(APageListItem aPageListItem, Bitmap bitmap) {
        if (getControl() == null || !(getParent() instanceof Presentation)) {
            return;
        }
        post(new a(aPageListItem));
    }

    public g getControl() {
        return this.f2717c;
    }

    public c2.f getCurrentPGSlide() {
        APageListItem currentPageView = this.d.getCurrentPageView();
        return this.f2718e.b(currentPageView != null ? currentPageView.getPageIndex() : 0);
    }

    public int getCurrentPageNumber() {
        return this.d.getCurrentPageNumber();
    }

    public int getFitSizeState() {
        return this.d.getFitSizeState();
    }

    public float getFitZoom() {
        return this.d.getFitZoom();
    }

    public APageListView getListView() {
        return this.d;
    }

    @Override // z2.c
    public Object getModel() {
        return this.f2718e;
    }

    @Override // z2.c
    public int getPageCount() {
        ArrayList arrayList = this.f2718e.f4840b;
        return Math.max(arrayList != null ? arrayList.size() : 0, 1);
    }

    @Override // z2.c
    public byte getPageListViewMovingPosition() {
        g gVar = this.f2717c;
        if (gVar.i() == null) {
            return (byte) 1;
        }
        return ((z0.c) gVar.i()).f19628e;
    }

    @Override // z2.c
    public int getSavedPageCount() {
        return this.f2717c.i().getSavedPageCount();
    }

    public APageListView getView() {
        return this.d;
    }

    public float getZoom() {
        return this.d.getZoom();
    }

    @Override // z2.c
    public final void h(float f10) {
        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f2717c.i()).i(f10);
    }

    @Override // z2.c
    public final void i() {
        this.f2717c.i().getClass();
    }

    @Override // z2.c
    public final void j() {
        this.f2717c.h(20, null);
    }

    @Override // z2.c
    public final Rect k(int i10) {
        Dimension dimension = this.f2718e.f4841c;
        Rect rect = this.f2720g;
        if (dimension == null) {
            rect.set(0, 0, getWidth(), getHeight());
        } else {
            rect.set(0, 0, dimension.width, dimension.height);
        }
        return rect;
    }

    @Override // z2.c
    public final void l() {
        this.f2717c.i().getClass();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // z2.c
    public void setDrawPictrue(boolean z10) {
        u1.c.f16393c.f16396b = z10;
    }

    public void setFitSize(int i10) {
        this.d.setFitSize(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        g(this.d.getCurrentPageView(), null);
    }

    public void setVisible(boolean z10) {
        this.d.setVisibility(z10 ? 0 : 8);
    }
}
