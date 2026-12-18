package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f1906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f1907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f1909l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f1910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f1911n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f1912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f1916s;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w0.a f1917a;

        public a(w0.a aVar) {
            this.f1917a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f1917a.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.d, i10, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : s0.a.c(context, resourceId);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(this, drawable);
        this.f1913p = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f1914q = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f2216e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f1916s = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    public final void f(w0.a aVar) {
        View viewInflate;
        c cVar;
        c cVar2;
        androidx.appcompat.view.menu.n nVar;
        androidx.appcompat.view.menu.n nVar2;
        c.a aVar2;
        View view = this.f1908k;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.f1908k;
            }
            this.f1908k.findViewById(R.id.action_mode_close_button).setOnClickListener(new a(aVar));
            androidx.appcompat.view.menu.g gVarE = aVar.e();
            cVar = this.d;
            if (cVar != null) {
                cVar.i();
                aVar2 = cVar.f2239u;
                if (aVar2 != null && aVar2.b()) {
                    aVar2.f1871j.dismiss();
                }
            }
            c cVar3 = new c(getContext());
            this.d = cVar3;
            cVar3.f2232m = true;
            cVar3.f2233n = true;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            gVarE.b(this.d, this.f2214b);
            cVar2 = this.d;
            nVar = cVar2.f1762h;
            if (nVar == null) {
                androidx.appcompat.view.menu.n nVar3 = (androidx.appcompat.view.menu.n) cVar2.d.inflate(cVar2.f1760f, (ViewGroup) this, false);
                cVar2.f1762h = nVar3;
                nVar3.b(cVar2.f1758c);
                cVar2.c(true);
            }
            nVar2 = cVar2.f1762h;
            if (nVar != nVar2) {
                ((ActionMenuView) nVar2).setPresenter(cVar2);
            }
            ActionMenuView actionMenuView = (ActionMenuView) nVar2;
            this.f2215c = actionMenuView;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.c.q(actionMenuView, null);
            addView(this.f2215c, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.f1916s, (ViewGroup) this, false);
        this.f1908k = viewInflate;
        addView(viewInflate);
        this.f1908k.findViewById(R.id.action_mode_close_button).setOnClickListener(new a(aVar));
        androidx.appcompat.view.menu.g gVarE2 = aVar.e();
        cVar = this.d;
        if (cVar != null) {
            cVar.i();
            aVar2 = cVar.f2239u;
            if (aVar2 != null) {
                aVar2.f1871j.dismiss();
            }
        }
        c cVar4 = new c(getContext());
        this.d = cVar4;
        cVar4.f2232m = true;
        cVar4.f2233n = true;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        gVarE2.b(this.d, this.f2214b);
        cVar2 = this.d;
        nVar = cVar2.f1762h;
        if (nVar == null) {
            androidx.appcompat.view.menu.n nVar4 = (androidx.appcompat.view.menu.n) cVar2.d.inflate(cVar2.f1760f, (ViewGroup) this, false);
            cVar2.f1762h = nVar4;
            nVar4.b(cVar2.f1758c);
            cVar2.c(true);
        }
        nVar2 = cVar2.f1762h;
        if (nVar != nVar2) {
            ((ActionMenuView) nVar2).setPresenter(cVar2);
        }
        ActionMenuView actionMenuView2 = (ActionMenuView) nVar2;
        this.f2215c = actionMenuView2;
        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
        n4.n.c.q(actionMenuView2, null);
        addView(this.f2215c, layoutParams2);
    }

    public final void g() {
        if (this.f1910m == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1910m = linearLayout;
            this.f1911n = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f1912o = (TextView) this.f1910m.findViewById(R.id.action_bar_subtitle);
            int i10 = this.f1913p;
            if (i10 != 0) {
                this.f1911n.setTextAppearance(getContext(), i10);
            }
            int i11 = this.f1914q;
            if (i11 != 0) {
                this.f1912o.setTextAppearance(getContext(), i11);
            }
        }
        this.f1911n.setText(this.f1906i);
        this.f1912o.setText(this.f1907j);
        boolean z10 = !TextUtils.isEmpty(this.f1906i);
        boolean z11 = !TextUtils.isEmpty(this.f1907j);
        int i12 = 0;
        this.f1912o.setVisibility(z11 ? 0 : 8);
        LinearLayout linearLayout2 = this.f1910m;
        if (!z10 && !z11) {
            i12 = 8;
        }
        linearLayout2.setVisibility(i12);
        if (this.f1910m.getParent() == null) {
            addView(this.f1910m);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1907j;
    }

    public CharSequence getTitle() {
        return this.f1906i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.d;
        if (cVar != null) {
            cVar.i();
            c.a aVar = this.d.f2239u;
            if (aVar == null || !aVar.b()) {
                return;
            }
            aVar.f1871j.dismiss();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f1906i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zA = i1.a(this);
        int paddingRight = zA ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1908k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1908k.getLayoutParams();
            int i14 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i16 = zA ? paddingRight - i14 : paddingRight + i14;
            int iD = androidx.appcompat.widget.a.d(i16, paddingTop, paddingTop2, this.f1908k, zA) + i16;
            paddingRight = zA ? iD - i15 : iD + i15;
        }
        LinearLayout linearLayout = this.f1910m;
        if (linearLayout != null && this.f1909l == null && linearLayout.getVisibility() != 8) {
            paddingRight += androidx.appcompat.widget.a.d(paddingRight, paddingTop, paddingTop2, this.f1910m, zA);
        }
        View view2 = this.f1909l;
        if (view2 != null) {
            androidx.appcompat.widget.a.d(paddingRight, paddingTop, paddingTop2, view2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2215c;
        if (actionMenuView != null) {
            androidx.appcompat.widget.a.d(paddingLeft, paddingTop, paddingTop2, actionMenuView, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f2216e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f1908k;
        if (view != null) {
            int iC = androidx.appcompat.widget.a.c(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1908k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2215c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = androidx.appcompat.widget.a.c(this.f2215c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f1910m;
        if (linearLayout != null && this.f1909l == null) {
            if (this.f1915r) {
                this.f1910m.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f1910m.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f1910m.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = androidx.appcompat.widget.a.c(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f1909l;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f1909l.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f2216e <= 0) {
            int childCount = getChildCount();
            size2 = 0;
            for (int i16 = 0; i16 < childCount; i16++) {
                int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
                if (measuredHeight > size2) {
                    size2 = measuredHeight;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i10) {
        this.f2216e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1909l;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1909l = view;
        if (view != null && (linearLayout = this.f1910m) != null) {
            removeView(linearLayout);
            this.f1910m = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1907j = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1906i = charSequence;
        g();
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f1915r) {
            requestLayout();
        }
        this.f1915r = z10;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
