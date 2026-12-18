package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScrollingTabContainerView f1898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f1899c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f1901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f1902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1904i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1905j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(this, bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f87a);
        boolean z10 = false;
        this.f1900e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f1901f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f1905j = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f1903h = true;
            this.f1902g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1903h ? !(this.f1900e != null || this.f1901f != null) : this.f1902g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1900e;
        if (drawable != null && drawable.isStateful()) {
            this.f1900e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1901f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1901f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1902g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1902g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1898b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1900e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1901f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1902g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f1899c = findViewById(R.id.action_bar);
        this.d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1897a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z10, i10, i11, i12, i13);
        ScrollingTabContainerView scrollingTabContainerView = this.f1898b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8) ? false : true;
        if (scrollingTabContainerView != null && scrollingTabContainerView.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollingTabContainerView.getLayoutParams();
            int measuredHeight2 = measuredHeight - scrollingTabContainerView.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            scrollingTabContainerView.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f1903h) {
            Drawable drawable3 = this.f1902g;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = false;
            }
        } else {
            if (this.f1900e != null) {
                if (this.f1899c.getVisibility() == 0) {
                    drawable2 = this.f1900e;
                    left = this.f1899c.getLeft();
                    top = this.f1899c.getTop();
                    right = this.f1899c.getRight();
                    view = this.f1899c;
                } else {
                    View view2 = this.d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1900e.setBounds(0, 0, 0, 0);
                    } else {
                        drawable2 = this.f1900e;
                        left = this.d.getLeft();
                        top = this.d.getTop();
                        right = this.d.getRight();
                        view = this.d;
                    }
                    z12 = true;
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z12 = true;
            }
            this.f1904i = z13;
            if (!z13 || (drawable = this.f1901f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(scrollingTabContainerView.getLeft(), scrollingTabContainerView.getTop(), scrollingTabContainerView.getRight(), scrollingTabContainerView.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        View view;
        int size;
        int i12;
        if (this.f1899c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f1905j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1899c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        ScrollingTabContainerView scrollingTabContainerView = this.f1898b;
        if (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view2 = this.f1899c;
        boolean z10 = true;
        int iA = 0;
        if (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) {
            View view3 = this.d;
            if (view3 != null && view3.getVisibility() != 8 && view3.getMeasuredHeight() != 0) {
                z10 = false;
            }
            if (!z10) {
                view = this.d;
            }
            if (mode == Integer.MIN_VALUE) {
                size = View.MeasureSpec.getSize(i11);
            } else {
                size = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f1898b) + iA, size));
        }
        view = this.f1899c;
        iA = a(view);
        if (mode == Integer.MIN_VALUE) {
            size = View.MeasureSpec.getSize(i11);
        } else {
            size = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f1898b) + iA, size));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1900e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1900e);
        }
        this.f1900e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1899c;
            if (view != null) {
                this.f1900e.setBounds(view.getLeft(), this.f1899c.getTop(), this.f1899c.getRight(), this.f1899c.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f1903h ? this.f1900e != null || this.f1901f != null : this.f1902g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1902g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1902g);
        }
        this.f1902g = drawable;
        boolean z10 = this.f1903h;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f1902g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f1900e != null || this.f1901f != null) : this.f1902g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1901f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1901f);
        }
        this.f1901f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1904i && (drawable2 = this.f1901f) != null) {
                drawable2.setBounds(this.f1898b.getLeft(), this.f1898b.getTop(), this.f1898b.getRight(), this.f1898b.getBottom());
            }
        }
        setWillNotDraw(!this.f1903h ? !(this.f1900e == null && this.f1901f == null) : this.f1902g != null);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        ScrollingTabContainerView scrollingTabContainerView2 = this.f1898b;
        if (scrollingTabContainerView2 != null) {
            removeView(scrollingTabContainerView2);
        }
        this.f1898b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f1897a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1900e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1901f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1902g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1900e;
        boolean z10 = this.f1903h;
        return (drawable == drawable2 && !z10) || (drawable == this.f1901f && this.f1904i) || ((drawable == this.f1902g && z10) || super.verifyDrawable(drawable));
    }
}
