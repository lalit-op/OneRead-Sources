package j3;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.wp.control.Word;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x2.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12736p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12737q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Word f12738r;

    public d(Word word, androidx.appcompat.widget.wps.system.g gVar) {
        super(word.getContext(), gVar);
        this.f12738r = word;
    }

    @Override // x2.b
    public final void c() {
        super.c();
        if (!this.f18695n.computeScrollOffset()) {
            u1.c cVar = u1.c.f16393c;
            if (cVar.f16396b) {
                return;
            }
            cVar.f16396b = true;
            this.f12738r.postInvalidate();
            return;
        }
        this.f18683a = true;
        u1.c cVar2 = u1.c.f16393c;
        cVar2.f16396b = false;
        int currX = this.f18695n.getCurrX();
        int currY = this.f18695n.getCurrY();
        if ((this.f12736p == currX && this.f12737q == currY) || (currX == this.f12738r.getScrollX() && currY == this.f12738r.getScrollY())) {
            cVar2.f16396b = true;
            this.f18695n.abortAnimation();
            this.f12738r.postInvalidate();
        } else {
            this.f12736p = currX;
            this.f12737q = currY;
            this.f12738r.scrollTo(currX, currY);
        }
    }

    @Override // x2.b
    public final void d(int i10, int i11) {
        int wordWidth;
        Rectangle visibleRect = this.f12738r.getVisibleRect();
        float zoom = this.f12738r.getZoom();
        this.f12737q = 0;
        this.f12736p = 0;
        if (this.f12738r.getCurrentRootType() == 1) {
            this.f18692k.i().getClass();
            wordWidth = this.f12738r.getWidth() == this.f12738r.getWordWidth() ? this.f12738r.getWidth() : ((int) (this.f12738r.getWordWidth() * zoom)) + 5;
        } else {
            wordWidth = (int) (this.f12738r.getWordWidth() * zoom);
        }
        if (Math.abs(i11) > Math.abs(i10)) {
            int i12 = visibleRect.f2535y;
            this.f12737q = i12;
            Scroller scroller = this.f18695n;
            int i13 = visibleRect.x;
            scroller.fling(i13, i12, 0, i11, 0, i13, 0, ((int) (this.f12738r.getWordHeight() * zoom)) - visibleRect.height);
        } else {
            int i14 = visibleRect.x;
            this.f12736p = i14;
            Scroller scroller2 = this.f18695n;
            int i15 = visibleRect.f2535y;
            scroller2.fling(i14, i15, i10, 0, 0, wordWidth - visibleRect.width, i15, 0);
        }
        this.f12738r.postInvalidate();
    }

    public final void g() {
        this.f18692k = null;
        this.f18693l = null;
        this.f18694m = null;
        this.f18696o = null;
        Scroller scroller = this.f18695n;
        if (scroller != null && !scroller.isFinished()) {
            this.f18695n.abortAnimation();
        }
        this.f18695n = null;
        this.f12738r = null;
    }

    public final void h(MotionEvent motionEvent) {
        this.f12738r.f((int) ((motionEvent.getX() + this.f12738r.getScrollX()) / this.f12738r.getZoom()), (int) ((motionEvent.getY() + this.f12738r.getScrollY()) / this.f12738r.getZoom()));
        if (this.f12738r.getHighlight().h()) {
            this.f12738r.getHighlight().c();
            this.f12738r.getStatus().getClass();
            this.f12738r.postInvalidate();
        }
    }

    @Override // x2.b, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        super.onDoubleTapEvent(motionEvent);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4  */
    @Override // x2.b, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        int wordWidth;
        if (this.f12738r.getStatus().f12720a) {
            return true;
        }
        super.onScroll(motionEvent, motionEvent2, f10, f11);
        int i10 = 0;
        boolean z10 = Math.abs(f10) > Math.abs(f11);
        Rectangle visibleRect = this.f12738r.getVisibleRect();
        int i11 = visibleRect.x;
        int i12 = visibleRect.f2535y;
        float zoom = this.f12738r.getZoom();
        if (this.f12738r.getCurrentRootType() == 1) {
            this.f18692k.i().getClass();
            if (this.f12738r.getWidth() == this.f12738r.getWordWidth()) {
                wordWidth = this.f12738r.getWidth();
            } else {
                wordWidth = (int) (this.f12738r.getWordWidth() * zoom);
            }
        } else {
            wordWidth = (int) (this.f12738r.getWordWidth() * zoom);
        }
        int wordHeight = (int) (this.f12738r.getWordHeight() * zoom);
        if (z10) {
            if (f10 > 0.0f) {
                int i13 = visibleRect.width;
                if (i11 + i13 < wordWidth) {
                    int i14 = (int) (i11 + f10);
                    i11 = i14 + i13 > wordWidth ? wordWidth - i13 : i14;
                } else if (f10 < 0.0f && i11 > 0) {
                    int i15 = (int) (i11 + f10);
                    i11 = i15 >= 0 ? i15 : 0;
                }
                i10 = 1;
            } else if (f10 < 0.0f) {
                int i16 = (int) (i11 + f10);
                i11 = i16 >= 0 ? i16 : 0;
                i10 = 1;
            }
        } else if (f11 > 0.0f) {
            int i17 = visibleRect.height;
            if (i12 + i17 < wordHeight) {
                int i18 = (int) (i12 + f11);
                i12 = i18 + i17 > wordHeight ? wordHeight - i17 : i18;
            } else if (f11 < 0.0f && i12 > 0) {
                int i19 = (int) (i12 + f11);
                i12 = i19 >= 0 ? i19 : 0;
            }
            i10 = 1;
        } else if (f11 < 0.0f) {
            int i110 = (int) (i12 + f11);
            i12 = i110 >= 0 ? i110 : 0;
            i10 = 1;
        }
        if (i10 != 0) {
            this.f18684b = true;
            this.f12738r.scrollTo(i11, i12);
        }
        return true;
    }

    @Override // x2.b, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        i2.g gVarG;
        t1.a aVarD;
        super.onSingleTapUp(motionEvent);
        if (motionEvent.getAction() == 1) {
            long jF = this.f12738r.f((int) ((motionEvent.getX() + this.f12738r.getScrollX()) / this.f12738r.getZoom()), (int) ((motionEvent.getY() + this.f12738r.getScrollY()) / this.f12738r.getZoom()));
            if (jF >= 0 && (gVarG = this.f12738r.getDocument().g(jF)) != null) {
                int iB = ((i2.b) ((i2.a) gVarG).f12266c).b((short) 12, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = -1;
                }
                if (iB >= 0 && (aVarD = this.f18692k.c().d().d(iB)) != null) {
                    this.f18692k.h(536870920, aVarD);
                }
            }
        }
        return true;
    }

    @Override // x2.b, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Log.d("onTouch", "WPEventManage");
        try {
            super.onTouch(view, motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                u1.c.f16393c.f16396b = true;
                h(motionEvent);
            } else if (action == 1) {
                if (this.d) {
                    this.d = false;
                    if (this.f12738r.getCurrentRootType() == 0) {
                        this.f18692k.h(536870922, null);
                    }
                    this.f18692k.i().getClass();
                    this.f18692k.h(805306373, null);
                }
                this.f12738r.getControl().h(20, null);
            }
        } catch (Exception e4) {
            this.f18692k.c().c().a(false, e4);
        }
        return false;
    }
}
