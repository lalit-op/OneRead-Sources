package alldocumentreader.office.viewer.filereader.viewer.pdf.scroll;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.view.GuideLayout;
import alldocumentreader.office.viewer.filereader.viewer.pdf.p;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Locale;
import l4.e;
import lib.zj.pdfeditor.PDFReaderView;
import lib.zj.pdfeditor.ReaderView;
import wh.b;
import wh.d;

/* JADX INFO: loaded from: classes.dex */
public class ZjScrollHandle extends FrameLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PDFReaderView f1399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1400c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f1406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f1407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f1408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap<Integer, Integer> f1409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Context f1412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public GuideLayout f1415s;
    public float t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1416u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f1417v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1418w;
    public boolean x;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZjScrollHandle.this.setVisibility(8);
        }
    }

    public ZjScrollHandle(Context context) {
        super(context);
        this.f1398a = 0.0f;
        this.d = new RectF();
        this.f1401e = new RectF();
        this.f1402f = 5;
        this.f1403g = 20;
        this.f1404h = false;
        this.f1405i = fd.b.t("MA==", "n9DxtV13");
        this.f1406j = new Handler();
        this.f1407k = new a();
        this.f1409m = new HashMap<>();
        this.f1413q = false;
        this.f1414r = false;
        this.f1415s = null;
        this.t = 0.0f;
        this.f1418w = 0;
        this.x = false;
    }

    public ZjScrollHandle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1398a = 0.0f;
        this.d = new RectF();
        this.f1401e = new RectF();
        this.f1402f = 5;
        this.f1403g = 20;
        this.f1404h = false;
        this.f1405i = fd.b.t("MA==", "QYtkb1DQ");
        this.f1406j = new Handler();
        this.f1407k = new a();
        this.f1409m = new HashMap<>();
        this.f1413q = false;
        this.f1414r = false;
        this.f1415s = null;
        this.t = 0.0f;
        this.f1418w = 0;
        this.x = false;
        c(context, attributeSet, 0);
    }

    public ZjScrollHandle(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1398a = 0.0f;
        this.d = new RectF();
        this.f1401e = new RectF();
        this.f1402f = 5;
        this.f1403g = 20;
        this.f1404h = false;
        this.f1405i = fd.b.t("MA==", "YXR651hO");
        this.f1406j = new Handler();
        this.f1407k = new a();
        this.f1409m = new HashMap<>();
        this.f1413q = false;
        this.f1414r = false;
        this.f1415s = null;
        this.t = 0.0f;
        this.f1418w = 0;
        this.x = false;
        c(context, attributeSet, i10);
    }

    private int getCurrentPage() {
        PDFReaderView pDFReaderView = this.f1399b;
        if (pDFReaderView != null) {
            return pDFReaderView.getDisplayedViewIndex();
        }
        return 0;
    }

    private int getParentHeight() {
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
        float fB = b(f10);
        this.f1399b.getClass();
        if (ReaderView.P) {
            width = getHeight();
            parentWidth = getParentHeight();
        } else {
            width = getWidth();
            parentWidth = getParentWidth();
        }
        float f11 = (fB / parentWidth) * width;
        this.f1398a = f11;
        float f12 = fB - f11;
        this.f1399b.getClass();
        if (ReaderView.P) {
            setY(f12);
        } else {
            setX(f12);
        }
        invalidate();
        boolean z10 = this.f1413q;
        g();
        if (z10) {
            this.f1406j.postDelayed(this.f1407k, 2000L);
        }
    }

    private void setSelfScroll(MotionEvent motionEvent) {
        int parentWidth;
        int width;
        float rawX;
        PDFReaderView pDFReaderView = this.f1399b;
        if (pDFReaderView != null) {
            pDFReaderView.getClass();
            if (ReaderView.P) {
                parentWidth = getParentHeight();
                width = getHeight();
                rawX = motionEvent.getRawY();
            } else {
                parentWidth = getParentWidth();
                width = getWidth();
                rawX = motionEvent.getRawX();
            }
            float f10 = rawX - this.f1400c;
            this.f1399b.getClass();
            if (!(!ReaderView.f14131b0)) {
                setPosition(f10 + this.f1398a);
                float pageCount = (this.f1398a / width) * this.f1399b.getPageCount();
                this.f1399b.J(pageCount, false);
                if (((int) Math.floor(pageCount)) != getCurrentPage()) {
                    this.f1404h = true;
                    return;
                }
                return;
            }
            int pageCount2 = this.f1399b.getPageCount();
            float f11 = parentWidth;
            float f12 = pageCount2;
            float fB = (b(f10 + this.f1398a) / f11) * f12;
            int iFloor = (int) Math.floor(fB);
            int currentPage = getCurrentPage();
            if (iFloor < 0 || iFloor > pageCount2 || iFloor == currentPage) {
                return;
            }
            if (iFloor != 0 || fB - 0.0f >= 0.2f) {
                int i10 = pageCount2 - 1;
                if ((iFloor != i10 || f12 - fB >= 0.2f) && iFloor != pageCount2) {
                    if (iFloor <= 0 || iFloor >= i10) {
                        return;
                    }
                    float f13 = iFloor;
                    float f14 = fB - f13;
                    if (f14 <= 0.4f || f14 >= 0.6f) {
                        return;
                    }
                    setPosition((f13 / i10) * f11);
                    this.f1399b.J(f13, false);
                    return;
                }
                setPosition(f11);
            } else {
                setPosition(0.0f);
            }
            this.f1399b.J(iFloor, false);
        }
    }

    @Override // wh.d
    public final void a(int i10) {
        float f10;
        int i11;
        if (d() && this.f1399b != null) {
            setVisibility(this.f1418w);
            int pageCount = this.f1399b.getPageCount();
            this.f1399b.getClass();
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

    public final float b(float f10) {
        this.f1399b.getClass();
        float parentHeight = ReaderView.P ? getParentHeight() : getParentWidth();
        if (f10 < 0.0f) {
            return 0.0f;
        }
        return f10 > parentHeight ? parentHeight : f10;
    }

    public final void c(Context context, AttributeSet attributeSet, int i10) {
        this.f1412p = context;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a0.a.D0, i10, 0);
        try {
            this.f1410n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.f1411o = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i11 = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
        this.f1402f = i11;
        this.f1403g = i11 * 4;
        setVisibility(4);
    }

    public final boolean d() {
        PDFReaderView pDFReaderView = this.f1399b;
        return pDFReaderView != null && pDFReaderView.getPageCount() > 0 && getParentWidth() > 0 && getParentHeight() > 0 && getWidth() > 0 && getHeight() > 0;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        PDFReaderView pDFReaderView = this.f1399b;
        if (pDFReaderView != null) {
            pDFReaderView.getClass();
            if (!ReaderView.P) {
                setVisibility(8);
                canvas.save();
                canvas.translate((getMeasuredHeight() - getMeasuredWidth()) / (-2.0f), (getMeasuredWidth() + getMeasuredHeight()) / 2.0f);
                canvas.rotate(-90.0f);
                boolean zDrawChild = super.drawChild(canvas, view, j10);
                canvas.restore();
                return zDrawChild;
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    public final void e() {
        if (getChildAt(0) instanceof TextView) {
            Integer numValueOf = Integer.valueOf(this.f1405i.length());
            HashMap<Integer, Integer> map = this.f1409m;
            if (map.get(numValueOf) == null) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < this.f1405i.length(); i10++) {
                    sb2.append(fd.b.t("MA==", "x1UJ5PFH"));
                }
                map.put(Integer.valueOf(this.f1405i.length()), Integer.valueOf((int) ((TextView) getChildAt(0)).getPaint().measureText(sb2.toString())));
            }
        }
    }

    public final void f() {
        Drawable drawableB;
        int i10;
        Boolean bool;
        int i11;
        Boolean bool2;
        PDFReaderView pDFReaderView;
        if (this.f1399b == null) {
            return;
        }
        boolean z10 = (!(this.f1412p instanceof Activity) || this.f1405i.equals(fd.b.t("MA==", "WlUtyIf3")) || this.f1414r || (pDFReaderView = this.f1399b) == null || (ReaderView.P && this.f1416u) || pDFReaderView.getPageCount() == 1 || !this.f1399b.r()) ? false : true;
        GuideLayout guideLayout = this.f1415s;
        if (guideLayout != null) {
            if (!z10 && guideLayout.f1095m) {
                guideLayout.b();
            }
        } else if (z10) {
            super.setVisibility(0);
            Activity activity = (Activity) this.f1412p;
            this.f1399b.getClass();
            boolean z11 = ReaderView.O;
            this.f1415s = a0.a.F(activity, this, null);
        }
        this.f1399b.getClass();
        if (ReaderView.P) {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? getContext().getResources().getConfiguration().getLocales().get(0) : getContext().getResources().getConfiguration().locale;
            int i12 = e.f13735a;
            boolean z12 = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
            Context context = getContext();
            if (z12) {
                Object obj = androidx.core.content.a.f3557a;
                i11 = R.drawable.default_scroll_handle_left;
            } else {
                Object obj2 = androidx.core.content.a.f3557a;
                i11 = R.drawable.default_scroll_handle_right;
            }
            drawableB = androidx.core.content.a.c.b(context, i11);
            if (d() && (bool2 = this.f1417v) != null && !bool2.booleanValue()) {
                setX(0.0f);
            }
            i10 = 8388661;
        } else {
            Context context2 = getContext();
            Object obj3 = androidx.core.content.a.f3557a;
            drawableB = androidx.core.content.a.c.b(context2, R.drawable.bg_pdf_preview_page_num);
            if (d() && (bool = this.f1417v) != null && bool.booleanValue()) {
                setY(0.0f);
            }
            i10 = 80;
        }
        this.f1399b.getClass();
        this.f1417v = Boolean.valueOf(ReaderView.P);
        setBackground(drawableB);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height, i10));
    }

    public final void g() {
        this.f1406j.removeCallbacks(this.f1407k);
        if (this.f1414r) {
            return;
        }
        setVisibility(0);
    }

    public int getPageNumber() {
        try {
            return Integer.parseInt(this.f1405i);
        } catch (Exception unused) {
            return 0;
        }
    }

    public float getVerticalPercent() {
        return this.t;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.x = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        PDFReaderView pDFReaderView;
        float f10;
        int parentWidth;
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.x || (pDFReaderView = this.f1399b) == null) {
            return;
        }
        this.x = false;
        pDFReaderView.getClass();
        if (ReaderView.P) {
            int i14 = i13 - i11;
            if (i14 == 0) {
                return;
            }
            f10 = this.f1398a / i14;
            parentWidth = getParentHeight();
        } else {
            int i15 = i12 - i10;
            if (i15 == 0) {
                return;
            }
            f10 = this.f1398a / i15;
            parentWidth = getParentWidth();
        }
        setPosition(f10 * parentWidth);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iIntValue;
        int minimumWidth;
        View childAt = getChildAt(0);
        if (!(childAt instanceof TextView) || this.f1399b == null) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            return;
        }
        e();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER), Integer.MIN_VALUE);
        childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        Integer num = this.f1409m.get(Integer.valueOf(this.f1405i.length()));
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : childAt.getMeasuredWidth());
        this.f1399b.getClass();
        if (ReaderView.P) {
            if (this.f1405i.length() > 3) {
                minimumWidth = numValueOf.intValue() + this.f1411o;
            } else {
                minimumWidth = getMinimumWidth();
            }
            iIntValue = childAt.getMeasuredHeight() + this.f1410n;
        } else {
            int measuredHeight = this.f1410n + childAt.getMeasuredHeight();
            iIntValue = this.f1405i.length() > 3 ? this.f1411o + numValueOf.intValue() : getMinimumWidth();
            minimumWidth = measuredHeight;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(minimumWidth), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(iIntValue), 1073741824));
        this.f1399b.getClass();
        if (ReaderView.P) {
            return;
        }
        childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float rawX;
        float x;
        b bVar;
        if (!d() || motionEvent == null) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        RectF rectF = this.d;
        RectF rectF2 = this.f1401e;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action != 6) {
                                return super.onTouchEvent(motionEvent);
                            }
                        }
                        this.f1399b.getClass();
                        if (ReaderView.P) {
                            rawX = motionEvent.getRawY();
                            x = getY();
                        } else {
                            rawX = motionEvent.getRawX();
                            x = getX();
                        }
                        this.f1400c = rawX - x;
                        rectF.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
                        int i10 = this.f1402f;
                        rectF.inset(-i10, -i10);
                        rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
                        int i11 = this.f1403g;
                        rectF2.inset(-i11, -i11);
                        bVar = this.f1408l;
                        if (bVar != null) {
                            bVar.getClass();
                        }
                    }
                }
            }
            PDFReaderView pDFReaderView = this.f1399b;
            if (pDFReaderView != null) {
                pDFReaderView.getClass();
                if (((int) Math.floor((this.f1398a / (ReaderView.P ? getHeight() : getWidth())) * this.f1399b.getPageCount())) != getCurrentPage()) {
                    setSelfScroll(motionEvent);
                }
            }
            if (rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                performClick();
            }
            b bVar2 = this.f1408l;
            if (bVar2 != null) {
                ((p) bVar2).V();
            }
            return true;
        }
        this.f1399b.getClass();
        if (ReaderView.P) {
            rawX = motionEvent.getRawY();
            x = getY();
        } else {
            rawX = motionEvent.getRawX();
            x = getX();
        }
        this.f1400c = rawX - x;
        rectF.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
        int i12 = this.f1402f;
        rectF.inset(-i12, -i12);
        rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
        int i13 = this.f1403g;
        rectF2.inset(-i13, -i13);
        bVar = this.f1408l;
        if (bVar != null) {
            bVar.getClass();
        }
        if (rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
            return true;
        }
        this.f1404h = false;
        setSelfScroll(motionEvent);
        if ((!rectF2.contains(motionEvent.getRawX(), motionEvent.getRawY()) || this.f1404h) && this.f1408l != null) {
            rectF2.set(motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getRawX(), motionEvent.getRawY());
            int i14 = this.f1403g;
            rectF2.inset(-i14, -i14);
            ((p) this.f1408l).W();
        }
        return true;
    }

    public void setForceHide(boolean z10) {
        this.f1414r = z10;
    }

    public void setIsFullScreen(boolean z10) {
        this.f1413q = z10;
    }

    public void setMayNavigateToOtherPage(boolean z10) {
        this.f1416u = z10;
    }

    public void setOnTouchListener(b bVar) {
        this.f1408l = bVar;
    }

    public void setPageNum(int i10) {
        try {
            this.f1405i = String.valueOf(i10);
        } catch (Exception e4) {
            this.f1405i = fd.b.t("MA==", "iHHBClxT");
            fd.b.P(fd.b.t("G2olYyRvL2x4YSRkP2URcz90J2EXZXh1bQ==", "bHAvVCNv"), e4);
        }
        e();
    }

    @Override // wh.d
    public void setScroll(float f10) {
        this.t = f10;
        if (d()) {
            if (this.f1399b != null) {
                setVisibility(this.f1418w);
                this.f1399b.getClass();
                setPosition((ReaderView.P ? getParentHeight() : getParentWidth()) * f10);
                return;
            }
            return;
        }
        PDFReaderView pDFReaderView = this.f1399b;
        if (pDFReaderView != null) {
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pDFReaderView.getClass();
            this.f1398a = f10 * (ReaderView.P ? getMeasuredHeight() : getMeasuredWidth());
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        PDFReaderView pDFReaderView;
        if (i10 == 8) {
            i10 = 4;
        }
        this.f1418w = i10;
        if (d() && ((pDFReaderView = this.f1399b) == null || pDFReaderView.r())) {
            super.setVisibility(i10);
        } else {
            super.setVisibility(4);
        }
    }

    @Override // wh.d
    public void setupLayout(PDFReaderView pDFReaderView) {
        this.f1399b = pDFReaderView;
        post(new defpackage.b(this, 7));
    }
}
