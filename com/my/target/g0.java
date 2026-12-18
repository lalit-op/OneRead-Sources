package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.NavigationType;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class g0 extends FrameLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f9125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f9126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f9127c;
    public final LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f9128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f9129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StarsRatingView f9130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f9131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d9 f9132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<View, Boolean> f9134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f9135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View.OnClickListener f9136m;

    public g0(Context context, d9 d9Var, boolean z10) {
        super(context);
        this.f9134k = new HashMap<>();
        TextView textView = new TextView(context);
        this.f9125a = textView;
        this.f9126b = new TextView(context);
        TextView textView2 = new TextView(context);
        this.f9127c = textView2;
        this.d = new LinearLayout(context);
        TextView textView3 = new TextView(context);
        this.f9129f = textView3;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f9130g = starsRatingView;
        TextView textView4 = new TextView(context);
        this.f9131h = textView4;
        this.f9128e = new LinearLayout(context);
        d9.b(textView, "title_text");
        d9.b(textView2, "description_text");
        d9.b(textView3, "disclaimer_text");
        d9.b(starsRatingView, "stars_view");
        d9.b(textView4, "votes_text");
        this.f9132i = d9Var;
        this.f9133j = z10;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a(t0 t0Var, View.OnClickListener onClickListener) {
        HashMap<View, Boolean> map;
        TextView textView;
        boolean z10;
        if (t0Var.f9861m) {
            setOnClickListener(onClickListener);
            d9.a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
            return;
        }
        this.f9136m = onClickListener;
        this.f9125a.setOnTouchListener(this);
        this.f9126b.setOnTouchListener(this);
        this.f9127c.setOnTouchListener(this);
        this.f9130g.setOnTouchListener(this);
        this.f9131h.setOnTouchListener(this);
        setOnTouchListener(this);
        this.f9134k.put(this.f9125a, Boolean.valueOf(t0Var.f9850a));
        if (NavigationType.STORE.equals(this.f9135l)) {
            map = this.f9134k;
            textView = this.f9126b;
            z10 = t0Var.f9859k;
        } else {
            map = this.f9134k;
            textView = this.f9126b;
            z10 = t0Var.f9858j;
        }
        map.put(textView, Boolean.valueOf(z10));
        this.f9134k.put(this.f9127c, Boolean.valueOf(t0Var.f9851b));
        this.f9134k.put(this.f9130g, Boolean.valueOf(t0Var.f9853e));
        this.f9134k.put(this.f9131h, Boolean.valueOf(t0Var.f9854f));
        this.f9134k.put(this, Boolean.valueOf(t0Var.f9860l));
    }

    public void a(boolean z10) {
        int iB;
        int iB2;
        this.f9128e.setOrientation(1);
        this.f9128e.setGravity(1);
        this.f9125a.setGravity(1);
        this.f9125a.setTextColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.leftMargin = this.f9132i.b(8);
        layoutParams.rightMargin = this.f9132i.b(8);
        this.f9125a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        this.f9126b.setLayoutParams(layoutParams2);
        this.f9126b.setLines(1);
        this.f9126b.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        this.f9127c.setGravity(1);
        this.f9127c.setTextColor(-16777216);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        if (z10) {
            this.f9127c.setTextSize(2, 12.0f);
            this.f9127c.setLines(2);
            this.f9127c.setEllipsize(TextUtils.TruncateAt.END);
            layoutParams3.topMargin = 0;
            layoutParams3.leftMargin = this.f9132i.b(4);
            iB = this.f9132i.b(4);
        } else {
            this.f9127c.setTextSize(2, 16.0f);
            layoutParams3.topMargin = this.f9132i.b(8);
            layoutParams3.leftMargin = this.f9132i.b(16);
            iB = this.f9132i.b(16);
        }
        layoutParams3.rightMargin = iB;
        layoutParams3.gravity = 1;
        this.f9127c.setLayoutParams(layoutParams3);
        this.d.setOrientation(0);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 1;
        this.d.setLayoutParams(layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(this.f9132i.b(73), this.f9132i.b(12));
        layoutParams5.topMargin = this.f9132i.b(4);
        layoutParams5.rightMargin = this.f9132i.b(4);
        this.f9130g.setLayoutParams(layoutParams5);
        this.f9131h.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f9131h.setTextSize(2, 14.0f);
        this.f9129f.setTextColor(NativeAdColor.STANDARD_GREY);
        this.f9129f.setGravity(1);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 1;
        if (z10) {
            layoutParams6.leftMargin = this.f9132i.b(4);
            iB2 = this.f9132i.b(4);
        } else {
            layoutParams6.leftMargin = this.f9132i.b(16);
            iB2 = this.f9132i.b(16);
        }
        layoutParams6.rightMargin = iB2;
        layoutParams6.gravity = 1;
        this.f9129f.setLayoutParams(layoutParams6);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams7.gravity = 17;
        addView(this.f9128e, layoutParams7);
        this.f9128e.addView(this.f9125a);
        this.f9128e.addView(this.f9126b);
        this.f9128e.addView(this.d);
        this.f9128e.addView(this.f9127c);
        this.f9128e.addView(this.f9129f);
        this.d.addView(this.f9130g);
        this.d.addView(this.f9131h);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f9134k.containsKey(view)) {
            return false;
        }
        if (!this.f9134k.get(view).booleanValue()) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            setBackgroundColor(-1);
            View.OnClickListener onClickListener = this.f9136m;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    public void setBanner(j3 j3Var) {
        TextView textView;
        int i10;
        float f10;
        this.f9135l = j3Var.getNavigationType();
        this.f9125a.setText(j3Var.getTitle());
        this.f9127c.setText(j3Var.getDescription());
        this.f9130g.setRating(j3Var.getRating());
        this.f9131h.setText(String.valueOf(j3Var.getVotes()));
        if (NavigationType.STORE.equals(j3Var.getNavigationType())) {
            d9.b(this.f9126b, "category_text");
            String category = j3Var.getCategory();
            String subCategory = j3Var.getSubCategory();
            String strD = TextUtils.isEmpty(category) ? "" : a.a.d("", category);
            if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(subCategory)) {
                strD = androidx.appcompat.widget.wps.fc.codec.a.h(strD, ", ");
            }
            if (!TextUtils.isEmpty(subCategory)) {
                strD = androidx.appcompat.widget.wps.fc.codec.a.h(strD, subCategory);
            }
            if (TextUtils.isEmpty(strD)) {
                this.f9126b.setVisibility(8);
            } else {
                this.f9126b.setText(strD);
                this.f9126b.setVisibility(0);
            }
            this.d.setVisibility(0);
            this.d.setGravity(16);
            if (j3Var.getRating() > 0.0f) {
                this.f9130g.setVisibility(0);
                if (j3Var.getVotes() > 0) {
                    this.f9131h.setVisibility(0);
                }
                textView = this.f9126b;
                i10 = -3355444;
            } else {
                this.f9130g.setVisibility(8);
            }
            this.f9131h.setVisibility(8);
            textView = this.f9126b;
            i10 = -3355444;
        } else {
            d9.b(this.f9126b, "domain_text");
            this.d.setVisibility(8);
            this.f9126b.setText(j3Var.getDomain());
            this.d.setVisibility(8);
            textView = this.f9126b;
            i10 = -16733198;
        }
        textView.setTextColor(i10);
        if (TextUtils.isEmpty(j3Var.getDisclaimer())) {
            this.f9129f.setVisibility(8);
        } else {
            this.f9129f.setVisibility(0);
            this.f9129f.setText(j3Var.getDisclaimer());
        }
        if (this.f9133j) {
            this.f9125a.setTextSize(2, 32.0f);
            this.f9127c.setTextSize(2, 24.0f);
            f10 = 18.0f;
            this.f9129f.setTextSize(2, 18.0f);
        } else {
            this.f9125a.setTextSize(2, 20.0f);
            f10 = 16.0f;
            this.f9127c.setTextSize(2, 16.0f);
            this.f9129f.setTextSize(2, 14.0f);
        }
        this.f9126b.setTextSize(2, f10);
    }
}
