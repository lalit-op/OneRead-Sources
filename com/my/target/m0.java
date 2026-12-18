package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public final class m0 extends LinearLayout implements View.OnTouchListener, l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k8 f9404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f9405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f9406c;
    public final Button d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c8 f9407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<View> f9408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l0.a f9412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageData f9413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9414l;

    public m0(Context context, q7 q7Var, c8 c8Var) {
        super(context);
        this.f9408f = new HashSet();
        setOrientation(1);
        this.f9407e = c8Var;
        this.f9404a = new k8(context);
        this.f9405b = new TextView(context);
        this.f9406c = new TextView(context);
        this.d = new Button(context);
        this.f9409g = c8Var.a(c8.S);
        this.f9410h = c8Var.a(c8.f8906h);
        this.f9411i = c8Var.a(c8.G);
        a(q7Var);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setClickArea(t0 t0Var) {
        setOnTouchListener(this);
        this.f9404a.setOnTouchListener(this);
        this.f9405b.setOnTouchListener(this);
        this.f9406c.setOnTouchListener(this);
        this.d.setOnTouchListener(this);
        this.f9408f.clear();
        if (t0Var.f9861m) {
            this.f9414l = true;
            return;
        }
        if (t0Var.f9855g) {
            this.f9408f.add(this.d);
        } else {
            this.d.setEnabled(false);
            this.f9408f.remove(this.d);
        }
        if (t0Var.f9860l) {
            this.f9408f.add(this);
        } else {
            this.f9408f.remove(this);
        }
        if (t0Var.f9850a) {
            this.f9408f.add(this.f9405b);
        } else {
            this.f9408f.remove(this.f9405b);
        }
        if (t0Var.f9851b) {
            this.f9408f.add(this.f9406c);
        } else {
            this.f9408f.remove(this.f9406c);
        }
        if (t0Var.d) {
            this.f9408f.add(this.f9404a);
        } else {
            this.f9408f.remove(this.f9404a);
        }
    }

    @Override // com.my.target.l0
    public View a() {
        return this;
    }

    public final void a(int i10, int i11) {
        this.f9404a.measure(i10, i11);
        if (this.f9405b.getVisibility() == 0) {
            this.f9405b.measure(i10, i11);
        }
        if (this.f9406c.getVisibility() == 0) {
            this.f9406c.measure(i10, i11);
        }
        if (this.d.getVisibility() == 0) {
            d9.a(this.d, this.f9404a.getMeasuredWidth() - (this.f9407e.a(c8.O) * 2), this.f9409g, 1073741824);
        }
    }

    public final void a(q7 q7Var) {
        this.d.setTransformationMethod(null);
        this.d.setSingleLine();
        this.d.setTextSize(1, this.f9407e.a(c8.f8919v));
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setGravity(17);
        this.d.setIncludeFontPadding(false);
        Button button = this.d;
        int i10 = this.f9410h;
        button.setPadding(i10, 0, i10, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        c8 c8Var = this.f9407e;
        int i11 = c8.O;
        layoutParams.leftMargin = c8Var.a(i11);
        layoutParams.rightMargin = this.f9407e.a(i11);
        layoutParams.topMargin = this.f9411i;
        layoutParams.gravity = 1;
        this.d.setLayoutParams(layoutParams);
        d9.b(this.d, q7Var.d(), q7Var.f(), this.f9407e.a(c8.f8912n));
        this.d.setTextColor(q7Var.e());
        this.f9405b.setTextSize(1, this.f9407e.a(c8.P));
        this.f9405b.setTextColor(q7Var.k());
        this.f9405b.setIncludeFontPadding(false);
        TextView textView = this.f9405b;
        c8 c8Var2 = this.f9407e;
        int i12 = c8.N;
        textView.setPadding(c8Var2.a(i12), 0, this.f9407e.a(i12), 0);
        this.f9405b.setTypeface(null, 1);
        this.f9405b.setLines(this.f9407e.a(c8.C));
        this.f9405b.setEllipsize(TextUtils.TruncateAt.END);
        this.f9405b.setGravity(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = this.f9410h;
        this.f9405b.setLayoutParams(layoutParams2);
        this.f9406c.setTextColor(q7Var.j());
        this.f9406c.setIncludeFontPadding(false);
        this.f9406c.setLines(this.f9407e.a(c8.D));
        this.f9406c.setTextSize(1, this.f9407e.a(c8.Q));
        this.f9406c.setEllipsize(TextUtils.TruncateAt.END);
        this.f9406c.setPadding(this.f9407e.a(i12), 0, this.f9407e.a(i12), 0);
        this.f9406c.setGravity(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        this.f9406c.setLayoutParams(layoutParams3);
        d9.b(this, "card_view");
        d9.b(this.f9405b, "card_title_text");
        d9.b(this.f9406c, "card_description_text");
        d9.b(this.d, "card_cta_button");
        d9.b(this.f9404a, "card_image");
        addView(this.f9404a);
        addView(this.f9405b);
        addView(this.f9406c);
        addView(this.d);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        a(i10, i11);
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0 && getMeasuredWidth() == size) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        int measuredWidth = this.f9404a.getMeasuredWidth();
        int measuredHeight = this.f9404a.getMeasuredHeight();
        if (size <= size2) {
            measuredHeight = getPaddingTop() + getPaddingBottom() + 0;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                int paddingBottom = childAt.getPaddingBottom() + childAt.getPaddingTop() + childAt.getMeasuredHeight() + measuredHeight;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = layoutParams.bottomMargin + paddingBottom + layoutParams.topMargin;
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                setBackgroundColor(0);
                this.d.setPressed(false);
                l0.a aVar = this.f9412j;
                if (aVar != null) {
                    aVar.a(this.f9414l || this.f9408f.contains(view));
                }
            } else if (action == 3) {
                setBackgroundColor(0);
                this.d.setPressed(false);
            }
        } else if (this.f9414l || this.f9408f.contains(view)) {
            Button button = this.d;
            if (view == button) {
                button.setPressed(true);
            } else {
                setBackgroundColor(-13421773);
            }
        }
        return true;
    }

    @Override // com.my.target.l0
    public void setBanner(b3 b3Var) {
        if (b3Var == null) {
            this.f9408f.clear();
            ImageData imageData = this.f9413k;
            if (imageData != null) {
                d2.a(imageData, this.f9404a);
            }
            this.f9404a.setPlaceholderDimensions(0, 0);
            this.f9405b.setVisibility(8);
            this.f9406c.setVisibility(8);
            this.d.setVisibility(8);
            return;
        }
        ImageData image = b3Var.getImage();
        this.f9413k = image;
        if (image != null) {
            this.f9404a.setPlaceholderDimensions(image.getWidth(), this.f9413k.getHeight());
            d2.b(this.f9413k, this.f9404a);
        }
        if (b3Var.isImageOnly()) {
            this.f9405b.setVisibility(8);
            this.f9406c.setVisibility(8);
            this.d.setVisibility(8);
        } else {
            this.f9405b.setVisibility(0);
            this.f9406c.setVisibility(0);
            this.d.setVisibility(0);
            this.f9405b.setText(b3Var.getTitle());
            this.f9406c.setText(b3Var.getDescription());
            this.d.setText(b3Var.getCtaText());
        }
        setClickArea(b3Var.getClickArea());
    }

    @Override // com.my.target.l0
    public void setListener(l0.a aVar) {
        this.f9412j = aVar;
    }
}
