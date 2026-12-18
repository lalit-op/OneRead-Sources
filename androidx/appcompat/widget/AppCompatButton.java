package androidx.appcompat.widget;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements p4.b, p4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f1980b;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        x0.a(context);
        v0.a(getContext(), this);
        e eVar = new e(this);
        this.f1979a = eVar;
        eVar.d(attributeSet, i10);
        x xVar = new x(this);
        this.f1980b = xVar;
        xVar.d(attributeSet, i10);
        xVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f1979a;
        if (eVar != null) {
            eVar.a();
        }
        x xVar = this.f1980b;
        if (xVar != null) {
            xVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (p4.b.V) {
            return super.getAutoSizeMaxTextSize();
        }
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
        return xVar != null ? xVar.f2921i.f2939f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (p4.b.V) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        x xVar = this.f1980b;
        if (xVar != null) {
            return xVar.f2921i.f2935a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f1979a;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f1979a;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        y0 y0Var = this.f1980b.f2920h;
        if (y0Var != null) {
            return y0Var.f2930a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        y0 y0Var = this.f1980b.f2920h;
        if (y0Var != null) {
            return y0Var.f2931b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        x xVar = this.f1980b;
        if (xVar == null || p4.b.V) {
            return;
        }
        xVar.f2921i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
        if (xVar != null) {
            xVar.h(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f1979a;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        e eVar = this.f1979a;
        if (eVar != null) {
            eVar.f(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(p4.g.f(callback, this));
    }

    public void setSupportAllCaps(boolean z10) {
        x xVar = this.f1980b;
        if (xVar != null) {
            xVar.f2914a.setAllCaps(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f1979a;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f1979a;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // p4.h
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        x xVar = this.f1980b;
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
        x xVar = this.f1980b;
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
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        x xVar = this.f1980b;
        if (xVar != null) {
            xVar.e(context, i10);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        boolean z10 = p4.b.V;
        if (z10) {
            super.setTextSize(i10, f10);
            return;
        }
        x xVar = this.f1980b;
        if (xVar == null || z10) {
            return;
        }
        z zVar = xVar.f2921i;
        if (zVar.i() && zVar.f2935a != 0) {
            return;
        }
        zVar.f(f10, i10);
    }
}
