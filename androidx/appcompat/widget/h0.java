package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2314c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Field f2317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f2318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p4.e f2322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f2323m;

    public static class a extends t0.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2324b;

        public a(Drawable drawable) {
            super(drawable);
            this.f2324b = true;
        }

        @Override // t0.c, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            if (this.f2324b) {
                super.draw(canvas);
            }
        }

        @Override // t0.c, android.graphics.drawable.Drawable
        public final void setHotspot(float f10, float f11) {
            if (this.f2324b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // t0.c, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f2324b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // t0.c, android.graphics.drawable.Drawable
        public final boolean setState(int[] iArr) {
            if (this.f2324b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // t0.c, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean z10, boolean z11) {
            if (this.f2324b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0 h0Var = h0.this;
            h0Var.f2323m = null;
            h0Var.drawableStateChanged();
        }
    }

    public h0(Context context, boolean z10) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f2312a = new Rect();
        this.f2313b = 0;
        this.f2314c = 0;
        this.d = 0;
        this.f2315e = 0;
        this.f2320j = z10;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f2317g = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e4) {
            e4.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z10) {
        a aVar = this.f2318h;
        if (aVar != null) {
            aVar.f2324b = z10;
        }
    }

    public final int a(int i10, int i11) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i12 = 0;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = adapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i13, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i10, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i13 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i11) {
                return i11;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x0147  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0161  */
    public final boolean b(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        View childAt;
        View childAt2;
        p4.e eVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z12 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || z12) {
                this.f2321k = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f2316f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                if (this.f2322l == null) {
                    this.f2322l = new p4.e(this);
                }
                p4.e eVar2 = this.f2322l;
                boolean z13 = eVar2.f15167p;
                eVar2.f15167p = true;
                eVar2.onTouch(this, motionEvent);
            } else {
                eVar = this.f2322l;
                if (eVar != null) {
                    if (eVar.f15167p) {
                        eVar.d();
                    }
                    eVar.f15167p = false;
                }
            }
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z10 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y7 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y7);
            if (iPointToPosition == -1) {
                z12 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x;
                float f11 = y7;
                this.f2321k = true;
                drawableHotspotChanged(f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i11 = this.f2316f;
                if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f2316f = iPointToPosition;
                childAt3.drawableHotspotChanged(f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z14 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z14) {
                    selector.setVisible(false, false);
                }
                Field field = this.f2317g;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f2312a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f2313b;
                rect.top -= this.f2314c;
                rect.right += this.d;
                rect.bottom += this.f2315e;
                try {
                    boolean z15 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z15) {
                        field.set(this, Boolean.valueOf(!z15));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e4) {
                    e4.printStackTrace();
                }
                if (z14) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    z11 = false;
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                } else {
                    z11 = false;
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f10, f11);
                }
                setSelectorEnabled(z11);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z10 = true;
                z12 = false;
            }
        }
        if (z10) {
            this.f2321k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f2316f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f2321k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f2316f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            if (this.f2322l == null) {
                this.f2322l = new p4.e(this);
            }
            p4.e eVar3 = this.f2322l;
            boolean z16 = eVar3.f15167p;
            eVar3.f15167p = true;
            eVar3.onTouch(this, motionEvent);
        } else {
            eVar = this.f2322l;
            if (eVar != null) {
                if (eVar.f15167p) {
                    eVar.d();
                }
                eVar.f15167p = false;
            }
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f2312a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f2323m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        Drawable selector = getSelector();
        if (selector != null && this.f2321k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f2320j || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f2320j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f2320j || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f2320j && this.f2319i) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f2323m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f2323m == null) {
            b bVar = new b();
            this.f2323m = bVar;
            post(bVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                Drawable selector = getSelector();
                if (selector != null && this.f2321k && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2316f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f2323m;
        if (bVar != null) {
            h0 h0Var = h0.this;
            h0Var.f2323m = null;
            h0Var.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f2319i = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f2318h = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2313b = rect.left;
        this.f2314c = rect.top;
        this.d = rect.right;
        this.f2315e = rect.bottom;
    }
}
