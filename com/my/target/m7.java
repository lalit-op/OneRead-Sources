package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.my.target.common.NavigationType;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class m7 extends ViewGroup implements l7, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k8 f9440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j8 f9441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f9442c;
    public final TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f9443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f9444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f9445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Button f9446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l7.a f9447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f9453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f9454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c8 f9455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f9457s;
    public final int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f9458u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f9459v;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9460a;

        static {
            int[] iArr = new int[b.values().length];
            f9460a = iArr;
            try {
                iArr[b.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9460a[b.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9460a[b.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        PORTRAIT,
        LANDSCAPE,
        SQUARE
    }

    public m7(c8 c8Var, Context context, l7.a aVar) {
        super(context);
        this.f9458u = b.PORTRAIT;
        this.f9447i = aVar;
        this.f9455q = c8Var;
        this.f9448j = c8Var.a(c8.E);
        this.f9449k = c8Var.a(c8.F);
        this.t = c8Var.a(c8.G);
        this.f9450l = c8Var.a(c8.H);
        this.f9451m = c8Var.a(c8.f8912n);
        this.f9452n = c8Var.a(c8.f8911m);
        int iA = c8Var.a(c8.M);
        this.f9456r = iA;
        int iA2 = c8Var.a(c8.T);
        this.f9453o = iA2;
        this.f9454p = c8Var.a(c8.S);
        this.f9457s = d9.a(iA, context);
        k8 k8Var = new k8(context);
        this.f9440a = k8Var;
        j8 j8Var = new j8(context);
        this.f9441b = j8Var;
        TextView textView = new TextView(context);
        this.f9442c = textView;
        textView.setMaxLines(1);
        textView.setTextSize(1, c8Var.a(c8.I));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setIncludeFontPadding(false);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, c8Var.a(c8.K));
        textView2.setMaxLines(c8Var.a(c8.L));
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setIncludeFontPadding(false);
        TextView textView3 = new TextView(context);
        this.f9443e = textView3;
        float f10 = iA;
        textView3.setTextSize(1, f10);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setLines(1);
        textView3.setIncludeFontPadding(false);
        TextView textView4 = new TextView(context);
        this.f9444f = textView4;
        textView4.setTextSize(1, f10);
        textView4.setIncludeFontPadding(false);
        Button button = new Button(context);
        this.f9446h = button;
        button.setLines(1);
        button.setTextSize(1, c8Var.a(c8.f8919v));
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setMinimumWidth(iA2);
        button.setIncludeFontPadding(false);
        int iA3 = c8Var.a(c8.f8920w);
        int i10 = iA3 * 2;
        button.setPadding(i10, iA3, i10, iA3);
        TextView textView5 = new TextView(context);
        this.f9445g = textView5;
        textView5.setPadding(c8Var.a(c8.x), 0, 0, 0);
        textView5.setTextColor(-1);
        textView5.setMaxLines(c8Var.a(c8.A));
        textView5.setIncludeFontPadding(false);
        textView5.setTextSize(1, c8Var.a(c8.B));
        d9.a(k8Var, "panel_icon");
        d9.a(textView, "panel_title");
        d9.a(textView2, "panel_description");
        d9.a(textView3, "panel_domain");
        d9.a(textView4, "panel_rating");
        d9.a(button, "panel_cta");
        d9.a(textView5, "age_bordering");
        addView(k8Var);
        addView(j8Var);
        addView(textView);
        addView(textView2);
        addView(textView3);
        addView(textView4);
        addView(button);
        addView(textView5);
    }

    private void setClickArea(t0 t0Var) {
        View view;
        if (t0Var.f9861m) {
            setOnClickListener(this);
            view = this.f9446h;
        } else {
            if (t0Var.f9855g) {
                this.f9446h.setOnClickListener(this);
            } else {
                this.f9446h.setEnabled(false);
            }
            if (t0Var.f9860l) {
                setOnClickListener(this);
            } else {
                setOnClickListener(null);
            }
            if (t0Var.f9850a) {
                this.f9442c.setOnClickListener(this);
            } else {
                this.f9442c.setOnClickListener(null);
            }
            if (t0Var.f9852c) {
                this.f9440a.setOnClickListener(this);
            } else {
                this.f9440a.setOnClickListener(null);
            }
            if (t0Var.f9851b) {
                this.d.setOnClickListener(this);
            } else {
                this.d.setOnClickListener(null);
            }
            if (t0Var.f9853e) {
                this.f9444f.setOnClickListener(this);
                this.f9441b.setOnClickListener(this);
            } else {
                this.f9444f.setOnClickListener(null);
                this.f9441b.setOnClickListener(null);
            }
            if (t0Var.f9858j) {
                this.f9443e.setOnClickListener(this);
            } else {
                this.f9443e.setOnClickListener(null);
            }
            if (!t0Var.f9856h) {
                this.f9445g.setOnClickListener(null);
                return;
            }
            view = this.f9445g;
        }
        view.setOnClickListener(this);
    }

    @Override // com.my.target.l7
    public View a() {
        return this;
    }

    public final void a(int i10, int i11) {
        this.f9442c.setGravity(1);
        this.d.setGravity(1);
        this.d.setVisibility(0);
        this.f9446h.setVisibility(0);
        this.f9445g.setVisibility(8);
        this.f9442c.setTypeface(Typeface.defaultFromStyle(0));
        this.f9442c.setTextSize(1, this.f9455q.a(c8.J));
        this.f9446h.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9454p, 1073741824));
        d9.a(this.f9442c, i11, i11, Integer.MIN_VALUE);
        d9.a(this.d, i11, i11, Integer.MIN_VALUE);
        setMeasuredDimension(i10, i10);
    }

    public final void a(int i10, int i11, int i12) {
        k8 k8Var = this.f9440a;
        int i13 = this.f9449k;
        d9.c(k8Var, i13, i13);
        int right = (this.f9449k / 2) + this.f9440a.getRight();
        int iA = d9.a(this.f9444f.getMeasuredHeight(), i12, i11);
        int iA2 = d9.a(i10 + this.f9449k, this.f9440a.getTop());
        if (this.f9440a.getMeasuredHeight() > 0) {
            iA2 += (((this.f9440a.getMeasuredHeight() - this.f9442c.getMeasuredHeight()) - this.f9450l) - iA) / 2;
        }
        TextView textView = this.f9442c;
        textView.layout(right, iA2, textView.getMeasuredWidth() + right, this.f9442c.getMeasuredHeight() + iA2);
        d9.a(this.f9442c.getBottom() + this.f9450l, right, this.f9442c.getBottom() + this.f9450l + iA, this.f9449k / 4, this.f9441b, this.f9444f, this.f9443e);
        d9.e(this.f9445g, this.f9442c.getBottom(), this.f9442c.getRight() + this.f9450l);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int measuredHeight = this.f9440a.getMeasuredHeight();
        if (measuredHeight > 0) {
            i14 = measuredHeight + 0;
            i15 = 1;
        } else {
            i14 = 0;
            i15 = 0;
        }
        int measuredHeight2 = this.f9442c.getMeasuredHeight();
        if (measuredHeight2 > 0) {
            i15++;
            i14 += measuredHeight2;
        }
        int measuredHeight3 = this.d.getMeasuredHeight();
        if (measuredHeight3 > 0) {
            i15++;
            i14 += measuredHeight3;
        }
        int iMax = Math.max(this.f9441b.getMeasuredHeight(), this.f9443e.getMeasuredHeight());
        if (iMax > 0) {
            i15++;
            i14 += iMax;
        }
        int measuredHeight4 = this.f9446h.getMeasuredHeight();
        if (measuredHeight4 > 0) {
            i15++;
            i14 += measuredHeight4;
        }
        int i16 = (i13 - i11) - i14;
        int iA = d9.a(this.f9450l, this.f9449k, i16 / i15);
        int i17 = (i16 - (i15 * iA)) / 2;
        int i18 = i12 - i10;
        d9.a(this.f9440a, 0, i17, i18, measuredHeight + i17);
        int iA2 = d9.a(i17, this.f9440a.getBottom() + iA);
        d9.a(this.f9442c, 0, iA2, i18, measuredHeight2 + iA2);
        int iA3 = d9.a(iA2, this.f9442c.getBottom() + iA);
        d9.a(this.d, 0, iA3, i18, measuredHeight3 + iA3);
        int iA4 = d9.a(iA3, this.d.getBottom() + iA);
        int measuredWidth = ((i18 - this.f9444f.getMeasuredWidth()) - this.f9441b.getMeasuredWidth()) - this.f9443e.getMeasuredWidth();
        int i19 = this.f9450l;
        d9.a(iA4, (measuredWidth - (i19 * 2)) / 2, iMax + iA4, i19, this.f9441b, this.f9444f, this.f9443e);
        int iA5 = d9.a(iA4, this.f9443e.getBottom(), this.f9441b.getBottom()) + iA;
        d9.a(this.f9446h, 0, iA5, i18, measuredHeight4 + iA5);
    }

    public final void a(int i10, int i11, int i12, int i13, int i14, int i15) {
        k8 k8Var = this.f9440a;
        int i16 = i13 - i11;
        int i17 = this.t;
        d9.e(k8Var, i16 - i17, i17);
        Button button = this.f9446h;
        int i18 = this.t;
        d9.d(button, i16 - i18, (i12 - i10) - i18);
        int right = this.f9440a.getRight() + this.f9449k;
        int iA = d9.a(this.f9444f.getMeasuredHeight(), i15, i14);
        int measuredHeight = ((((this.f9440a.getMeasuredHeight() - this.f9442c.getMeasuredHeight()) - this.f9450l) - iA) / 2) + d9.a(this.f9440a.getTop(), this.f9450l);
        TextView textView = this.f9442c;
        textView.layout(right, measuredHeight, textView.getMeasuredWidth() + right, this.f9442c.getMeasuredHeight() + measuredHeight);
        d9.a(this.f9442c.getBottom() + this.f9450l, right, this.f9442c.getBottom() + this.f9450l + iA, this.f9449k / 4, this.f9441b, this.f9444f, this.f9443e);
        d9.e(this.f9445g, this.f9442c.getBottom(), (this.f9449k / 2) + this.f9442c.getRight());
    }

    public final void b(int i10, int i11, int i12) {
        this.f9442c.setGravity(8388611);
        this.d.setVisibility(8);
        this.f9446h.setVisibility(0);
        this.f9442c.setTextSize(this.f9455q.a(c8.J));
        this.f9445g.setVisibility(0);
        TextView textView = this.f9442c;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f9442c.setTextSize(1, this.f9455q.a(c8.I));
        this.f9446h.measure(View.MeasureSpec.makeMeasureSpec(i11 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9454p, 1073741824));
        d9.a(this.f9445g, i11, i12, Integer.MIN_VALUE);
        int measuredWidth = i11 - ((this.f9445g.getMeasuredWidth() + ((this.f9449k * 2) + (this.f9446h.getMeasuredWidth() + this.f9440a.getMeasuredWidth()))) + this.f9450l);
        d9.a(this.f9442c, measuredWidth, i12, Integer.MIN_VALUE);
        d9.a(this.f9443e, measuredWidth, i12, Integer.MIN_VALUE);
        int measuredHeight = (this.t * 2) + this.f9446h.getMeasuredHeight();
        if (this.f9459v) {
            measuredHeight += this.f9452n;
        }
        setMeasuredDimension(i10, measuredHeight);
    }

    public final void c(int i10, int i11, int i12) {
        this.f9442c.setGravity(8388611);
        this.d.setVisibility(8);
        this.f9446h.setVisibility(8);
        this.f9445g.setVisibility(0);
        TextView textView = this.f9442c;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f9442c.setTextSize(1, this.f9455q.a(c8.I));
        d9.a(this.f9445g, i11, i12, Integer.MIN_VALUE);
        d9.a(this.f9442c, ((i11 - this.f9440a.getMeasuredWidth()) - (this.f9449k * 2)) - this.f9445g.getMeasuredWidth(), this.f9440a.getMeasuredHeight() - (this.f9450l * 2), Integer.MIN_VALUE);
        setMeasuredDimension(i10, d9.a((this.f9449k * 2) + this.f9440a.getMeasuredHeight(), d9.a(this.f9456r, this.f9443e.getMeasuredHeight()) + this.f9442c.getMeasuredHeight() + this.f9449k));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f9447i.a(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredHeight = this.f9443e.getMeasuredHeight();
        int measuredHeight2 = this.f9441b.getMeasuredHeight();
        int i14 = a.f9460a[this.f9458u.ordinal()];
        if (i14 == 1) {
            a(i10, i11, i12, i13);
        } else if (i14 != 3) {
            a(i11, measuredHeight, measuredHeight2);
        } else {
            a(i10, i11, i12, i13, measuredHeight, measuredHeight2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        b bVar;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int i12 = this.f9449k * 2;
        int i13 = size - i12;
        int i14 = size2 - i12;
        if (i13 == i14) {
            bVar = b.SQUARE;
        } else {
            bVar = i13 > i14 ? b.LANDSCAPE : b.PORTRAIT;
        }
        this.f9458u = bVar;
        k8 k8Var = this.f9440a;
        int i15 = this.f9448j;
        d9.a(k8Var, i15, i15, 1073741824);
        if (this.f9444f.getVisibility() != 8) {
            d9.a(this.f9444f, (i13 - this.f9440a.getMeasuredWidth()) - this.f9450l, i14, Integer.MIN_VALUE);
            j8 j8Var = this.f9441b;
            int i16 = this.f9457s;
            d9.a(j8Var, i16, i16, 1073741824);
        }
        if (this.f9443e.getVisibility() != 8) {
            d9.a(this.f9443e, (i13 - this.f9440a.getMeasuredWidth()) - (this.f9449k * 2), i14, Integer.MIN_VALUE);
        }
        b bVar2 = this.f9458u;
        if (bVar2 == b.SQUARE) {
            int i17 = this.t * 2;
            a(size - i17, i13 - i17);
        } else if (bVar2 == b.LANDSCAPE) {
            b(size, i13, i14);
        } else {
            c(size, i13, i14);
        }
    }

    @Override // com.my.target.l7
    public void setBanner(j3 j3Var) {
        q7 promoStyleSettings = j3Var.getPromoStyleSettings();
        int iJ = promoStyleSettings.j();
        this.f9442c.setTextColor(promoStyleSettings.k());
        this.d.setTextColor(iJ);
        this.f9443e.setTextColor(iJ);
        this.f9444f.setTextColor(iJ);
        this.f9441b.setColor(iJ);
        this.f9459v = j3Var.getVideoBanner() != null;
        this.f9440a.setImageData(j3Var.getIcon());
        this.f9442c.setText(j3Var.getTitle());
        this.d.setText(j3Var.getDescription());
        if (j3Var.getNavigationType().equals(NavigationType.STORE)) {
            this.f9443e.setVisibility(8);
            if (j3Var.getRating() > 0.0f) {
                this.f9444f.setVisibility(0);
                String strValueOf = String.valueOf(j3Var.getRating());
                if (strValueOf.length() > 3) {
                    strValueOf = strValueOf.substring(0, 3);
                }
                this.f9444f.setText(strValueOf);
            } else {
                this.f9444f.setVisibility(8);
            }
        } else {
            this.f9444f.setVisibility(8);
            this.f9443e.setVisibility(0);
            this.f9443e.setText(j3Var.getDomain());
            this.f9443e.setTextColor(promoStyleSettings.g());
        }
        this.f9446h.setText(j3Var.getCtaText());
        d9.b(this.f9446h, promoStyleSettings.d(), promoStyleSettings.f(), this.f9451m);
        this.f9446h.setTextColor(promoStyleSettings.j());
        setClickArea(j3Var.getClickArea());
        this.f9445g.setText(j3Var.getAgeRestrictions());
    }
}
