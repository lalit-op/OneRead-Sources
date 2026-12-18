package com.google.android.flexbox;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import na.b;
import na.c;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6942c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f6945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f6946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f6951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseIntArray f6952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.flexbox.a f6953o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List<c> f6954p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.flexbox.a.C0068a f6955q;

    public static class a extends ViewGroup.MarginLayoutParams implements b {
        public static final Parcelable.Creator<a> CREATOR = new C0067a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f6957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f6958c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f6959e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6960f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6961g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f6962h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f6963i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f6964j;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        public static class C0067a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6956a = 1;
            this.f6957b = 0.0f;
            this.f6958c = 1.0f;
            this.d = -1;
            this.f6959e = -1.0f;
            this.f6960f = -1;
            this.f6961g = -1;
            this.f6962h = 16777215;
            this.f6963i = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f86z0);
            this.f6956a = typedArrayObtainStyledAttributes.getInt(8, 1);
            this.f6957b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            this.f6958c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            this.d = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.f6959e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.f6960f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            this.f6961g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
            this.f6962h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
            this.f6963i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
            this.f6964j = typedArrayObtainStyledAttributes.getBoolean(9, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(Parcel parcel) {
            super(0, 0);
            this.f6956a = 1;
            this.f6957b = 0.0f;
            this.f6958c = 1.0f;
            this.d = -1;
            this.f6959e = -1.0f;
            this.f6960f = -1;
            this.f6961g = -1;
            this.f6962h = 16777215;
            this.f6963i = 16777215;
            this.f6956a = parcel.readInt();
            this.f6957b = parcel.readFloat();
            this.f6958c = parcel.readFloat();
            this.d = parcel.readInt();
            this.f6959e = parcel.readFloat();
            this.f6960f = parcel.readInt();
            this.f6961g = parcel.readInt();
            this.f6962h = parcel.readInt();
            this.f6963i = parcel.readInt();
            this.f6964j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6956a = 1;
            this.f6957b = 0.0f;
            this.f6958c = 1.0f;
            this.d = -1;
            this.f6959e = -1.0f;
            this.f6960f = -1;
            this.f6961g = -1;
            this.f6962h = 16777215;
            this.f6963i = 16777215;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6956a = 1;
            this.f6957b = 0.0f;
            this.f6958c = 1.0f;
            this.d = -1;
            this.f6959e = -1.0f;
            this.f6960f = -1;
            this.f6961g = -1;
            this.f6962h = 16777215;
            this.f6963i = 16777215;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f6956a = 1;
            this.f6957b = 0.0f;
            this.f6958c = 1.0f;
            this.d = -1;
            this.f6959e = -1.0f;
            this.f6960f = -1;
            this.f6961g = -1;
            this.f6962h = 16777215;
            this.f6963i = 16777215;
            this.f6956a = aVar.f6956a;
            this.f6957b = aVar.f6957b;
            this.f6958c = aVar.f6958c;
            this.d = aVar.d;
            this.f6959e = aVar.f6959e;
            this.f6960f = aVar.f6960f;
            this.f6961g = aVar.f6961g;
            this.f6962h = aVar.f6962h;
            this.f6963i = aVar.f6963i;
            this.f6964j = aVar.f6964j;
        }

        @Override // na.b
        public final int d() {
            return this.d;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // na.b
        public final float e() {
            return this.f6958c;
        }

        @Override // na.b
        public final int g() {
            return this.f6960f;
        }

        @Override // na.b
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // na.b
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // na.b
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // na.b
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // na.b
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // na.b
        public final int getOrder() {
            return this.f6956a;
        }

        @Override // na.b
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // na.b
        public final void h(int i10) {
            this.f6961g = i10;
        }

        @Override // na.b
        public final float i() {
            return this.f6957b;
        }

        @Override // na.b
        public final float j() {
            return this.f6959e;
        }

        @Override // na.b
        public final int n() {
            return this.f6961g;
        }

        @Override // na.b
        public final boolean o() {
            return this.f6964j;
        }

        @Override // na.b
        public final int p() {
            return this.f6963i;
        }

        @Override // na.b
        public final int r() {
            return this.f6962h;
        }

        @Override // na.b
        public final void setMinWidth(int i10) {
            this.f6960f = i10;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6956a);
            parcel.writeFloat(this.f6957b);
            parcel.writeFloat(this.f6958c);
            parcel.writeInt(this.d);
            parcel.writeFloat(this.f6959e);
            parcel.writeInt(this.f6960f);
            parcel.writeInt(this.f6961g);
            parcel.writeInt(this.f6962h);
            parcel.writeInt(this.f6963i);
            parcel.writeByte(this.f6964j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6944f = -1;
        this.f6953o = new com.google.android.flexbox.a(this);
        this.f6954p = new ArrayList();
        this.f6955q = new com.google.android.flexbox.a.C0068a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.a.f84y0, i10, 0);
        this.f6940a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f6941b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f6942c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f6943e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f6944f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i11 != 0) {
            this.f6948j = i11;
            this.f6947i = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i12 != 0) {
            this.f6948j = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i13 != 0) {
            this.f6947i = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // na.a
    public final void a(View view, int i10, int i11, c cVar) {
        int i12;
        int i13;
        if (p(i10, i11)) {
            if (h()) {
                i12 = cVar.f14858e;
                i13 = this.f6950l;
            } else {
                i12 = cVar.f14858e;
                i13 = this.f6949k;
            }
            cVar.f14858e = i12 + i13;
            cVar.f14859f += i13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f6952n == null) {
            this.f6952n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f6952n;
        com.google.android.flexbox.a aVar = this.f6953o;
        na.a aVar2 = aVar.f7009a;
        int flexItemCount = aVar2.getFlexItemCount();
        ArrayList arrayListF = aVar.f(flexItemCount);
        com.google.android.flexbox.a.b bVar = new com.google.android.flexbox.a.b();
        if (view == null || !(layoutParams instanceof b)) {
            bVar.f7016b = 1;
        } else {
            bVar.f7016b = ((b) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= aVar2.getFlexItemCount()) {
            bVar.f7015a = flexItemCount;
        } else {
            bVar.f7015a = i10;
            for (int i11 = i10; i11 < flexItemCount; i11++) {
                ((com.google.android.flexbox.a.b) arrayListF.get(i11)).f7015a++;
            }
        }
        arrayListF.add(bVar);
        this.f6951m = com.google.android.flexbox.a.r(flexItemCount + 1, arrayListF, sparseIntArray);
        super.addView(view, i10, layoutParams);
    }

    @Override // na.a
    public final View b(int i10) {
        return o(i10);
    }

    @Override // na.a
    public final int c(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // na.a
    public final void d(int i10, View view) {
    }

    @Override // na.a
    public final View e(int i10) {
        return getChildAt(i10);
    }

    @Override // na.a
    public final int f(View view, int i10, int i11) {
        int i12;
        int i13;
        if (h()) {
            i12 = p(i10, i11) ? 0 + this.f6950l : 0;
            if ((this.f6948j & 4) <= 0) {
                return i12;
            }
            i13 = this.f6950l;
        } else {
            i12 = p(i10, i11) ? 0 + this.f6949k : 0;
            if ((this.f6947i & 4) <= 0) {
                return i12;
            }
            i13 = this.f6949k;
        }
        return i12 + i13;
    }

    @Override // na.a
    public final int g(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    @Override // na.a
    public int getAlignContent() {
        return this.f6943e;
    }

    @Override // na.a
    public int getAlignItems() {
        return this.d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f6945g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f6946h;
    }

    @Override // na.a
    public int getFlexDirection() {
        return this.f6940a;
    }

    @Override // na.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f6954p.size());
        for (c cVar : this.f6954p) {
            if (cVar.f14861h - cVar.f14862i != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // na.a
    public List<c> getFlexLinesInternal() {
        return this.f6954p;
    }

    @Override // na.a
    public int getFlexWrap() {
        return this.f6941b;
    }

    public int getJustifyContent() {
        return this.f6942c;
    }

    @Override // na.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f6954p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f14858e);
        }
        return iMax;
    }

    @Override // na.a
    public int getMaxLine() {
        return this.f6944f;
    }

    public int getShowDividerHorizontal() {
        return this.f6947i;
    }

    public int getShowDividerVertical() {
        return this.f6948j;
    }

    @Override // na.a
    public int getSumOfCrossSize() {
        int size = this.f6954p.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.f6954p.get(i11);
            if (q(i11)) {
                i10 += h() ? this.f6949k : this.f6950l;
            }
            if (r(i11)) {
                i10 += h() ? this.f6949k : this.f6950l;
            }
            i10 += cVar.f14860g;
        }
        return i10;
    }

    @Override // na.a
    public final boolean h() {
        int i10 = this.f6940a;
        return i10 == 0 || i10 == 1;
    }

    @Override // na.a
    public final void i(c cVar) {
        int i10;
        int i11;
        if (h()) {
            if ((this.f6948j & 4) <= 0) {
                return;
            }
            i10 = cVar.f14858e;
            i11 = this.f6950l;
        } else {
            if ((this.f6947i & 4) <= 0) {
                return;
            }
            i10 = cVar.f14858e;
            i11 = this.f6949k;
        }
        cVar.f14858e = i10 + i11;
        cVar.f14859f += i11;
    }

    @Override // na.a
    public final int j(View view) {
        return 0;
    }

    public final void k(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f6954p.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f6954p.get(i10);
            for (int i11 = 0; i11 < cVar.f14861h; i11++) {
                int i12 = cVar.f14868o + i11;
                View viewO = o(i12);
                if (viewO != null && viewO.getVisibility() != 8) {
                    a aVar = (a) viewO.getLayoutParams();
                    if (p(i12, i11)) {
                        n(canvas, z10 ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f6950l, cVar.f14856b, cVar.f14860g);
                    }
                    if (i11 == cVar.f14861h - 1 && (this.f6948j & 4) > 0) {
                        n(canvas, z10 ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f6950l : viewO.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin, cVar.f14856b, cVar.f14860g);
                    }
                }
            }
            if (q(i10)) {
                m(canvas, paddingLeft, z11 ? cVar.d : cVar.f14856b - this.f6949k, iMax);
            }
            if (r(i10) && (this.f6947i & 4) > 0) {
                m(canvas, paddingLeft, z11 ? cVar.f14856b - this.f6949k : cVar.d, iMax);
            }
        }
    }

    public final void l(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f6954p.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f6954p.get(i10);
            for (int i11 = 0; i11 < cVar.f14861h; i11++) {
                int i12 = cVar.f14868o + i11;
                View viewO = o(i12);
                if (viewO != null && viewO.getVisibility() != 8) {
                    a aVar = (a) viewO.getLayoutParams();
                    if (p(i12, i11)) {
                        m(canvas, cVar.f14855a, z11 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f6949k, cVar.f14860g);
                    }
                    if (i11 == cVar.f14861h - 1 && (this.f6947i & 4) > 0) {
                        m(canvas, cVar.f14855a, z11 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f6949k : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, cVar.f14860g);
                    }
                }
            }
            if (q(i10)) {
                n(canvas, z10 ? cVar.f14857c : cVar.f14855a - this.f6950l, paddingTop, iMax);
            }
            if (r(i10) && (this.f6948j & 4) > 0) {
                n(canvas, z10 ? cVar.f14855a - this.f6950l : cVar.f14857c, paddingTop, iMax);
            }
        }
    }

    public final void m(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f6945g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.f6949k + i11);
        this.f6945g.draw(canvas);
    }

    public final void n(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f6946h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.f6950l + i10, i12 + i11);
        this.f6946h.draw(canvas);
    }

    public final View o(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.f6951m;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0055 A[PHI: r0
  0x0055: PHI (r0v7 boolean) = (r0v5 boolean), (r0v10 boolean) binds: [B:42:0x0053, B:36:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10;
        if (this.f6946h == null && this.f6945g == null) {
            return;
        }
        if (this.f6947i == 0 && this.f6948j == 0) {
            return;
        }
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        int i10 = this.f6940a;
        boolean z11 = false;
        if (i10 == 0) {
            z10 = iD == 1;
            if (this.f6941b == 2) {
                z11 = true;
            }
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    boolean z12 = iD == 1;
                    if (this.f6941b == 2) {
                        z12 = !z12;
                    }
                    l(canvas, z12, false);
                    return;
                }
                if (i10 != 3) {
                    return;
                }
                z11 = iD == 1;
                if (this.f6941b == 2) {
                    z11 = !z11;
                }
                l(canvas, z11, true);
                return;
            }
            z10 = iD != 1;
            if (this.f6941b == 2) {
                z11 = true;
            }
        }
        k(canvas, z10, z11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        boolean z13;
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        int iD = n.d.d(this);
        int i14 = this.f6940a;
        if (i14 == 0) {
            s(iD == 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 1) {
            s(iD != 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 2) {
            z11 = iD == 1;
            if (this.f6941b == 2) {
                z11 = !z11;
            }
            z12 = z11;
            z13 = false;
        } else {
            if (i14 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.f6940a);
            }
            z11 = iD == 1;
            if (this.f6941b == 2) {
                z11 = !z11;
            }
            z12 = z11;
            z13 = true;
        }
        t(i10, i11, i12, i13, z12, z13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.f6952n == null) {
            this.f6952n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f6952n;
        com.google.android.flexbox.a aVar = this.f6953o;
        na.a aVar2 = aVar.f7009a;
        int flexItemCount = aVar2.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            z10 = true;
            break;
        }
        int i12 = 0;
        while (true) {
            if (i12 >= flexItemCount) {
                z10 = false;
                break;
            }
            View viewE = aVar2.e(i12);
            if (viewE != null && ((b) viewE.getLayoutParams()).getOrder() != sparseIntArray.get(i12)) {
                z10 = true;
                break;
            }
            i12++;
        }
        if (z10) {
            SparseIntArray sparseIntArray2 = this.f6952n;
            int flexItemCount2 = aVar.f7009a.getFlexItemCount();
            this.f6951m = com.google.android.flexbox.a.r(flexItemCount2, aVar.f(flexItemCount2), sparseIntArray2);
        }
        int i13 = this.f6940a;
        com.google.android.flexbox.a.C0068a c0068a = this.f6955q;
        if (i13 != 0 && i13 != 1) {
            if (i13 != 2 && i13 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f6940a);
            }
            this.f6954p.clear();
            c0068a.f7013a = null;
            c0068a.f7014b = 0;
            this.f6953o.b(this.f6955q, i11, i10, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, 0, -1, null);
            this.f6954p = c0068a.f7013a;
            aVar.h(i10, i11, 0);
            aVar.g(i10, i11, getPaddingRight() + getPaddingLeft());
            aVar.u(0);
            u(this.f6940a, i10, i11, c0068a.f7014b);
            return;
        }
        this.f6954p.clear();
        c0068a.f7013a = null;
        c0068a.f7014b = 0;
        this.f6953o.b(this.f6955q, i10, i11, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, 0, -1, null);
        this.f6954p = c0068a.f7013a;
        aVar.h(i10, i11, 0);
        if (this.d == 3) {
            for (c cVar : this.f6954p) {
                int iMax = Integer.MIN_VALUE;
                for (int i14 = 0; i14 < cVar.f14861h; i14++) {
                    View viewO = o(cVar.f14868o + i14);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        a aVar3 = (a) viewO.getLayoutParams();
                        iMax = Math.max(iMax, this.f6941b != 2 ? viewO.getMeasuredHeight() + Math.max(cVar.f14865l - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar3).topMargin) + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin : viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + Math.max(viewO.getBaseline() + (cVar.f14865l - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin));
                    }
                }
                cVar.f14860g = iMax;
            }
        }
        aVar.g(i10, i11, getPaddingBottom() + getPaddingTop());
        aVar.u(0);
        u(this.f6940a, i10, i11, c0068a.f7014b);
    }

    public final boolean p(int i10, int i11) {
        boolean z10;
        int i12 = 1;
        while (true) {
            if (i12 > i11) {
                z10 = true;
                break;
            }
            View viewO = o(i10 - i12);
            if (viewO != null && viewO.getVisibility() != 8) {
                z10 = false;
                break;
            }
            i12++;
        }
        if (z10) {
            if (h()) {
                return (this.f6948j & 1) != 0;
            }
            return (this.f6947i & 1) != 0;
        }
        if (h()) {
            return (this.f6948j & 2) != 0;
        }
        return (this.f6947i & 2) != 0;
    }

    public final boolean q(int i10) {
        boolean z10;
        if (i10 < 0 || i10 >= this.f6954p.size()) {
            return false;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                z10 = true;
                break;
            }
            c cVar = this.f6954p.get(i11);
            if (cVar.f14861h - cVar.f14862i > 0) {
                z10 = false;
                break;
            }
            i11++;
        }
        if (z10) {
            if (h()) {
                return (this.f6947i & 1) != 0;
            }
            return (this.f6948j & 1) != 0;
        }
        if (h()) {
            return (this.f6947i & 2) != 0;
        }
        return (this.f6948j & 2) != 0;
    }

    public final boolean r(int i10) {
        if (i10 < 0 || i10 >= this.f6954p.size()) {
            return false;
        }
        for (int i11 = i10 + 1; i11 < this.f6954p.size(); i11++) {
            c cVar = this.f6954p.get(i11);
            if (cVar.f14861h - cVar.f14862i > 0) {
                return false;
            }
        }
        if (h()) {
            return (this.f6947i & 4) != 0;
        }
        return (this.f6948j & 4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e1  */
    public final void s(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        float f10;
        float f11;
        int i14;
        View viewO;
        float f12;
        int i15;
        com.google.android.flexbox.a aVar;
        int iRound;
        int measuredWidth2;
        int measuredHeight;
        int measuredHeight2;
        int i16;
        int i17;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i18 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f6954p.size();
        int i19 = 0;
        while (i19 < size) {
            c cVar = this.f6954p.get(i19);
            if (q(i19)) {
                int i20 = this.f6949k;
                paddingBottom -= i20;
                paddingTop += i20;
            }
            int i21 = this.f6942c;
            int i22 = 1;
            if (i21 == 0) {
                measuredWidth = paddingLeft;
                f10 = i18 - paddingRight;
            } else if (i21 != 1) {
                if (i21 == 2) {
                    int i23 = cVar.f14858e;
                    measuredWidth = paddingLeft + ((i18 - i23) / 2.0f);
                    f10 = (i18 - paddingRight) - ((i18 - i23) / 2.0f);
                } else if (i21 == 3) {
                    measuredWidth = paddingLeft;
                    int i24 = cVar.f14861h - cVar.f14862i;
                    f11 = (i18 - cVar.f14858e) / (i24 != 1 ? i24 - 1 : 1.0f);
                    f10 = i18 - paddingRight;
                } else if (i21 == 4) {
                    int i25 = cVar.f14861h - cVar.f14862i;
                    f11 = i25 != 0 ? (i18 - cVar.f14858e) / i25 : 0.0f;
                    float f13 = f11 / 2.0f;
                    measuredWidth = paddingLeft + f13;
                    f10 = (i18 - paddingRight) - f13;
                } else {
                    if (i21 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f6942c);
                    }
                    int i26 = cVar.f14861h - cVar.f14862i;
                    f11 = i26 != 0 ? (i18 - cVar.f14858e) / (i26 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f11;
                    f10 = (i18 - paddingRight) - f11;
                }
                float fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < cVar.f14861h) {
                    int i27 = cVar.f14868o + i14;
                    viewO = o(i27);
                    if (viewO != null || viewO.getVisibility() == 8) {
                        paddingLeft = paddingLeft;
                        i14 = i14;
                    } else {
                        a aVar2 = (a) viewO.getLayoutParams();
                        float f14 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        float f15 = f10 - ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        if (p(i27, i14)) {
                            int i28 = this.f6950l;
                            float f16 = i28;
                            f14 += f16;
                            i15 = i28;
                            f12 = f15 - f16;
                        } else {
                            f12 = f15;
                            i15 = 0;
                        }
                        int i29 = (i14 != cVar.f14861h - i22 || (this.f6948j & 4) <= 0) ? 0 : this.f6950l;
                        if (this.f6941b == 2) {
                            if (z10) {
                                aVar = this.f6953o;
                                iRound = Math.round(f12) - viewO.getMeasuredWidth();
                                measuredHeight2 = paddingBottom - viewO.getMeasuredHeight();
                                measuredWidth2 = Math.round(f12);
                            } else {
                                aVar = this.f6953o;
                                iRound = Math.round(f14);
                                measuredHeight2 = paddingBottom - viewO.getMeasuredHeight();
                                measuredWidth2 = viewO.getMeasuredWidth() + Math.round(f14);
                            }
                            measuredHeight = paddingBottom;
                        } else {
                            paddingLeft = paddingLeft;
                            i14 = i14;
                            aVar2 = aVar2;
                            aVar = this.f6953o;
                            if (z10) {
                                iRound = Math.round(f12) - viewO.getMeasuredWidth();
                                measuredWidth2 = Math.round(f12);
                            } else {
                                iRound = Math.round(f14);
                                measuredWidth2 = viewO.getMeasuredWidth() + Math.round(f14);
                            }
                            measuredHeight = viewO.getMeasuredHeight() + paddingTop;
                            viewO = viewO;
                            cVar = cVar;
                            measuredHeight2 = paddingTop;
                        }
                        aVar.o(viewO, cVar, iRound, measuredHeight2, measuredWidth2, measuredHeight);
                        measuredWidth = f14 + viewO.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        float measuredWidth3 = f12 - ((viewO.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin);
                        if (z10) {
                            i16 = i29;
                            i17 = i15;
                        } else {
                            i16 = i15;
                            i17 = i29;
                        }
                        cVar.a(viewO, i16, 0, i17, 0);
                        f10 = measuredWidth3;
                    }
                    i14++;
                    paddingLeft = paddingLeft;
                    i22 = 1;
                }
                int i30 = paddingLeft;
                int i31 = cVar.f14860g;
                paddingTop += i31;
                paddingBottom -= i31;
                i19++;
                paddingLeft = i30;
            } else {
                int i32 = cVar.f14858e;
                f10 = i32 - paddingLeft;
                measuredWidth = (i18 - i32) + paddingRight;
            }
            f11 = 0.0f;
            float fMax2 = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < cVar.f14861h) {
                int i210 = cVar.f14868o + i14;
                viewO = o(i210);
                if (viewO != null) {
                    paddingLeft = paddingLeft;
                    i14 = i14;
                } else {
                    paddingLeft = paddingLeft;
                    i14 = i14;
                }
                i14++;
                paddingLeft = paddingLeft;
                i22 = 1;
            }
            int i33 = paddingLeft;
            int i34 = cVar.f14860g;
            paddingTop += i34;
            paddingBottom -= i34;
            i19++;
            paddingLeft = i33;
        }
    }

    public void setAlignContent(int i10) {
        if (this.f6943e != i10) {
            this.f6943e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.d != i10) {
            this.d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f6945g) {
            return;
        }
        this.f6945g = drawable;
        boolean z10 = false;
        this.f6949k = drawable != null ? drawable.getIntrinsicHeight() : 0;
        if (this.f6945g == null && this.f6946h == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f6946h) {
            return;
        }
        this.f6946h = drawable;
        boolean z10 = false;
        this.f6950l = drawable != null ? drawable.getIntrinsicWidth() : 0;
        if (this.f6945g == null && this.f6946h == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.f6940a != i10) {
            this.f6940a = i10;
            requestLayout();
        }
    }

    @Override // na.a
    public void setFlexLines(List<c> list) {
        this.f6954p = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f6941b != i10) {
            this.f6941b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f6942c != i10) {
            this.f6942c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f6944f != i10) {
            this.f6944f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f6947i) {
            this.f6947i = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f6948j) {
            this.f6948j = i10;
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6  */
    public final void t(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        float f10;
        int i14;
        float f11;
        float f12;
        int i15;
        View viewO;
        float f13;
        float f14;
        int i16;
        com.google.android.flexbox.a aVar;
        boolean z12;
        int iRound;
        int measuredWidth;
        int measuredHeight;
        int measuredWidth2;
        int i17;
        int i18;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i19 = i13 - i11;
        int i20 = (i12 - i10) - paddingRight;
        int size = this.f6954p.size();
        for (int i21 = 0; i21 < size; i21++) {
            c cVar = this.f6954p.get(i21);
            if (q(i21)) {
                int i22 = this.f6950l;
                paddingLeft += i22;
                i20 -= i22;
            }
            int i23 = this.f6942c;
            if (i23 != 0) {
                if (i23 == 1) {
                    int i24 = cVar.f14858e;
                    f10 = (i19 - i24) + paddingBottom;
                    i14 = i24 - paddingTop;
                } else if (i23 == 2) {
                    int i25 = cVar.f14858e;
                    f11 = (i19 - paddingBottom) - ((i19 - i25) / 2.0f);
                    f10 = paddingTop + ((i19 - i25) / 2.0f);
                    f12 = 0.0f;
                } else if (i23 == 3) {
                    f10 = paddingTop;
                    int i26 = cVar.f14861h - cVar.f14862i;
                    f12 = (i19 - cVar.f14858e) / (i26 != 1 ? i26 - 1 : 1.0f);
                    f11 = i19 - paddingBottom;
                } else if (i23 == 4) {
                    int i27 = cVar.f14861h - cVar.f14862i;
                    f12 = i27 != 0 ? (i19 - cVar.f14858e) / i27 : 0.0f;
                    float f15 = f12 / 2.0f;
                    f10 = paddingTop + f15;
                    f11 = (i19 - paddingBottom) - f15;
                } else {
                    if (i23 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f6942c);
                    }
                    int i28 = cVar.f14861h - cVar.f14862i;
                    f12 = i28 != 0 ? (i19 - cVar.f14858e) / (i28 + 1) : 0.0f;
                    f10 = paddingTop + f12;
                    f11 = (i19 - paddingBottom) - f12;
                }
                float fMax = Math.max(f12, 0.0f);
                i15 = 0;
                while (i15 < cVar.f14861h) {
                    int i29 = cVar.f14868o + i15;
                    viewO = o(i29);
                    if (viewO != null || viewO.getVisibility() == 8) {
                        i15 = i15;
                    } else {
                        a aVar2 = (a) viewO.getLayoutParams();
                        float f16 = f10 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                        float f17 = f11 - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (p(i29, i15)) {
                            int i30 = this.f6949k;
                            float f18 = i30;
                            f13 = f16 + f18;
                            i16 = i30;
                            f14 = f17 - f18;
                        } else {
                            f13 = f16;
                            f14 = f17;
                            i16 = 0;
                        }
                        int i31 = (i15 != cVar.f14861h - 1 || (this.f6947i & 4) <= 0) ? 0 : this.f6949k;
                        if (!z10) {
                            aVar = this.f6953o;
                            z12 = false;
                            if (z11) {
                                iRound = Math.round(f14) - viewO.getMeasuredHeight();
                                measuredWidth = viewO.getMeasuredWidth() + paddingLeft;
                                measuredHeight = Math.round(f14);
                            } else {
                                iRound = Math.round(f13);
                                measuredWidth = viewO.getMeasuredWidth() + paddingLeft;
                                measuredHeight = viewO.getMeasuredHeight() + Math.round(f13);
                            }
                            measuredWidth2 = paddingLeft;
                        } else if (z11) {
                            aVar = this.f6953o;
                            z12 = true;
                            measuredWidth2 = i20 - viewO.getMeasuredWidth();
                            iRound = Math.round(f14) - viewO.getMeasuredHeight();
                            measuredWidth = i20;
                            measuredHeight = Math.round(f14);
                        } else {
                            aVar = this.f6953o;
                            z12 = true;
                            measuredWidth2 = i20 - viewO.getMeasuredWidth();
                            iRound = Math.round(f13);
                            measuredHeight = viewO.getMeasuredHeight() + Math.round(f13);
                            measuredWidth = i20;
                        }
                        aVar.p(viewO, cVar, z12, measuredWidth2, iRound, measuredWidth, measuredHeight);
                        float measuredHeight2 = viewO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin + f13;
                        float measuredHeight3 = f14 - ((viewO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin);
                        if (z11) {
                            i17 = i31;
                            i18 = i16;
                        } else {
                            i17 = i16;
                            i18 = i31;
                        }
                        cVar.a(viewO, 0, i17, 0, i18);
                        f10 = measuredHeight2;
                        f11 = measuredHeight3;
                    }
                    i15++;
                }
                int i32 = cVar.f14860g;
                paddingLeft += i32;
                i20 -= i32;
            } else {
                f10 = paddingTop;
                i14 = i19 - paddingBottom;
            }
            f11 = i14;
            f12 = 0.0f;
            float fMax2 = Math.max(f12, 0.0f);
            i15 = 0;
            while (i15 < cVar.f14861h) {
                int i210 = cVar.f14868o + i15;
                viewO = o(i210);
                if (viewO != null) {
                    i15 = i15;
                } else {
                    i15 = i15;
                }
                i15++;
            }
            int i33 = cVar.f14860g;
            paddingLeft += i33;
            i20 -= i33;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    public final void u(int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 == 0 || i10 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(d.b("Invalid flex direction: ", i10));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(d.b("Unknown width mode is set: ", mode));
            }
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i12, i13);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(d.b("Unknown height mode is set: ", mode2));
            }
            if (size2 < paddingBottom) {
                i13 = View.combineMeasuredStates(i13, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }
}
