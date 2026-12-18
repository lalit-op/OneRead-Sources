package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Map;
import th.w;

/* JADX INFO: loaded from: classes2.dex */
public class PDFReaderView extends ReaderView {

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ int f14049z0 = 0;
    public final Context c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f14050d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Mode f14051e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f14052f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f14053g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f14054h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public PageView f14055i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f14056j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f14057k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public sh.e f14058l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final sh.a f14059m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f14060n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public MotionEvent f14061o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public MotionEvent f14062p0;
    public MotionEvent q0;
    public boolean r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f14063s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f14064t0;
    public float u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f14065v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public float f14066w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f14067x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public float f14068y0;

    public enum Mode {
        Viewing,
        Selecting,
        Drawing
    }

    public class a extends th.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (Map.Entry<vh.d, View> entry : PDFReaderView.this.d.entrySet()) {
                if (entry.getKey().f17316a) {
                    ((f) ((View) entry.getValue())).q();
                }
            }
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14072a;

        static {
            int[] iArr = new int[Mode.values().length];
            f14072a = iArr;
            try {
                iArr[Mode.Viewing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14072a[Mode.Selecting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14072a[Mode.Drawing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PDFReaderView(Context context) {
        super(context);
        this.f14050d0 = false;
        this.f14051e0 = Mode.Viewing;
        this.f14052f0 = false;
        this.f14054h0 = -1L;
        this.f14056j0 = -1;
        this.f14060n0 = false;
        this.f14065v0 = -1.0f;
        this.f14066w0 = -1.0f;
        this.f14067x0 = -1.0f;
        this.f14068y0 = -1.0f;
        if (context instanceof sh.a) {
            this.f14059m0 = (sh.a) context;
        }
        this.c0 = context;
        Z();
    }

    public PDFReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14050d0 = false;
        this.f14051e0 = Mode.Viewing;
        this.f14052f0 = false;
        this.f14054h0 = -1L;
        this.f14056j0 = -1;
        this.f14060n0 = false;
        this.f14065v0 = -1.0f;
        this.f14066w0 = -1.0f;
        this.f14067x0 = -1.0f;
        this.f14068y0 = -1.0f;
        this.c0 = context;
        Z();
    }

    public void P() {
    }

    public void Q() {
    }

    public void R(Hit hit) {
    }

    public void S() {
    }

    public void T() {
    }

    public void U() {
    }

    public void V() {
    }

    public final void W() {
        PageView pageView = (PageView) getFocusView();
        sh.e eVar = this.f14058l0;
        if (eVar == null || pageView == null) {
            return;
        }
        ((PdfEditActivity) eVar).c1(th.a.a(pageView.f14082b) != null && th.a.a(pageView.f14082b).size() > 0, th.a.b(pageView.f14082b) != null && th.a.b(pageView.f14082b).size() > 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(pageView.f14082b);
        sb2.append("  ");
        sb2.append(th.a.a(pageView.f14082b) != null && th.a.a(pageView.f14082b).size() > 0);
        sb2.append("  ");
        sb2.append(th.a.b(pageView.f14082b) != null && th.a.b(pageView.f14082b).size() > 0);
        Log.d("Lanrefresh", sb2.toString());
    }

    public final void X(int i10, long j10) {
        w.f16380b = i10;
        setCurrentSearchBoxIdx(j10);
    }

    public final void Y() {
        PageView pageView;
        if (this.f14054h0 < 0 || s2.b.f15972e == null || getDisplayedViewIndex() != s2.b.f15972e.f15974b || (pageView = (PageView) getDisplayedView()) == null) {
            return;
        }
        pageView.setCurrentSearchBoxIdx(this.f14054h0);
    }

    public final void Z() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.c0.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = (int) displayMetrics.xdpi;
        this.f14053g0 = i10;
        if (i10 < 100) {
            this.f14053g0 = 100;
        }
        int i11 = this.f14053g0;
        int i12 = displayMetrics.widthPixels;
        if (i11 > i12 / 5) {
            this.f14053g0 = i12 / 5;
        }
    }

    @Override // lib.zj.pdfeditor.ReaderView, lib.zj.pdfeditor.j.a
    public final void c(j jVar) {
        this.f14052f0 = true;
        super.c(jVar);
    }

    public int getAcceptModeToPageView() {
        f fVar = (f) getDisplayedView();
        if (fVar != null) {
            return fVar.getAcceptModeToPageView();
        }
        return -1;
    }

    @Override // lib.zj.pdfeditor.ReaderView
    public View getFocusView() {
        int i10 = this.f14056j0;
        return i10 == -1 ? super.getFocusView() : i(i10);
    }

    public Mode getmMode() {
        return this.f14051e0;
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        super.onDown(motionEvent);
        return true;
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (c.f14072a[this.f14051e0.ordinal()] != 1) {
            return true;
        }
        V();
        super.onFling(motionEvent, motionEvent2, f10, f11);
        return true;
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Y();
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        S();
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        MotionEvent motionEvent3;
        MotionEvent motionEvent4;
        MotionEvent motionEvent5;
        KeyEvent.Callback displayedView = getDisplayedView();
        f fVar = displayedView != null ? (f) displayedView : null;
        this.f14151v = false;
        int i10 = c.f14072a[this.f14051e0.ordinal()];
        if (i10 == 1) {
            if (!this.f14052f0) {
                P();
            }
            super.onScroll(motionEvent, motionEvent2, f10, f11);
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return true;
            }
            if (motionEvent.getPointerCount() <= 1 && motionEvent2.getPointerCount() <= 1) {
                return true;
            }
            super.onScroll(motionEvent, motionEvent2, f10, f11);
            return true;
        }
        if (this.q0 != null && (motionEvent3 = this.f14062p0) != null) {
            if (motionEvent3.getY() <= this.q0.getY()) {
                motionEvent4 = this.f14062p0;
                motionEvent5 = this.q0;
            } else {
                motionEvent4 = this.q0;
                motionEvent5 = this.f14062p0;
            }
            if ((motionEvent.getY() < motionEvent5.getY() && motionEvent.getY() > motionEvent4.getY()) || ((motionEvent4.getY() != motionEvent5.getY() && motionEvent.getY() == motionEvent4.getY() && motionEvent.getX() >= motionEvent4.getX()) || ((motionEvent4.getY() != motionEvent5.getY() && motionEvent.getY() == motionEvent5.getY() && motionEvent.getX() < motionEvent5.getX()) || (motionEvent4.getY() == motionEvent5.getY() && motionEvent.getY() == motionEvent4.getY() && motionEvent.getX() >= motionEvent4.getX() && motionEvent.getX() < motionEvent5.getX())))) {
                Log.i("ReaderView PDF:", "onScroll:[向下]  起点在上次矩形内时，从上次起点到这次终点");
                if (fVar != null) {
                    if (motionEvent.getY() <= motionEvent2.getY()) {
                        fVar.e(motionEvent4.getX(), motionEvent4.getY(), motionEvent2.getX(), motionEvent2.getY());
                        this.r0 = false;
                        this.f14063s0 = true;
                    } else {
                        fVar.e(motionEvent5.getX(), motionEvent5.getY(), motionEvent2.getX(), motionEvent2.getY());
                        this.r0 = true;
                        this.f14063s0 = false;
                    }
                }
            } else if (fVar != null) {
                Log.i("ReaderView PDF:", "onScroll: [向下] 常规滑动");
                fVar.e(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY());
                this.r0 = true;
                this.f14063s0 = true;
            }
        } else if (fVar != null) {
            Log.i("ReaderView PDF:", "onScroll: 首次常规滑动");
            fVar.e(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY());
            this.f14063s0 = true;
            this.r0 = true;
        }
        return true;
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Hit hitO;
        LinkInfo linkInfoG;
        Hit hit = Hit.Nothing;
        f fVar = (f) n(motionEvent.getX(), motionEvent.getY());
        U();
        if (this.f14051e0 != Mode.Viewing || this.f14052f0) {
            return false;
        }
        Log.i("testt", "onSingleTapConfirmed: ");
        if (this.f14057k0) {
            Log.i("testt", "onSingleTapConfirmed: Mode.Selecting");
            hitO = fVar != null ? fVar.o(motionEvent.getX(), motionEvent.getY()) : null;
            if (hitO != null) {
                R(hitO);
            }
        } else {
            hitO = hit;
        }
        if (hitO != hit) {
            return false;
        }
        if (this.f14050d0 && fVar != null && (linkInfoG = fVar.g(motionEvent.getX(), motionEvent.getY())) != null) {
            linkInfoG.setLinkHighlighting(true);
            fVar.n();
            linkInfoG.acceptVisitor(new a());
            postDelayed(new alldocumentreader.office.viewer.filereader.main.a(15, linkInfoG, fVar), 400L);
            return false;
        }
        if (motionEvent.getX() < this.f14053g0 || motionEvent.getX() > super.getWidth() - this.f14053g0 || motionEvent.getY() < this.f14053g0 || motionEvent.getY() > super.getHeight() - this.f14053g0) {
            T();
            return false;
        }
        Log.i("testt", "onSingleTapConfirmed:onDocSingleClick ");
        Q();
        return false;
    }

    @Override // lib.zj.pdfeditor.ReaderView, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        wh.d dVar = this.t;
        if (dVar != null) {
            dVar.setupLayout(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:75:0x017a  */
    @Override // lib.zj.pdfeditor.ReaderView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        String str;
        MotionEvent motionEvent3;
        MotionEvent motionEvent4;
        MotionEvent motionEvent5;
        int i10;
        f fVar;
        float fAtan2;
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f14060n0 = false;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.f14056j0 = -1;
                if (motionEvent.getPointerCount() == 2) {
                    this.f14065v0 = -1.0f;
                    this.f14066w0 = -1.0f;
                    this.f14067x0 = -1.0f;
                    this.f14068y0 = -1.0f;
                }
                if (!this.f14060n0) {
                    this.f14060n0 = true;
                    f fVar2 = (f) n(motionEvent.getX(0), motionEvent.getY(0));
                    if (fVar2 != null) {
                        fVar2.l();
                    }
                }
            }
        } else if (motionEvent.getPointerCount() >= 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            int iFindPointerIndex2 = motionEvent.findPointerIndex(motionEvent.getPointerId(1));
            if (this.f14065v0 == -1.0f && this.f14066w0 == -1.0f) {
                this.f14065v0 = motionEvent.getX(iFindPointerIndex);
                this.f14066w0 = motionEvent.getY(iFindPointerIndex);
            }
            float fAtan3 = 0.0f;
            if (this.f14065v0 == motionEvent.getX(iFindPointerIndex) || this.f14066w0 == motionEvent.getY(iFindPointerIndex)) {
                fAtan2 = 0.0f;
            } else {
                fAtan2 = (float) ((Math.atan2(motionEvent.getX(iFindPointerIndex) - this.f14065v0, motionEvent.getY(iFindPointerIndex) - this.f14066w0) * 180.0d) / 3.141592653589793d);
            }
            if (this.f14067x0 == -1.0f && this.f14068y0 == -1.0f) {
                this.f14067x0 = motionEvent.getX(iFindPointerIndex2);
                this.f14068y0 = motionEvent.getY(iFindPointerIndex2);
            }
            if (this.f14067x0 != motionEvent.getX(iFindPointerIndex2) && this.f14068y0 != motionEvent.getY(iFindPointerIndex2)) {
                fAtan3 = (float) ((Math.atan2(motionEvent.getX(iFindPointerIndex2) - this.f14067x0, motionEvent.getY(iFindPointerIndex2) - this.f14068y0) * 180.0d) / 3.141592653589793d);
            }
            this.H = Math.abs(fAtan3 - fAtan2) <= 45.0f;
        }
        Mode mode = this.f14051e0;
        Mode mode2 = Mode.Drawing;
        sh.a aVar = this.f14059m0;
        if (mode == mode2 && !this.f14060n0) {
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                PageView pageView = (PageView) n(x, y7);
                if (pageView != null) {
                    this.f14056j0 = pageView.getPage();
                    float width = (pageView.f14084e * pageView.getWidth()) / pageView.f14083c.x;
                    float left = (x - pageView.getLeft()) / width;
                    float top = (y7 - pageView.getTop()) / width;
                    pageView.t();
                    pageView.N = th.a.a(pageView.f14082b).size();
                    vh.a aVar2 = new vh.a();
                    aVar2.f17304a.add(new PointF(left, top));
                    Log.d("YMT", "0318>>>>>>>>>>>>>mode_paint=" + pageView.O);
                    aVar2.f17305b = pageView.f14085f;
                    aVar2.d = pageView.f14084e;
                    if (pageView.O == 0) {
                        uh.a aVar3 = uh.a.C0207a.f16784a;
                        aVar2.f17306c = aVar3.f16783b;
                        i10 = aVar3.f16782a;
                    } else {
                        aVar2.f17306c = 7.0f;
                        i10 = -1;
                    }
                    aVar2.f17307e = i10;
                    th.a.a(pageView.f14082b).add(aVar2);
                    pageView.z();
                    this.f14055i0 = pageView;
                }
                this.f14064t0 = x;
                this.u0 = y7;
                if (aVar != null) {
                    aVar.A(0, this.f14051e0.ordinal());
                }
            } else if (action == 1) {
                fVar = (f) this.f14055i0;
                if (fVar != null) {
                    th.a.f16349b.put(Integer.valueOf(fVar.getPage()), new ArrayList<>());
                    fVar.m();
                }
                if (aVar != null) {
                    aVar.A(1, this.f14051e0.ordinal());
                }
            } else if (action == 2) {
                float fAbs = Math.abs(x - this.f14064t0);
                float fAbs2 = Math.abs(y7 - this.u0);
                if (fAbs >= 2.0f || fAbs2 >= 2.0f) {
                    f fVar3 = (f) this.f14055i0;
                    if (fVar3 != null) {
                        fVar3.j(x, y7);
                    }
                    this.f14064t0 = x;
                    this.u0 = y7;
                }
                if (aVar != null) {
                    aVar.A(2, this.f14051e0.ordinal());
                }
            } else if (action == 3) {
                fVar = (f) this.f14055i0;
                if (fVar != null) {
                    th.a.f16349b.put(Integer.valueOf(fVar.getPage()), new ArrayList<>());
                    fVar.m();
                }
                if (aVar != null) {
                    aVar.A(1, this.f14051e0.ordinal());
                }
            }
        }
        if ((motionEvent.getAction() & motionEvent.getActionMasked()) == 0) {
            if (aVar != null) {
                aVar.A(0, this.f14051e0.ordinal());
            }
            this.f14052f0 = false;
            if (this.f14051e0 == Mode.Selecting && getAcceptModeToPageView() == 1) {
                if (this.q0 == null || (motionEvent3 = this.f14062p0) == null) {
                    this.f14061o0 = MotionEvent.obtain(motionEvent);
                } else {
                    if (motionEvent3.getY() <= this.q0.getY()) {
                        motionEvent4 = this.f14062p0;
                        motionEvent5 = this.q0;
                    } else {
                        motionEvent4 = this.q0;
                        motionEvent5 = this.f14062p0;
                    }
                    if ((motionEvent.getY() >= motionEvent5.getY() || motionEvent.getY() <= motionEvent4.getY()) && ((motionEvent4.getY() == motionEvent5.getY() || motionEvent.getY() != motionEvent4.getY() || motionEvent.getX() < motionEvent4.getX()) && ((motionEvent4.getY() == motionEvent5.getY() || motionEvent.getY() != motionEvent5.getY() || motionEvent.getX() >= motionEvent5.getX()) && (motionEvent4.getY() != motionEvent5.getY() || motionEvent.getY() != motionEvent4.getY() || motionEvent.getX() < motionEvent4.getX() || motionEvent.getX() >= motionEvent5.getX())))) {
                        this.f14061o0 = MotionEvent.obtain(motionEvent);
                    } else {
                        Log.e("ReaderView PDF:", "onTouchEvent: 按下再矩形内，不赋值");
                    }
                }
            }
        }
        if ((motionEvent.getAction() & motionEvent.getActionMasked()) == 2 && aVar != null) {
            aVar.A(2, this.f14051e0.ordinal());
        }
        if ((motionEvent.getAction() & motionEvent.getActionMasked()) == 1) {
            if (aVar != null) {
                aVar.A(1, this.f14051e0.ordinal());
            }
            if (this.f14051e0 == Mode.Selecting && getAcceptModeToPageView() == 1 && (motionEvent2 = this.f14061o0) != null) {
                if (motionEvent2.getY() <= motionEvent.getY()) {
                    if (this.f14063s0) {
                        this.q0 = MotionEvent.obtain(motionEvent);
                        Log.e("ReaderView PDF:", "onTouchEvent: 向下 修改结束点");
                    }
                    if (this.r0) {
                        this.f14062p0 = this.f14061o0;
                        Log.e("ReaderView PDF:", "onTouchEvent: 向下 修改开始点");
                    }
                    str = "down up: " + this.f14061o0.getX() + "-" + this.f14061o0.getY();
                } else {
                    if (this.f14063s0) {
                        this.q0 = this.f14061o0;
                        Log.e("ReaderView PDF:", "onTouchEvent: 向上 修改结束点");
                    }
                    if (this.r0) {
                        this.f14062p0 = MotionEvent.obtain(motionEvent);
                        str = "onTouchEvent: 向上 修改开始点";
                    } else if (this.f14062p0 != null && this.q0 != null) {
                        Log.w("ReaderView PDF:", "onTouchEvent: 赋值给上次起点-结束 " + this.f14062p0.getX() + " " + this.f14062p0.getY() + " - " + this.q0.getX() + " " + this.q0.getY());
                    }
                }
                Log.e("ReaderView PDF:", str);
                if (this.f14062p0 != null) {
                    Log.w("ReaderView PDF:", "onTouchEvent: 赋值给上次起点-结束 " + this.f14062p0.getX() + " " + this.f14062p0.getY() + " - " + this.q0.getX() + " " + this.q0.getY());
                }
            }
        }
        W();
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setCanSelectDelete(boolean z10) {
        this.f14057k0 = z10;
    }

    public void setCurrentSearchBoxIdx(long j10) {
        this.f14054h0 = j10;
        Y();
    }

    public void setLinksEnable(boolean z10) {
        this.f14050d0 = z10;
    }

    public void setLinksEnabledAndRest(boolean z10) {
        this.f14050d0 = z10;
        E();
    }

    public void setMode(Mode mode) {
        this.f14051e0 = mode;
        if (mode != Mode.Drawing) {
            this.f14056j0 = -1;
        }
    }

    public void setUnReDoStateListener(sh.e eVar) {
        this.f14058l0 = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lib.zj.pdfeditor.ReaderView
    public final void t(int i10, View view) {
        s2.b bVar = s2.b.f15972e;
        if (bVar == null || bVar.f15974b != i10) {
            ((f) view).setSearchBoxes(null);
        } else {
            ((f) view).setSearchBoxes((RectF[]) bVar.d);
        }
        f fVar = (f) view;
        fVar.setLinkHighlighting(this.f14050d0);
        fVar.setChangeReporter(new b());
    }

    @Override // lib.zj.pdfeditor.ReaderView
    public final void v(int i10) {
        KeyEvent.Callback callbackH = h(i10, false);
        if (callbackH != null) {
            ((f) callbackH).k();
        }
    }

    @Override // lib.zj.pdfeditor.ReaderView
    public void w(int i10) {
        super.w(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lib.zj.pdfeditor.ReaderView
    public final void x(View view, Float f10) {
        ((f) view).setScale(f10.floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lib.zj.pdfeditor.ReaderView
    public final void y(View view) {
        ((f) view).h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lib.zj.pdfeditor.ReaderView
    public final void z(View view) {
        ((f) view).d();
    }
}
