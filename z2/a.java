package z2;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import android.widget.Toast;
import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e.a, GestureDetector.OnGestureListener, Runnable, View.OnTouchListener, GestureDetector.OnDoubleTapListener, View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19655c;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19660i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final APageListView f19664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f19665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final GestureDetector f19666o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Scroller f19667p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Toast f19668q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19653a = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19656e = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19661j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19662k = 0;

    public a(APageListView aPageListView) {
        this.f19668q = null;
        this.f19664m = aPageListView;
        this.f19666o = new GestureDetector(aPageListView.getContext(), this);
        this.f19667p = new Scroller(aPageListView.getContext());
        this.f19665n = new e(aPageListView.getContext(), this);
        this.f19668q = Toast.makeText(aPageListView.getContext(), "", 0);
    }

    public static int a(float f10, float f11) {
        if (Math.abs(f10) > ((double) Math.abs(f11)) * 1.3d) {
            return f10 > 0.0f ? 2 : 1;
        }
        if (Math.abs(f11) > Math.abs(f10) * 2.0f) {
            return f11 > 0.0f ? 4 : 3;
        }
        return 0;
    }

    public final void b(float f10) {
        APageListView aPageListView = this.f19664m;
        aPageListView.getPageListViewListener().l();
        aPageListView.getPageListViewListener().h(f10);
    }

    public final void c(APageListItem aPageListItem) {
        APageListView aPageListView = this.f19664m;
        Point pointE = APageListView.e(aPageListView.i(aPageListItem));
        int i10 = aPageListItem.f2784b;
        int pageCount = aPageListView.getPageCount();
        int i11 = pointE.x;
        if (i11 != 0 || pointE.y != 0) {
            this.f19660i = 0;
            this.f19659h = 0;
            this.f19667p.startScroll(0, 0, i11, ((i10 > 0 || pointE.y >= 0) && (i10 < pageCount + (-1) || pointE.y <= 0)) ? 0 : pointE.y, 400);
            aPageListView.post(this);
        }
        aPageListView.getPageListViewListener().b(aPageListItem);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return;
        }
        aPageListView.getPageListViewListener().a(null, (byte) 10);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        this.f19656e = true;
        this.f19657f = false;
        this.d = true;
        APageListView aPageListView = this.f19664m;
        if (aPageListView != null && aPageListView.getPageListViewListener() != null) {
            aPageListView.getPageListViewListener().a(motionEvent, (byte) 8);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        this.f19657f = false;
        this.d = true;
        APageListView aPageListView = this.f19664m;
        if (aPageListView != null && aPageListView.getPageListViewListener() != null) {
            aPageListView.getPageListViewListener().a(motionEvent, (byte) 9);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f19667p.forceFinished(true);
        this.f19664m.getPageListViewListener().a(motionEvent, (byte) 1);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        APageListItem currentPageView;
        APageListView aPageListView = this.f19664m;
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 6);
        if (this.f19656e && !this.d && (currentPageView = aPageListView.getCurrentPageView()) != null) {
            Rect rectI = aPageListView.i(currentPageView);
            if (aPageListView.getPageListViewListener().getPageListViewMovingPosition() == 0) {
                if (currentPageView.getWidth() > aPageListView.getWidth()) {
                    aPageListView.getPageListViewListener().i();
                }
                int iA = a(f10, f11);
                if (iA != 1) {
                    if (iA == 2 && rectI.right <= 0) {
                        this.f19654b = true;
                        aPageListView.p();
                        return true;
                    }
                } else if (rectI.left >= 0) {
                    this.f19654b = true;
                    aPageListView.n();
                    return true;
                }
            }
            this.f19660i = 0;
            this.f19659h = 0;
            int iA2 = a(f10, f11);
            if (aPageListView.j() && iA2 == 4) {
                this.f19653a = true;
            } else {
                this.f19653a = false;
            }
            int gap = (aPageListView.getGap() + aPageListView.d(aPageListView.getCurrentIndex())) - ((int) currentPageView.getY());
            int iD = aPageListView.d(aPageListView.getPageCount()) - aPageListView.getHeight();
            if (gap >= 0 && gap <= iD) {
                this.f19667p.fling(0, 0, (int) f10, (int) f11, rectI.left, rectI.right, -(iD - gap), gap);
                aPageListView.post(this);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return;
        }
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 5);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        APageListView aPageListView = this.f19664m;
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 4);
        if (this.f19656e && !this.d) {
            aPageListView.getPageListViewListener().setDrawPictrue(false);
            this.f19655c = true;
            this.f19661j = (int) (this.f19661j - f10);
            this.f19662k = (int) (this.f19662k - f11);
            aPageListView.getPageListViewListener().i();
            aPageListView.requestLayout();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return;
        }
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 2);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return false;
        }
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 7);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return false;
        }
        aPageListView.getPageListViewListener().a(motionEvent, (byte) 3);
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f19664m.getPageListViewListener().a(motionEvent, (byte) 0);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        APageListView aPageListView = this.f19664m;
        if (aPageListView == null || aPageListView.getPageListViewListener() == null) {
            return;
        }
        Scroller scroller = this.f19667p;
        if (!scroller.isFinished()) {
            aPageListView.getPageListViewListener().setDrawPictrue(false);
            scroller.computeScrollOffset();
            int currX = scroller.getCurrX();
            int currY = scroller.getCurrY();
            this.f19661j = (currX - this.f19659h) + this.f19661j;
            this.f19662k = (currY - this.f19660i) + this.f19662k;
            this.f19659h = currX;
            this.f19660i = currY;
            aPageListView.requestLayout();
            aPageListView.post(this);
        } else if (!this.f19657f) {
            aPageListView.o(aPageListView.getCurrentPageView());
            aPageListView.getPageListViewListener().j();
            aPageListView.getPageListViewListener().setDrawPictrue(true);
        }
        CalloutView calloutView = aPageListView.f2791a;
        if (calloutView != null) {
            calloutView.setIndex(aPageListView.getCurrentPageNumber());
        }
    }
}
