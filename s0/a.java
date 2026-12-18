package s0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.m0;
import f4.b;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f15944a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0193a>> f15945b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f15946c = new Object();

    /* JADX INFO: renamed from: s0.a$a, reason: collision with other inner class name */
    public static class C0193a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f15947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f15948b;

        public C0193a(ColorStateList colorStateList, Configuration configuration) {
            this.f15947a = colorStateList;
            this.f15948b = configuration;
        }
    }

    public static void a(Context context, int i10, ColorStateList colorStateList) {
        synchronized (f15946c) {
            WeakHashMap<Context, SparseArray<C0193a>> weakHashMap = f15945b;
            SparseArray<C0193a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i10, new C0193a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    public static ColorStateList b(Context context, int i10) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        C0193a c0193a;
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i10);
        }
        synchronized (f15946c) {
            SparseArray<C0193a> sparseArray = f15945b.get(context);
            colorStateListA = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (c0193a = sparseArray.get(i10)) == null) {
                colorStateList = null;
            } else if (c0193a.f15948b.equals(context.getResources().getConfiguration())) {
                colorStateList = c0193a.f15947a;
            } else {
                sparseArray.remove(i10);
                colorStateList = null;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f15944a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i10, typedValue, true);
        int i11 = typedValue.type;
        if (!(i11 >= 28 && i11 <= 31)) {
            Resources resources2 = context.getResources();
            try {
                colorStateListA = b.a(resources2, resources2.getXml(i10), context.getTheme());
            } catch (Exception e4) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e4);
            }
        }
        if (colorStateListA == null) {
            return androidx.core.content.a.c(context, i10);
        }
        a(context, i10, colorStateListA);
        return colorStateListA;
    }

    public static Drawable c(Context context, int i10) {
        return m0.d().f(context, i10);
    }
}
