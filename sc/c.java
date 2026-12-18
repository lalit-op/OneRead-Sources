package sc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static ColorStateList a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListB = s0.a.b(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListB;
    }

    public static ColorStateList b(Context context, a1 a1Var, int i10) {
        int i11;
        ColorStateList colorStateListB;
        return (!a1Var.l(i10) || (i11 = a1Var.i(i10, 0)) == 0 || (colorStateListB = s0.a.b(context, i11)) == null) ? a1Var.b(i10) : colorStateListB;
    }

    public static Drawable c(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableC;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableC = s0.a.c(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableC;
    }
}
