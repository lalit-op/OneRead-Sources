package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import nc.a;
import qc.i;

/* JADX INFO: loaded from: classes2.dex */
public class SwitchMaterial extends SwitchCompat {
    public static final int[][] c0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final a O;
    public ColorStateList P;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f7956a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f7957b0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, alldocumentreader.office.viewer.filereader.R.attr.switchStyle);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, i10);
        Context context2 = getContext();
        this.O = new a(context2);
        TypedArray typedArrayD = i.d(context2, attributeSet, a0.a.M, i10, alldocumentreader.office.viewer.filereader.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        this.f7957b0 = typedArrayD.getBoolean(0, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.P == null) {
            int iA = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorSurface, this);
            int iA2 = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorControlActivated, this);
            float dimension = getResources().getDimension(alldocumentreader.office.viewer.filereader.R.dimen.mtrl_switch_thumb_elevation);
            a aVar = this.O;
            if (aVar.f14872a) {
                float fI = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap<View, s> weakHashMap = n.f14736a;
                    fI += n.h.i((View) parent);
                }
                dimension += fI;
            }
            int iA3 = aVar.a(dimension, iA);
            this.P = new ColorStateList(c0, new int[]{rb.a.O(iA, 1.0f, iA2), iA3, rb.a.O(iA, 0.38f, iA2), iA3});
        }
        return this.P;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f7956a0 == null) {
            int iA = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorSurface, this);
            int iA2 = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorControlActivated, this);
            int iA3 = rb.a.A(alldocumentreader.office.viewer.filereader.R.attr.colorOnSurface, this);
            this.f7956a0 = new ColorStateList(c0, new int[]{rb.a.O(iA, 0.54f, iA2), rb.a.O(iA, 0.32f, iA3), rb.a.O(iA, 0.12f, iA2), rb.a.O(iA, 0.12f, iA3)});
        }
        return this.f7956a0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7957b0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f7957b0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        ColorStateList materialThemeColorsTrackTintList;
        this.f7957b0 = z10;
        if (z10) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            materialThemeColorsTrackTintList = getMaterialThemeColorsTrackTintList();
        } else {
            materialThemeColorsTrackTintList = null;
            setThumbTintList(null);
        }
        setTrackTintList(materialThemeColorsTrackTintList);
    }
}
