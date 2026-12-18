package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import alldocumentreader.office.viewer.filereader.viewer.pdf.k;
import alldocumentreader.office.viewer.filereader.viewer.pdf.scroll.ZjScrollHandle2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import lib.zj.pdfeditor.model.FitMode;
import th.m;
import th.n;
import th.x;

/* JADX INFO: loaded from: classes2.dex */
public class ReaderView extends AdapterView<Adapter> implements GestureDetector.OnGestureListener, j.a, Runnable, GestureDetector.OnDoubleTapListener {
    public static boolean O = false;
    public static boolean P = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static boolean f14130a0 = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static boolean f14131b0 = true;
    public float A;
    public float B;
    public boolean C;
    public sh.c D;
    public wh.a E;
    public wh.c F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public int M;
    public sh.d N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Adapter f14132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14134c;
    public final HashMap<vh.d, View> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<WeakReference<View>> f14135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f14138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14141k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GestureDetector f14142l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f14143m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Scroller f14144n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x f14145o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f14148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f14149s;
    public wh.d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList<Float> f14152w;
    public final ArrayList<Float> x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f14153y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f14154z;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            ReaderView.this.K = false;
        }
    }

    public class b implements sh.b {
        public b() {
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReaderView readerView = ReaderView.this;
            for (Map.Entry<vh.d, View> entry : readerView.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    View value = entry.getValue();
                    readerView.x(value, Float.valueOf(readerView.f14138h));
                    ReaderView.this.y(value);
                }
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f14158a;

        public d(View view) {
            this.f14158a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReaderView.this.z(this.f14158a);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f14160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f14161b;

        public e(float f10, float f11) {
            this.f14160a = f10;
            this.f14161b = f11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ReaderView readerView = ReaderView.this;
            View viewH = readerView.h(readerView.f14133b, false);
            if (readerView.f14138h == 1.0f && !ReaderView.f14131b0 && viewH != null) {
                readerView.K(viewH);
            }
            readerView.A();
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
            ReaderView readerView = ReaderView.this;
            float f10 = readerView.f14138h;
            readerView.f14138h = fFloatValue;
            float f11 = fFloatValue / f10;
            View viewH = readerView.h(readerView.f14133b, false);
            if (viewH != null) {
                int left = ((int) this.f14160a) - (viewH.getLeft() + readerView.f14139i);
                int i10 = (int) this.f14161b;
                int top = viewH.getTop();
                int i11 = readerView.f14140j;
                int i12 = i10 - (top + i11);
                float f12 = left;
                readerView.f14139i = (int) (readerView.f14139i + (f12 - (f12 * f11)));
                float f13 = i12;
                readerView.f14140j = (int) (i11 + (f13 - (f11 * f13)));
                readerView.requestLayout();
            }
        }
    }

    public ReaderView(Context context) {
        super(context);
        this.d = new HashMap<>();
        this.f14135e = new ArrayList<>();
        this.f14138h = 1.0f;
        this.f14141k = false;
        this.f14152w = new ArrayList<>();
        this.x = new ArrayList<>();
        this.f14153y = 0;
        this.f14154z = 0;
        this.A = 0.0f;
        this.B = 0.0f;
        this.G = true;
        this.I = -1L;
        this.J = -1L;
        this.K = false;
        this.L = false;
        this.M = 0;
        o(context);
    }

    public ReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new HashMap<>();
        this.f14135e = new ArrayList<>();
        this.f14138h = 1.0f;
        this.f14141k = false;
        this.f14152w = new ArrayList<>();
        this.x = new ArrayList<>();
        this.f14153y = 0;
        this.f14154z = 0;
        this.A = 0.0f;
        this.B = 0.0f;
        this.G = true;
        this.I = -1L;
        this.J = -1L;
        this.K = false;
        this.L = false;
        this.M = 0;
        if (!isInEditMode()) {
            o(context);
            return;
        }
        this.f14142l = null;
        this.f14143m = null;
        this.f14144n = null;
        this.f14145o = null;
    }

    public ReaderView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = new HashMap<>();
        this.f14135e = new ArrayList<>();
        this.f14138h = 1.0f;
        this.f14141k = false;
        this.f14152w = new ArrayList<>();
        this.x = new ArrayList<>();
        this.f14153y = 0;
        this.f14154z = 0;
        this.A = 0.0f;
        this.B = 0.0f;
        this.G = true;
        this.I = -1L;
        this.J = -1L;
        this.K = false;
        this.L = false;
        this.M = 0;
        o(context);
    }

    private View getCacheView() {
        while (true) {
            ArrayList<WeakReference<View>> arrayList = this.f14135e;
            if (arrayList.isEmpty()) {
                return null;
            }
            WeakReference<View> weakReferenceRemove = arrayList.remove(0);
            if (weakReferenceRemove != null && weakReferenceRemove.get() != null) {
                return weakReferenceRemove.get();
            }
        }
    }

    private List<View> getNextViews() {
        int measuredWidth;
        ArrayList arrayList = new ArrayList();
        if (f14131b0) {
            int height = (P ? getHeight() : getWidth()) * 2;
            int i10 = this.f14133b;
            while (true) {
                i10++;
                if (height <= 0 || i10 >= this.f14132a.getCount()) {
                    break;
                }
                View viewI = i(i10);
                if (P) {
                    if (viewI.getMeasuredHeight() == 0) {
                        return arrayList;
                    }
                    measuredWidth = viewI.getMeasuredHeight();
                } else {
                    if (viewI.getMeasuredWidth() == 0) {
                        return arrayList;
                    }
                    measuredWidth = viewI.getMeasuredWidth();
                }
                height -= measuredWidth;
                arrayList.add(viewI);
            }
        } else {
            if (this.f14133b + 1 < this.f14132a.getCount()) {
                arrayList.add(i(this.f14133b + 1));
            }
            if (this.f14133b + 2 < this.f14132a.getCount()) {
                arrayList.add(i(this.f14133b + 2));
            }
        }
        return arrayList;
    }

    private List<View> getPreviousViews() {
        int measuredWidth;
        ArrayList arrayList = new ArrayList();
        if (f14131b0) {
            int height = (P ? getHeight() : getWidth()) * 2;
            for (int i10 = this.f14133b - 1; height > 0 && i10 >= 0; i10--) {
                View viewI = i(i10);
                if (P) {
                    if (viewI.getMeasuredHeight() == 0) {
                        return arrayList;
                    }
                    measuredWidth = viewI.getMeasuredHeight();
                } else {
                    if (viewI.getMeasuredWidth() == 0) {
                        return arrayList;
                    }
                    measuredWidth = viewI.getMeasuredWidth();
                }
                height -= measuredWidth;
                arrayList.add(viewI);
            }
        } else {
            int i11 = this.f14133b;
            if (i11 - 1 >= 0) {
                arrayList.add(i(i11 - 1));
            }
            int i12 = this.f14133b;
            if (i12 - 2 >= 0) {
                arrayList.add(i(i12 - 2));
            }
        }
        return arrayList;
    }

    public final void A() {
        if (this.f14150u) {
            return;
        }
        post(new c());
    }

    public final void B(View view) {
        post(new d(view));
    }

    public final void C() {
        for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
            if (entry.getKey().f17316a) {
                View value = entry.getValue();
                if (value instanceof PDFPageView) {
                    ((PDFPageView) value).setDisplayMode(f14130a0);
                }
            }
        }
        ArrayList<WeakReference<View>> arrayList = this.f14135e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            View view = arrayList.get(size).get();
            if (view instanceof PDFPageView) {
                ((PDFPageView) view).setDisplayMode(f14130a0);
            }
        }
    }

    public final void D() {
        FitMode fitMode;
        View viewH;
        Adapter adapter = this.f14132a;
        if (adapter instanceof PDFPageAdapter) {
            if (!f14131b0) {
                fitMode = FitMode.ANY;
                int count = adapter.getCount() - 1;
                int i10 = this.f14133b;
                if (count == i10 && (viewH = h(i10, false)) != null) {
                    K(viewH);
                }
            } else if (P) {
                fitMode = FitMode.WIDTH;
            } else {
                fitMode = this.M == 1 ? FitMode.ANY : FitMode.HEIGHT;
            }
            if (fitMode != ((PDFPageAdapter) this.f14132a).getRepository().d) {
                m repository = ((PDFPageAdapter) this.f14132a).getRepository();
                synchronized (repository) {
                    repository.d = fitMode;
                    SparseArray<vh.c> sparseArray = repository.f16361a;
                    int size = sparseArray.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        vh.c cVarValueAt = sparseArray.valueAt(i11);
                        if (cVarValueAt != null) {
                            repository.a(cVarValueAt);
                        }
                    }
                }
                H();
                F();
                G();
            }
        }
    }

    public final void E() {
        for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
            if (entry.getKey().f17316a) {
                t(entry.getKey().f17317b, entry.getValue());
            }
        }
    }

    public final void F() {
        Adapter adapter = this.f14132a;
        if (!(adapter instanceof PDFPageAdapter) || adapter.getCount() > 20) {
            return;
        }
        SparseArray<vh.c> sparseArray = ((PDFPageAdapter) this.f14132a).getRepository().f16361a;
        int size = sparseArray.size();
        long j10 = 0;
        this.J = 0L;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            vh.c cVarValueAt = sparseArray.valueAt(i11);
            if (cVarValueAt != null) {
                i10 += cVarValueAt.d;
            }
        }
        long j11 = i10;
        if (size == 1) {
            this.J = j11;
        } else {
            this.J = (((long) (size - 1)) * ((long) this.f14153y)) + j11;
        }
        if (i10 == 0) {
            this.A = getWidth() / this.f14132a.getCount();
            return;
        }
        ArrayList<Float> arrayList = this.x;
        arrayList.clear();
        for (int i12 = 0; i12 < size; i12++) {
            vh.c cVar = sparseArray.get(i12);
            if (cVar != null) {
                arrayList.add(Float.valueOf((j10 / i10) * getWidth()));
                j10 += (long) cVar.d;
            }
        }
    }

    public final void G() {
        Adapter adapter;
        for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
            PageView pageView = (PageView) entry.getValue();
            if (pageView != null && (adapter = this.f14132a) != null && (adapter instanceof PDFPageAdapter)) {
                vh.c cVar = ((PDFPageAdapter) adapter).getRepository().f16361a.get(entry.getKey().f17317b);
                if (cVar != null) {
                    Point point = new Point(cVar.d, cVar.f17315e);
                    float f10 = cVar.f17314c;
                    boolean z10 = this.f14150u;
                    Point point2 = pageView.d;
                    if (point2 != null) {
                        pageView.H(point, f10);
                        Point point3 = pageView.d;
                        int i10 = point3.x;
                        if ((i10 > point2.x || point3.y > point2.y) && !z10) {
                            Bitmap bitmapF = PageView.F(i10, point3.y);
                            Point point4 = pageView.d;
                            int i11 = point4.x;
                            int i12 = point4.y;
                            new n(pageView, pageView.w(bitmapF, i11, i12, 0, 0, i11, i12), bitmapF).f16351a.c(new Void[0]);
                        }
                        pageView.requestLayout();
                        if ((pageView.f14085f != 1.0f || pageView.G) && !z10) {
                            pageView.post(new defpackage.a(pageView, 18));
                        }
                    }
                    s(pageView);
                }
            }
        }
    }

    public final void H() {
        Adapter adapter = this.f14132a;
        if (!(adapter instanceof PDFPageAdapter) || adapter.getCount() > 20) {
            return;
        }
        SparseArray<vh.c> sparseArray = ((PDFPageAdapter) this.f14132a).getRepository().f16361a;
        int size = sparseArray.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            vh.c cVarValueAt = sparseArray.valueAt(i11);
            if (cVarValueAt != null) {
                i10 += cVarValueAt.f17315e;
            }
        }
        long j10 = i10;
        if (size == 1) {
            this.I = j10;
        } else {
            this.I = (((long) (size - 1)) * ((long) this.f14153y)) + j10;
        }
        if (i10 == 0) {
            this.B = getHeight() / this.f14132a.getCount();
            return;
        }
        ArrayList<Float> arrayList = this.f14152w;
        arrayList.clear();
        long j11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            vh.c cVar = sparseArray.get(i12);
            if (cVar != null) {
                arrayList.add(Float.valueOf((j11 / i10) * getHeight()));
                j11 += (long) cVar.f17315e;
            }
        }
    }

    public final void I(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f14132a.getCount()) {
            return;
        }
        this.G = z10;
        v(this.f14133b);
        this.f14133b = i10;
        w(i10);
        this.f14134c = true;
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    public final void J(float f10, boolean z10) {
        if (this.f14132a == null) {
            return;
        }
        this.G = z10;
        int iFloor = (int) Math.floor(f10);
        if (!f14131b0) {
            if (iFloor >= 0) {
                return;
            } else {
                return;
            }
        }
        int i10 = this.f14133b;
        if (iFloor <= i10 + 1 && iFloor >= i10 - 1) {
            float f11 = f10 - iFloor;
            if (f11 == 0.0f) {
                if (iFloor == this.f14132a.getCount()) {
                    iFloor--;
                }
                I(iFloor, z10);
                return;
            } else if (h(iFloor, false) != null) {
                vh.f fVarM = m(iFloor);
                float f12 = (fVarM.f17323b - f11) * fVarM.f17322a;
                if (P) {
                    this.f14140j = (int) f12;
                } else {
                    this.f14139i = (int) f12;
                }
                requestLayout();
                return;
            }
        } else if ((iFloor >= 0 || iFloor >= this.f14132a.getCount()) && (iFloor != this.f14132a.getCount() || this.f14133b == (iFloor = iFloor - 1))) {
            return;
        }
        I(iFloor, z10);
    }

    public final void K(View view) {
        Point pointG = g(k(view));
        this.f14147q = 0;
        this.f14146p = 0;
        if (this.f14132a.getCount() > 2) {
            int i10 = pointG.x;
            if (i10 != 0 || pointG.y != 0) {
                this.f14144n.startScroll(0, 0, i10, pointG.y, 400);
            }
        } else {
            int i11 = pointG.x;
            if (i11 != 0 || pointG.y != 0) {
                this.f14144n.startScroll(0, 0, i11, pointG.y, 400);
            }
        }
        this.f14145o.a();
    }

    public final Point L(View view) {
        return new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0), Math.max((getHeight() - view.getMeasuredHeight()) / 2, 0));
    }

    public final Point M(int i10, View view) {
        return new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, i10), (getHeight() - view.getMeasuredHeight()) / 2);
    }

    public final Point N(int i10, View view) {
        return new Point((getWidth() - view.getMeasuredWidth()) / 2, Math.max((getHeight() - view.getMeasuredHeight()) / 2, i10));
    }

    public final Point O(View view) {
        return new Point((getWidth() - view.getMeasuredWidth()) / 2, (getHeight() - view.getMeasuredHeight()) / 2);
    }

    @Override // lib.zj.pdfeditor.j.a
    public final boolean a(j jVar) {
        if (this.H) {
            this.f14137g = false;
            return false;
        }
        this.f14137g = true;
        float f10 = this.f14138h;
        float fMin = Math.min(Math.max(jVar.a() * f10, 0.5f), 10.0f);
        this.f14138h = fMin;
        if (this.f14141k) {
            View viewH = h(this.f14133b, false);
            if (viewH != null) {
                x(viewH, Float.valueOf(this.f14138h));
            }
        } else {
            float f11 = fMin / f10;
            View viewH2 = h(this.f14133b, false);
            if (viewH2 != null) {
                float f12 = jVar.f14234b;
                float f13 = jVar.f14235c;
                int left = ((int) f12) - (viewH2.getLeft() + this.f14139i);
                int top = viewH2.getTop();
                int i10 = this.f14140j;
                int i11 = ((int) f13) - (top + i10);
                float f14 = left;
                int i12 = (int) ((f14 - (f14 * f11)) + this.f14139i);
                this.f14139i = i12;
                float f15 = i11;
                int i13 = (int) ((f15 - (f11 * f15)) + i10);
                this.f14140j = i13;
                float f16 = this.f14148r;
                if (f16 >= 0.0f) {
                    this.f14139i = (int) ((f12 - f16) + i12);
                }
                float f17 = this.f14149s;
                if (f17 >= 0.0f) {
                    this.f14140j = (int) ((f13 - f17) + i13);
                }
                this.f14148r = f12;
                this.f14149s = f13;
                requestLayout();
            }
        }
        wh.c cVar = this.F;
        if (cVar != null) {
            ((alldocumentreader.office.viewer.filereader.viewer.pdf.h) cVar).c(this.f14138h);
        }
        return true;
    }

    @Override // lib.zj.pdfeditor.j.a
    public final void b() {
        if (this.f14141k) {
            for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    x(entry.getValue(), Float.valueOf(this.f14138h));
                }
            }
        }
        this.f14137g = false;
        A();
    }

    public void c(j jVar) {
        this.f14137g = true;
        this.H = false;
        this.f14140j = 0;
        this.f14139i = 0;
        this.f14149s = -1.0f;
        this.f14148r = -1.0f;
    }

    public final void d() {
        ArrayList<WeakReference<View>> arrayList;
        HashMap<vh.d, View> map = this.d;
        int size = map.size();
        Iterator<Map.Entry<vh.d, View>> it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f14135e;
            if (!zHasNext) {
                break;
            }
            Map.Entry<vh.d, View> next = it.next();
            if (!next.getKey().f17316a) {
                View value = next.getValue();
                removeViewInLayout(value);
                if (arrayList.size() < 100) {
                    arrayList.add(new WeakReference<>(value));
                }
                it.remove();
            }
        }
        int size2 = map.size();
        if (size != size2) {
            int size3 = arrayList.size() + size2;
            StringBuilder sbJ = a.a.j("cacheViewInLayout before ", size, " after ", size2, " cache size ");
            sbJ.append(arrayList.size());
            sbJ.append(" total ");
            sbJ.append(size3);
            Log.e("readerView", sbJ.toString());
        }
    }

    public final void e(View view) {
        int i10;
        Point pointL = L(view);
        boolean z10 = O;
        if (!z10 || f14131b0) {
            boolean z11 = P;
            if (!z11 || f14131b0) {
                if (z10) {
                    if (this.f14139i >= 0) {
                        int i11 = this.f14133b;
                        if (i11 <= 0) {
                            return;
                        }
                        if (view.getLeft() + this.f14139i < j(i11)) {
                            return;
                        }
                        B(view);
                        this.f14145o.a();
                        v(this.f14133b);
                        i10 = this.f14133b - 1;
                    } else {
                        if (this.f14133b + 1 >= this.f14132a.getCount()) {
                            return;
                        }
                        if (view.getRight() - this.f14139i > j(this.f14133b + 1)) {
                            return;
                        }
                        B(view);
                        this.f14145o.a();
                        v(this.f14133b);
                        i10 = this.f14133b + 1;
                    }
                } else {
                    if (!z11) {
                        return;
                    }
                    if (this.f14140j >= 0) {
                        int i12 = this.f14133b;
                        if (i12 <= 0) {
                            return;
                        }
                        if (view.getTop() + this.f14140j < j(i12)) {
                            return;
                        }
                        B(view);
                        this.f14145o.a();
                        v(this.f14133b);
                        i10 = this.f14133b - 1;
                    } else {
                        if (this.f14133b + 1 >= this.f14132a.getCount()) {
                            return;
                        }
                        if (view.getBottom() - this.f14140j > j(this.f14133b + 1)) {
                            return;
                        }
                        B(view);
                        this.f14145o.a();
                        v(this.f14133b);
                        i10 = this.f14133b + 1;
                    }
                }
            } else if (this.f14140j < 0) {
                if (view.getBottom() + pointL.y + this.f14140j > getHeight() / 2.0f || this.f14133b + 1 >= this.f14132a.getCount()) {
                    return;
                }
                B(view);
                this.f14145o.a();
                v(this.f14133b);
                i10 = this.f14133b + 1;
            } else {
                if ((view.getTop() - pointL.y) + this.f14140j < getHeight() / 2.0f || this.f14133b <= 0 || this.f14140j <= 0) {
                    return;
                }
                B(view);
                this.f14145o.a();
                v(this.f14133b);
                i10 = this.f14133b - 1;
            }
        } else if (this.f14139i < 0) {
            if (view.getMeasuredWidth() + view.getLeft() + pointL.x + this.f14139i > getWidth() / 2.0f || this.f14133b + 1 >= this.f14132a.getCount()) {
                return;
            }
            B(view);
            this.f14145o.a();
            v(this.f14133b);
            i10 = this.f14133b + 1;
        } else {
            if ((view.getLeft() - pointL.x) + this.f14139i < getWidth() / 2.0f || this.f14133b <= 0) {
                return;
            }
            B(view);
            this.f14145o.a();
            v(this.f14133b);
            i10 = this.f14133b - 1;
        }
        this.f14133b = i10;
        w(i10);
    }

    public final void f() {
        View viewH;
        if (p() || !f14131b0 || (viewH = h(this.f14132a.getCount() - 1, false)) == null) {
            return;
        }
        if (!P) {
            if (viewH.getRight() < getWidth()) {
                this.f14139i = getWidth() - viewH.getRight();
            }
        } else if (viewH.getBottom() < getHeight()) {
            this.f14140j = getHeight() - viewH.getBottom();
            long count = this.I;
            if (count <= 0) {
                count = (((long) this.f14153y) * ((long) (this.f14132a.getCount() - 1))) + (((long) viewH.getMeasuredHeight()) * ((long) this.f14132a.getCount()));
            }
            if (count < 2147483647L) {
                float height = ((int) (count - ((long) getHeight()))) / this.f14132a.getCount();
                this.f14140j += (int) ((height / 2.0f) + (((this.f14132a.getCount() - 1) - this.f14133b) * height));
            }
        }
    }

    public final Point g(Rect rect) {
        return new Point(Math.min(Math.max(0, rect.left), rect.right), Math.min(Math.max(0, rect.top), rect.bottom));
    }

    @Override // android.widget.AdapterView
    public Adapter getAdapter() {
        return this.f14132a;
    }

    public View getDisplayedView() {
        return h(this.f14133b, false);
    }

    public int getDisplayedViewIndex() {
        return this.f14133b;
    }

    public View getFocusView() {
        return h(this.f14133b, false);
    }

    public int getPageCount() {
        Adapter adapter = this.f14132a;
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    public final View h(int i10, boolean z10) {
        for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
            if (entry.getKey().f17317b == i10) {
                if (z10) {
                    entry.getKey().f17316a = true;
                }
                return entry.getValue();
            }
        }
        return null;
    }

    public final View i(int i10) {
        View viewH = h(i10, true);
        if (viewH != null) {
            return viewH;
        }
        View view = this.f14132a.getView(i10, getCacheView(), this);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        addViewInLayout(view, 0, layoutParams, true);
        this.d.put(new vh.d(i10), view);
        s(view);
        t(i10, view);
        x(view, Float.valueOf(this.f14138h));
        if (view instanceof PageView) {
            ((PageView) view).setOnPageOperateListener(this.D);
        }
        return view;
    }

    public final float j(int i10) {
        ArrayList<Float> arrayList;
        float f10;
        if (P) {
            arrayList = this.f14152w;
            if (arrayList.isEmpty() || i10 >= arrayList.size()) {
                f10 = this.B;
                return f10 * i10;
            }
            return arrayList.get(i10).floatValue();
        }
        arrayList = this.x;
        if (arrayList.isEmpty() || i10 >= arrayList.size()) {
            f10 = this.A;
            return f10 * i10;
        }
        return arrayList.get(i10).floatValue();
    }

    public final Rect k(View view) {
        if (view.getLeft() == 0 && view.getTop() == 0 && view.getTop() == 0 && view.getBottom() == 0) {
            return new Rect(0, 0, 0, 0);
        }
        int left = view.getLeft() + this.f14139i;
        int top = view.getTop() + this.f14140j;
        int measuredWidth = view.getMeasuredWidth() + view.getLeft() + this.f14139i;
        int measuredHeight = view.getMeasuredHeight() + view.getTop() + this.f14140j;
        if ((measuredWidth - left) / this.f14138h < getWidth() && f14131b0) {
            float f10 = (left + measuredWidth) / 2;
            int width = (int) (f10 - ((getWidth() / 2) * this.f14138h));
            measuredWidth = (int) (((getWidth() / 2) * this.f14138h) + f10);
            left = width;
        }
        if ((measuredHeight - top) / this.f14138h < getHeight() && f14131b0) {
            float f11 = (top + measuredHeight) / 2;
            top = (int) (f11 - ((getHeight() / 2) * this.f14138h));
            measuredHeight = (int) (((getHeight() / 2) * this.f14138h) + f11);
        }
        int width2 = getWidth() - measuredWidth;
        int i10 = -left;
        int height = getHeight() - measuredHeight;
        int i11 = -top;
        if (width2 > i10) {
            width2 = (width2 + i10) / 2;
            i10 = width2;
        }
        if (height > i11) {
            height = (height + i11) / 2;
            i11 = height;
        }
        return new Rect(width2, height, i10, i11);
    }

    public final Rect l(View view, int i10, int i11, int i12, int i13) {
        int iMax;
        int iMax2;
        if (view.getMeasuredWidth() == 0 && view.getMeasuredHeight() == 0) {
            return new Rect(0, 0, 0, 0);
        }
        if (!f14131b0) {
            if (P) {
                if (view.getMeasuredWidth() > getWidth()) {
                    if (i10 > 0) {
                        i12 -= i10;
                        i10 = 0;
                    }
                    if (i12 < getWidth()) {
                        i10 += getWidth() - i12;
                        i12 = getWidth();
                    }
                } else {
                    int width = (getWidth() - view.getMeasuredWidth()) / 2;
                    if (i10 != width) {
                        i12 += width - i10;
                        i10 = width;
                    }
                }
                if ((this.f14133b == 0 || this.C) && (i11 > (iMax2 = Math.max((getHeight() - view.getMeasuredHeight()) / 2, 0)) || this.C)) {
                    i13 -= i11 - iMax2;
                    i11 = iMax2;
                }
                if (this.f14133b == this.f14132a.getCount() - 1) {
                    int iMin = Math.min((view.getMeasuredHeight() + getHeight()) / 2, getHeight());
                    if (i13 < iMin) {
                        i11 = (iMin - i13) + i11;
                        i13 = iMin;
                    }
                }
            } else {
                if (view.getMeasuredHeight() > getHeight()) {
                    if (i11 > 0) {
                        i13 -= i11;
                        i11 = 0;
                    }
                    if (i13 < getHeight()) {
                        i11 += getHeight() - i13;
                        i13 = getHeight();
                    }
                } else {
                    int height = (getHeight() - view.getMeasuredHeight()) / 2;
                    if (i11 != height) {
                        i13 += height - i11;
                        i11 = height;
                    }
                }
                if ((this.f14133b == 0 || this.C) && (i10 > (iMax = Math.max((getWidth() - view.getMeasuredWidth()) / 2, 0)) || this.C)) {
                    i12 -= i10 - iMax;
                    i10 = iMax;
                }
                if (this.f14133b == this.f14132a.getCount() - 1) {
                    int iMin2 = Math.min((view.getMeasuredWidth() + getWidth()) / 2, getWidth());
                    if (i12 < iMin2) {
                        i10 = (iMin2 - i12) + i10;
                        i12 = iMin2;
                    }
                }
            }
            this.C = false;
        } else if (P) {
            if (view.getMeasuredWidth() > getWidth()) {
                if (i10 > 0) {
                    i12 -= i10;
                    i10 = 0;
                }
                if (i12 < getWidth()) {
                    i10 += getWidth() - i12;
                    i12 = getWidth();
                }
            } else {
                int width2 = (getWidth() - view.getMeasuredWidth()) / 2;
                if (i10 != width2) {
                    i12 += width2 - i10;
                    i10 = width2;
                }
            }
            if (this.f14133b == 0) {
                long j10 = this.I;
                if (j10 > 0 && j10 * this.f14138h < getHeight()) {
                    i11 = (int) ((getHeight() - (this.I * this.f14138h)) / 2.0f);
                    i13 = view.getMeasuredHeight() + i11;
                } else if (i11 > 0) {
                    i13 -= i11;
                    i11 = 0;
                }
            }
            if (this.f14133b == this.f14132a.getCount() - 1) {
                long j11 = this.I;
                if (j11 <= 0 || j11 * this.f14138h >= getHeight()) {
                    int height2 = getHeight();
                    if (i13 < height2) {
                        i11 += height2 - i13;
                        i13 = height2;
                    }
                } else {
                    i13 = (int) (((this.I * this.f14138h) + getHeight()) / 2.0f);
                    i11 = i13 - view.getMeasuredHeight();
                }
            }
        } else {
            if (view.getMeasuredHeight() > getHeight()) {
                if (i11 > 0) {
                    i13 -= i11;
                    i11 = 0;
                }
                if (i13 < getHeight()) {
                    i11 += getHeight() - i13;
                    i13 = getHeight();
                }
            } else {
                int height3 = (getHeight() - view.getMeasuredHeight()) / 2;
                if (i11 != height3) {
                    i13 += height3 - i11;
                    i11 = height3;
                }
            }
            if (this.f14133b == 0) {
                long j12 = this.J;
                if (j12 > 0 && j12 * this.f14138h < getWidth()) {
                    i10 = (int) ((getWidth() - (this.J * this.f14138h)) / 2.0f);
                    i12 = view.getMeasuredWidth() + i10;
                } else if (i10 > 0) {
                    i12 -= i10;
                    i10 = 0;
                }
            }
            if (this.f14133b == this.f14132a.getCount() - 1) {
                long j13 = this.J;
                if (j13 <= 0 || j13 * this.f14138h >= getWidth()) {
                    int width3 = getWidth();
                    if (i12 < width3) {
                        i10 += width3 - i12;
                        i12 = width3;
                    }
                } else {
                    i12 = (int) (((this.J * this.f14138h) + getWidth()) / 2.0f);
                    i10 = i12 - view.getMeasuredWidth();
                }
            }
        }
        return new Rect(i10, i11, i12, i13);
    }

    public final vh.f m(int i10) {
        int measuredWidth;
        int left;
        float height;
        View viewH = h(i10, false);
        if (viewH == null) {
            return new vh.f(0.0f, 1.0f);
        }
        float fJ = j(i10);
        if (P) {
            measuredWidth = viewH.getMeasuredHeight();
            left = viewH.getTop();
        } else {
            measuredWidth = viewH.getMeasuredWidth();
            left = viewH.getLeft();
        }
        int i11 = i10 + 1;
        if (i11 < this.f14132a.getCount()) {
            height = j(i11);
        } else {
            height = P ? getHeight() : getWidth();
        }
        float f10 = measuredWidth - (height - fJ);
        float f11 = fJ - left;
        if (i10 != 0) {
            int i12 = this.f14153y;
            f10 += i12;
            f11 += i12;
        }
        return new vh.f(f11, f10);
    }

    public final View n(float f10, float f11) {
        View value;
        for (Map.Entry<vh.d, View> entry : this.d.entrySet()) {
            if (entry.getKey().f17316a && (value = entry.getValue()) != null && f10 > value.getLeft() && f10 < value.getRight() && f11 > value.getTop() && f11 < value.getBottom()) {
                if (value instanceof PageView) {
                    Log.d("LanTouchPageView", ((PageView) value).getPage() + "  " + value.getLeft() + "  " + value.getTop() + "  " + value.getRight() + "  " + value.getBottom());
                }
                return value;
            }
        }
        return getDisplayedView();
    }

    public final void o(Context context) {
        this.f14142l = new GestureDetector(this);
        this.f14143m = new j(context, this);
        this.f14144n = new Scroller(context);
        this.f14145o = new x(this, this);
        this.M = context.getResources().getConfiguration().orientation;
        this.f14153y = context.getResources().getDimensionPixelSize(R.dimen.dp_4);
        this.f14154z = context.getResources().getDimensionPixelSize(R.dimen.dp_50);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i10 = this.M;
        int i11 = configuration.orientation;
        if (i10 != i11) {
            this.M = i11;
            D();
            this.f14134c = true;
            this.L = true;
            sh.d dVar = this.N;
            if (dVar != null) {
                ((PdfEditActivity.h) dVar).b();
            }
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = null;
        this.D = null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float f10;
        float f11 = this.f14138h;
        if (f11 >= 1.0f && f11 < 2.0f) {
            f10 = 2.0f;
        } else if (f11 >= 2.0f) {
            f10 = 3.0f;
            if (f11 >= 3.0f) {
                f10 = 1.0f;
            }
        } else {
            f10 = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f10);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        float x = motionEvent.getX();
        float y7 = motionEvent.getY();
        View viewH = h(this.f14133b, false);
        if (viewH != null) {
            if (x < viewH.getLeft() || x > viewH.getRight()) {
                x = viewH.getLeft() + (viewH.getMeasuredWidth() / 2.0f);
            }
            if (y7 < viewH.getTop() || y7 > viewH.getBottom()) {
                y7 = viewH.getTop() + (viewH.getMeasuredHeight() / 2.0f);
            }
            if (this.f14138h < 1.0f && getWidth() > 0 && getHeight() > 0) {
                x = (viewH.getMeasuredWidth() / 2.0f) + viewH.getLeft();
                y7 = viewH.getTop() + (viewH.getMeasuredHeight() / 2.0f);
            }
        }
        e eVar = new e(x, y7);
        valueAnimatorOfFloat.addUpdateListener(eVar);
        valueAnimatorOfFloat.addListener(eVar);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.start();
        wh.c cVar = this.F;
        if (cVar != null) {
            ((alldocumentreader.office.viewer.filereader.viewer.pdf.h) cVar).c(f10);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean onDown(MotionEvent motionEvent) {
        this.f14144n.forceFinished(true);
        this.f14151v = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100 A[PHI: r5
  0x0100: PHI (r5v3 android.view.View) = (r5v2 android.view.View), (r5v4 android.view.View) binds: [B:94:0x014f, B:79:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View viewH;
        char c4;
        View viewH2;
        char c10;
        boolean zContains;
        View displayedView;
        Scroller scroller;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Scroller scroller2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        View viewH3;
        View viewH4;
        View viewH5;
        if (!this.f14137g && (viewH = h(this.f14133b, false)) != null) {
            Rect rectK = k(viewH);
            boolean z10 = O;
            if (z10) {
                if (f10 > 1500.0f) {
                    c4 = 2;
                } else if (f10 < -1500.0f) {
                    c4 = 1;
                } else if (!P) {
                    c4 = 0;
                } else if (f11 > 4000.0f) {
                    c4 = 4;
                } else if (f11 < -4000.0f) {
                    c4 = 3;
                } else {
                    c4 = 0;
                }
            } else if (!P) {
                c4 = 0;
            } else if (f11 > 4000.0f) {
                c4 = 4;
            } else if (f11 < -4000.0f) {
                c4 = 3;
            } else {
                c4 = 0;
            }
            if (c4 != 1) {
                if (c4 != 2) {
                    if (c4 != 3) {
                        if (c4 == 4 && !f14131b0 && !z10 && P && rectK.bottom <= 0 && (viewH5 = h(this.f14133b - 1, false)) != null) {
                            K(viewH5);
                            return true;
                        }
                    } else if (!f14131b0 && !z10 && P && rectK.top >= 0 && (viewH4 = h(this.f14133b + 1, false)) != null) {
                        K(viewH4);
                        return true;
                    }
                } else if (!f14131b0 && z10 && rectK.right <= 0 && (viewH3 = h(this.f14133b - 1, false)) != null) {
                    K(viewH3);
                    return true;
                }
            } else if (!f14131b0 && z10 && rectK.left >= 0 && (viewH2 = h(this.f14133b + 1, false)) != null) {
                K(viewH2);
                return true;
            }
            this.f14147q = 0;
            this.f14146p = 0;
            Rect rect = new Rect(rectK);
            rect.inset(-100, -100);
            if (P && f14131b0) {
                displayedView = getDisplayedView();
                if (this.f14132a.getCount() <= 1) {
                    scroller2 = this.f14144n;
                    i18 = 0;
                    i19 = 0;
                    i20 = (int) f10;
                    i24 = -5000;
                    i25 = 5000;
                    i23 = (int) f11;
                    i21 = rectK.left;
                    i22 = rectK.right;
                    scroller2.fling(i18, i19, i20, i23, i21, i22, i24, i25);
                    this.f14145o.a();
                } else {
                    if (getDisplayedViewIndex() != -1 || displayedView.getBottom() >= getMeasuredHeight()) {
                        scroller = this.f14144n;
                        i10 = 0;
                        i11 = 0;
                        i12 = (int) f10;
                        i13 = (int) f11;
                        i14 = rectK.left;
                        i15 = rectK.right;
                        i16 = -5000;
                        i17 = 5000;
                        scroller.fling(i10, i11, i12, i13, i14, i15, i16, i17);
                    } else {
                        K(displayedView);
                    }
                    this.f14145o.a();
                }
            } else if (O && f14131b0) {
                displayedView = getDisplayedView();
                if (this.f14132a.getCount() <= 1) {
                    scroller2 = this.f14144n;
                    i18 = 0;
                    i19 = 0;
                    i20 = (int) f10;
                    i21 = -5000;
                    i22 = 5000;
                    i23 = (int) f11;
                    i24 = rectK.top;
                    i25 = rectK.bottom;
                    scroller2.fling(i18, i19, i20, i23, i21, i22, i24, i25);
                    this.f14145o.a();
                } else {
                    if (getDisplayedViewIndex() != -1 || displayedView.getBottom() >= getMeasuredHeight()) {
                        scroller = this.f14144n;
                        i10 = 0;
                        i11 = 0;
                        i12 = (int) f10;
                        i13 = (int) f11;
                        i14 = -5000;
                        i15 = 5000;
                        i16 = rectK.top;
                        i17 = rectK.bottom;
                        scroller.fling(i10, i11, i12, i13, i14, i15, i16, i17);
                    } else {
                        K(displayedView);
                    }
                    this.f14145o.a();
                }
            } else {
                if (Math.abs(f10) > ((double) Math.abs(f11)) * 1.5d) {
                    c10 = f10 > 0.0f ? (char) 2 : (char) 1;
                } else if (Math.abs(f11) > ((double) Math.abs(f10)) * 1.5d) {
                    c10 = f11 > 0.0f ? (char) 4 : (char) 3;
                } else {
                    c10 = 0;
                }
                if (c10 == 0) {
                    zContains = rectK.contains(0, 0);
                } else if (c10 != 1) {
                    if (c10 != 2) {
                        if (c10 != 3) {
                            if (c10 != 4) {
                                throw new NoSuchElementException();
                            }
                            if (rectK.bottom >= 0) {
                                zContains = true;
                            } else {
                                zContains = false;
                            }
                        } else if (rectK.top <= 0) {
                            zContains = true;
                        } else {
                            zContains = false;
                        }
                    } else if (rectK.right >= 0) {
                        zContains = true;
                    } else {
                        zContains = false;
                    }
                } else if (rectK.left <= 0) {
                    zContains = true;
                } else {
                    zContains = false;
                }
                if (zContains && rect.contains(0, 0)) {
                    this.f14144n.fling(0, 0, (int) f10, (int) f11, rectK.left, rectK.right, rectK.top, rectK.bottom);
                    this.f14145o.a();
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0348 A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0358 A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x036a A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x037e A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x012a A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132 A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0163  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x021e A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0233 A[Catch: OutOfMemoryError -> 0x0387, LOOP:3: B:89:0x022d->B:91:0x0233, LOOP_END, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x026f A[Catch: OutOfMemoryError -> 0x0387, TryCatch #0 {OutOfMemoryError -> 0x0387, blocks: (B:8:0x0014, B:10:0x001a, B:12:0x0023, B:14:0x0027, B:16:0x002b, B:18:0x002f, B:20:0x0035, B:21:0x0038, B:22:0x003b, B:23:0x0045, B:25:0x004b, B:26:0x005a, B:30:0x0065, B:32:0x0071, B:35:0x0076, B:37:0x007c, B:39:0x0082, B:41:0x0086, B:55:0x00c6, B:56:0x0124, B:58:0x012a, B:60:0x0132, B:62:0x0136, B:64:0x013a, B:66:0x0167, B:68:0x016b, B:70:0x016f, B:71:0x0192, B:73:0x0196, B:75:0x019a, B:77:0x01cd, B:79:0x01d1, B:81:0x01d5, B:84:0x020f, B:86:0x021a, B:93:0x025e, B:94:0x0269, B:96:0x026f, B:98:0x0277, B:100:0x027b, B:102:0x027f, B:103:0x02a2, B:105:0x02a6, B:107:0x02aa, B:108:0x02cd, B:110:0x02d1, B:112:0x02d5, B:113:0x0307, B:115:0x030b, B:117:0x030f, B:118:0x0341, B:120:0x0348, B:123:0x0354, B:125:0x0358, B:126:0x036a, B:128:0x0373, B:130:0x0377, B:132:0x037e, B:133:0x0383, B:88:0x021e, B:89:0x022d, B:91:0x0233, B:92:0x0259, B:42:0x008b, B:44:0x009e, B:43:0x0093, B:45:0x00a2, B:47:0x00ab, B:49:0x00b1, B:51:0x00b5, B:53:0x00bf), top: B:139:0x0014 }] */
    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int left;
        int i14;
        View view;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Point point;
        int i21;
        int i22;
        List<View> nextViews;
        Iterator<View> it;
        int measuredWidth;
        View view2;
        List<View> list;
        int i23;
        int measuredHeight;
        int measuredWidth2;
        sh.d dVar;
        int count;
        View next;
        int top;
        super.onLayout(z10, i10, i11, i12, i13);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        try {
            if (isInEditMode()) {
                return;
            }
            View viewH = h(this.f14133b, false);
            if (viewH != null && (this.f14139i != 0 || this.f14140j != 0)) {
                if (f14131b0 && p()) {
                    this.f14133b = 0;
                } else {
                    e(viewH);
                }
            }
            Iterator<Map.Entry<vh.d, View>> it2 = this.d.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getKey().f17316a = false;
            }
            boolean z11 = h(this.f14133b, true) == null;
            View viewI = i(this.f14133b);
            Point pointL = L(viewI);
            if (z11 || this.f14134c) {
                this.f14134c = false;
                A();
                if (f14131b0) {
                    if (p() && this.f14133b != 0) {
                        this.f14133b = 0;
                        viewI = i(0);
                    }
                    view = viewI;
                    i15 = 0;
                    i16 = 0;
                } else {
                    left = pointL.x;
                    i14 = pointL.y;
                }
                this.f14140j = 0;
                this.f14139i = 0;
                Rect rectL = l(view, i15, i16, view.getMeasuredWidth() + i15, view.getMeasuredHeight() + i16);
                i17 = rectL.left;
                i18 = rectL.top;
                i19 = rectL.right;
                i20 = rectL.bottom;
                view.layout(i17, i18, i19, i20);
                Point pointO = O(view);
                int i24 = this.f14154z;
                point = new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, i24), Math.max((getHeight() - view.getMeasuredHeight()) / 2, i24));
                i21 = i17 - pointO.x;
                i22 = i18 - pointO.y;
                int measuredHeight2 = this.f14153y;
                nextViews = getNextViews();
                it = nextViews.iterator();
                measuredWidth = measuredHeight2;
                while (it.hasNext()) {
                    next = it.next();
                    if (next != null) {
                        if (!P && f14131b0) {
                            int i25 = O(next).x;
                            next.layout(i25 + i21, i20 + measuredHeight2, i25 + next.getMeasuredWidth() + i21, i20 + next.getMeasuredHeight() + measuredHeight2);
                            measuredHeight2 += next.getMeasuredHeight() + this.f14153y;
                        }
                        if (O && f14131b0) {
                            Point pointO2 = O(next);
                            next.layout(i19 + measuredWidth, pointO2.y + i22, next.getMeasuredWidth() + i19 + measuredWidth, pointO2.y + next.getMeasuredHeight() + i22);
                            measuredWidth += next.getMeasuredWidth() + this.f14153y;
                        }
                        if (!P && !f14131b0) {
                            Point pointN = N(this.f14154z, next);
                            int i26 = pointN.x;
                            next.layout(i26 + i21, point.y + i20 + pointN.y + measuredHeight2, i26 + next.getMeasuredWidth() + i21, point.y + i20 + pointN.y + measuredHeight2 + next.getMeasuredHeight());
                            measuredHeight2 += next.getMeasuredHeight() + this.f14153y;
                        }
                        if (!O && !f14131b0) {
                            Point pointM = M(this.f14154z, next);
                            int i27 = point.x + i19 + pointM.x + measuredWidth;
                            next.layout(i27, pointM.y + i22, next.getMeasuredWidth() + i27, pointM.y + next.getMeasuredHeight() + i22);
                            measuredWidth = next.getMeasuredWidth() + this.f14153y + measuredWidth;
                        }
                    } else {
                        view = view;
                        nextViews = nextViews;
                        it = it;
                    }
                    it = it;
                    nextViews = nextViews;
                    view = view;
                }
                view2 = view;
                list = nextViews;
                f();
                i23 = this.f14139i;
                if (i23 == 0 || this.f14140j != 0) {
                    i17 += i23;
                    int i28 = this.f14140j;
                    i18 += i28;
                    view2.layout(i17, i18, i19 + i23, i20 + i28);
                    for (View view3 : list) {
                        view3.layout(view3.getLeft() + this.f14139i, view3.getTop() + this.f14140j, view3.getRight() + this.f14139i, view3.getBottom() + this.f14140j);
                    }
                    this.f14139i = 0;
                    this.f14140j = 0;
                }
                measuredHeight = this.f14153y;
                measuredWidth2 = measuredHeight;
                for (View view4 : getPreviousViews()) {
                    if (view4 == null) {
                        if (P && f14131b0) {
                            Point pointO3 = O(view4);
                            view4.layout(pointO3.x + i21, (i18 - view4.getMeasuredHeight()) - measuredHeight, pointO3.x + view4.getMeasuredWidth() + i21, i18 - measuredHeight);
                            measuredHeight += view4.getMeasuredHeight() + this.f14153y;
                        }
                        if (O && f14131b0) {
                            Point pointO4 = O(view4);
                            int measuredWidth3 = (i17 - view4.getMeasuredWidth()) - measuredWidth2;
                            int i29 = pointO4.y;
                            view4.layout(measuredWidth3, i29 + i22, i17 - measuredWidth2, i29 + view4.getMeasuredHeight() + i22);
                            measuredWidth2 = view4.getMeasuredWidth() + this.f14153y + measuredWidth2;
                        }
                        if (P && !f14131b0) {
                            Point pointN2 = N(this.f14154z, view4);
                            view4.layout(pointN2.x + i21, (((i18 - point.y) - pointN2.y) - view4.getMeasuredHeight()) - measuredHeight, pointN2.x + view4.getMeasuredWidth() + i21, ((i18 - point.y) - pointN2.y) - measuredHeight);
                            measuredHeight = view4.getMeasuredHeight() + this.f14153y + measuredHeight;
                        }
                        if (!O && !f14131b0) {
                            Point pointM2 = M(this.f14154z, view4);
                            int measuredWidth4 = (((i17 - point.x) - pointM2.x) - measuredWidth2) - view4.getMeasuredWidth();
                            int i30 = pointM2.y;
                            view4.layout(measuredWidth4, i30 + i22, ((i17 - point.x) - pointM2.x) - measuredWidth2, i30 + view4.getMeasuredHeight() + i22);
                            measuredWidth2 += view4.getMeasuredWidth() + this.f14153y;
                        }
                    }
                }
                d();
                if (this.t != null) {
                    count = this.f14132a.getCount();
                    if (this.G && count > 0) {
                        if (f14131b0) {
                            wh.d dVar2 = this.t;
                            int i31 = this.f14133b;
                            dVar2.setScroll((i31 + m(i31).f17323b) / count);
                        } else {
                            this.t.a(this.f14133b);
                        }
                    }
                }
                if (z10 && this.L) {
                    this.L = false;
                    dVar = this.N;
                    if (dVar != null) {
                        ((PdfEditActivity.h) dVar).a();
                    }
                }
                invalidate();
            }
            if (viewI.getLeft() != 0 || viewI.getTop() != 0) {
                left = viewI.getLeft() + this.f14139i;
                top = viewI.getTop();
            } else if (f14131b0) {
                left = this.f14139i;
                i14 = this.f14140j;
            } else {
                left = pointL.x + this.f14139i;
                top = pointL.y;
            }
            i14 = top + this.f14140j;
            view = viewI;
            i16 = i14;
            i15 = left;
            this.f14140j = 0;
            this.f14139i = 0;
            Rect rectL2 = l(view, i15, i16, view.getMeasuredWidth() + i15, view.getMeasuredHeight() + i16);
            i17 = rectL2.left;
            i18 = rectL2.top;
            i19 = rectL2.right;
            i20 = rectL2.bottom;
            view.layout(i17, i18, i19, i20);
            Point pointO5 = O(view);
            int i210 = this.f14154z;
            point = new Point(Math.max((getWidth() - view.getMeasuredWidth()) / 2, i210), Math.max((getHeight() - view.getMeasuredHeight()) / 2, i210));
            i21 = i17 - pointO5.x;
            i22 = i18 - pointO5.y;
            int measuredHeight3 = this.f14153y;
            nextViews = getNextViews();
            it = nextViews.iterator();
            measuredWidth = measuredHeight3;
            while (it.hasNext()) {
                next = it.next();
                if (next != null) {
                    if (!P) {
                    }
                    if (O) {
                        Point pointO6 = O(next);
                        next.layout(i19 + measuredWidth, pointO6.y + i22, next.getMeasuredWidth() + i19 + measuredWidth, pointO6.y + next.getMeasuredHeight() + i22);
                        measuredWidth += next.getMeasuredWidth() + this.f14153y;
                    }
                    if (!P) {
                    }
                    if (!O) {
                    }
                } else {
                    view = view;
                    nextViews = nextViews;
                    it = it;
                }
                it = it;
                nextViews = nextViews;
                view = view;
            }
            view2 = view;
            list = nextViews;
            f();
            i23 = this.f14139i;
            if (i23 == 0) {
                i17 += i23;
                int i211 = this.f14140j;
                i18 += i211;
                view2.layout(i17, i18, i19 + i23, i20 + i211);
                while (r0.hasNext()) {
                    view3.layout(view3.getLeft() + this.f14139i, view3.getTop() + this.f14140j, view3.getRight() + this.f14139i, view3.getBottom() + this.f14140j);
                }
                this.f14139i = 0;
                this.f14140j = 0;
            } else {
                i17 += i23;
                int i212 = this.f14140j;
                i18 += i212;
                view2.layout(i17, i18, i19 + i23, i20 + i212);
                while (r0.hasNext()) {
                    view3.layout(view3.getLeft() + this.f14139i, view3.getTop() + this.f14140j, view3.getRight() + this.f14139i, view3.getBottom() + this.f14140j);
                }
                this.f14139i = 0;
                this.f14140j = 0;
            }
            measuredHeight = this.f14153y;
            measuredWidth2 = measuredHeight;
            while (r3.hasNext()) {
                if (view4 == null) {
                    if (P) {
                        Point pointO7 = O(view4);
                        view4.layout(pointO7.x + i21, (i18 - view4.getMeasuredHeight()) - measuredHeight, pointO7.x + view4.getMeasuredWidth() + i21, i18 - measuredHeight);
                        measuredHeight += view4.getMeasuredHeight() + this.f14153y;
                    }
                    if (O) {
                        Point pointO8 = O(view4);
                        int measuredWidth5 = (i17 - view4.getMeasuredWidth()) - measuredWidth2;
                        int i213 = pointO8.y;
                        view4.layout(measuredWidth5, i213 + i22, i17 - measuredWidth2, i213 + view4.getMeasuredHeight() + i22);
                        measuredWidth2 = view4.getMeasuredWidth() + this.f14153y + measuredWidth2;
                    }
                    if (P) {
                        Point pointN3 = N(this.f14154z, view4);
                        view4.layout(pointN3.x + i21, (((i18 - point.y) - pointN3.y) - view4.getMeasuredHeight()) - measuredHeight, pointN3.x + view4.getMeasuredWidth() + i21, ((i18 - point.y) - pointN3.y) - measuredHeight);
                        measuredHeight = view4.getMeasuredHeight() + this.f14153y + measuredHeight;
                    }
                    if (!O) {
                    }
                }
            }
            d();
            if (this.t != null) {
                count = this.f14132a.getCount();
                if (this.G) {
                    if (f14131b0) {
                        wh.d dVar3 = this.t;
                        int i32 = this.f14133b;
                        dVar3.setScroll((i32 + m(i32).f17323b) / count);
                    } else {
                        this.t.a(this.f14133b);
                    }
                }
            }
            if (z10) {
                this.L = false;
                dVar = this.N;
                if (dVar != null) {
                    ((PdfEditActivity.h) dVar).a();
                }
            }
            invalidate();
        } catch (OutOfMemoryError unused) {
            if (this.K) {
                return;
            }
            this.K = true;
            AlertDialog alertDialogCreate = new AlertDialog.Builder(getContext()).create();
            alertDialogCreate.setMessage("Out of memory during layout");
            alertDialogCreate.setButton(-3, "OK", new a());
            alertDialogCreate.show();
        }
    }

    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            s(getChildAt(i12));
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        View viewH;
        wh.a aVar;
        ZjScrollHandle2 zjScrollHandle2;
        ViewGroup viewGroup;
        Runnable nVar;
        int i10 = 1;
        if (this.f14137g || (viewH = h(this.f14133b, false)) == null) {
            return true;
        }
        this.f14139i = (int) (this.f14139i - f10);
        this.f14140j = (int) (this.f14140j - f11);
        int i11 = 2;
        if (f14131b0) {
            long j10 = this.J;
            if (j10 > 0 && j10 * this.f14138h < getWidth()) {
                this.f14139i = 0;
            }
            long j11 = this.I;
            if (j11 > 0 && j11 * this.f14138h < getHeight()) {
                this.f14140j = 0;
            }
            if (motionEvent2.getPointerCount() == 1 && (aVar = this.E) != null) {
                int i12 = this.f14140j;
                final PDFPreviewActivity.c cVar = (PDFPreviewActivity.c) aVar;
                PDFPreviewActivity pDFPreviewActivity = PDFPreviewActivity.this;
                if (!pDFPreviewActivity.C0 && !pDFPreviewActivity.f1261n0) {
                    if (System.currentTimeMillis() - cVar.f1286a > 100) {
                        cVar.f1286a = System.currentTimeMillis();
                        pDFPreviewActivity.F0();
                    }
                    if (pDFPreviewActivity.F0 && !pDFPreviewActivity.f1265p0 && (zjScrollHandle2 = pDFPreviewActivity.I) != null && zjScrollHandle2.getVerticalPercent() > 0.0f && pDFPreviewActivity.I.getVerticalPercent() < 1.0f) {
                        if (i12 > 0) {
                            if (pDFPreviewActivity.A.getVisibility() == 8) {
                                pDFPreviewActivity.f1265p0 = true;
                                ViewGroup viewGroup2 = pDFPreviewActivity.A;
                                int dimensionPixelSize = pDFPreviewActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize);
                                k kVar = new k(cVar, i11);
                                alldocumentreader.office.viewer.filereader.viewer.pdf.d dVar = new alldocumentreader.office.viewer.filereader.viewer.pdf.d(cVar, i10);
                                kotlin.jvm.internal.f.f(viewGroup2, fd.b.t("BGkLdw==", "1zkE5Lgt"));
                                ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat.setDuration(450L);
                                valueAnimatorOfFloat.addUpdateListener(new r.i(layoutParams, dimensionPixelSize, viewGroup2));
                                valueAnimatorOfFloat.addListener(new r.k(viewGroup2, kVar, dVar));
                                valueAnimatorOfFloat.start();
                                Boolean bool = Boolean.TRUE;
                                pDFPreviewActivity.k0(bool, bool);
                                viewGroup = pDFPreviewActivity.A;
                                nVar = new a.c(cVar, 6);
                                viewGroup.postDelayed(nVar, 500L);
                            }
                        } else if (i12 < 0 && pDFPreviewActivity.A.getVisibility() == 0) {
                            pDFPreviewActivity.f1265p0 = true;
                            ViewGroup viewGroup3 = pDFPreviewActivity.A;
                            int dimensionPixelSize2 = pDFPreviewActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize);
                            alldocumentreader.office.viewer.filereader.viewer.pdf.b bVar = new alldocumentreader.office.viewer.filereader.viewer.pdf.b(cVar, i10);
                            lh.a aVar2 = new lh.a() { // from class: alldocumentreader.office.viewer.filereader.viewer.pdf.r
                                @Override // lh.a
                                public final Object invoke() {
                                    e0 e0Var = PDFPreviewActivity.this.t;
                                    if (e0Var == null) {
                                        return null;
                                    }
                                    e0Var.setSkipLoad(false);
                                    return null;
                                }
                            };
                            kotlin.jvm.internal.f.f(viewGroup3, fd.b.t("BGkLdw==", "nJhpuz95"));
                            ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat2.setDuration(450L);
                            valueAnimatorOfFloat2.addUpdateListener(new r.h(layoutParams2, dimensionPixelSize2, viewGroup3));
                            valueAnimatorOfFloat2.addListener(new r.j(viewGroup3, bVar, aVar2));
                            valueAnimatorOfFloat2.start();
                            pDFPreviewActivity.k0(Boolean.FALSE, Boolean.TRUE);
                            viewGroup = pDFPreviewActivity.A;
                            nVar = new alldocumentreader.office.viewer.filereader.viewer.pdf.n(cVar, i11);
                            viewGroup.postDelayed(nVar, 500L);
                        }
                    }
                }
            }
        } else {
            int iMax = Math.max((getWidth() - viewH.getMeasuredWidth()) / 2, 0);
            int iMin = Math.min((viewH.getMeasuredWidth() + getWidth()) / 2, getWidth());
            int iMax2 = Math.max((getHeight() - viewH.getMeasuredHeight()) / 2, 0);
            int iMin2 = Math.min((viewH.getMeasuredHeight() + getHeight()) / 2, getHeight());
            if (O && ((this.f14133b == 0 && viewH.getLeft() >= iMax && f10 < 0.0f) || (this.f14133b == this.f14132a.getCount() - 1 && viewH.getRight() <= iMin && f10 > 0.0f))) {
                this.f14139i = 0;
            }
            if (P && ((this.f14133b == 0 && viewH.getTop() >= iMax2 && f11 < 0.0f) || (this.f14133b == this.f14132a.getCount() - 1 && viewH.getBottom() <= iMin2 && f11 > 0.0f))) {
                this.f14140j = 0;
            }
        }
        requestLayout();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        PageView.f14079b0 = new Point(i10, i11);
        Adapter adapter = this.f14132a;
        if (adapter instanceof PDFPageAdapter) {
            m repository = ((PDFPageAdapter) adapter).getRepository();
            synchronized (repository) {
                repository.f16362b = i10;
                repository.f16363c = i11;
                SparseArray<vh.c> sparseArray = repository.f16361a;
                int size = sparseArray.size();
                for (int i14 = 0; i14 < size; i14++) {
                    vh.c cVarValueAt = sparseArray.valueAt(i14);
                    if (cVarValueAt != null) {
                        repository.a(cVarValueAt);
                    }
                }
            }
        }
        Adapter adapter2 = this.f14132a;
        if (adapter2 == null || adapter2.getCount() <= 20) {
            F();
            H();
        } else {
            if (i10 != i12) {
                this.A = i10 / this.f14132a.getCount();
                this.x.clear();
            }
            if (i11 != i13) {
                this.B = i11 / this.f14132a.getCount();
                this.f14152w.clear();
            }
        }
        if (i10 != i12 || i11 != i13) {
            G();
        }
        this.C = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.G = true;
        this.f14143m.c(motionEvent);
        if (this.f14137g) {
            return true;
        }
        this.f14142l.onTouchEvent(motionEvent);
        if ((motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) == 0) {
            this.f14136f = true;
        }
        if ((motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) == 1) {
            View viewH = h(this.f14133b, false);
            if (viewH != null) {
                if (this.f14144n.isFinished()) {
                    if (!f14131b0) {
                        K(viewH);
                    } else if ((!P || getDisplayedViewIndex() != 0 || viewH.getTop() <= 0) && O && getDisplayedViewIndex() == 0) {
                        viewH.getLeft();
                    }
                    if (!this.f14151v) {
                        A();
                    }
                }
                if (P && f14131b0 && getDisplayedViewIndex() == this.f14132a.getCount() - 1) {
                    viewH.getBottom();
                    getMeasuredHeight();
                }
                if (O && f14131b0 && getDisplayedViewIndex() == this.f14132a.getCount() - 1) {
                    viewH.getRight();
                    getMeasuredWidth();
                }
            }
            this.f14136f = false;
        }
        if ((motionEvent.getAction() & FunctionEval.FunctionID.EXTERNAL_FUNC) != 1) {
            motionEvent.getAction();
        }
        requestLayout();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final boolean p() {
        long j10;
        if (!f14131b0) {
            return false;
        }
        if (!P) {
            if (!P) {
                return false;
            }
            j10 = this.J;
            return j10 > 0 ? false : false;
        }
        long j11 = this.I;
        if (j11 <= 0 || j11 * this.f14138h >= getHeight()) {
            if (!P) {
                return false;
            }
            j10 = this.J;
            if (j10 > 0 || j10 * this.f14138h >= getWidth()) {
            }
        }
        return true;
    }

    public final boolean q() {
        Adapter adapter;
        return ((f14131b0 && p()) || (adapter = this.f14132a) == null || adapter.getCount() <= 1) ? false : true;
    }

    public final boolean r() {
        Adapter adapter;
        return (p() || (adapter = this.f14132a) == null || adapter.getCount() <= 1) ? false : true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f14144n.isFinished()) {
            if (this.f14136f) {
                return;
            }
            A();
            return;
        }
        this.f14144n.computeScrollOffset();
        int currX = this.f14144n.getCurrX();
        int currY = this.f14144n.getCurrY();
        this.f14139i = (currX - this.f14146p) + this.f14139i;
        this.f14140j = (currY - this.f14147q) + this.f14140j;
        this.f14146p = currX;
        this.f14147q = currY;
        requestLayout();
        this.f14145o.a();
    }

    public final void s(View view) {
        view.measure(0, 0);
        if (this.f14141k) {
            view.measure(view.getMeasuredWidth() | 1073741824, 1073741824 | view.getMeasuredHeight());
        } else {
            view.measure(((int) (view.getMeasuredWidth() * this.f14138h)) | 1073741824, 1073741824 | ((int) (view.getMeasuredHeight() * this.f14138h)));
            x(view, Float.valueOf(this.f14138h));
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(Adapter adapter) {
        this.f14132a = adapter;
        D();
        Adapter adapter2 = this.f14132a;
        if (adapter2 instanceof PDFPageAdapter) {
            ((PDFPageAdapter) adapter2).loadAllPageSizeIfNeed(20, new b());
        }
    }

    public void setDisplayedViewIndex(int i10) {
        I(i10, true);
    }

    public void setOnPageOperateListener(sh.c cVar) {
        this.D = cVar;
    }

    public void setOnPageOrientationChangeListener(sh.d dVar) {
        this.N = dVar;
    }

    public void setOnPageScrollListener(wh.a aVar) {
        this.E = aVar;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i10) {
        throw new UnsupportedOperationException(getContext().getString(R.string.not_supported));
    }

    public void setSkipLoad(boolean z10) {
        this.f14150u = z10;
    }

    public void setZoomChangeListener(wh.c cVar) {
        this.F = cVar;
    }

    public void t(int i10, View view) {
    }

    public void u(String str) {
    }

    public void v(int i10) {
    }

    public void w(int i10) {
        Adapter adapter = this.f14132a;
        if (adapter instanceof PDFPageAdapter) {
            ((PDFPageAdapter) adapter).onMoveToChild(i10);
        }
    }

    public void x(View view, Float f10) {
    }

    public void y(View view) {
    }

    public void z(View view) {
    }
}
