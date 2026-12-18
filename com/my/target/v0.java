package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class v0 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BitmapDrawable f9947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9948c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f9950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f9951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f9952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f9953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f9954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9957m;

    public interface a {
        void d();
    }

    public v0(Context context) {
        super(context);
        this.f9950f = new Rect();
        this.f9951g = new Rect();
        this.f9952h = new Rect();
        this.f9953i = new Rect();
        this.f9957m = 8388661;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c0.a(d9.e(context).b(30)));
        this.f9947b = bitmapDrawable;
        bitmapDrawable.setState(FrameLayout.EMPTY_STATE_SET);
        bitmapDrawable.setCallback(this);
        this.f9946a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f9948c = d9.a(50, context);
        this.d = d9.a(30, context);
        this.f9949e = d9.a(8, context);
        setWillNotDraw(false);
    }

    public final void a() {
        playSoundEffect(0);
        a aVar = this.f9954j;
        if (aVar != null) {
            aVar.d();
        }
    }

    public final void a(int i10, Rect rect, Rect rect2) {
        Gravity.apply(this.f9957m, i10, i10, rect, rect2);
    }

    public boolean a(int i10, int i11, int i12) {
        Rect rect = this.f9951g;
        return i10 >= rect.left - i12 && i11 >= rect.top - i12 && i10 < rect.right + i12 && i11 < rect.bottom + i12;
    }

    public void b(int i10, Rect rect, Rect rect2) {
        int i11 = this.d;
        Gravity.apply(i10, i11, i11, rect, rect2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f9955k) {
            this.f9955k = false;
            this.f9950f.set(0, 0, getWidth(), getHeight());
            a(this.f9948c, this.f9950f, this.f9951g);
            this.f9953i.set(this.f9951g);
            Rect rect = this.f9953i;
            int i10 = this.f9949e;
            rect.inset(i10, i10);
            a(this.d, this.f9953i, this.f9952h);
            this.f9947b.setBounds(this.f9952h);
        }
        if (this.f9947b.isVisible()) {
            this.f9947b.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return a((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f9955k = true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y7 = (int) motionEvent.getY();
        if (!this.f9947b.isVisible() || !a(x, y7, this.f9946a)) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9956l = true;
        } else if (action != 1) {
            if (action == 3) {
                this.f9956l = false;
            }
        } else if (this.f9956l) {
            a();
            this.f9956l = false;
        }
        return true;
    }

    public void setCloseBounds(Rect rect) {
        this.f9951g.set(rect);
    }

    public void setCloseGravity(int i10) {
        this.f9957m = i10;
    }

    public void setCloseVisible(boolean z10) {
        d9.a(this, z10 ? "close_button" : "closeable_layout");
        if (this.f9947b.setVisible(z10, false)) {
            invalidate(this.f9951g);
        }
    }

    public void setOnCloseListener(a aVar) {
        this.f9954j = aVar;
    }
}
