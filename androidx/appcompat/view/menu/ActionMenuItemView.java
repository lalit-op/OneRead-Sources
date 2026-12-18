package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.j0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements n.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f1711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f1712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f1713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g.b f1714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f1715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f1716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1721o;

    public class a extends j0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.j0
        public final p b() {
            androidx.appcompat.widget.c.a aVar;
            b bVar = ActionMenuItemView.this.f1716j;
            if (bVar == null || (aVar = androidx.appcompat.widget.c.this.f2239u) == null) {
                return null;
            }
            return aVar.a();
        }

        @Override // androidx.appcompat.widget.j0
        public final boolean c() {
            p pVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            g.b bVar = actionMenuItemView.f1714h;
            return bVar != null && bVar.a(actionMenuItemView.f1711e) && (pVarB = b()) != null && pVarB.a();
        }
    }

    public static abstract class b {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f1717k = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.f91c, i10, 0);
        this.f1719m = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1721o = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1720n = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
        return e();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean c() {
        return e() && this.f1711e.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public final void d(i iVar) {
        this.f1711e = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitleCondensed());
        setId(iVar.f1830a);
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f1715i == null) {
            this.f1715i = new a();
        }
    }

    public final boolean e() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        return i10 >= 480 || (i10 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1711e;
    }

    public final void h() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1712f);
        if (this.f1713g != null) {
            if (!((this.f1711e.f1851y & 4) == 4) || (!this.f1717k && !this.f1718l)) {
                z10 = false;
            }
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f1712f : null);
        CharSequence charSequence = this.f1711e.f1845q;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z12 ? null : this.f1711e.f1833e;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f1711e.f1846r;
        if (TextUtils.isEmpty(charSequence2)) {
            e1.a(this, z12 ? null : this.f1711e.f1833e);
        } else {
            e1.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g.b bVar = this.f1714h;
        if (bVar != null) {
            bVar.a(this.f1711e);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1717k = g();
        h();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean zE = e();
        if (zE && (i12 = this.f1720n) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i13 = this.f1719m;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        if (mode != 1073741824 && i13 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zE || this.f1713g == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1713g.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f1711e.hasSubMenu() && (aVar = this.f1715i) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f1718l != z10) {
            this.f1718l = z10;
            i iVar = this.f1711e;
            if (iVar != null) {
                g gVar = iVar.f1842n;
                gVar.f1815k = true;
                gVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1713g = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f1721o;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(g.b bVar) {
        this.f1714h = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f1720n = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f1716j = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1712f = charSequence;
        h();
    }
}
