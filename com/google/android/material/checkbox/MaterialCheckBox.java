package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import qc.i;
import sc.c;
import zc.a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f7617f = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7618e;

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.checkboxStyle);
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.A, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.a(context2, typedArrayD, 0));
        }
        this.f7618e = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.d == null) {
            int iA = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorControlActivated, this);
            int iA2 = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorSurface, this);
            int iA3 = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorOnSurface, this);
            this.d = new ColorStateList(f7617f, new int[]{rb.a.O(iA2, 1.0f, iA), rb.a.O(iA2, 0.54f, iA3), rb.a.O(iA2, 0.38f, iA3), rb.a.O(iA2, 0.38f, iA3)});
        }
        return this.d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7618e && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f7618e = z10;
        setButtonTintList(z10 ? getMaterialThemeColorsTintList() : null);
    }
}
