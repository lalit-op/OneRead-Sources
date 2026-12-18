package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class k0 extends ViewGroup implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k8 f9317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f9318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f9319c;
    public final Button d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d9 f9320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final StarsRatingView f9321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f9322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<View, Boolean> f9323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View.OnClickListener f9325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9327l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9328m;

    public k0(boolean z10, Context context) {
        super(context);
        this.f9323h = new HashMap<>();
        this.f9324i = z10;
        this.f9320e = d9.e(context);
        this.f9317a = new k8(context);
        this.f9318b = new TextView(context);
        this.f9319c = new TextView(context);
        this.d = new Button(context);
        this.f9321f = new StarsRatingView(context);
        this.f9322g = new TextView(context);
        a();
    }

    public final void a() {
        StarsRatingView starsRatingView;
        d9 d9Var;
        int i10;
        d9.a(this, 0, 0, -3355444, this.f9320e.b(1), 0);
        this.f9327l = this.f9320e.b(2);
        this.f9328m = this.f9320e.b(12);
        this.d.setPadding(this.f9320e.b(15), this.f9320e.b(10), this.f9320e.b(15), this.f9320e.b(10));
        this.d.setMinimumWidth(this.f9320e.b(100));
        this.d.setTransformationMethod(null);
        this.d.setSingleLine();
        if (this.f9324i) {
            this.d.setTextSize(20.0f);
        } else {
            this.d.setTextSize(18.0f);
        }
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setElevation(this.f9320e.b(2));
        this.f9326k = this.f9320e.b(12);
        d9.b(this.d, -16733198, -16746839, this.f9320e.b(2));
        this.d.setTextColor(-1);
        if (this.f9324i) {
            this.f9318b.setTextSize(20.0f);
        } else {
            this.f9318b.setTextSize(18.0f);
        }
        this.f9318b.setTextColor(-16777216);
        this.f9318b.setTypeface(null, 1);
        this.f9318b.setLines(1);
        this.f9318b.setEllipsize(TextUtils.TruncateAt.END);
        this.f9319c.setTextColor(-7829368);
        this.f9319c.setLines(2);
        if (this.f9324i) {
            this.f9319c.setTextSize(20.0f);
        } else {
            this.f9319c.setTextSize(18.0f);
        }
        this.f9319c.setEllipsize(TextUtils.TruncateAt.END);
        if (this.f9324i) {
            starsRatingView = this.f9321f;
            d9Var = this.f9320e;
            i10 = 24;
        } else {
            starsRatingView = this.f9321f;
            d9Var = this.f9320e;
            i10 = 18;
        }
        starsRatingView.setStarSize(d9Var.b(i10));
        this.f9321f.setStarsPadding(this.f9320e.b(4));
        d9.b(this, "card_view");
        d9.b(this.f9318b, "card_title_text");
        d9.b(this.f9319c, "card_description_text");
        d9.b(this.f9322g, "card_domain_text");
        d9.b(this.d, "card_cta_button");
        d9.b(this.f9321f, "card_stars_view");
        d9.b(this.f9317a, "card_image");
        addView(this.f9317a);
        addView(this.f9319c);
        addView(this.f9318b);
        addView(this.d);
        addView(this.f9321f);
        addView(this.f9322g);
    }

    public final void a(int i10, int i11, boolean z10, int i12) {
        int i13 = this.f9327l * 2;
        int i14 = i11 - i13;
        int i15 = i10 - i13;
        if (z10) {
            this.f9318b.measure(View.MeasureSpec.makeMeasureSpec(i10, i12), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
            this.f9319c.measure(0, 0);
            this.f9321f.measure(0, 0);
            this.f9322g.measure(0, 0);
            this.d.measure(0, 0);
            return;
        }
        this.f9318b.measure(View.MeasureSpec.makeMeasureSpec(i15 - (this.f9328m * 2), i12), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9319c.measure(View.MeasureSpec.makeMeasureSpec(i15 - (this.f9328m * 2), i12), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9321f.measure(View.MeasureSpec.makeMeasureSpec(i15, i12), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9322g.measure(View.MeasureSpec.makeMeasureSpec(i15, i12), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(i15 - (this.f9328m * 2), i12), View.MeasureSpec.makeMeasureSpec(i14 - (this.f9328m * 2), Integer.MIN_VALUE));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a(View.OnClickListener onClickListener, t0 t0Var) {
        this.f9325j = onClickListener;
        if (onClickListener == null || t0Var == null) {
            super.setOnClickListener(null);
            this.d.setOnClickListener(null);
            return;
        }
        setOnTouchListener(this);
        this.f9317a.setOnTouchListener(this);
        this.f9318b.setOnTouchListener(this);
        this.f9319c.setOnTouchListener(this);
        this.f9321f.setOnTouchListener(this);
        this.f9322g.setOnTouchListener(this);
        this.d.setOnTouchListener(this);
        this.f9323h.put(this.f9317a, Boolean.valueOf(t0Var.d || t0Var.f9861m));
        this.f9323h.put(this, Boolean.valueOf(t0Var.f9860l || t0Var.f9861m));
        this.f9323h.put(this.f9318b, Boolean.valueOf(t0Var.f9850a || t0Var.f9861m));
        this.f9323h.put(this.f9319c, Boolean.valueOf(t0Var.f9851b || t0Var.f9861m));
        this.f9323h.put(this.f9321f, Boolean.valueOf(t0Var.f9853e || t0Var.f9861m));
        this.f9323h.put(this.f9322g, Boolean.valueOf(t0Var.f9858j || t0Var.f9861m));
        this.f9323h.put(this.d, Boolean.valueOf(t0Var.f9855g || t0Var.f9861m));
    }

    public Button getCtaButtonView() {
        return this.d;
    }

    public TextView getDescriptionTextView() {
        return this.f9319c;
    }

    public TextView getDomainTextView() {
        return this.f9322g;
    }

    public StarsRatingView getRatingView() {
        return this.f9321f;
    }

    public k8 getSmartImageView() {
        return this.f9317a;
    }

    public TextView getTitleTextView() {
        return this.f9318b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = (i12 - i10) - (this.f9327l * 2);
        boolean z11 = !this.f9324i && getResources().getConfiguration().orientation == 2;
        k8 k8Var = this.f9317a;
        k8Var.layout(0, 0, k8Var.getMeasuredWidth(), this.f9317a.getMeasuredHeight());
        if (z11) {
            this.f9318b.setTypeface(null, 1);
            this.f9318b.layout(0, this.f9317a.getBottom(), i14, this.f9318b.getMeasuredHeight() + this.f9317a.getBottom());
            d9.a(this, 0, 0);
            this.f9319c.layout(0, 0, 0, 0);
            this.d.layout(0, 0, 0, 0);
            this.f9321f.layout(0, 0, 0, 0);
            this.f9322g.layout(0, 0, 0, 0);
            return;
        }
        this.f9318b.setTypeface(null, 0);
        d9.a(this, 0, 0, -3355444, this.f9320e.b(1), 0);
        this.f9318b.layout(this.f9327l + this.f9328m, this.f9317a.getBottom(), this.f9318b.getMeasuredWidth() + this.f9327l + this.f9328m, this.f9318b.getMeasuredHeight() + this.f9317a.getBottom());
        this.f9319c.layout(this.f9327l + this.f9328m, this.f9318b.getBottom(), this.f9319c.getMeasuredWidth() + this.f9327l + this.f9328m, this.f9319c.getMeasuredHeight() + this.f9318b.getBottom());
        int measuredWidth = (i14 - this.d.getMeasuredWidth()) / 2;
        Button button = this.d;
        button.layout(measuredWidth, (i13 - button.getMeasuredHeight()) - this.f9328m, this.d.getMeasuredWidth() + measuredWidth, i13 - this.f9328m);
        int measuredWidth2 = (i14 - this.f9321f.getMeasuredWidth()) / 2;
        this.f9321f.layout(measuredWidth2, (this.d.getTop() - this.f9328m) - this.f9321f.getMeasuredHeight(), this.f9321f.getMeasuredWidth() + measuredWidth2, this.d.getTop() - this.f9328m);
        int measuredWidth3 = (i14 - this.f9322g.getMeasuredWidth()) / 2;
        this.f9322g.layout(measuredWidth3, (this.d.getTop() - this.f9322g.getMeasuredHeight()) - this.f9328m, this.f9322g.getMeasuredWidth() + measuredWidth3, this.d.getTop() - this.f9328m);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredHeight;
        int measuredHeight2;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        boolean z10 = !this.f9324i && getResources().getConfiguration().orientation == 2;
        a(size, size2, z10, size != 0 ? Integer.MIN_VALUE : 0);
        if (z10) {
            measuredHeight = size2 - this.f9318b.getMeasuredHeight();
            measuredHeight2 = this.f9327l;
        } else {
            measuredHeight = (((size2 - this.d.getMeasuredHeight()) - (this.f9326k * 2)) - Math.max(this.f9321f.getMeasuredHeight(), this.f9322g.getMeasuredHeight())) - this.f9319c.getMeasuredHeight();
            measuredHeight2 = this.f9318b.getMeasuredHeight();
        }
        int i12 = measuredHeight - measuredHeight2;
        if (i12 <= size) {
            size = i12;
        }
        this.f9317a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a A[PHI: r11
  0x003a: PHI (r11v5 android.widget.Button) = (r11v4 android.widget.Button), (r11v6 android.widget.Button) binds: [B:20:0x0038, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Button button;
        if (!this.f9323h.containsKey(view)) {
            return false;
        }
        boolean zBooleanValue = this.f9323h.get(view).booleanValue();
        view.setClickable(zBooleanValue);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                View.OnClickListener onClickListener = this.f9325j;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                if (zBooleanValue) {
                    button = this.d;
                    if (view == button) {
                        button.setPressed(false);
                    } else {
                        d9.a(this, 0, 0, -3355444, this.f9320e.b(1), 0);
                    }
                }
            } else if (action == 3 && zBooleanValue) {
                button = this.d;
                if (view == button) {
                    button.setPressed(false);
                } else {
                    d9.a(this, 0, 0, -3355444, this.f9320e.b(1), 0);
                }
            }
        } else if (zBooleanValue) {
            Button button2 = this.d;
            if (view == button2) {
                button2.setPressed(true);
            } else {
                setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
            }
        }
        return true;
    }
}
