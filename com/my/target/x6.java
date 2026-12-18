package com.my.target;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.constants.NativeAdColor;
import com.my.target.nativeads.views.MediaAdView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class x6 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f10017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b9 f10018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f10019c;
    public final LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final StarsRatingView f10020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f10021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f10022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Button f10023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k8 f10024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d9 f10025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10028m;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            x6.this.f10019c.setVisibility(8);
            x6.this.f10017a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (x6.this.d.isEnabled()) {
                x6.this.d.setVisibility(8);
            }
            if (x6.this.f10022g.isEnabled()) {
                x6.this.f10022g.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public x6(Context context, d9 d9Var) {
        super(context);
        this.f10025j = d9Var;
        Button button = new Button(context);
        this.f10023h = button;
        d9.b(button, "cta_button");
        k8 k8Var = new k8(context);
        this.f10024i = k8Var;
        d9.b(k8Var, "icon_image");
        this.f10018b = new b9(context);
        TextView textView = new TextView(context);
        this.f10017a = textView;
        d9.b(textView, "description_text");
        TextView textView2 = new TextView(context);
        this.f10019c = textView2;
        d9.b(textView2, "disclaimer_text");
        this.d = new LinearLayout(context);
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f10020e = starsRatingView;
        d9.b(starsRatingView, "stars_view");
        TextView textView3 = new TextView(context);
        this.f10021f = textView3;
        d9.b(textView3, "votes_text");
        TextView textView4 = new TextView(context);
        this.f10022g = textView4;
        d9.b(textView4, "domain_text");
        this.f10026k = d9Var.b(16);
        this.f10028m = d9Var.b(8);
        this.f10027l = d9Var.b(64);
    }

    public void a() {
        setBackgroundColor(1711276032);
        this.f10017a.setTextColor(-2236963);
        this.f10017a.setEllipsize(TextUtils.TruncateAt.END);
        this.f10022g.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f10022g.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -3355444);
        this.f10019c.setPadding(this.f10025j.b(4), this.f10025j.b(4), this.f10025j.b(4), this.f10025j.b(4));
        this.f10019c.setBackgroundDrawable(gradientDrawable);
        this.f10019c.setTextSize(2, 12.0f);
        this.f10019c.setTextColor(-3355444);
        this.f10019c.setVisibility(8);
        this.d.setOrientation(0);
        this.d.setGravity(16);
        this.d.setVisibility(8);
        this.f10021f.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f10021f.setGravity(16);
        this.f10021f.setTextSize(2, 14.0f);
        this.f10023h.setPadding(this.f10025j.b(15), 0, this.f10025j.b(15), 0);
        this.f10023h.setMinimumWidth(this.f10025j.b(100));
        this.f10023h.setTransformationMethod(null);
        this.f10023h.setTextSize(2, 22.0f);
        this.f10023h.setMaxEms(10);
        this.f10023h.setSingleLine();
        this.f10023h.setEllipsize(TextUtils.TruncateAt.END);
        h0 rightBorderedView = this.f10018b.getRightBorderedView();
        rightBorderedView.a(1, -7829368);
        rightBorderedView.setPadding(this.f10025j.b(2), 0, 0, 0);
        rightBorderedView.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        rightBorderedView.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f10025j.b(3));
        rightBorderedView.setBackgroundColor(1711276032);
        this.f10020e.setStarSize(this.f10025j.b(12));
        this.d.addView(this.f10020e);
        this.d.addView(this.f10021f);
        this.d.setVisibility(8);
        this.f10022g.setVisibility(8);
        addView(this.f10018b);
        addView(this.d);
        addView(this.f10022g);
        addView(this.f10017a);
        addView(this.f10019c);
        addView(this.f10024i);
        addView(this.f10023h);
    }

    public final void a(int i10, View... viewArr) {
        int height = this.f10024i.getHeight();
        int height2 = getHeight();
        int width = this.f10023h.getWidth();
        int height3 = this.f10023h.getHeight();
        int width2 = this.f10024i.getWidth();
        this.f10024i.setPivotX(0.0f);
        this.f10024i.setPivotY(height / 2.0f);
        this.f10023h.setPivotX(width);
        this.f10023h.setPivotY(height3 / 2.0f);
        float f10 = height2 * 0.3f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10017a, (Property<TextView, Float>) View.ALPHA, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10019c, (Property<TextView, Float>) View.ALPHA, 0.0f));
        if (this.d.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<LinearLayout, Float>) View.ALPHA, 1.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<x6, Float>) View.ALPHA, 0.6f));
        float f11 = -(width2 * 0.3f);
        arrayList.add(ObjectAnimator.ofFloat(this.f10018b, (Property<b9, Float>) View.TRANSLATION_X, f11));
        arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<LinearLayout, Float>) View.TRANSLATION_X, f11));
        arrayList.add(ObjectAnimator.ofFloat(this.f10022g, (Property<TextView, Float>) View.TRANSLATION_X, f11));
        arrayList.add(ObjectAnimator.ofFloat(this.f10017a, (Property<TextView, Float>) View.TRANSLATION_X, f11));
        arrayList.add(ObjectAnimator.ofFloat(this.f10019c, (Property<TextView, Float>) View.TRANSLATION_X, f11));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<x6, Float>) View.TRANSLATION_Y, f10));
        float f12 = (-f10) / 2.0f;
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.TRANSLATION_Y, f12));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.TRANSLATION_Y, f12));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f10));
        }
        if (this.d.isEnabled()) {
            this.d.setVisibility(0);
        }
        if (this.f10022g.isEnabled()) {
            this.f10022g.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new a());
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(i10);
        animatorSet.start();
    }

    public void a(t0 t0Var, View.OnClickListener onClickListener) {
        View view;
        if (t0Var.f9861m) {
            setOnClickListener(onClickListener);
            view = this.f10023h;
        } else {
            if (t0Var.f9855g) {
                this.f10023h.setOnClickListener(onClickListener);
            } else {
                this.f10023h.setEnabled(false);
            }
            if (t0Var.f9860l) {
                setOnClickListener(onClickListener);
            } else {
                setOnClickListener(null);
            }
            if (t0Var.f9850a) {
                this.f10018b.getLeftText().setOnClickListener(onClickListener);
            } else {
                this.f10018b.getLeftText().setOnClickListener(null);
            }
            if (t0Var.f9856h) {
                this.f10018b.getRightBorderedView().setOnClickListener(onClickListener);
            } else {
                this.f10018b.getRightBorderedView().setOnClickListener(null);
            }
            if (t0Var.f9852c) {
                this.f10024i.setOnClickListener(onClickListener);
            } else {
                this.f10024i.setOnClickListener(null);
            }
            if (t0Var.f9851b) {
                this.f10017a.setOnClickListener(onClickListener);
            } else {
                this.f10017a.setOnClickListener(null);
            }
            if (t0Var.f9853e) {
                this.f10020e.setOnClickListener(onClickListener);
            } else {
                this.f10020e.setOnClickListener(null);
            }
            if (t0Var.f9854f) {
                this.f10021f.setOnClickListener(onClickListener);
            } else {
                this.f10021f.setOnClickListener(null);
            }
            if (!t0Var.f9858j) {
                this.f10022g.setOnClickListener(null);
                return;
            }
            view = this.f10022g;
        }
        view.setOnClickListener(onClickListener);
    }

    public void a(View... viewArr) {
        if (getVisibility() == 0) {
            a(300, viewArr);
        }
    }

    public void b(View... viewArr) {
        if (getVisibility() == 0) {
            d(viewArr);
        }
    }

    public final void c(View... viewArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10017a, (Property<TextView, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10019c, (Property<TextView, Float>) View.ALPHA, 1.0f));
        if (this.d.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<LinearLayout, Float>) View.ALPHA, 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<x6, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10018b, (Property<b9, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.d, (Property<LinearLayout, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10022g, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10017a, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10019c, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<x6, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10023h, (Property<Button, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.f10024i, (Property<k8, Float>) View.TRANSLATION_Y, 0.0f));
        for (View view : viewArr) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        if (!TextUtils.isEmpty(this.f10019c.getText().toString())) {
            this.f10019c.setVisibility(0);
        }
        this.f10017a.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new b());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void d(View... viewArr) {
        a(0, viewArr);
    }

    public void e(View... viewArr) {
        c(viewArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = this.f10024i.getMeasuredHeight();
        int measuredWidth2 = this.f10024i.getMeasuredWidth();
        int i14 = (measuredHeight - measuredHeight2) / 2;
        k8 k8Var = this.f10024i;
        int i15 = this.f10026k;
        k8Var.layout(i15, i14, i15 + measuredWidth2, measuredHeight2 + i14);
        int measuredWidth3 = this.f10023h.getMeasuredWidth();
        int measuredHeight3 = this.f10023h.getMeasuredHeight();
        int i16 = (measuredHeight - measuredHeight3) / 2;
        int i17 = this.f10026k;
        this.f10023h.layout((measuredWidth - measuredWidth3) - i17, i16, measuredWidth - i17, measuredHeight3 + i16);
        int i18 = this.f10026k;
        int i19 = measuredWidth2 + i18 + i18;
        b9 b9Var = this.f10018b;
        b9Var.layout(i19, this.f10028m, b9Var.getMeasuredWidth() + i19, this.f10018b.getMeasuredHeight() + this.f10028m);
        this.d.layout(i19, this.f10018b.getBottom(), this.d.getMeasuredWidth() + i19, this.d.getMeasuredHeight() + this.f10018b.getBottom());
        this.f10022g.layout(i19, this.f10018b.getBottom(), this.f10022g.getMeasuredWidth() + i19, this.f10022g.getMeasuredHeight() + this.f10018b.getBottom());
        this.f10017a.layout(i19, this.f10018b.getBottom(), this.f10017a.getMeasuredWidth() + i19, this.f10017a.getMeasuredHeight() + this.f10018b.getBottom());
        this.f10019c.layout(i19, this.f10017a.getBottom(), this.f10019c.getMeasuredWidth() + i19, this.f10019c.getMeasuredHeight() + this.f10017a.getBottom());
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11) / 4;
        int i12 = size - (this.f10026k * 2);
        int i13 = size2 - (this.f10028m * 2);
        int iMin = Math.min(i13, this.f10027l);
        this.f10024i.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(iMin, 1073741824));
        this.f10023h.measure(View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iMin - (this.f10028m * 2), 1073741824));
        int measuredWidth = ((i12 - this.f10024i.getMeasuredWidth()) - this.f10023h.getMeasuredWidth()) - (this.f10026k * 2);
        this.f10018b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f10022g.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f10017a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13 - this.f10018b.getMeasuredHeight(), Integer.MIN_VALUE));
        this.f10019c.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        int iMax = (this.f10028m * 2) + Math.max(this.f10017a.getMeasuredHeight(), this.d.getMeasuredHeight()) + this.f10018b.getMeasuredHeight();
        if (this.f10019c.getVisibility() == 0) {
            iMax += this.f10019c.getMeasuredHeight();
        }
        setMeasuredDimension(size, (this.f10028m * 2) + Math.max(this.f10023h.getMeasuredHeight(), Math.max(this.f10024i.getMeasuredHeight(), iMax)));
    }

    public void setBanner(j3 j3Var) {
        this.f10018b.getLeftText().setText(j3Var.getTitle());
        this.f10017a.setText(j3Var.getDescription());
        String disclaimer = j3Var.getDisclaimer();
        if (TextUtils.isEmpty(disclaimer)) {
            this.f10019c.setVisibility(8);
        } else {
            this.f10019c.setVisibility(0);
            this.f10019c.setText(disclaimer);
        }
        ImageData icon = j3Var.getIcon();
        if (icon != null) {
            this.f10024i.setVisibility(0);
            this.f10024i.setImageData(icon);
        } else {
            this.f10024i.setVisibility(8);
        }
        this.f10023h.setText(j3Var.getCtaText());
        if ("".equals(j3Var.getAgeRestrictions())) {
            this.f10018b.getRightBorderedView().setVisibility(8);
        } else {
            this.f10018b.getRightBorderedView().setText(j3Var.getAgeRestrictions());
        }
        d9.b(this.f10023h, -16733198, -16746839, this.f10025j.b(2));
        this.f10023h.setTextColor(-1);
        if (NavigationType.STORE.equals(j3Var.getNavigationType())) {
            if (j3Var.getVotes() == 0 || j3Var.getRating() <= 0.0f) {
                this.d.setEnabled(false);
                this.d.setVisibility(8);
            } else {
                this.d.setEnabled(true);
                this.f10020e.setRating(j3Var.getRating());
                this.f10021f.setText(String.valueOf(j3Var.getVotes()));
            }
            this.f10022g.setEnabled(false);
        } else {
            String domain = j3Var.getDomain();
            if (TextUtils.isEmpty(domain)) {
                this.f10022g.setEnabled(false);
                this.f10022g.setVisibility(8);
            } else {
                this.f10022g.setEnabled(true);
                this.f10022g.setText(domain);
            }
            this.d.setEnabled(false);
        }
        if (j3Var.getVideoBanner() == null || !j3Var.getVideoBanner().isAutoPlay()) {
            this.d.setVisibility(8);
            this.f10022g.setVisibility(8);
        }
    }
}
