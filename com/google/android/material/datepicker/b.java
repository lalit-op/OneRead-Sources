package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f7709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f7710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f7711c;
    public final ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final vc.k f7713f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, vc.k kVar, Rect rect) {
        a0.a.m(rect.left);
        a0.a.m(rect.top);
        a0.a.m(rect.right);
        a0.a.m(rect.bottom);
        this.f7709a = rect;
        this.f7710b = colorStateList2;
        this.f7711c = colorStateList;
        this.d = colorStateList3;
        this.f7712e = i10;
        this.f7713f = kVar;
    }

    public static b a(Context context, int i10) {
        if (!(i10 != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, a0.a.f83y);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = sc.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = sc.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = sc.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        vc.k kVar = new vc.k(vc.k.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new vc.a(0)));
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVar, rect);
    }

    public final void b(TextView textView) {
        vc.g gVar = new vc.g();
        vc.g gVar2 = new vc.g();
        vc.k kVar = this.f7713f;
        gVar.setShapeAppearanceModel(kVar);
        gVar2.setShapeAppearanceModel(kVar);
        gVar.l(this.f7711c);
        gVar.f17187a.f17217k = this.f7712e;
        gVar.invalidateSelf();
        gVar.q(this.d);
        ColorStateList colorStateList = this.f7710b;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), gVar, gVar2);
        Rect rect = this.f7709a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.c.q(textView, insetDrawable);
    }
}
