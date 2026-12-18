package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.my.target.nativeads.constants.NativeAdColor;
import com.my.target.nativeads.views.MediaAdView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class h9 extends RelativeLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9222g = d9.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9223h = d9.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f9224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Button f9225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f9226c;
    public final l1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d9 f9227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9228f;

    public h9(Context context, d9 d9Var, boolean z10) {
        super(context);
        this.f9227e = d9Var;
        this.f9228f = z10;
        l1 l1Var = new l1(context, d9Var, z10);
        this.d = l1Var;
        d9.b(l1Var, "footer_layout");
        g0 g0Var = new g0(context, d9Var, z10);
        this.f9224a = g0Var;
        d9.b(g0Var, "body_layout");
        Button button = new Button(context);
        this.f9225b = button;
        d9.b(button, "cta_button");
        h0 h0Var = new h0(context);
        this.f9226c = h0Var;
        d9.b(h0Var, "age_bordering");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(t0 t0Var, View.OnClickListener onClickListener, View view, MotionEvent motionEvent) {
        if (!t0Var.f9856h) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9224a.setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            this.f9224a.setBackgroundColor(-1);
            onClickListener.onClick(view);
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    public void a(int i10, int i11, boolean z10) {
        Button button;
        float f10;
        int iMax = Math.max(i11, i10) / 8;
        this.f9224a.a(z10);
        this.d.a();
        View view = new View(getContext());
        view.setBackgroundColor(-5592406);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, 1));
        l1 l1Var = this.d;
        int i12 = f9222g;
        l1Var.setId(i12);
        this.d.a(iMax, z10);
        this.f9225b.setPadding(this.f9227e.b(15), 0, this.f9227e.b(15), 0);
        this.f9225b.setMinimumWidth(this.f9227e.b(100));
        this.f9225b.setTransformationMethod(null);
        this.f9225b.setSingleLine();
        this.f9225b.setEllipsize(TextUtils.TruncateAt.END);
        this.f9226c.a(1, -7829368);
        this.f9226c.setPadding(this.f9227e.b(2), 0, 0, 0);
        this.f9226c.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.f9226c.setMaxEms(5);
        this.f9226c.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f9227e.b(3));
        this.f9226c.setBackgroundColor(1711276032);
        g0 g0Var = this.f9224a;
        int i13 = f9223h;
        g0Var.setId(i13);
        if (z10) {
            this.f9224a.setPadding(this.f9227e.b(4), this.f9227e.b(4), this.f9227e.b(4), this.f9227e.b(4));
        } else {
            this.f9224a.setPadding(this.f9227e.b(16), this.f9227e.b(16), this.f9227e.b(16), this.f9227e.b(16));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(2, i12);
        this.f9224a.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        d9 d9Var = this.f9227e;
        layoutParams2.setMargins(this.f9227e.b(16), z10 ? d9Var.b(8) : d9Var.b(16), this.f9227e.b(16), this.f9227e.b(4));
        layoutParams2.addRule(21, -1);
        this.f9226c.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, this.f9228f ? this.f9227e.b(64) : this.f9227e.b(52));
        layoutParams3.addRule(14, -1);
        layoutParams3.addRule(8, i13);
        int i14 = -this.f9227e.b(52);
        layoutParams3.bottomMargin = z10 ? (int) (((double) i14) / 1.5d) : i14 / 2;
        this.f9225b.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, iMax);
        layoutParams4.addRule(12, -1);
        this.d.setLayoutParams(layoutParams4);
        addView(this.f9224a);
        addView(view);
        addView(this.f9226c);
        addView(this.d);
        addView(this.f9225b);
        setClickable(true);
        if (this.f9228f) {
            button = this.f9225b;
            f10 = 32.0f;
        } else {
            button = this.f9225b;
            f10 = 22.0f;
        }
        button.setTextSize(2, f10);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a(final t0 t0Var, final View.OnClickListener onClickListener) {
        Button button;
        boolean z10;
        this.f9224a.a(t0Var, onClickListener);
        if (t0Var.f9861m) {
            this.f9225b.setOnClickListener(onClickListener);
            return;
        }
        if (t0Var.f9855g) {
            this.f9225b.setOnClickListener(onClickListener);
            button = this.f9225b;
            z10 = true;
        } else {
            this.f9225b.setOnClickListener(null);
            button = this.f9225b;
            z10 = false;
        }
        button.setEnabled(z10);
        this.f9226c.setOnTouchListener(new View.OnTouchListener() { // from class: ye.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f19582a.a(t0Var, onClickListener, view, motionEvent);
            }
        });
    }

    public void setBanner(j3 j3Var) {
        this.f9224a.setBanner(j3Var);
        this.f9225b.setText(j3Var.getCtaText());
        this.d.setBackgroundColor(-39322);
        if (TextUtils.isEmpty(j3Var.getAgeRestrictions())) {
            this.f9226c.setVisibility(8);
        } else {
            this.f9226c.setText(j3Var.getAgeRestrictions());
        }
        d9.b(this.f9225b, -16733198, -16746839, this.f9227e.b(2));
        this.f9225b.setTextColor(-1);
    }
}
