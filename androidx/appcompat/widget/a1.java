package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f2224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f2225c;

    public a1(Context context, TypedArray typedArray) {
        this.f2223a = context;
        this.f2224b = typedArray;
    }

    public static a1 m(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        return new a1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, 0));
    }

    public final boolean a(int i10, boolean z10) {
        return this.f2224b.getBoolean(i10, z10);
    }

    public final ColorStateList b(int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = this.f2224b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListB = s0.a.b(this.f2223a, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListB;
    }

    public final int c(int i10, int i11) {
        return this.f2224b.getDimensionPixelOffset(i10, i11);
    }

    public final int d(int i10, int i11) {
        return this.f2224b.getDimensionPixelSize(i10, i11);
    }

    public final Drawable e(int i10) {
        int resourceId;
        TypedArray typedArray = this.f2224b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) ? typedArray.getDrawable(i10) : s0.a.c(this.f2223a, resourceId);
    }

    public final Drawable f(int i10) {
        int resourceId;
        Drawable drawableG;
        if (!this.f2224b.hasValue(i10) || (resourceId = this.f2224b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        g gVarA = g.a();
        Context context = this.f2223a;
        synchronized (gVarA) {
            drawableG = gVarA.f2294a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public final Typeface g(int i10, int i11, x.a aVar) {
        int resourceId = this.f2224b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2225c == null) {
            this.f2225c = new TypedValue();
        }
        TypedValue typedValue = this.f2225c;
        ThreadLocal<TypedValue> threadLocal = f4.f.f11028a;
        Context context = this.f2223a;
        if (context.isRestricted()) {
            return null;
        }
        return f4.f.b(context, resourceId, typedValue, i11, aVar, true);
    }

    public final int h(int i10, int i11) {
        return this.f2224b.getInt(i10, i11);
    }

    public final int i(int i10, int i11) {
        return this.f2224b.getResourceId(i10, i11);
    }

    public final String j(int i10) {
        return this.f2224b.getString(i10);
    }

    public final CharSequence k(int i10) {
        return this.f2224b.getText(i10);
    }

    public final boolean l(int i10) {
        return this.f2224b.hasValue(i10);
    }

    public final void n() {
        this.f2224b.recycle();
    }
}
