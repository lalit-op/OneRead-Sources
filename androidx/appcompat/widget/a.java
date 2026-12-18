package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0015a f2213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f2215c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n4.s f2217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2219h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public class C0015a implements n4.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2220a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2221b;

        public C0015a() {
        }

        @Override // n4.t
        public final void a() {
            if (this.f2220a) {
                return;
            }
            a aVar = a.this;
            aVar.f2217f = null;
            a.super.setVisibility(this.f2221b);
        }

        @Override // n4.t
        public final void b(View view) {
            this.f2220a = true;
        }

        @Override // n4.t
        public final void c() {
            a.super.setVisibility(0);
            this.f2220a = false;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2213a = new C0015a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f2214b = context;
        } else {
            this.f2214b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int c(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - 0);
    }

    public static int d(int i10, int i11, int i12, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = ((i12 - measuredHeight) / 2) + i11;
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final n4.s e(int i10, long j10) {
        n4.s sVar = this.f2217f;
        if (sVar != null) {
            sVar.b();
        }
        C0015a c0015a = this.f2213a;
        if (i10 != 0) {
            n4.s sVarA = n4.n.a(this);
            sVarA.a(0.0f);
            sVarA.c(j10);
            a.this.f2217f = sVarA;
            c0015a.f2221b = i10;
            sVarA.d(c0015a);
            return sVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        n4.s sVarA2 = n4.n.a(this);
        sVarA2.a(1.0f);
        sVarA2.c(j10);
        a.this.f2217f = sVarA2;
        c0015a.f2221b = i10;
        sVarA2.d(c0015a);
        return sVarA2;
    }

    public int getAnimatedVisibility() {
        return this.f2217f != null ? this.f2213a.f2221b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2216e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i10;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, a0.b.f87a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.d;
        if (cVar != null) {
            Configuration configuration2 = cVar.f1757b.getResources().getConfiguration();
            int i11 = configuration2.screenWidthDp;
            int i12 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i11 > 600 || ((i11 > 960 && i12 > 720) || (i11 > 720 && i12 > 960))) {
                i10 = 5;
            } else if (i11 >= 500 || ((i11 > 640 && i12 > 480) || (i11 > 480 && i12 > 640))) {
                i10 = 4;
            } else {
                i10 = i11 >= 360 ? 3 : 2;
            }
            cVar.f2236q = i10;
            androidx.appcompat.view.menu.g gVar = cVar.f1758c;
            if (gVar != null) {
                gVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2219h = false;
        }
        if (!this.f2219h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2219h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2219h = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2218g = false;
        }
        if (!this.f2218g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2218g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2218g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f2216e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            n4.s sVar = this.f2217f;
            if (sVar != null) {
                sVar.b();
            }
            super.setVisibility(i10);
        }
    }
}
