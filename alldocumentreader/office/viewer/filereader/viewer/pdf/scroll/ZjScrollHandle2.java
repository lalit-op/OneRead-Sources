package alldocumentreader.office.viewer.filereader.viewer.pdf.scroll;

import a.c;
import a.h;
import alldocumentreader.office.viewer.filereader.viewer.pdf.p;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import h.j;
import lib.zj.pdfeditor.PDFReaderView;
import lib.zj.pdfeditor.ReaderView;
import wh.b;
import wh.d;

/* JADX INFO: loaded from: classes.dex */
public class ZjScrollHandle2 extends FrameLayout implements d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f1420s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PDFReaderView f1422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1423c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f1429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Runnable f1430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f1431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Boolean f1434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1437r;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ZjScrollHandle2 zjScrollHandle2 = ZjScrollHandle2.this;
            if (zjScrollHandle2.f1436q != zjScrollHandle2.getParentHeight()) {
                float f10 = zjScrollHandle2.f1437r;
                if (f10 <= 0.0f || f10 >= 1.0f) {
                    return;
                }
                zjScrollHandle2.f1436q = zjScrollHandle2.getParentHeight();
                zjScrollHandle2.setY(zjScrollHandle2.getParentHeight() * zjScrollHandle2.f1437r);
            }
        }
    }

    public ZjScrollHandle2(Context context) {
        super(context);
        this.f1421a = 0.0f;
        this.d = new RectF();
        this.f1424e = new RectF();
        this.f1425f = 5;
        this.f1426g = 20;
        this.f1427h = false;
        this.f1428i = fd.b.t("MA==", "cWnuYa84");
        this.f1429j = new Handler();
        this.f1430k = new a.d(this, 7);
        this.f1432m = false;
        this.f1433n = 0.0f;
        this.f1435p = false;
        this.f1436q = 0;
        this.f1437r = 0.0f;
    }

    public ZjScrollHandle2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1421a = 0.0f;
        this.d = new RectF();
        this.f1424e = new RectF();
        this.f1425f = 5;
        this.f1426g = 20;
        this.f1427h = false;
        this.f1428i = fd.b.t("MA==", "GnyzaFLI");
        this.f1429j = new Handler();
        this.f1430k = new c(this, 10);
        this.f1432m = false;
        this.f1433n = 0.0f;
        this.f1435p = false;
        this.f1436q = 0;
        this.f1437r = 0.0f;
        d(context, attributeSet, 0);
    }

    public ZjScrollHandle2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1421a = 0.0f;
        this.d = new RectF();
        this.f1424e = new RectF();
        this.f1425f = 5;
        this.f1426g = 20;
        this.f1427h = false;
        this.f1428i = fd.b.t("MA==", "KUcdM4TG");
        this.f1429j = new Handler();
        this.f1430k = new j(this, 6);
        this.f1432m = false;
        this.f1433n = 0.0f;
        this.f1435p = false;
        this.f1436q = 0;
        this.f1437r = 0.0f;
        d(context, attributeSet, i10);
    }

    private int getCurrentPage() {
        PDFReaderView pDFReaderView = this.f1422b;
        if (pDFReaderView != null) {
            return pDFReaderView.getDisplayedViewIndex();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getParentHeight() {
        if (getParent() == null || !(getParent() instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        return (viewGroup.getHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
    }

    private int getParentWidth() {
        if (getParent() == null || !(getParent() instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        return (viewGroup.getWidth() - viewGroup.getPaddingStart()) - viewGroup.getPaddingEnd();
    }

    private void setPosition(float f10) {
        float width;
        int parentWidth;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return;
        }
        this.f1422b.getClass();
        float parentHeight = ReaderView.P ? getParentHeight() : getParentWidth();
        if (f10 < 0.0f) {
            f10 = 0.0f;
        } else if (f10 > parentHeight) {
            f10 = parentHeight;
        }
        this.f1422b.getClass();
        if (ReaderView.P) {
            width = getHeight();
            parentWidth = getParentHeight();
        } else {
            width = getWidth();
            parentWidth = getParentWidth();
        }
        float f11 = (f10 / parentWidth) * width;
        this.f1421a = f11;
        float f12 = f10 - f11;
        this.f1422b.getClass();
        if (ReaderView.P) {
            this.f1437r = f12 / getParentHeight();
            setY(f12);
        }
        invalidate();
    }

    private void setSelfScroll(MotionEvent motionEvent) {
        PDFReaderView pDFReaderView = this.f1422b;
        if (pDFReaderView != null) {
            pDFReaderView.getClass();
            if (ReaderView.P) {
                int height = getHeight();
                setPosition((motionEvent.getRawY() - this.f1423c) + this.f1421a);
                float pageCount = (this.f1421a / height) * this.f1422b.getPageCount();
                this.f1422b.J(pageCount, false);
                if (((int) Math.floor(pageCount)) != getCurrentPage()) {
                    this.f1427h = true;
                }
            }
        }
    }

    @Override // wh.d
    public final void a(int i10) {
        PDFReaderView pDFReaderView;
        float f10;
        int i11;
        if (e() && (pDFReaderView = this.f1422b) != null) {
            int pageCount = pDFReaderView.getPageCount();
            this.f1422b.getClass();
            int parentHeight = ReaderView.P ? getParentHeight() : getParentWidth();
            if (i10 == 0) {
                f10 = 0.0f;
            } else if (i10 > 0 && i10 < (i11 = pageCount - 1)) {
                f10 = (i10 / i11) * parentHeight;
            } else if (i10 != pageCount - 1 && i10 != pageCount) {
                return;
            } else {
                f10 = parentHeight;
            }
            setPosition(f10);
        }
    }

    public final void c() {
        setVisibility(8);
    }

    public final void d(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a0.a.D0, i10, 0);
        try {
            typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i11 = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
        this.f1425f = i11;
        this.f1426g = i11 * 4;
        setVisibility(4);
    }

    public final boolean e() {
        PDFReaderView pDFReaderView = this.f1422b;
        return pDFReaderView != null && pDFReaderView.getPageCount() > 0 && getParentWidth() > 0 && getParentHeight() > 0 && getWidth() > 0 && getHeight() > 0;
    }

    public final void f() {
        Boolean bool;
        if (this.f1422b != null && ReaderView.P) {
            if (e() && (bool = this.f1434o) != null && !bool.booleanValue()) {
                setX(0.0f);
            }
            this.f1422b.getClass();
            this.f1434o = Boolean.valueOf(ReaderView.P);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
            setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height, 8388661));
        }
    }

    public int getPageNumber() {
        try {
            return Integer.parseInt(this.f1428i);
        } catch (Exception unused) {
            return 0;
        }
    }

    public float getVerticalPercent() {
        return this.f1433n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((View) getParent()).getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1435p = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        PDFReaderView pDFReaderView;
        int i14;
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f1435p || (pDFReaderView = this.f1422b) == null) {
            return;
        }
        this.f1435p = false;
        pDFReaderView.getClass();
        if (!ReaderView.P || (i14 = i13 - i11) == 0) {
            return;
        }
        setPosition((this.f1421a / i14) * getParentHeight());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        float x;
        b bVar;
        if (!e() || motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        RectF rectF = this.d;
        RectF rectF2 = this.f1424e;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action != 6) {
                                return super.onTouchEvent(motionEvent);
                            }
                        }
                        this.f1422b.getClass();
                        if (ReaderView.P) {
                            rawX = motionEvent.getRawY();
                            x = getY();
                        } else {
                            rawX = motionEvent.getRawX();
                            x = getX();
                        }
                        this.f1423c = rawX - x;
                        rectF.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
                        int i10 = this.f1425f;
                        rectF.inset(-i10, -i10);
                        rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
                        int i11 = this.f1426g;
                        rectF2.inset(-i11, -i11);
                        bVar = this.f1431l;
                        if (bVar != null) {
                            bVar.getClass();
                        }
                    }
                }
            }
            PDFReaderView pDFReaderView = this.f1422b;
            if (pDFReaderView != null) {
                pDFReaderView.getClass();
                if (((int) Math.floor((this.f1421a / (ReaderView.P ? getHeight() : getWidth())) * this.f1422b.getPageCount())) != getCurrentPage()) {
                    setSelfScroll(motionEvent);
                }
            }
            if (rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                performClick();
            }
            b bVar2 = this.f1431l;
            if (bVar2 != null) {
                ((p) bVar2).V();
            }
            return true;
        }
        this.f1422b.getClass();
        if (ReaderView.P) {
            rawX = motionEvent.getRawY();
            x = getY();
        } else {
            rawX = motionEvent.getRawX();
            x = getX();
        }
        this.f1423c = rawX - x;
        rectF.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
        int i12 = this.f1425f;
        rectF.inset(-i12, -i12);
        rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
        int i13 = this.f1426g;
        rectF2.inset(-i13, -i13);
        bVar = this.f1431l;
        if (bVar != null) {
            bVar.getClass();
        }
        if (rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
            return true;
        }
        this.f1427h = false;
        setSelfScroll(motionEvent);
        if ((!rectF2.contains(motionEvent.getRawX(), motionEvent.getRawY()) || this.f1427h) && this.f1431l != null) {
            rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
            int i14 = this.f1426g;
            rectF2.inset(-i14, -i14);
            ((p) this.f1431l).W();
        }
        return true;
    }

    public void setForceHide(boolean z10) {
        this.f1432m = z10;
    }

    public void setIsFullScreen(boolean z10) {
    }

    public void setMayNavigateToOtherPage(boolean z10) {
    }

    public void setOnTouchListener(b bVar) {
        this.f1431l = bVar;
    }

    public void setPageNum(int i10) {
        try {
            this.f1428i = String.valueOf(i10);
        } catch (Exception e4) {
            this.f1428i = fd.b.t("MA==", "h7qlDqCG");
            fd.b.P(fd.b.t("ImpqYz5vB2x4YSRkP2URcz90J2EXZXh1bQ==", "wEx9Lkds"), e4);
        }
    }

    @Override // wh.d
    public void setScroll(float f10) {
        this.f1433n = f10;
        if (e()) {
            PDFReaderView pDFReaderView = this.f1422b;
            if (pDFReaderView != null) {
                pDFReaderView.getClass();
                setPosition((ReaderView.P ? getParentHeight() : getParentWidth()) * f10);
                return;
            }
            return;
        }
        PDFReaderView pDFReaderView2 = this.f1422b;
        if (pDFReaderView2 != null) {
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pDFReaderView2.getClass();
            this.f1421a = f10 * (ReaderView.P ? getMeasuredHeight() : getMeasuredWidth());
        }
    }

    @Override // wh.d
    public void setupLayout(PDFReaderView pDFReaderView) {
        this.f1422b = pDFReaderView;
        post(new h(this, 7));
    }
}
