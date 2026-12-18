package com.google.android.gms.common;

import a0.a;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.utils.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.h0;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.dynamic.RemoteCreator;
import qb.f;

/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f7218c;
    public View.OnClickListener d;

    public SignInButton(Context context) {
        this(context, null);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.u0, 0, 0);
        try {
            this.f7216a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f7217b = typedArrayObtainStyledAttributes.getInt(1, 2);
            typedArrayObtainStyledAttributes.recycle();
            a(this.f7216a, this.f7217b);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    public final void a(int i10, int i11) {
        int i12;
        this.f7216a = i10;
        this.f7217b = i11;
        Context context = getContext();
        View view = this.f7218c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f7218c = h0.a(this.f7216a, this.f7217b, context);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i13 = this.f7216a;
            int i14 = this.f7217b;
            zaaa zaaaVar = new zaaa(context, null);
            Resources resources = context.getResources();
            zaaaVar.setTypeface(Typeface.DEFAULT_BOLD);
            zaaaVar.setTextSize(14.0f);
            int i15 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
            zaaaVar.setMinHeight(i15);
            zaaaVar.setMinWidth(i15);
            int iA = zaaa.a(i14, R.drawable.common_google_signin_btn_icon_dark, R.drawable.common_google_signin_btn_icon_light, R.drawable.common_google_signin_btn_icon_light);
            int iA2 = zaaa.a(i14, R.drawable.common_google_signin_btn_text_dark, R.drawable.common_google_signin_btn_text_light, R.drawable.common_google_signin_btn_text_light);
            if (i13 == 0 || i13 == 1) {
                iA = iA2;
            } else if (i13 != 2) {
                throw new IllegalStateException(d.a(32, "Unknown button size: ", i13));
            }
            Drawable drawableG = h4.a.g(resources.getDrawable(iA));
            drawableG.setTintList(resources.getColorStateList(R.color.common_google_signin_btn_tint));
            drawableG.setTintMode(PorterDuff.Mode.SRC_ATOP);
            zaaaVar.setBackgroundDrawable(drawableG);
            ColorStateList colorStateList = resources.getColorStateList(zaaa.a(i14, R.color.common_google_signin_btn_text_dark, R.color.common_google_signin_btn_text_light, R.color.common_google_signin_btn_text_light));
            l.h(colorStateList);
            zaaaVar.setTextColor(colorStateList);
            if (i13 != 0) {
                if (i13 == 1) {
                    i12 = R.string.common_signin_button_text_long;
                } else {
                    if (i13 != 2) {
                        throw new IllegalStateException(d.a(32, "Unknown button size: ", i13));
                    }
                    zaaaVar.setText((CharSequence) null);
                }
                zaaaVar.setTransformationMethod(null);
                if (f.b(zaaaVar.getContext())) {
                    zaaaVar.setGravity(19);
                }
                this.f7218c = zaaaVar;
            } else {
                i12 = R.string.common_signin_button_text;
            }
            zaaaVar.setText(resources.getString(i12));
            zaaaVar.setTransformationMethod(null);
            if (f.b(zaaaVar.getContext())) {
                zaaaVar.setGravity(19);
            }
            this.f7218c = zaaaVar;
        }
        addView(this.f7218c);
        this.f7218c.setEnabled(isEnabled());
        this.f7218c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.d;
        if (onClickListener == null || view != this.f7218c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i10) {
        a(this.f7216a, i10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f7218c.setEnabled(z10);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        View view = this.f7218c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.f7216a, this.f7217b);
    }

    public void setSize(int i10) {
        a(i10, this.f7217b);
    }
}
