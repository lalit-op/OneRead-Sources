package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.VideoData;
import com.my.target.common.views.StarsRatingView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class p7 extends ViewGroup implements d4 {
    public t3.a A;
    public int B;
    public float C;
    public float D;
    public boolean E;
    public boolean F;
    public String G;
    public String H;
    public boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f9616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k7 f9617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1 f9618c;
    public final m1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f9619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f9620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f9621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f9622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final StarsRatingView f9623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Button f9624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextView f9625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d9 f9626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f9627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j9 f9628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c2 f9629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m1 f9630p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f9631q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f9632r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TextView f9633s;
    public final FrameLayout t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f9634u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9635v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Bitmap f9636w;
    public final Bitmap x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9637y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e4.a f9638z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e4.a aVar;
            t3.a aVar2;
            t3.a aVar3;
            p7 p7Var = p7.this;
            if (view == p7Var.f9616a) {
                aVar2 = p7Var.A;
                if (aVar2 != null) {
                    aVar2.l();
                }
            } else {
                if (view == p7Var.f9618c) {
                    if (!p7Var.f9617b.e() || (aVar3 = p7.this.A) == null) {
                        return;
                    }
                    aVar3.c();
                    return;
                }
                if (view != p7Var.d) {
                    if (view != p7Var.f9619e || (aVar = p7Var.f9638z) == null) {
                        return;
                    }
                    aVar.d();
                    return;
                }
                if (p7Var.A != null) {
                    if (p7Var.i()) {
                        p7.this.A.n();
                    } else {
                        aVar2 = p7.this.A;
                        aVar2.l();
                    }
                }
            }
            p7.this.g();
        }
    }

    public final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e4.a aVar;
            if (!view.isEnabled() || (aVar = p7.this.f9638z) == null) {
                return;
            }
            aVar.e();
        }
    }

    public final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p7 p7Var = p7.this;
            int i10 = p7Var.B;
            if (i10 == 2 || i10 == 0) {
                p7Var.g();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p7 p7Var = p7.this;
            p7Var.removeCallbacks(p7Var.f9620f);
            p7 p7Var2 = p7.this;
            int i10 = p7Var2.B;
            if (i10 == 2) {
                p7Var2.g();
                p7 p7Var3 = p7.this;
                p7Var3.postDelayed(p7Var3.f9620f, 4000L);
            } else if (i10 == 0 || i10 == 3) {
                p7Var2.j();
                p7 p7Var4 = p7.this;
                p7Var4.postDelayed(p7Var4.f9620f, 4000L);
            }
        }
    }

    public p7(Context context, boolean z10) {
        super(context);
        TextView textView = new TextView(context);
        this.f9625k = textView;
        TextView textView2 = new TextView(context);
        this.f9622h = textView2;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f9623i = starsRatingView;
        Button button = new Button(context);
        this.f9624j = button;
        TextView textView3 = new TextView(context);
        this.f9633s = textView3;
        FrameLayout frameLayout = new FrameLayout(context);
        this.t = frameLayout;
        m1 m1Var = new m1(context);
        this.f9618c = m1Var;
        m1 m1Var2 = new m1(context);
        this.d = m1Var2;
        m1 m1Var3 = new m1(context);
        this.f9630p = m1Var3;
        TextView textView4 = new TextView(context);
        this.f9627m = textView4;
        k7 k7Var = new k7(context, d9.e(context), false, z10);
        this.f9617b = k7Var;
        j9 j9Var = new j9(context);
        this.f9628n = j9Var;
        c2 c2Var = new c2(context);
        this.f9629o = c2Var;
        this.f9616a = new LinearLayout(context);
        d9 d9VarE = d9.e(context);
        this.f9626l = d9VarE;
        this.f9620f = new c();
        this.f9631q = new d();
        this.f9632r = new a();
        this.f9619e = new i(context);
        d9.b(textView, "dismiss_button");
        d9.b(textView2, "title_text");
        d9.b(starsRatingView, "stars_view");
        d9.b(button, "cta_button");
        d9.b(textView3, "replay_text");
        d9.b(frameLayout, "shadow");
        d9.b(m1Var, "pause_button");
        d9.b(m1Var2, "play_button");
        d9.b(m1Var3, "replay_button");
        d9.b(textView4, "domain_text");
        d9.b(k7Var, "media_view");
        d9.b(j9Var, "video_progress_wheel");
        d9.b(c2Var, "sound_button");
        this.f9637y = d9VarE.b(28);
        this.f9634u = d9VarE.b(16);
        this.f9635v = d9VarE.b(4);
        this.f9636w = l3.f(context);
        this.x = l3.e(context);
        this.f9621g = new b();
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        t3.a aVar = this.A;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.my.target.d4
    public void a() {
        this.f9617b.g();
    }

    @Override // com.my.target.d4
    public void a(int i10) {
        this.f9617b.a(i10);
    }

    public final void a(com.my.target.c cVar) {
        this.f9619e.setImageBitmap(cVar.c().getBitmap());
        this.f9619e.setOnClickListener(this.f9632r);
    }

    @Override // com.my.target.d4
    public void a(j3 j3Var) {
        this.f9617b.setOnClickListener(null);
        this.f9629o.setVisibility(8);
        this.f9617b.b(j3Var);
        d();
        this.B = 4;
        this.f9616a.setVisibility(8);
        this.d.setVisibility(8);
        this.f9618c.setVisibility(8);
        this.t.setVisibility(8);
        this.f9628n.setVisibility(8);
    }

    @Override // com.my.target.d4
    public void a(boolean z10) {
        this.f9617b.b(true);
    }

    @Override // com.my.target.d4
    public void b() {
        int i10 = this.B;
        if (i10 == 0 || i10 == 2) {
            k();
            this.f9617b.f();
        }
    }

    @Override // com.my.target.d4
    public final void b(boolean z10) {
        String str;
        c2 c2Var = this.f9629o;
        if (z10) {
            c2Var.a(this.x, false);
            str = "sound_off";
        } else {
            c2Var.a(this.f9636w, false);
            str = "sound_on";
        }
        c2Var.setContentDescription(str);
    }

    @Override // com.my.target.d4
    public void c() {
        this.f9617b.i();
        l();
    }

    @Override // com.my.target.d4
    public void c(boolean z10) {
        this.f9617b.a(z10);
        g();
    }

    @Override // com.my.target.e4
    public void d() {
        this.f9625k.setText(this.G);
        this.f9625k.setTextSize(2, 16.0f);
        this.f9625k.setVisibility(0);
        this.f9625k.setTextColor(-1);
        this.f9625k.setEnabled(true);
        TextView textView = this.f9625k;
        int i10 = this.f9634u;
        textView.setPadding(i10, i10, i10, i10);
        d9.a(this.f9625k, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        this.I = true;
    }

    @Override // com.my.target.d4
    public void destroy() {
        this.f9617b.a();
    }

    @Override // com.my.target.d4
    public void e() {
        this.f9628n.setVisibility(8);
        m();
    }

    @Override // com.my.target.d4
    public boolean f() {
        return this.f9617b.e();
    }

    public void g() {
        this.B = 0;
        this.f9616a.setVisibility(8);
        this.d.setVisibility(8);
        this.f9618c.setVisibility(8);
        this.t.setVisibility(8);
    }

    @Override // com.my.target.e4
    public View getCloseButton() {
        return this.f9625k;
    }

    @Override // com.my.target.d4
    public k7 getPromoMediaView() {
        return this.f9617b;
    }

    @Override // com.my.target.e4
    public View getView() {
        return this;
    }

    public final void h() {
        setBackgroundColor(-16777216);
        int i10 = this.f9634u;
        this.f9617b.setBackgroundColor(-16777216);
        this.f9617b.c();
        this.t.setBackgroundColor(-1728053248);
        this.t.setVisibility(8);
        this.f9625k.setTextSize(2, 16.0f);
        this.f9625k.setTransformationMethod(null);
        this.f9625k.setEllipsize(TextUtils.TruncateAt.END);
        this.f9625k.setVisibility(8);
        this.f9625k.setTextAlignment(4);
        this.f9625k.setTextColor(-1);
        d9.a(this.f9625k, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        this.f9622h.setMaxLines(2);
        this.f9622h.setEllipsize(TextUtils.TruncateAt.END);
        this.f9622h.setTextSize(2, 18.0f);
        this.f9622h.setTextColor(-1);
        d9.a(this.f9624j, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        this.f9624j.setTextColor(-1);
        this.f9624j.setTransformationMethod(null);
        this.f9624j.setGravity(1);
        this.f9624j.setTextSize(2, 16.0f);
        this.f9624j.setMinimumWidth(this.f9626l.b(100));
        this.f9624j.setPadding(i10, i10, i10, i10);
        this.f9622h.setShadowLayer(this.f9626l.b(1), this.f9626l.b(1), this.f9626l.b(1), -16777216);
        this.f9627m.setTextColor(-3355444);
        this.f9627m.setMaxEms(10);
        this.f9627m.setShadowLayer(this.f9626l.b(1), this.f9626l.b(1), this.f9626l.b(1), -16777216);
        this.f9616a.setOnClickListener(this.f9632r);
        this.f9616a.setGravity(17);
        this.f9616a.setVisibility(8);
        this.f9616a.setPadding(this.f9626l.b(8), 0, this.f9626l.b(8), 0);
        this.f9633s.setSingleLine();
        this.f9633s.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView = this.f9633s;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f9633s.setTextColor(-1);
        this.f9633s.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.f9626l.b(4);
        this.f9630p.setPadding(this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16));
        this.f9618c.setOnClickListener(this.f9632r);
        this.f9618c.setVisibility(8);
        this.f9618c.setPadding(this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16));
        this.d.setOnClickListener(this.f9632r);
        this.d.setVisibility(8);
        this.d.setPadding(this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16), this.f9626l.b(16));
        Bitmap bitmapC = l3.c(getContext());
        if (bitmapC != null) {
            this.d.setImageBitmap(bitmapC);
        }
        Bitmap bitmapB = l3.b(getContext());
        if (bitmapB != null) {
            this.f9618c.setImageBitmap(bitmapB);
        }
        d9.a(this.f9618c, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        d9.a(this.d, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        d9.a(this.f9630p, -2013265920, -1, -1, this.f9626l.b(1), this.f9626l.b(4));
        this.f9623i.setStarSize(this.f9626l.b(12));
        this.f9628n.setVisibility(8);
        this.f9619e.setFixedHeight(this.f9637y);
        addView(this.f9617b);
        addView(this.t);
        addView(this.f9629o);
        addView(this.f9625k);
        addView(this.f9628n);
        addView(this.f9616a);
        addView(this.f9618c);
        addView(this.d);
        addView(this.f9623i);
        addView(this.f9627m);
        addView(this.f9624j);
        addView(this.f9622h);
        addView(this.f9619e);
        this.f9616a.addView(this.f9630p);
        this.f9616a.addView(this.f9633s, layoutParams);
    }

    @Override // com.my.target.d4
    public boolean i() {
        return this.f9617b.d();
    }

    public void j() {
        this.B = 2;
        this.f9616a.setVisibility(8);
        this.d.setVisibility(8);
        this.f9618c.setVisibility(0);
        this.t.setVisibility(8);
    }

    public final void k() {
        this.B = 1;
        this.f9616a.setVisibility(8);
        this.d.setVisibility(0);
        this.f9618c.setVisibility(8);
        this.t.setVisibility(0);
    }

    public final void l() {
        this.f9616a.setVisibility(8);
        this.d.setVisibility(8);
        if (this.B != 2) {
            this.f9618c.setVisibility(8);
        }
    }

    public final void m() {
        this.B = 4;
        if (this.F) {
            this.f9616a.setVisibility(0);
            this.t.setVisibility(0);
        }
        this.d.setVisibility(8);
        this.f9618c.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = this.f9617b.getMeasuredWidth();
        int measuredHeight = this.f9617b.getMeasuredHeight();
        int i16 = (i14 - measuredWidth) >> 1;
        int i17 = (i15 - measuredHeight) >> 1;
        this.f9617b.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
        this.t.layout(this.f9617b.getLeft(), this.f9617b.getTop(), this.f9617b.getRight(), this.f9617b.getBottom());
        int measuredWidth2 = this.d.getMeasuredWidth();
        int i18 = i12 >> 1;
        int i19 = measuredWidth2 >> 1;
        int i20 = i13 >> 1;
        int measuredHeight2 = this.d.getMeasuredHeight() >> 1;
        this.d.layout(i18 - i19, i20 - measuredHeight2, i19 + i18, measuredHeight2 + i20);
        int measuredWidth3 = this.f9618c.getMeasuredWidth();
        int i21 = measuredWidth3 >> 1;
        int measuredHeight3 = this.f9618c.getMeasuredHeight() >> 1;
        this.f9618c.layout(i18 - i21, i20 - measuredHeight3, i21 + i18, measuredHeight3 + i20);
        int measuredWidth4 = this.f9616a.getMeasuredWidth();
        int i22 = measuredWidth4 >> 1;
        int measuredHeight4 = this.f9616a.getMeasuredHeight() >> 1;
        this.f9616a.layout(i18 - i22, i20 - measuredHeight4, i18 + i22, i20 + measuredHeight4);
        TextView textView = this.f9625k;
        int i23 = this.f9634u;
        textView.layout(i23, i23, textView.getMeasuredWidth() + i23, this.f9625k.getMeasuredHeight() + this.f9634u);
        if (i14 > i15) {
            int iMax = Math.max(this.f9624j.getMeasuredHeight(), Math.max(this.f9622h.getMeasuredHeight(), this.f9623i.getMeasuredHeight()));
            Button button = this.f9624j;
            int measuredWidth5 = (i14 - this.f9634u) - button.getMeasuredWidth();
            int measuredHeight5 = ((i15 - this.f9634u) - this.f9624j.getMeasuredHeight()) - ((iMax - this.f9624j.getMeasuredHeight()) >> 1);
            int i24 = this.f9634u;
            button.layout(measuredWidth5, measuredHeight5, i14 - i24, (i15 - i24) - ((iMax - this.f9624j.getMeasuredHeight()) >> 1));
            this.f9629o.layout(this.f9629o.getPadding() + (this.f9624j.getRight() - this.f9629o.getMeasuredWidth()), this.f9629o.getPadding() + (((this.f9617b.getBottom() - (this.f9634u << 1)) - this.f9629o.getMeasuredHeight()) - iMax), this.f9629o.getPadding() + this.f9624j.getRight(), this.f9629o.getPadding() + ((this.f9617b.getBottom() - (this.f9634u << 1)) - iMax));
            this.f9619e.layout(this.f9624j.getRight() - this.f9619e.getMeasuredWidth(), this.f9634u, this.f9624j.getRight(), this.f9619e.getMeasuredHeight() + this.f9634u);
            StarsRatingView starsRatingView = this.f9623i;
            int left = (this.f9624j.getLeft() - this.f9634u) - this.f9623i.getMeasuredWidth();
            int measuredHeight6 = ((i15 - this.f9634u) - this.f9623i.getMeasuredHeight()) - ((iMax - this.f9623i.getMeasuredHeight()) >> 1);
            int left2 = this.f9624j.getLeft();
            int i25 = this.f9634u;
            starsRatingView.layout(left, measuredHeight6, left2 - i25, (i15 - i25) - ((iMax - this.f9623i.getMeasuredHeight()) >> 1));
            TextView textView2 = this.f9627m;
            int left3 = (this.f9624j.getLeft() - this.f9634u) - this.f9627m.getMeasuredWidth();
            int measuredHeight7 = ((i15 - this.f9634u) - this.f9627m.getMeasuredHeight()) - ((iMax - this.f9627m.getMeasuredHeight()) >> 1);
            int left4 = this.f9624j.getLeft();
            int i26 = this.f9634u;
            textView2.layout(left3, measuredHeight7, left4 - i26, (i15 - i26) - ((iMax - this.f9627m.getMeasuredHeight()) >> 1));
            int iMin = Math.min(this.f9623i.getLeft(), this.f9627m.getLeft());
            TextView textView3 = this.f9622h;
            int measuredWidth6 = (iMin - this.f9634u) - textView3.getMeasuredWidth();
            int measuredHeight8 = ((i15 - this.f9634u) - this.f9622h.getMeasuredHeight()) - ((iMax - this.f9622h.getMeasuredHeight()) >> 1);
            int i27 = this.f9634u;
            textView3.layout(measuredWidth6, measuredHeight8, iMin - i27, (i15 - i27) - ((iMax - this.f9622h.getMeasuredHeight()) >> 1));
            j9 j9Var = this.f9628n;
            int i28 = this.f9634u;
            j9Var.layout(i28, ((i15 - i28) - j9Var.getMeasuredHeight()) - ((iMax - this.f9628n.getMeasuredHeight()) >> 1), this.f9628n.getMeasuredWidth() + this.f9634u, (i15 - this.f9634u) - ((iMax - this.f9628n.getMeasuredHeight()) >> 1));
            return;
        }
        this.f9629o.layout(this.f9629o.getPadding() + ((this.f9617b.getRight() - this.f9634u) - this.f9629o.getMeasuredWidth()), this.f9629o.getPadding() + ((this.f9617b.getBottom() - this.f9634u) - this.f9629o.getMeasuredHeight()), this.f9629o.getPadding() + (this.f9617b.getRight() - this.f9634u), this.f9629o.getPadding() + (this.f9617b.getBottom() - this.f9634u));
        this.f9619e.layout((this.f9617b.getRight() - this.f9634u) - this.f9619e.getMeasuredWidth(), this.f9617b.getTop() + this.f9634u, this.f9617b.getRight() - this.f9634u, this.f9619e.getMeasuredHeight() + this.f9617b.getTop() + this.f9634u);
        int i29 = this.f9634u;
        int measuredHeight9 = this.f9624j.getMeasuredHeight() + this.f9627m.getMeasuredHeight() + this.f9623i.getMeasuredHeight() + this.f9622h.getMeasuredHeight();
        int bottom = getBottom() - this.f9617b.getBottom();
        if ((i29 * 3) + measuredHeight9 > bottom) {
            i29 = (bottom - measuredHeight9) / 3;
        }
        TextView textView4 = this.f9622h;
        int i30 = i14 >> 1;
        textView4.layout(i30 - (textView4.getMeasuredWidth() >> 1), this.f9617b.getBottom() + i29, (this.f9622h.getMeasuredWidth() >> 1) + i30, this.f9622h.getMeasuredHeight() + this.f9617b.getBottom() + i29);
        StarsRatingView starsRatingView2 = this.f9623i;
        starsRatingView2.layout(i30 - (starsRatingView2.getMeasuredWidth() >> 1), this.f9622h.getBottom() + i29, (this.f9623i.getMeasuredWidth() >> 1) + i30, this.f9623i.getMeasuredHeight() + this.f9622h.getBottom() + i29);
        TextView textView5 = this.f9627m;
        textView5.layout(i30 - (textView5.getMeasuredWidth() >> 1), this.f9622h.getBottom() + i29, (this.f9627m.getMeasuredWidth() >> 1) + i30, this.f9627m.getMeasuredHeight() + this.f9622h.getBottom() + i29);
        Button button2 = this.f9624j;
        button2.layout(i30 - (button2.getMeasuredWidth() >> 1), this.f9623i.getBottom() + i29, i30 + (this.f9624j.getMeasuredWidth() >> 1), this.f9624j.getMeasuredHeight() + this.f9623i.getBottom() + i29);
        this.f9628n.layout(this.f9634u, (this.f9617b.getBottom() - this.f9634u) - this.f9628n.getMeasuredHeight(), this.f9628n.getMeasuredWidth() + this.f9634u, this.f9617b.getBottom() - this.f9634u);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        View view;
        this.f9629o.measure(View.MeasureSpec.makeMeasureSpec(this.f9637y, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9637y, 1073741824));
        this.f9628n.measure(View.MeasureSpec.makeMeasureSpec(this.f9637y, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9637y, 1073741824));
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.f9617b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i12 = this.f9634u << 1;
        int measuredWidth = size - i12;
        int i13 = size2 - i12;
        this.f9625k.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f9619e.measure(View.MeasureSpec.makeMeasureSpec(this.f9637y, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9637y, Integer.MIN_VALUE));
        this.f9618c.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f9616a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f9623i.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.t.measure(View.MeasureSpec.makeMeasureSpec(this.f9617b.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9617b.getMeasuredHeight(), 1073741824));
        this.f9624j.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f9622h.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f9627m.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth2 = this.f9624j.getMeasuredWidth();
            int measuredWidth3 = this.f9622h.getMeasuredWidth();
            if ((this.f9634u * 3) + this.f9628n.getMeasuredWidth() + measuredWidth3 + Math.max(this.f9623i.getMeasuredWidth(), this.f9627m.getMeasuredWidth()) + measuredWidth2 > measuredWidth) {
                int measuredWidth4 = (measuredWidth - this.f9628n.getMeasuredWidth()) - (this.f9634u * 3);
                int i14 = measuredWidth4 / 3;
                this.f9624j.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
                this.f9623i.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
                this.f9627m.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
                measuredWidth = ((measuredWidth4 - this.f9624j.getMeasuredWidth()) - this.f9627m.getMeasuredWidth()) - this.f9623i.getMeasuredWidth();
                view = this.f9622h;
                view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
            }
        } else {
            int measuredHeight = this.f9624j.getMeasuredHeight() + this.f9627m.getMeasuredHeight() + this.f9623i.getMeasuredHeight() + this.f9622h.getMeasuredHeight();
            int measuredHeight2 = (size2 - this.f9617b.getMeasuredHeight()) / 2;
            int i15 = this.f9634u;
            if ((i15 * 3) + measuredHeight > measuredHeight2) {
                int i16 = i15 / 2;
                this.f9624j.setPadding(i15, i16, i15, i16);
                view = this.f9624j;
                view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.e4
    public void setBanner(j3 j3Var) {
        String str;
        this.f9617b.b(j3Var, 1);
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f9628n.setMax(j3Var.getDuration());
        this.F = videoBanner.isAllowReplay();
        this.E = j3Var.isAllowClose();
        this.f9624j.setText(j3Var.getCtaText());
        this.f9622h.setText(j3Var.getTitle());
        if (NavigationType.STORE.equals(j3Var.getNavigationType())) {
            if (j3Var.getRating() > 0.0f) {
                this.f9623i.setVisibility(0);
                this.f9623i.setRating(j3Var.getRating());
            } else {
                this.f9623i.setVisibility(8);
            }
            this.f9627m.setVisibility(8);
        } else {
            this.f9623i.setVisibility(8);
            this.f9627m.setVisibility(0);
            this.f9627m.setText(j3Var.getDomain());
        }
        this.G = videoBanner.getCloseActionText();
        this.H = videoBanner.getCloseDelayActionText();
        this.f9625k.setText(this.G);
        if (videoBanner.isAllowClose() && videoBanner.isAutoPlay()) {
            if (videoBanner.getAllowCloseDelay() > 0.0f) {
                this.D = videoBanner.getAllowCloseDelay();
                this.f9625k.setEnabled(false);
                this.f9625k.setTextColor(-3355444);
                TextView textView = this.f9625k;
                int i10 = this.f9635v;
                textView.setPadding(i10, i10, i10, i10);
                d9.a(this.f9625k, -2013265920, -2013265920, -3355444, this.f9626l.b(1), this.f9626l.b(4));
                this.f9625k.setTextSize(2, 12.0f);
            } else {
                TextView textView2 = this.f9625k;
                int i11 = this.f9634u;
                textView2.setPadding(i11, i11, i11, i11);
                this.f9625k.setVisibility(0);
            }
        }
        this.f9633s.setText(videoBanner.getReplayActionText());
        Bitmap bitmapD = l3.d(getContext());
        if (bitmapD != null) {
            this.f9630p.setImageBitmap(bitmapD);
        }
        if (videoBanner.isAutoPlay()) {
            c(true);
            g();
        } else {
            k();
        }
        this.C = videoBanner.getDuration();
        c2 c2Var = this.f9629o;
        c2Var.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 17));
        if (videoBanner.isAutoMute()) {
            c2Var.a(this.x, false);
            str = "sound_off";
        } else {
            c2Var.a(this.f9636w, false);
            str = "sound_on";
        }
        c2Var.setContentDescription(str);
        com.my.target.c adChoices = j3Var.getAdChoices();
        if (adChoices != null) {
            a(adChoices);
        } else {
            this.f9619e.setVisibility(8);
        }
    }

    @Override // com.my.target.e4
    public void setClickArea(t0 t0Var) {
        c9.a("PromoStyle1View: Apply click area " + t0Var.a() + " to view");
        setOnClickListener((t0Var.f9860l || t0Var.f9861m) ? this.f9621g : null);
        this.f9624j.setOnClickListener((t0Var.f9855g || t0Var.f9861m) ? this.f9621g : null);
        this.f9622h.setOnClickListener((t0Var.f9850a || t0Var.f9861m) ? this.f9621g : null);
        this.f9623i.setOnClickListener((t0Var.f9853e || t0Var.f9861m) ? this.f9621g : null);
        this.f9627m.setOnClickListener((t0Var.f9858j || t0Var.f9861m) ? this.f9621g : null);
        this.f9617b.getClickableLayout().setOnClickListener((t0Var.f9862n || t0Var.f9861m) ? this.f9621g : this.f9631q);
    }

    @Override // com.my.target.e4
    public void setInterstitialPromoViewListener(e4.a aVar) {
        this.f9638z = aVar;
    }

    @Override // com.my.target.d4
    public void setMediaListener(t3.a aVar) {
        this.A = aVar;
        this.f9617b.setInterstitialPromoViewListener(aVar);
    }

    @Override // com.my.target.d4
    public void setTimeChanged(float f10) {
        if (!this.I && this.E) {
            float f11 = this.D;
            if (f11 > 0.0f && f11 >= f10) {
                if (this.f9625k.getVisibility() != 0) {
                    this.f9625k.setVisibility(0);
                }
                if (this.H != null) {
                    int iCeil = (int) Math.ceil(this.D - f10);
                    String strValueOf = String.valueOf(iCeil);
                    if (this.D > 9.0f && iCeil <= 9) {
                        strValueOf = a.a.d("0", strValueOf);
                    }
                    this.f9625k.setText(this.H.replace("%d", strValueOf));
                }
            }
        }
        if (this.f9628n.getVisibility() != 0) {
            this.f9628n.setVisibility(0);
        }
        this.f9628n.setProgress(f10 / this.C);
        this.f9628n.setDigit((int) Math.ceil(this.C - f10));
    }
}
