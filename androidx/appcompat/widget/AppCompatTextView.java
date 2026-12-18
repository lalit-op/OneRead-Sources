package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements p4.h, p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f2021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f2022c;
    public Future<l4.b> d;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        x0.a(context);
        v0.a(getContext(), this);
        e eVar = new e(this);
        this.f2020a = eVar;
        eVar.d(attributeSet, i10);
        x xVar = new x(this);
        this.f2021b = xVar;
        xVar.d(attributeSet, i10);
        xVar.b();
        this.f2022c = new r(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f2020a;
        if (eVar != null) {
            eVar.a();
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (p4.b.V) {
            return super.getAutoSizeMaxTextSize();
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            return Math.round(xVar.f2921i.f2938e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (p4.b.V) {
            return super.getAutoSizeMinTextSize();
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            return Math.round(xVar.f2921i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (p4.b.V) {
            return super.getAutoSizeStepGranularity();
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            return Math.round(xVar.f2921i.f2937c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (p4.b.V) {
            return super.getAutoSizeTextAvailableSizes();
        }
        x xVar = this.f2021b;
        return xVar != null ? xVar.f2921i.f2939f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (p4.b.V) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            return xVar.f2921i.f2935a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f2020a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f2020a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        y0 y0Var = this.f2021b.f2920h;
        if (y0Var != null) {
            return y0Var.f2930a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        y0 y0Var = this.f2021b.f2920h;
        if (y0Var != null) {
            return y0Var.f2931b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<l4.b> future = this.d;
        if (future != null) {
            try {
                this.d = null;
                p4.g.d(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        r rVar;
        return (Build.VERSION.SDK_INT >= 28 || (rVar = this.f2022c) == null) ? super.getTextClassifier() : rVar.a();
    }

    public l4.b.a getTextMetricsParamsCompat() {
        return p4.g.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        rb.a.V(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        x xVar = this.f2021b;
        if (xVar == null || p4.b.V) {
            return;
        }
        xVar.f2921i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        Future<l4.b> future = this.d;
        if (future != null) {
            try {
                this.d = null;
                p4.g.d(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        x xVar = this.f2021b;
        if (xVar == null || p4.b.V) {
            return;
        }
        z zVar = xVar.f2921i;
        if (zVar.i() && zVar.f2935a != 0) {
            zVar.a();
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (p4.b.V) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.f(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (p4.b.V) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.g(iArr, i10);
        }
    }

    @Override // android.widget.TextView, p4.b
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (p4.b.V) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.h(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f2020a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f2020a;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? s0.a.c(context, i10) : null, i11 != 0 ? s0.a.c(context, i11) : null, i12 != 0 ? s0.a.c(context, i12) : null, i13 != 0 ? s0.a.c(context, i13) : null);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? s0.a.c(context, i10) : null, i11 != 0 ? s0.a.c(context, i11) : null, i12 != 0 ? s0.a.c(context, i12) : null, i13 != 0 ? s0.a.c(context, i13) : null);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(p4.g.f(callback, this));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i10);
        } else {
            p4.g.b(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i10);
        } else {
            p4.g.c(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        a0.a.m(i10);
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i10 != fontMetricsInt) {
            setLineSpacing(i10 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(l4.b bVar) {
        p4.g.d(this, bVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f2020a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f2020a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // p4.h
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        x xVar = this.f2021b;
        if (xVar.f2920h == null) {
            xVar.f2920h = new y0();
        }
        y0 y0Var = xVar.f2920h;
        y0Var.f2930a = colorStateList;
        y0Var.d = colorStateList != null;
        xVar.f2915b = y0Var;
        xVar.f2916c = y0Var;
        xVar.d = y0Var;
        xVar.f2917e = y0Var;
        xVar.f2918f = y0Var;
        xVar.f2919g = y0Var;
        xVar.b();
    }

    @Override // p4.h
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        x xVar = this.f2021b;
        if (xVar.f2920h == null) {
            xVar.f2920h = new y0();
        }
        y0 y0Var = xVar.f2920h;
        y0Var.f2931b = mode;
        y0Var.f2932c = mode != null;
        xVar.f2915b = y0Var;
        xVar.f2916c = y0Var;
        xVar.d = y0Var;
        xVar.f2917e = y0Var;
        xVar.f2918f = y0Var;
        xVar.f2919g = y0Var;
        xVar.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.e(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        r rVar;
        if (Build.VERSION.SDK_INT >= 28 || (rVar = this.f2022c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            rVar.f2474b = textClassifier;
        }
    }

    public void setTextFuture(Future<l4.b> future) {
        this.d = future;
        if (future != null) {
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0032  */
    public void setTextMetricsParamsCompat(l4.b.a aVar) {
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        TextDirectionHeuristic textDirectionHeuristic = aVar.f13727b;
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            i10 = 1;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            i10 = 2;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            i10 = 3;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            i10 = 4;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            i10 = 5;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            i10 = 6;
        } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
            i10 = 7;
        } else {
            i10 = 1;
        }
        setTextDirection(i10);
        TextPaint textPaint = aVar.f13726a;
        if (i11 >= 23) {
            getPaint().set(textPaint);
            setBreakStrategy(aVar.f13728c);
            setHyphenationFrequency(aVar.d);
        } else {
            float textScaleX = textPaint.getTextScaleX();
            getPaint().set(textPaint);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        boolean z10 = p4.b.V;
        if (z10) {
            super.setTextSize(i10, f10);
            return;
        }
        x xVar = this.f2021b;
        if (xVar == null || z10) {
            return;
        }
        z zVar = xVar.f2921i;
        if (zVar.i() && zVar.f2935a != 0) {
            return;
        }
        zVar.f(f10, i10);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i10) {
        Typeface typefaceCreate;
        if (typeface == null || i10 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            g4.k kVar = g4.d.f11452a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i10);
        }
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        super.setTypeface(typeface, i10);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        x xVar = this.f2021b;
        if (xVar != null) {
            xVar.b();
        }
    }
}
