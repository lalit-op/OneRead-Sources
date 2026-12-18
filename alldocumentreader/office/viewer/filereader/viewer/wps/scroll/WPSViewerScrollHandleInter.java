package alldocumentreader.office.viewer.filereader.viewer.wps.scroll;

import a.c;
import a.d;
import a3.a;
import a3.b;
import alldocumentreader.office.viewer.filereader.view.LoadingView;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import h.o;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class WPSViewerScrollHandleInter extends RelativeLayout implements b, a, u.b, y.a.InterfaceC0219a {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public APageListView f1531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WPSScrollHandle2 f1532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1533c;
    public final LoadingView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f1534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u.c f1537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1542m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1543n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y.a f1545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f1546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u.a f1547r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u.d f1548s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WPSViewerScrollHandleInter(Context context) {
        this(context, null);
        f.f(context, fd.b.t("B28jdAF4dA==", "fUom6g6g"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WPSViewerScrollHandleInter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        f.f(context, fd.b.t("EW8AdAB4dA==", "QhaUo3HP"));
    }

    public WPSViewerScrollHandleInter(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, fd.b.t("VW8mdAp4dA==", "G26HoP78"));
        new LinkedHashMap();
        super(context, attributeSet, i10);
        this.f1533c = true;
        this.f1534e = new c(this, 12);
        this.f1535f = -1.0f;
        this.f1536g = -1.0f;
        this.f1539j = true;
        this.f1542m = 1;
        this.f1544o = true;
        this.f1545p = new y.a(this);
        this.f1546q = new d(this, 9);
        this.d = new LoadingView(context);
        WPSScrollHandle2 wPSScrollHandle2 = new WPSScrollHandle2(context);
        this.f1532b = wPSScrollHandle2;
        wPSScrollHandle2.setPageNumViewScrollListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setSwipeVertical$lambda-2, reason: not valid java name */
    public static final void m0setSwipeVertical$lambda2(WPSViewerScrollHandleInter wPSViewerScrollHandleInter) {
        b bVar;
        f.f(wPSViewerScrollHandleInter, fd.b.t("BmgHc0Ew", "Ov06g0Yz"));
        WPSScrollHandle2 wPSScrollHandle2 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle2 != null && (bVar = wPSScrollHandle2.f1514f) != null) {
            bVar.removeView(wPSScrollHandle2);
        }
        wPSViewerScrollHandleInter.f1532b = null;
        WPSScrollHandle2 wPSScrollHandle3 = new WPSScrollHandle2(wPSViewerScrollHandleInter.getContext());
        wPSViewerScrollHandleInter.f1532b = wPSScrollHandle3;
        wPSScrollHandle3.setPageNumViewScrollListener(wPSViewerScrollHandleInter);
        WPSScrollHandle2 wPSScrollHandle4 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle4 != null) {
            wPSScrollHandle4.setupLayout(wPSViewerScrollHandleInter);
        }
        WPSScrollHandle2 wPSScrollHandle5 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle5 != null) {
            wPSScrollHandle5.setListView(wPSViewerScrollHandleInter.f1531a);
        }
        WPSScrollHandle2 wPSScrollHandle6 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle6 != null) {
            wPSScrollHandle6.setPageCount(wPSViewerScrollHandleInter.f1541l);
        }
        APageListView aPageListView = wPSViewerScrollHandleInter.f1531a;
        if (aPageListView != null) {
            aPageListView.t(wPSViewerScrollHandleInter.f1542m - 1);
        }
        WPSScrollHandle2 wPSScrollHandle7 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle7 != null) {
            wPSScrollHandle7.setPageNum(wPSViewerScrollHandleInter.f1542m);
        }
        WPSScrollHandle2 wPSScrollHandle8 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle8 != null) {
            wPSScrollHandle8.setScroll(wPSViewerScrollHandleInter.f1540k);
        }
        WPSScrollHandle2 wPSScrollHandle9 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle9 != null) {
            wPSScrollHandle9.f1529v = Boolean.valueOf(wPSViewerScrollHandleInter.f1533c).booleanValue();
        }
        WPSScrollHandle2 wPSScrollHandle10 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle10 != null) {
            wPSScrollHandle10.setPageNumViewClickListener(wPSViewerScrollHandleInter.f1547r);
        }
        WPSScrollHandle2 wPSScrollHandle11 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle11 != null) {
            wPSScrollHandle11.setPageNumChangeListener(wPSViewerScrollHandleInter.f1548s);
        }
        WPSScrollHandle2 wPSScrollHandle12 = wPSViewerScrollHandleInter.f1532b;
        if (wPSScrollHandle12 != null) {
            wPSScrollHandle12.setForceHide(wPSViewerScrollHandleInter.f1543n);
        }
    }

    @Override // a3.b
    public final boolean a() {
        APageListView aPageListView = this.f1531a;
        boolean z10 = false;
        if (aPageListView != null && !aPageListView.j()) {
            z10 = true;
        }
        return !z10;
    }

    @Override // a3.a
    public final void b(int i10, float f10, float f11) {
        u.c cVar;
        float f12 = this.f1536g;
        if (f12 >= 0.0f && this.f1539j && (cVar = this.f1537h) != null) {
            cVar.a(f11 - f12);
        }
        APageListView aPageListView = this.f1531a;
        long lastZoomTimestamp = aPageListView != null ? aPageListView.getLastZoomTimestamp() : 0L;
        APageListView aPageListView2 = this.f1531a;
        if (aPageListView2 != null) {
            if (aPageListView2.j()) {
                WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
                if (wPSScrollHandle2 != null) {
                    wPSScrollHandle2.setVisibility(4);
                }
            } else {
                WPSScrollHandle2 wPSScrollHandle3 = this.f1532b;
                if (wPSScrollHandle3 != null) {
                    wPSScrollHandle3.b();
                }
                WPSScrollHandle2 wPSScrollHandle4 = this.f1532b;
                if (wPSScrollHandle4 != null) {
                    wPSScrollHandle4.setPageNum(getCurrentPageNum());
                }
            }
        }
        if (this.f1541l > 1) {
            APageListView aPageListView3 = this.f1531a;
            if (((aPageListView3 == null || aPageListView3.j()) ? false : true) && System.currentTimeMillis() - lastZoomTimestamp > 1000) {
                WPSScrollHandle2 wPSScrollHandle5 = this.f1532b;
                if (wPSScrollHandle5 != null) {
                    wPSScrollHandle5.b();
                }
                WPSScrollHandle2 wPSScrollHandle6 = this.f1532b;
                if (wPSScrollHandle6 != null) {
                    wPSScrollHandle6.setPageNum(i10);
                }
                LoadingView loadingView = this.d;
                if ((loadingView != null && loadingView.getVisibility() == 0) && loadingView != null) {
                    int i11 = this.f1541l;
                    boolean z10 = this.f1533c;
                    TextView textView = loadingView.f1104b;
                    if (textView != null) {
                        textView.setText(String.valueOf(i10));
                    }
                    TextView textView2 = loadingView.f1105c;
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(i11));
                    }
                    ProgressBar progressBar = loadingView.d;
                    if (z10) {
                        if (progressBar != null) {
                            progressBar.setVisibility(8);
                        }
                        if (textView2 != null) {
                            textView2.setVisibility(0);
                        }
                        if (progressBar != null) {
                            progressBar.clearAnimation();
                        }
                        loadingView.f1106e = null;
                    } else {
                        if (progressBar != null) {
                            progressBar.setVisibility(0);
                        }
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                        if (loadingView.f1106e == null) {
                            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                            loadingView.f1106e = rotateAnimation;
                            rotateAnimation.setDuration(500L);
                            RotateAnimation rotateAnimation2 = loadingView.f1106e;
                            if (rotateAnimation2 != null) {
                                rotateAnimation2.setRepeatCount(-1);
                            }
                            RotateAnimation rotateAnimation3 = loadingView.f1106e;
                            if (rotateAnimation3 != null) {
                                rotateAnimation3.setRepeatMode(1);
                            }
                            if (progressBar != null) {
                                progressBar.startAnimation(loadingView.f1106e);
                            }
                        }
                    }
                }
                if (Math.abs(this.f1535f - f10) > 1.0E-5d) {
                    WPSScrollHandle2 wPSScrollHandle7 = this.f1532b;
                    if (wPSScrollHandle7 != null) {
                        wPSScrollHandle7.setScroll(f10);
                    }
                    if (this.f1538i) {
                        if (loadingView != null) {
                            loadingView.setVisibility(0);
                        }
                        c cVar2 = this.f1534e;
                        if (loadingView != null) {
                            loadingView.removeCallbacks(cVar2);
                        }
                        if (loadingView != null) {
                            loadingView.postDelayed(cVar2, 1000L);
                        }
                    }
                }
            }
        }
        this.f1535f = f10;
        this.f1536g = f11;
    }

    @Override // y.a.InterfaceC0219a
    public final void c() {
        performClick();
    }

    @Override // y.a.InterfaceC0219a
    public final void d() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            if (!this.f1544o) {
                return true;
            }
            WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
            if (wPSScrollHandle2 != null && motionEvent != null) {
                float y7 = wPSScrollHandle2.getY();
                WPSScrollHandle2 wPSScrollHandle3 = this.f1532b;
                f.c(wPSScrollHandle3);
                float height = wPSScrollHandle3.getHeight() + y7;
                WPSScrollHandle2 wPSScrollHandle4 = this.f1532b;
                f.c(wPSScrollHandle4);
                float x = wPSScrollHandle4.getX();
                WPSScrollHandle2 wPSScrollHandle5 = this.f1532b;
                f.c(wPSScrollHandle5);
                float width = wPSScrollHandle5.getWidth() + x;
                if (motionEvent.getX() < x || motionEvent.getX() > width || motionEvent.getY() < y7 || motionEvent.getY() > height) {
                    this.f1545p.a(motionEvent);
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E3A+cwxpKXRl", "EN3eFV12"), th2);
            return false;
        }
    }

    @Override // a3.b
    public final void e() {
        z2.a aVar;
        Scroller scroller;
        APageListView aPageListView = this.f1531a;
        if (aPageListView == null || (aVar = aPageListView.f2801l) == null || (scroller = aVar.f19667p) == null) {
            return;
        }
        scroller.forceFinished(true);
    }

    @Override // a3.b
    public final void f() {
    }

    @Override // a3.b
    public final void g(float f10) {
        APageListItem currentPageView;
        Log.e(fd.b.t("MWUaUD1zCnRZbyRPNWZCZXQ=", "hgBnRcq1"), String.valueOf(f10));
        APageListView aPageListView = this.f1531a;
        if (aPageListView == null || (currentPageView = aPageListView.getCurrentPageView()) == null) {
            return;
        }
        int count = aPageListView.f2800k.getCount();
        int measuredHeight = currentPageView.getMeasuredHeight();
        int i10 = APageListView.f2790w;
        int measuredHeight2 = ((((currentPageView.getMeasuredHeight() + i10) * aPageListView.f2798i) + i10) - currentPageView.getTop()) - ((int) (((((measuredHeight + i10) * count) + i10) - aPageListView.getHeight()) * f10));
        z2.a aVar = aPageListView.f2801l;
        if (aVar.f19667p != null) {
            aVar.f19660i = 0;
            aVar.f19659h = 0;
            aVar.f19662k += measuredHeight2;
            APageListView aPageListView2 = aVar.f19664m;
            aPageListView2.requestLayout();
            aPageListView2.post(aVar);
        }
    }

    public final int getCurrentPageNum() {
        APageListView aPageListView = this.f1531a;
        if (aPageListView != null) {
            return aPageListView.getCurrentPageNumber();
        }
        return 0;
    }

    public final boolean getEnableTouch() {
        return this.f1544o;
    }

    public final float getLastScrollPercent() {
        return this.f1535f;
    }

    public final APageListView getListView() {
        return this.f1531a;
    }

    @Override // a3.b
    public int getPageCount() {
        APageListView aPageListView = this.f1531a;
        if (aPageListView != null) {
            return aPageListView.getPageCount();
        }
        return 0;
    }

    @Override // a3.b
    public final boolean h() {
        return this.f1539j;
    }

    public final void j(boolean z10) {
        this.f1543n = z10;
        if (z10) {
            WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
            if (wPSScrollHandle2 != null) {
                wPSScrollHandle2.setForceHide(true);
            }
            WPSScrollHandle2 wPSScrollHandle3 = this.f1532b;
            if (wPSScrollHandle3 != null) {
                wPSScrollHandle3.setVisibility(4);
                return;
            }
            return;
        }
        WPSScrollHandle2 wPSScrollHandle4 = this.f1532b;
        if (wPSScrollHandle4 != null) {
            wPSScrollHandle4.setForceHide(false);
        }
        WPSScrollHandle2 wPSScrollHandle5 = this.f1532b;
        if (wPSScrollHandle5 != null) {
            wPSScrollHandle5.b();
        }
        WPSScrollHandle2 wPSScrollHandle6 = this.f1532b;
        if (wPSScrollHandle6 != null) {
            wPSScrollHandle6.f1516h.postDelayed(wPSScrollHandle6.f1517i, 2000L);
        }
    }

    public final void k(boolean z10, boolean z11) {
        this.f1539j = z10;
        APageListView aPageListView = this.f1531a;
        this.f1542m = aPageListView != null ? aPageListView.getCurrentPageNumber() : 1;
        WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
        this.f1540k = wPSScrollHandle2 != null ? wPSScrollHandle2.f1525q : 0.0f;
        if (z11) {
            return;
        }
        post(new defpackage.b(this, 11));
    }

    @Override // u.b
    public final void s() {
        Handler handler = getHandler();
        d dVar = this.f1546q;
        if (handler != null) {
            handler.removeCallbacks(dVar);
        }
        this.f1538i = true;
        Handler handler2 = getHandler();
        if (handler2 != null) {
            handler2.postDelayed(dVar, 300L);
        }
    }

    public final void setEnableTouch(boolean z10) {
        this.f1544o = z10;
    }

    public final void setIsFullScreen(boolean z10) {
        APageListView aPageListView;
        WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
        if (wPSScrollHandle2 != null) {
            wPSScrollHandle2.setIsFullScreen(z10);
        }
        if (getResources().getConfiguration().orientation == 2 && this.f1541l == 1 && (aPageListView = this.f1531a) != null) {
            aPageListView.t(0);
        }
    }

    public final void setListView(View view) {
        f.f(view, fd.b.t("Emkodw==", "CuxDz3fG"));
        post(new o(2, this, view));
    }

    public final void setPageCount(int i10) {
        this.f1541l = i10;
        WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
        if (wPSScrollHandle2 != null) {
            wPSScrollHandle2.setPageCount(i10);
        }
        WPSScrollHandle2 wPSScrollHandle3 = this.f1532b;
        if (wPSScrollHandle3 != null) {
            APageListView aPageListView = this.f1531a;
            wPSScrollHandle3.setScroll((aPageListView != null ? aPageListView.getCurrentIndex() : 0) / i10);
        }
    }

    public final void setPageNumChangeListener(u.d dVar) {
        f.f(dVar, fd.b.t("AmEJZSt1N0M4YRZnNkwBc0dlXGVy", "H3o4zt5f"));
        this.f1548s = dVar;
        WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
        if (wPSScrollHandle2 != null) {
            wPSScrollHandle2.setPageNumChangeListener(dVar);
        }
    }

    public final void setPageNumViewClickListener(u.a aVar) {
        this.f1547r = aVar;
        WPSScrollHandle2 wPSScrollHandle2 = this.f1532b;
        if (wPSScrollHandle2 != null) {
            wPSScrollHandle2.setPageNumViewClickListener(aVar);
        }
    }

    public final void setPageScrollListener(u.c cVar) {
        f.f(cVar, fd.b.t("HmkddABuP3I=", "y5Es8nJq"));
        this.f1537h = cVar;
    }
}
