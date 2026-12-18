package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes2.dex */
public final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f7863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Constructor<StaticLayout> f7864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static TextDirectionHeuristic f7865l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f7866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f7867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7868c;
    public int d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7872h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f7869e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7870f = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7871g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f7873i = null;

    public static class StaticLayoutBuilderCompatException extends Exception {
        public StaticLayoutBuilderCompatException(Throwable th2) {
            super("Error thrown initializing StaticLayout " + th2.getMessage(), th2);
        }
    }

    public StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f7866a = charSequence;
        this.f7867b = textPaint;
        this.f7868c = i10;
        this.d = charSequence.length();
    }

    public final StaticLayout a() throws StaticLayoutBuilderCompatException {
        if (this.f7866a == null) {
            this.f7866a = "";
        }
        int iMax = Math.max(0, this.f7868c);
        CharSequence charSequenceEllipsize = this.f7866a;
        int i10 = this.f7870f;
        TextPaint textPaint = this.f7867b;
        if (i10 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f7873i);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            if (this.f7872h) {
                this.f7869e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
            builderObtain.setAlignment(this.f7869e);
            builderObtain.setIncludePad(this.f7871g);
            builderObtain.setTextDirection(this.f7872h ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f7873i;
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(this.f7870f);
            return builderObtain.build();
        }
        if (!f7863j) {
            try {
                f7865l = this.f7872h && i11 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                f7864k = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f7863j = true;
            } catch (Exception e4) {
                throw new StaticLayoutBuilderCompatException(e4);
            }
        }
        try {
            Constructor<StaticLayout> constructor = f7864k;
            constructor.getClass();
            TextDirectionHeuristic textDirectionHeuristic = f7865l;
            textDirectionHeuristic.getClass();
            return constructor.newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.d), textPaint, Integer.valueOf(iMax), this.f7869e, textDirectionHeuristic, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f7871g), null, Integer.valueOf(iMax), Integer.valueOf(this.f7870f));
        } catch (Exception e10) {
            throw new StaticLayoutBuilderCompatException(e10);
        }
    }
}
