package androidx.appcompat.widget.wps.wp.control;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.r;
import j2.e;
import m3.f;
import m3.j;
import m3.k;
import z2.c;

/* JADX INFO: loaded from: classes.dex */
public class PrintWord extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2879c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f2880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final APageListView f2881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f2882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f2883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f2884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f2885j;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ APageListItem f2886a;

        public a(APageListItem aPageListItem) {
            this.f2886a = aPageListItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iMin;
            int iMin2;
            z0.a aVar;
            Bitmap bitmapB;
            APageListItem aPageListItem = this.f2886a;
            PrintWord printWord = PrintWord.this;
            try {
                b1.b bVarB = printWord.getControl().b();
                if (bVarB == null || (bitmapB = (aVar = (z0.a) bVarB).b((iMin = Math.min(printWord.getWidth(), aPageListItem.getWidth())), (iMin2 = Math.min(printWord.getHeight(), aPageListItem.getHeight())))) == null) {
                    return;
                }
                if (printWord.getParent() instanceof Word) {
                    ((Word) printWord.getParent()).getHighlight().e(false);
                }
                if (bitmapB.getWidth() == iMin && bitmapB.getHeight() == iMin2) {
                    Canvas canvas = new Canvas(bitmapB);
                    canvas.drawColor(-1);
                    float zoom = printWord.f2881f.getZoom();
                    k kVarI = printWord.f2883h.I(aPageListItem.getPageIndex());
                    if (kVarI != null) {
                        canvas.save();
                        canvas.translate((-kVarI.f12660b) * zoom, (-kVarI.f12661c) * zoom);
                        int left = aPageListItem.getLeft();
                        int top = aPageListItem.getTop();
                        kVarI.J(-(Math.max(left, 0) - left), -(Math.max(top, 0) - top), zoom, canvas);
                        canvas.restore();
                        canvas.translate(-(Math.max(left, 0) - left), -(Math.max(top, 0) - top));
                        printWord.f2880e.c().b().a(canvas, aPageListItem.getPageIndex(), zoom);
                    }
                } else {
                    k kVarI2 = printWord.f2883h.I(aPageListItem.getPageIndex());
                    if (kVarI2 != null) {
                        float fMin = Math.min(bitmapB.getWidth() / iMin, bitmapB.getHeight() / iMin2);
                        float zoom2 = printWord.f2881f.getZoom() * fMin;
                        int left2 = (int) (aPageListItem.getLeft() * fMin);
                        int top2 = (int) (aPageListItem.getTop() * fMin);
                        Canvas canvas2 = new Canvas(bitmapB);
                        canvas2.save();
                        canvas2.drawColor(-1);
                        canvas2.translate((-kVarI2.f12660b) * zoom2, (-kVarI2.f12661c) * zoom2);
                        kVarI2.J(-(Math.max(left2, 0) - left2), -(Math.max(top2, 0) - top2), zoom2, canvas2);
                        canvas2.restore();
                        canvas2.translate(-(Math.max(left2, 0) - left2), -(Math.max(top2, 0) - top2));
                        printWord.f2880e.c().b().a(canvas2, aPageListItem.getPageIndex(), zoom2);
                    }
                }
                if (printWord.getParent() instanceof Word) {
                    ((Word) printWord.getParent()).getHighlight().e(true);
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
            PrintWord printWord = PrintWord.this;
            f fVar = printWord.f2885j;
            if (fVar != null) {
                fVar.f14303s = false;
            }
            printWord.invalidate();
        }
    }

    public PrintWord(Context context) {
        super(context);
        this.f2877a = new Handler(Looper.getMainLooper());
        this.f2878b = new b();
        this.f2879c = -1;
        this.d = -1;
        this.f2884i = new Rect();
    }

    public PrintWord(Context context, g gVar, j jVar) {
        super(context);
        this.f2877a = new Handler(Looper.getMainLooper());
        this.f2878b = new b();
        this.f2879c = -1;
        this.d = -1;
        this.f2884i = new Rect();
        this.f2880e = gVar;
        this.f2883h = jVar;
        this.f2881f = new APageListView(context, this);
        Paint paint = new Paint();
        this.f2882g = paint;
        paint.setAntiAlias(true);
        paint.setTypeface(Typeface.SANS_SERIF);
        paint.setTextSize(24.0f);
    }

    private float getLanFitZoom() {
        return this.f2881f.t;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x017a A[PHI: r12
  0x017a: PHI (r12v6 float) = (r12v4 float), (r12v8 float) binds: [B:87:0x0177, B:67:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // z2.c
    public final boolean a(MotionEvent motionEvent, byte b10) {
        k kVarI;
        i2.g gVarG;
        t1.a aVarD;
        APageListView aPageListView = this.f2881f;
        if (b10 == 3 && motionEvent != null && motionEvent.getAction() == 1) {
            APageListItem currentPageView = aPageListView.getCurrentPageView();
            if (currentPageView != null && (kVarI = this.f2883h.I(currentPageView.getPageIndex())) != null) {
                float zoom = aPageListView.getZoom();
                int x = ((int) ((motionEvent.getX() - currentPageView.getLeft()) / zoom)) + kVarI.f12660b;
                int y7 = (int) ((motionEvent.getY() - currentPageView.getTop()) / zoom);
                int i10 = kVarI.f12661c;
                int i11 = x - kVarI.f12660b;
                int i12 = (y7 + i10) - i10;
                e eVarL = kVarI.f12670m;
                if (eVarL != null && i12 > eVarL.getY()) {
                    while (eVarL != null) {
                        if (i12 >= eVarL.getY()) {
                            if (i12 < eVarL.getHeight() + eVarL.getY()) {
                                break;
                            }
                        }
                        eVarL = eVarL.l();
                    }
                }
                long jC = eVarL != null ? eVarL.C(i11, i12, false) : -1L;
                if (jC >= 0 && (gVarG = kVarI.getDocument().g(jC)) != null) {
                    int iB = ((i2.b) ((i2.a) gVarG).f12266c).b((short) 12, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = -1;
                    }
                    if (iB >= 0 && (aVarD = this.f2880e.c().d().d(iB)) != null) {
                        this.f2880e.h(536870920, aVarD);
                        e eVarV = kVarI.v(jC, 7, false);
                        if (eVarV != null && (eVarV instanceof f)) {
                            f fVar = this.f2885j;
                            Handler handler = this.f2877a;
                            b bVar = this.f2878b;
                            if (fVar != null) {
                                handler.removeCallbacks(bVar);
                                this.f2885j.f14303s = false;
                            }
                            f fVar2 = (f) eVarV;
                            fVar2.f14303s = true;
                            this.f2885j = fVar2;
                            handler.postDelayed(bVar, 400L);
                            invalidate();
                        }
                        return true;
                    }
                }
            }
            ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f2880e.i()).g();
        } else if (b10 == 8) {
            float zoom2 = aPageListView.getZoom();
            float f10 = aPageListView.f(1);
            float f11 = 3.3f;
            if (aPageListView.getWidth() > aPageListView.getHeight()) {
                f10 = getLanFitZoom();
                if (zoom2 >= f10 || Math.abs(zoom2 - f10) <= 0.001d) {
                    float f12 = zoom2 - 3.3f;
                    if (Math.abs(f12) >= 0.001d && f12 <= 0.0f) {
                        float f13 = ((3.3f - f10) / 2.0f) + f10;
                        if (zoom2 < f13) {
                            zoom2 = f13;
                        } else if (zoom2 < 3.3f) {
                            zoom2 = 3.3f;
                        }
                        if (zoom2 <= 3.3f) {
                            f11 = zoom2;
                        }
                        aPageListView.r(f11);
                    }
                }
                aPageListView.r(f10);
            } else {
                if (zoom2 >= f10 || Math.abs(zoom2 - f10) <= 0.001d) {
                    float f14 = zoom2 - 3.3f;
                    if (Math.abs(f14) >= 0.001d && f14 <= 0.0f) {
                        float f15 = ((3.3f - f10) / 2.0f) + f10;
                        if (zoom2 < f15) {
                            zoom2 = f15;
                        } else if (zoom2 < 3.3f) {
                            zoom2 = 3.3f;
                        }
                        if (zoom2 <= 3.3f) {
                            f11 = zoom2;
                        }
                        aPageListView.r(f11);
                    }
                }
                aPageListView.r(f10);
            }
        }
        this.f2880e.i().getClass();
        return false;
    }

    @Override // z2.c
    public final void b(APageListItem aPageListItem) {
        if (getParent() instanceof Word) {
            Word word = (Word) getParent();
            if (word.getFind().f12741c != aPageListItem.getPageIndex()) {
                word.getHighlight().c();
            }
        }
    }

    @Override // z2.c
    public final APageListItem c(int i10) {
        Rect rectK = k(i10);
        return new WPPageListItem(this.f2881f, this.f2880e, rectK.width(), rectK.height());
    }

    @Override // z2.c
    public final void d() {
        this.f2880e.i().getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f2880e.i().getClass();
        StringBuilder sb2 = new StringBuilder();
        APageListView aPageListView = this.f2881f;
        sb2.append(aPageListView.getCurrentPageNumber());
        sb2.append(" / ");
        sb2.append(this.f2883h.H());
        String strValueOf = String.valueOf(sb2.toString());
        Paint paint = this.f2882g;
        int iMeasureText = (int) paint.measureText(strValueOf);
        int iDescent = (int) (paint.descent() - paint.ascent());
        int width = (getWidth() - iMeasureText) / 2;
        int height = (getHeight() - iDescent) - 20;
        ShapeDrawable shapeDrawableF = r.f();
        shapeDrawableF.setBounds(width - 10, height - 10, iMeasureText + width + 10, iDescent + height + 10);
        shapeDrawableF.draw(canvas);
        canvas.drawText(strValueOf, width, (int) (height - paint.ascent()), paint);
        if (this.f2879c == aPageListView.getCurrentPageNumber() && this.d == getPageCount()) {
            return;
        }
        this.f2880e.i().getClass();
        this.f2879c = aPageListView.getCurrentPageNumber();
        this.d = getPageCount();
    }

    @Override // z2.c
    public final boolean e() {
        return true;
    }

    @Override // z2.c
    public final void f() {
        this.f2880e.i().getClass();
    }

    @Override // z2.c
    public final void g(APageListItem aPageListItem, Bitmap bitmap) {
        if (getControl() == null || !(getParent() instanceof Word)) {
            return;
        }
        j3.e eVar = (j3.e) this.f2880e.j();
        if (eVar.f12740b) {
            eVar.f12740b = false;
            k kVarI = this.f2883h.I(aPageListItem.getPageIndex());
            if (kVarI == null) {
                return;
            }
            long jB = ((Word) getParent()).getHighlight().b();
            Rectangle rectangle = new Rectangle();
            APageListView aPageListView = this.f2881f;
            int currentPageNumber = aPageListView.getCurrentPageNumber() - 1;
            if (currentPageNumber >= 0 && currentPageNumber < getPageCount()) {
                this.f2883h.z(jB, rectangle, false);
            }
            int i10 = rectangle.x - kVarI.f12660b;
            rectangle.x = i10;
            int i11 = rectangle.f2535y - kVarI.f12661c;
            rectangle.f2535y = i11;
            if (!aPageListView.k(i10, i11)) {
                aPageListView.q(rectangle.x, rectangle.f2535y);
                return;
            }
        }
        post(new a(aPageListItem));
    }

    public g getControl() {
        return this.f2880e;
    }

    public int getCurrentPageNumber() {
        return this.f2881f.getCurrentPageNumber();
    }

    public k getCurrentPageView() {
        APageListItem currentPageView = this.f2881f.getCurrentPageView();
        if (currentPageView != null) {
            return this.f2883h.I(currentPageView.getPageIndex());
        }
        return null;
    }

    public int getFitSizeState() {
        return this.f2881f.getFitSizeState();
    }

    public float getFitZoom() {
        return this.f2881f.getFitZoom();
    }

    public APageListView getListView() {
        return this.f2881f;
    }

    @Override // z2.c
    public Object getModel() {
        return this.f2883h;
    }

    @Override // z2.c
    public int getPageCount() {
        return Math.max(this.f2883h.H(), 1);
    }

    @Override // z2.c
    public byte getPageListViewMovingPosition() {
        return ((z0.c) this.f2880e.i()).f19628e;
    }

    @Override // z2.c
    public int getSavedPageCount() {
        return this.f2880e.i().getSavedPageCount();
    }

    public float getZoom() {
        return this.f2881f.getZoom();
    }

    @Override // z2.c
    public final void h(float f10) {
        ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.f2880e.i()).i(f10);
    }

    @Override // z2.c
    public final void i() {
        this.f2880e.i().getClass();
    }

    @Override // z2.c
    public final void j() {
        this.f2880e.h(20, null);
    }

    @Override // z2.c
    public final Rect k(int i10) {
        k kVarI = this.f2883h.I(i10);
        if (kVarI != null) {
            this.f2884i.set(0, 0, kVarI.d, kVarI.f12662e);
        } else {
            i2.b bVar = (i2.b) ((i2.a) this.f2883h.getDocument().j()).f12266c;
            int iB = bVar.b((short) 8192, true);
            if (iB == Integer.MIN_VALUE) {
                iB = 1000;
            }
            float f10 = x1.a.f18672h;
            int i11 = (int) (iB * f10);
            int iB2 = bVar.b((short) 8193, true);
            if (iB2 == Integer.MIN_VALUE) {
                iB2 = 1200;
            }
            this.f2884i.set(0, 0, i11, (int) (iB2 * f10));
        }
        return this.f2884i;
    }

    @Override // z2.c
    public final void l() {
        this.f2880e.i().getClass();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        APageListView aPageListView = this.f2881f;
        if (aPageListView != null) {
            aPageListView.setBackgroundColor(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        APageListView aPageListView = this.f2881f;
        if (aPageListView != null) {
            aPageListView.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        APageListView aPageListView = this.f2881f;
        if (aPageListView != null) {
            aPageListView.setBackgroundResource(i10);
        }
    }

    @Override // z2.c
    public void setDrawPictrue(boolean z10) {
        u1.c.f16393c.f16396b = z10;
    }

    public void setFitSize(int i10) {
        this.f2881f.setFitSize(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        g(this.f2881f.getCurrentPageView(), null);
    }
}
