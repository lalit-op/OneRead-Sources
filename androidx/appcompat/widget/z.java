package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f2933l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap<String, Method> f2934m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2935a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2936b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2937c = -1.0f;
    public float d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2938e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f2939f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2940g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f2941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f2942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f2943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f2944k;

    public static class a extends c {
        @Override // androidx.appcompat.widget.z.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) z.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    public static class b extends a {
        @Override // androidx.appcompat.widget.z.a, androidx.appcompat.widget.z.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.z.c
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public static class c {
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        public boolean b(TextView textView) {
            return ((Boolean) z.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    static {
        new ConcurrentHashMap();
    }

    public z(TextView textView) {
        this.f2942i = textView;
        this.f2943j = textView.getContext();
        int i10 = Build.VERSION.SDK_INT;
        this.f2944k = i10 >= 29 ? new b() : i10 >= 23 ? new a() : new c();
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = f2934m;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e4);
            return null;
        }
    }

    public static <T> T e(Object obj, String str, T t) {
        try {
            return (T) d(str).invoke(obj, new Object[0]);
        } catch (Exception e4) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e4);
            return t;
        }
    }

    public final void a() {
        if (i() && this.f2935a != 0) {
            if (this.f2936b) {
                if (this.f2942i.getMeasuredHeight() <= 0 || this.f2942i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f2944k.b(this.f2942i) ? 1048576 : (this.f2942i.getMeasuredWidth() - this.f2942i.getTotalPaddingLeft()) - this.f2942i.getTotalPaddingRight();
                int height = (this.f2942i.getHeight() - this.f2942i.getCompoundPaddingBottom()) - this.f2942i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f2933l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fC = c(rectF);
                    if (fC != this.f2942i.getTextSize()) {
                        f(fC, 0);
                    }
                }
            }
            this.f2936b = true;
        }
    }

    public final int c(RectF rectF) {
        byte b10;
        StaticLayout staticLayout;
        CharSequence transformation;
        int length = this.f2939f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = length - 1;
        int i11 = 1;
        int i12 = 0;
        while (i11 <= i10) {
            int i13 = (i11 + i10) / 2;
            int i14 = this.f2939f[i13];
            TextView textView = this.f2942i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i15 = Build.VERSION.SDK_INT;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f2941h;
            if (textPaint == null) {
                this.f2941h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f2941h.set(textView.getPaint());
            this.f2941h.setTextSize(i14);
            Layout.Alignment alignment = (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int iRound = Math.round(rectF.right);
            if (i15 >= 23) {
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f2941h, iRound);
                builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : maxLines);
                try {
                    this.f2944k.a(builderObtain, textView);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                staticLayout = builderObtain.build();
                b10 = -1;
            } else {
                b10 = -1;
                staticLayout = new StaticLayout(text, this.f2941h, iRound, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
            }
            if ((maxLines == b10 || (staticLayout.getLineCount() <= maxLines && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF.bottom) {
                int i16 = i13 + 1;
                i12 = i11;
                i11 = i16;
            } else {
                i12 = i13 - 1;
                i10 = i12;
            }
        }
        return this.f2939f[i12];
    }

    public final void f(float f10, int i10) {
        Context context = this.f2943j;
        float fApplyDimension = TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f2942i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f2936b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, new Object[0]);
                    }
                } catch (Exception e4) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e4);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (i() && this.f2935a == 1) {
            if (!this.f2940g || this.f2939f.length == 0) {
                int iFloor = ((int) Math.floor((this.f2938e - this.d) / this.f2937c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round((i10 * this.f2937c) + this.d);
                }
                this.f2939f = b(iArr);
            }
            this.f2936b = true;
        } else {
            this.f2936b = false;
        }
        return this.f2936b;
    }

    public final boolean h() {
        int[] iArr = this.f2939f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f2940g = z10;
        if (z10) {
            this.f2935a = 1;
            this.d = iArr[0];
            this.f2938e = iArr[length - 1];
            this.f2937c = -1.0f;
        }
        return z10;
    }

    public final boolean i() {
        return !(this.f2942i instanceof AppCompatEditText);
    }

    public final void j(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f2935a = 1;
        this.d = f10;
        this.f2938e = f11;
        this.f2937c = f12;
        this.f2940g = false;
    }
}
