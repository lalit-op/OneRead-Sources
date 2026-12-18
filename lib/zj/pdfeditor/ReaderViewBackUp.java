package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Scroller;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.ref.SoftReference;
import th.t;
import th.u;
import th.x;
import th.z;

/* JADX INFO: loaded from: classes2.dex */
public class ReaderViewBackUp extends AdapterView<Adapter> implements GestureDetector.OnGestureListener, j.a, Runnable, GestureDetector.OnDoubleTapListener {
    public static final /* synthetic */ int x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Adapter f14163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14165c;
    public final SparseArray<View> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<SoftReference<View>> f14166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GestureDetector f14172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f14173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Scroller f14174m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final x f14175n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14176o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14177p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f14178q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f14179r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14180s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f14181u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public sh.d f14182v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public vh.e f14183w;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            ReaderViewBackUp.this.f14180s = false;
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f14186b;

        public b(float f10, float f11) {
            this.f14185a = f10;
            this.f14186b = f11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ReaderViewBackUp readerViewBackUp = ReaderViewBackUp.this;
            View view = readerViewBackUp.d.get(readerViewBackUp.f14164b);
            float f10 = readerViewBackUp.f14169h;
            if (f10 == 1.0f) {
                int i10 = ReaderViewBackUp.x;
            }
            if (f10 == 1.0f || view == null) {
                return;
            }
            readerViewBackUp.post(new t(readerViewBackUp, view));
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ReaderViewBackUp readerViewBackUp = ReaderViewBackUp.this;
            float f10 = readerViewBackUp.f14169h;
            readerViewBackUp.f14169h = fFloatValue;
            float f11 = fFloatValue / f10;
            View view = readerViewBackUp.d.get(readerViewBackUp.f14164b);
            if (view != null) {
                int left = ((int) this.f14185a) - (view.getLeft() + readerViewBackUp.f14170i);
                int i10 = (int) this.f14186b;
                int top = view.getTop();
                int i11 = readerViewBackUp.f14171j;
                int i12 = i10 - (top + i11);
                float f12 = left;
                readerViewBackUp.f14170i = (int) (readerViewBackUp.f14170i + (f12 - (f12 * f11)));
                float f13 = i12;
                readerViewBackUp.f14171j = (int) (i11 + (f13 - (f11 * f13)));
                readerViewBackUp.requestLayout();
            }
        }
    }

    public ReaderViewBackUp(Context context) {
        super(context);
        this.d = new SparseArray<>();
        this.f14166e = new SparseArray<>();
        this.f14169h = 1.0f;
        this.f14180s = false;
        this.t = false;
        this.f14181u = 0;
        this.f14172k = new GestureDetector(this);
        this.f14173l = new j(context, this);
        this.f14174m = new Scroller(context);
        this.f14175n = new x(this, this);
        this.f14181u = context.getResources().getConfiguration().orientation;
    }

    public ReaderViewBackUp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new SparseArray<>();
        this.f14166e = new SparseArray<>();
        this.f14169h = 1.0f;
        this.f14180s = false;
        this.t = false;
        this.f14181u = 0;
        if (isInEditMode()) {
            this.f14172k = null;
            this.f14173l = null;
            this.f14174m = null;
            this.f14175n = null;
            return;
        }
        this.f14172k = new GestureDetector(this);
        this.f14173l = new j(context, this);
        this.f14174m = new Scroller(context);
        this.f14175n = new x(this, this);
        this.f14181u = context.getResources().getConfiguration().orientation;
    }

    public ReaderViewBackUp(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = new SparseArray<>();
        this.f14166e = new SparseArray<>();
        this.f14169h = 1.0f;
        this.f14180s = false;
        this.t = false;
        this.f14181u = 0;
        this.f14172k = new GestureDetector(this);
        this.f14173l = new j(context, this);
        this.f14174m = new Scroller(context);
        this.f14175n = new x(this, this);
        this.f14181u = context.getResources().getConfiguration().orientation;
    }

    @Override // lib.zj.pdfeditor.j.a
    public final boolean a(j jVar) {
        float f10 = this.f14169h;
        float fMin = Math.min(Math.max(jVar.a() * f10, 1.0f), 64.0f);
        this.f14169h = fMin;
        float f11 = fMin / f10;
        View view = this.d.get(this.f14164b);
        if (view == null) {
            return true;
        }
        float f12 = jVar.f14234b;
        float f13 = jVar.f14235c;
        int left = ((int) f12) - (view.getLeft() + this.f14170i);
        int top = view.getTop();
        int i10 = this.f14171j;
        int i11 = ((int) f13) - (top + i10);
        float f14 = left;
        int i12 = (int) ((f14 - (f14 * f11)) + this.f14170i);
        this.f14170i = i12;
        float f15 = i11;
        int i13 = (int) ((f15 - (f11 * f15)) + i10);
        this.f14171j = i13;
        float f16 = this.f14178q;
        if (f16 >= 0.0f) {
            this.f14170i = (int) ((f12 - f16) + i12);
        }
        float f17 = this.f14179r;
        if (f17 >= 0.0f) {
            this.f14171j = (int) ((f13 - f17) + i13);
        }
        this.f14178q = f12;
        this.f14179r = f13;
        requestLayout();
        return true;
    }

    @Override // lib.zj.pdfeditor.j.a
    public final void b() {
        this.f14168g = false;
    }

    @Override // lib.zj.pdfeditor.j.a
    public final void c(j jVar) {
        this.f14168g = true;
        this.f14171j = 0;
        this.f14170i = 0;
        this.f14179r = -1.0f;
        this.f14178q = -1.0f;
    }

    public final Point d(Rect rect) {
        return new Point(Math.min(Math.max(0, rect.left), rect.right), Math.min(Math.max(0, rect.top), rect.bottom));
    }

    public final View e(int i10) {
        SparseArray<View> sparseArray = this.d;
        View view = sparseArray.get(i10);
        if (view != null) {
            return view;
        }
        Adapter adapter = this.f14163a;
        SparseArray<SoftReference<View>> sparseArray2 = this.f14166e;
        View view2 = adapter.getView(i10, (sparseArray2.size() == 0 || sparseArray2.get(i10) == null) ? null : sparseArray2.get(i10).get(), this);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        addViewInLayout(view2, 0, layoutParams, true);
        sparseArray.append(i10, view2);
        h(view2);
        return view2;
    }

    public final Rect f(int i10, int i11, int i12, int i13) {
        if ((i12 - i10) / this.f14169h < getWidth()) {
            float f10 = (i10 + i12) / 2;
            int width = (int) (f10 - ((getWidth() / 2) * this.f14169h));
            i12 = (int) (((getWidth() / 2) * this.f14169h) + f10);
            i10 = width;
        }
        if ((i13 - i11) / this.f14169h < getHeight()) {
            float f11 = (i11 + i13) / 2;
            int height = (int) (f11 - ((getHeight() / 2) * this.f14169h));
            i13 = (int) (((getHeight() / 2) * this.f14169h) + f11);
            i11 = height;
        }
        int width2 = getWidth() - i12;
        int i14 = -i10;
        int height2 = getHeight() - i13;
        int i15 = -i11;
        if (width2 > i14) {
            width2 = (width2 + i14) / 2;
            i14 = width2;
        }
        if (height2 > i15) {
            height2 = (height2 + i15) / 2;
            i15 = height2;
        }
        return new Rect(width2, height2, i14, i15);
    }

    public final Rect g(View view) {
        if (view.getLeft() == 0 && view.getTop() == 0 && view.getTop() == 0 && view.getBottom() == 0) {
            return new Rect(0, 0, 0, 0);
        }
        return f(view.getLeft() + this.f14170i, view.getTop() + this.f14171j, view.getMeasuredWidth() + view.getLeft() + this.f14170i, view.getMeasuredHeight() + view.getTop() + this.f14171j);
    }

    @Override // android.widget.AdapterView
    public Adapter getAdapter() {
        return this.f14163a;
    }

    public View getDisplayedView() {
        return this.d.get(this.f14164b);
    }

    public int getDisplayedViewIndex() {
        return this.f14164b;
    }

    public int getPageCount() {
        Adapter adapter = this.f14163a;
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    public final void h(View view) {
        view.measure(0, 0);
        float fMin = Math.min(getWidth() / view.getMeasuredWidth(), getHeight() / view.getMeasuredHeight());
        view.measure(((int) (view.getMeasuredWidth() * fMin * this.f14169h)) | 1073741824, ((int) (view.getMeasuredHeight() * fMin * this.f14169h)) | 1073741824);
    }

    public final void i(View view) {
        Point pointD = d(g(view));
        this.f14177p = 0;
        this.f14176o = 0;
        int count = this.f14163a.getCount();
        Scroller scroller = this.f14174m;
        int i10 = pointD.x;
        if (count <= 2 ? i10 != 0 || pointD.y != 0 : i10 != 0 || pointD.y != 0) {
            scroller.startScroll(0, 0, i10, pointD.y, 400);
        }
        this.f14175n.a();
    }

    public final Point j(View view) {
        return new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0), Math.max((getHeight() - view.getMeasuredHeight()) / 2, 0));
    }

    public final Point k(View view) {
        return new Point((getWidth() - view.getMeasuredWidth()) / 2, (getHeight() - view.getMeasuredHeight()) / 2);
    }

    public final void l(View view) {
        new Point((int) Math.max((getWidth() - (view.getMeasuredWidth() / this.f14169h)) / 2.0f, 0.0f), (getHeight() - view.getMeasuredHeight()) / 2);
    }

    public final void m(View view) {
        new Point((getWidth() - view.getMeasuredWidth()) / 2, (int) Math.max((getHeight() - (view.getMeasuredHeight() / this.f14169h)) / 2.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        SparseArray<View> sparseArray;
        vh.e eVar;
        a0.a.v("ReaderView onConfigurationChanged");
        int i10 = this.f14181u;
        int i11 = configuration.orientation;
        if (i10 == i11) {
            return;
        }
        this.f14181u = i11;
        this.t = true;
        sh.d dVar = this.f14182v;
        if (dVar != null) {
            ((PdfEditActivity.h) dVar).b();
        }
        this.f14183w = new vh.e();
        PageView pageView = (PageView) getDisplayedView();
        if (pageView != null && (eVar = this.f14183w) != null) {
            int i12 = pageView.E;
            RectF rectF = pageView.f14099u;
            z[][] zVarArr = pageView.f14100v;
            RectF[] rectFArr = pageView.f14098s;
            long j10 = pageView.J;
            eVar.f17318a = i12;
            if (rectF != null) {
                eVar.f17319b.set(rectF);
            }
            if (zVarArr != null) {
                eVar.f17320c = zVarArr;
            }
            if (rectFArr != null) {
                eVar.d = rectFArr;
            }
            eVar.f17321e = j10;
        }
        a0.a.v("ReaderView recycle");
        removeAllViewsInLayout();
        boolean z10 = this.f14163a instanceof PDFPageAdapter;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            sparseArray = this.d;
            if (i14 >= sparseArray.size()) {
                break;
            }
            View view = sparseArray.get(i14);
            if (view instanceof PageView) {
                ((PageView) view).C();
            }
            i14++;
        }
        sparseArray.clear();
        while (true) {
            SparseArray<SoftReference<View>> sparseArray2 = this.f14166e;
            if (i13 >= sparseArray2.size()) {
                sparseArray2.clear();
                return;
            }
            SoftReference<View> softReference = sparseArray2.get(i13);
            if (softReference != null) {
                View view2 = softReference.get();
                if (view2 instanceof PageView) {
                    ((PageView) view2).C();
                }
            }
            i13++;
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14182v = null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float f10 = this.f14169h;
        float f11 = 1.8f;
        if (f10 < 1.0f || f10 >= 1.8f) {
            if (f10 >= 1.8f) {
                f11 = 4.0f;
                if (f10 >= 4.0f) {
                    f11 = 1.0f;
                }
            } else {
                f11 = 1.0f;
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        b bVar = new b(motionEvent.getX(), motionEvent.getY());
        if (this.f14169h < 1.0f && getWidth() > 0 && getHeight() > 0) {
            bVar = new b((getWidth() / 2.0f) + 25.5f, getHeight() / 2.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(bVar);
        valueAnimatorOfFloat.addListener(bVar);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.start();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f14174m.forceFinished(true);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View view;
        char c4;
        if (!this.f14168g && (view = this.d.get(this.f14164b)) != null) {
            Rect rectG = g(view);
            if (f10 > 1500.0f) {
                c4 = 2;
            } else {
                c4 = f10 < -1500.0f ? (char) 1 : (char) 0;
            }
            if (c4 == 1 || c4 == 2 || c4 != 3) {
            }
            this.f14177p = 0;
            this.f14176o = 0;
            new Rect(rectG).inset(-100, -100);
            View displayedView = getDisplayedView();
            if (this.f14163a.getCount() > 1 && getDisplayedViewIndex() == -1 && displayedView.getBottom() < getMeasuredHeight()) {
                i(displayedView);
            } else {
                this.f14174m.fling(0, 0, (int) f10, (int) f11, -5000, 5000, rectG.top, rectG.bottom);
            }
            this.f14175n.a();
        }
        return true;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int displayedViewIndex;
        int left;
        int top;
        int i14;
        vh.e eVar;
        super.onLayout(z10, i10, i11, i12, i13);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        if (z10) {
            try {
                PageView.f14079b0 = new Point(getWidth(), getHeight());
                if (getDisplayedView() != null && (displayedViewIndex = getDisplayedViewIndex()) >= 0 && displayedViewIndex < this.f14163a.getCount()) {
                    this.f14164b = displayedViewIndex;
                    Adapter adapter = this.f14163a;
                    if (adapter instanceof PDFPageAdapter) {
                        ((PDFPageAdapter) adapter).onMoveToChild(displayedViewIndex);
                    }
                    this.f14165c = true;
                    requestLayout();
                }
            } catch (OutOfMemoryError unused) {
                if (this.f14180s) {
                    return;
                }
                this.f14180s = true;
                AlertDialog alertDialogCreate = new AlertDialog.Builder(getContext()).create();
                alertDialogCreate.setMessage("Out of memory during layout");
                alertDialogCreate.setButton(-3, "OK", new a());
                alertDialogCreate.show();
                return;
            }
        }
        if (isInEditMode()) {
            return;
        }
        SparseArray<View> sparseArray = this.d;
        View view = sparseArray.get(this.f14164b);
        boolean z11 = this.f14165c;
        SparseArray<SoftReference<View>> sparseArray2 = this.f14166e;
        x xVar = this.f14175n;
        if (z11) {
            this.f14165c = false;
            this.f14171j = 0;
            this.f14170i = 0;
            int size = sparseArray.size();
            for (int i15 = 0; i15 < size; i15++) {
                View viewValueAt = sparseArray.valueAt(i15);
                sparseArray2.append(sparseArray.keyAt(i15), new SoftReference<>(viewValueAt));
                removeViewInLayout(viewValueAt);
            }
            sparseArray.clear();
            xVar.a();
        } else {
            if (view != null && (this.f14170i != 0 || this.f14171j != 0)) {
                j(view);
                if (((double) (view.getLeft() + view.getMeasuredWidth())) + 12.5d + ((double) this.f14170i) < getWidth() / 2.0f && this.f14164b + 1 < this.f14163a.getCount()) {
                    post(new u(this, view));
                    xVar.a();
                    int i16 = this.f14164b + 1;
                    this.f14164b = i16;
                    Adapter adapter2 = this.f14163a;
                    if (adapter2 instanceof PDFPageAdapter) {
                        ((PDFPageAdapter) adapter2).onMoveToChild(i16);
                    }
                }
                if ((((double) view.getLeft()) - 12.5d) + ((double) this.f14170i) >= getWidth() / 2.0f && this.f14164b > 0) {
                    post(new u(this, view));
                    xVar.a();
                    int i17 = this.f14164b - 1;
                    this.f14164b = i17;
                    Adapter adapter3 = this.f14163a;
                    if (adapter3 instanceof PDFPageAdapter) {
                        ((PDFPageAdapter) adapter3).onMoveToChild(i17);
                    }
                }
            }
            int size2 = sparseArray.size();
            int[] iArr = new int[size2];
            for (int i18 = 0; i18 < size2; i18++) {
                iArr[i18] = sparseArray.keyAt(i18);
            }
            for (int i19 = 0; i19 < size2; i19++) {
                int i20 = iArr[i19];
                int i21 = this.f14164b;
                if (i20 < i21 - 2 || i20 > i21 + 2) {
                    View view2 = sparseArray.get(i20);
                    sparseArray2.append(i20, new SoftReference<>(view2));
                    removeViewInLayout(view2);
                    sparseArray.remove(i20);
                }
            }
        }
        boolean z12 = sparseArray.get(this.f14164b) == null;
        View viewE = e(this.f14164b);
        Point pointJ = j(viewE);
        if (z12) {
            left = pointJ.x;
            i14 = pointJ.y;
        } else {
            if (viewE.getLeft() == 0 && viewE.getTop() == 0) {
                left = pointJ.x + this.f14170i;
                top = pointJ.y;
            } else {
                left = viewE.getLeft() + this.f14170i;
                top = viewE.getTop();
            }
            i14 = top + this.f14171j;
        }
        this.f14171j = 0;
        this.f14170i = 0;
        int measuredWidth = viewE.getMeasuredWidth() + left;
        int measuredHeight = viewE.getMeasuredHeight() + i14;
        if (this.f14174m.isFinished()) {
            Point pointD = d(f(left, i14, measuredWidth, measuredHeight));
            if (this.f14163a.getCount() != 1) {
                int i22 = pointD.y;
                measuredHeight += i22;
                left += 0;
                i14 += i22;
                measuredWidth += 0;
            } else {
                int i23 = pointD.x;
                measuredWidth += i23;
                left += i23;
            }
        } else {
            int i24 = d(f(left, i14, measuredWidth, measuredHeight)).y;
            i14 += i24;
            measuredHeight += i24;
        }
        int i25 = this.f14164b;
        if (i25 == 0) {
            View viewE2 = e(i25);
            if (left > (getWidth() / 2) - ((viewE2.getMeasuredWidth() / 2) / this.f14169h)) {
                left = (int) ((getWidth() / 2) - ((viewE2.getMeasuredWidth() / 2) / this.f14169h));
                measuredWidth = viewE2.getMeasuredWidth() + left;
            }
        } else if (i25 == this.f14163a.getCount() - 1) {
            View viewE3 = e(this.f14164b);
            if (measuredWidth < ((viewE3.getMeasuredWidth() / 2) / this.f14169h) + (getWidth() / 2)) {
                measuredWidth = (int) (((viewE3.getMeasuredWidth() / 2) / this.f14169h) + (getWidth() / 2));
                left = measuredWidth - viewE3.getMeasuredWidth();
            }
        }
        viewE.layout(left, i14, measuredWidth, measuredHeight);
        int i26 = this.f14164b;
        if (i26 > 0) {
            View viewE4 = e(i26);
            View viewE5 = e(this.f14164b - 1);
            View viewE6 = e(this.f14164b - 2);
            Point pointK = k(viewE4);
            Point pointK2 = k(viewE5);
            Point pointK3 = k(viewE6);
            l(viewE4);
            l(viewE5);
            m(viewE4);
            m(viewE5);
            viewE4.getLeft();
            int top2 = viewE4.getTop() - pointK.y;
            int i27 = left - 25;
            int measuredWidth2 = i27 - viewE5.getMeasuredWidth();
            int i28 = pointK2.y;
            viewE5.layout(measuredWidth2, i28 + top2, i27, i28 + viewE5.getMeasuredHeight() + top2);
            if (this.f14164b > 1) {
                viewE6.layout(((i27 - viewE5.getMeasuredWidth()) - 25) - viewE6.getMeasuredWidth(), pointK3.y + top2, (i27 - viewE5.getMeasuredWidth()) - 25, pointK3.y + viewE6.getMeasuredHeight() + top2);
            }
        }
        if (this.f14164b < this.f14163a.getCount() - 1) {
            View viewE7 = e(this.f14164b);
            View viewE8 = e(this.f14164b + 1);
            View viewE9 = e(this.f14164b + 2);
            Point pointK4 = k(viewE7);
            Point pointK5 = k(viewE8);
            Point pointK6 = k(viewE9);
            l(viewE7);
            l(viewE8);
            m(viewE7);
            m(viewE8);
            viewE7.getLeft();
            int top3 = viewE7.getTop() - pointK4.y;
            int i29 = measuredWidth + 25;
            viewE8.layout(i29, pointK5.y + top3, viewE8.getMeasuredWidth() + i29, pointK5.y + viewE8.getMeasuredHeight() + top3);
            if (this.f14164b < this.f14163a.getCount() - 2) {
                viewE9.layout(viewE8.getMeasuredWidth() + i29 + 25, pointK6.y + top3, i29 + viewE8.getMeasuredWidth() + 25 + viewE9.getMeasuredWidth(), pointK6.y + viewE9.getMeasuredHeight() + top3);
            }
        }
        if (z10 && this.t) {
            this.t = false;
            if ((viewE instanceof PageView) && (eVar = this.f14183w) != null) {
                ((PageView) viewE).E(eVar);
            }
            sh.d dVar = this.f14182v;
            if (dVar != null) {
                ((PdfEditActivity.h) dVar).a();
            }
        }
        invalidate();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            h(getChildAt(i12));
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View view;
        if (this.f14168g || (view = this.d.get(this.f14164b)) == null) {
            return true;
        }
        Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0);
        Math.min((view.getMeasuredWidth() + getWidth()) / 2, getWidth());
        Math.max((getHeight() - view.getMeasuredHeight()) / 2, 0);
        Math.min((view.getMeasuredHeight() + getHeight()) / 2, getHeight());
        int i10 = this.f14164b;
        int count = this.f14163a.getCount() - 1;
        int i11 = this.f14164b;
        int count2 = this.f14163a.getCount() - 1;
        this.f14170i = (int) (this.f14170i - f10);
        this.f14171j = (int) (this.f14171j - f11);
        requestLayout();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.f14173l.c(motionEvent);
        this.f14172k.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0) {
            this.f14167f = true;
        }
        if ((motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) == 1) {
            this.f14167f = false;
            View view = this.d.get(this.f14164b);
            if (view != null) {
                Scroller scroller = this.f14174m;
                if (scroller.isFinished() && getDisplayedViewIndex() == 0) {
                    view.getLeft();
                }
                if (getDisplayedViewIndex() == this.f14163a.getCount() - 1) {
                    view.getRight();
                    getMeasuredWidth();
                }
                if (scroller.isFinished()) {
                    post(new t(this, view));
                }
            }
        }
        requestLayout();
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        Scroller scroller = this.f14174m;
        if (scroller.isFinished()) {
            if (this.f14167f || (view = this.d.get(this.f14164b)) == null) {
                return;
            }
            post(new t(this, view));
            return;
        }
        scroller.computeScrollOffset();
        int currX = scroller.getCurrX();
        int currY = scroller.getCurrY();
        this.f14170i = (currX - this.f14176o) + this.f14170i;
        this.f14171j = (currY - this.f14177p) + this.f14171j;
        this.f14176o = currX;
        this.f14177p = currY;
        requestLayout();
        this.f14175n.a();
    }

    @Override // android.widget.AdapterView
    public void setAdapter(Adapter adapter) {
        this.f14163a = adapter;
        requestLayout();
    }

    public void setDisplayedViewIndex(int i10) {
        if (i10 < 0 || i10 >= this.f14163a.getCount()) {
            return;
        }
        this.f14164b = i10;
        Adapter adapter = this.f14163a;
        if (adapter instanceof PDFPageAdapter) {
            ((PDFPageAdapter) adapter).onMoveToChild(i10);
        }
        this.f14165c = true;
        requestLayout();
    }

    public void setOnPageOrientationChangeListener(sh.d dVar) {
        this.f14182v = dVar;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i10) {
        throw new UnsupportedOperationException(getContext().getString(R.string.not_supported));
    }
}
