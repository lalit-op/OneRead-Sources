package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.views.MediaAdView;

/* JADX INFO: loaded from: classes2.dex */
public class i9 extends ViewGroup {
    public static final int A = d9.c();
    public static final int B = d9.c();
    public static final int C = d9.c();
    public static final int D = d9.c();
    public static final int E = d9.c();
    public static final int F = d9.c();
    public static final int G = d9.c();
    public static final int H = d9.c();
    public static final int I = d9.c();
    public static final int J = d9.c();
    public static final int K = d9.c();
    public static final int L = d9.c();
    public static final int M = d9.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f9253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StarsRatingView f9254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Button f9255c;
    public final Button d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d9 f9256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f9257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f9258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f9259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaAdView f9260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextView f9261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k9 f9262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c2 f9263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f9264m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n1 f9265n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final n1 f9266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n1 f9267p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Runnable f9268q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d f9269r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View.OnClickListener f9270s;
    public final Bitmap t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Bitmap f9271u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9273w;
    public e x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9274y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f9275z;

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i9.this.x != null) {
                int id2 = view.getId();
                if (id2 == i9.B) {
                    i9.this.x.a(view);
                    return;
                }
                if (id2 == i9.C) {
                    i9.this.x.e();
                    return;
                }
                if (id2 == i9.E) {
                    i9.this.x.h();
                    return;
                }
                if (id2 == i9.D) {
                    i9.this.x.m();
                } else if (id2 == i9.A) {
                    i9.this.x.a();
                } else if (id2 == i9.J) {
                    i9.this.x.d();
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i9.this.f9274y == 2) {
                i9.this.a();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i9 i9Var = i9.this;
            i9Var.removeCallbacks(i9Var.f9268q);
            if (i9.this.f9274y == 2) {
                i9.this.a();
                return;
            }
            if (i9.this.f9274y == 0) {
                i9.this.c();
            }
            i9 i9Var2 = i9.this;
            i9Var2.postDelayed(i9Var2.f9268q, 4000L);
        }
    }

    public interface e {
        void a();

        void a(View view);

        void d();

        void e();

        void h();

        void m();
    }

    public i9(Context context) {
        super(context);
        Button button = new Button(context);
        this.d = button;
        TextView textView = new TextView(context);
        this.f9253a = textView;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f9254b = starsRatingView;
        Button button2 = new Button(context);
        this.f9255c = button2;
        TextView textView2 = new TextView(context);
        this.f9258g = textView2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f9259h = frameLayout;
        n1 n1Var = new n1(context);
        this.f9265n = n1Var;
        n1 n1Var2 = new n1(context);
        this.f9266o = n1Var2;
        n1 n1Var3 = new n1(context);
        this.f9267p = n1Var3;
        TextView textView3 = new TextView(context);
        this.f9261j = textView3;
        MediaAdView mediaAdView = new MediaAdView(context);
        this.f9260i = mediaAdView;
        k9 k9Var = new k9(context);
        this.f9262k = k9Var;
        c2 c2Var = new c2(context);
        this.f9263l = c2Var;
        this.f9257f = new LinearLayout(context);
        d9 d9VarE = d9.e(context);
        this.f9256e = d9VarE;
        this.f9268q = new c();
        this.f9269r = new d();
        this.f9270s = new b();
        this.f9264m = new u(context);
        this.t = x5.c(d9VarE.b(28));
        this.f9271u = x5.b(d9VarE.b(28));
        d9.b(button, "dismiss_button");
        d9.b(textView, "title_text");
        d9.b(starsRatingView, "stars_view");
        d9.b(button2, "cta_button");
        d9.b(textView2, "replay_text");
        d9.b(frameLayout, "shadow");
        d9.b(n1Var, "pause_button");
        d9.b(n1Var2, "play_button");
        d9.b(n1Var3, "replay_button");
        d9.b(textView3, "domain_text");
        d9.b(mediaAdView, "media_view");
        d9.b(k9Var, "video_progress_wheel");
        d9.b(c2Var, "sound_button");
        this.f9273w = d9VarE.b(28);
        this.f9272v = d9VarE.b(16);
        b();
    }

    public final void a() {
        if (this.f9274y != 0) {
            this.f9274y = 0;
            this.f9260i.getImageView().setVisibility(8);
            this.f9260i.getProgressBarView().setVisibility(8);
            this.f9257f.setVisibility(8);
            this.f9266o.setVisibility(8);
            this.f9265n.setVisibility(8);
            this.f9259h.setVisibility(8);
        }
    }

    public void a(float f10, float f11) {
        if (this.f9262k.getVisibility() != 0) {
            this.f9262k.setVisibility(0);
        }
        this.f9262k.setProgress(f10 / f11);
        this.f9262k.setDigit((int) Math.ceil(f11 - f10));
    }

    public void a(n5 n5Var, VideoData videoData) {
        k4<VideoData> videoBanner = n5Var.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f9262k.setMax(n5Var.getDuration());
        this.f9275z = videoBanner.isAllowReplay();
        this.f9255c.setText(n5Var.getCtaText());
        this.f9253a.setText(n5Var.getTitle());
        if (NavigationType.STORE.equals(n5Var.getNavigationType())) {
            this.f9261j.setVisibility(8);
            if (n5Var.getVotes() == 0 || n5Var.getRating() <= 0.0f) {
                this.f9254b.setVisibility(8);
            } else {
                this.f9254b.setVisibility(0);
                this.f9254b.setRating(n5Var.getRating());
            }
        } else {
            this.f9254b.setVisibility(8);
            this.f9261j.setVisibility(0);
            this.f9261j.setText(n5Var.getDomain());
        }
        this.d.setText(videoBanner.getCloseActionText());
        this.f9258g.setText(videoBanner.getReplayActionText());
        Bitmap bitmapC = x5.c();
        if (bitmapC != null) {
            this.f9267p.setImageBitmap(bitmapC);
        }
        this.f9260i.setPlaceHolderDimension(videoData.getWidth(), videoData.getHeight());
        ImageData image = n5Var.getImage();
        if (image != null) {
            this.f9260i.getImageView().setImageBitmap(image.getBitmap());
        }
    }

    public void a(boolean z10) {
        c2 c2Var;
        String str;
        if (z10) {
            this.f9263l.a(this.f9271u, false);
            c2Var = this.f9263l;
            str = "sound off";
        } else {
            this.f9263l.a(this.t, false);
            c2Var = this.f9263l;
            str = "sound on";
        }
        c2Var.setContentDescription(str);
    }

    public final void b() {
        setBackgroundColor(-16777216);
        int i10 = this.f9272v;
        this.f9263l.setId(J);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.f9260i.setId(M);
        this.f9260i.setLayoutParams(layoutParams);
        this.f9260i.setId(I);
        this.f9260i.setOnClickListener(this.f9269r);
        this.f9260i.setBackgroundColor(-16777216);
        this.f9259h.setBackgroundColor(-1728053248);
        this.f9259h.setVisibility(8);
        this.d.setId(A);
        this.d.setTextSize(2, 16.0f);
        this.d.setTransformationMethod(null);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setMaxLines(2);
        this.d.setPadding(i10, i10, i10, i10);
        this.d.setTextColor(-1);
        d9.a(this.d, -2013265920, -1, -1, this.f9256e.b(1), this.f9256e.b(4));
        this.f9253a.setId(G);
        this.f9253a.setMaxLines(2);
        this.f9253a.setEllipsize(TextUtils.TruncateAt.END);
        this.f9253a.setTextSize(2, 18.0f);
        this.f9253a.setTextColor(-1);
        d9.a(this.f9255c, -2013265920, -1, -1, this.f9256e.b(1), this.f9256e.b(4));
        this.f9255c.setId(B);
        this.f9255c.setTextColor(-1);
        this.f9255c.setTransformationMethod(null);
        this.f9255c.setGravity(1);
        this.f9255c.setTextSize(2, 16.0f);
        this.f9255c.setLines(1);
        this.f9255c.setEllipsize(TextUtils.TruncateAt.END);
        this.f9255c.setMinimumWidth(this.f9256e.b(100));
        this.f9255c.setPadding(i10, i10, i10, i10);
        this.f9253a.setShadowLayer(this.f9256e.b(1), this.f9256e.b(1), this.f9256e.b(1), -16777216);
        this.f9261j.setId(H);
        this.f9261j.setTextColor(-3355444);
        this.f9261j.setMaxEms(10);
        this.f9261j.setShadowLayer(this.f9256e.b(1), this.f9256e.b(1), this.f9256e.b(1), -16777216);
        this.f9257f.setId(C);
        this.f9257f.setOnClickListener(this.f9270s);
        this.f9257f.setGravity(17);
        this.f9257f.setVisibility(8);
        this.f9257f.setPadding(this.f9256e.b(8), 0, this.f9256e.b(8), 0);
        this.f9258g.setSingleLine();
        this.f9258g.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView = this.f9258g;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f9258g.setTextColor(-1);
        this.f9258g.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = this.f9256e.b(4);
        this.f9267p.setPadding(this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16));
        this.f9265n.setId(E);
        this.f9265n.setOnClickListener(this.f9270s);
        this.f9265n.setVisibility(8);
        this.f9265n.setPadding(this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16));
        this.f9266o.setId(D);
        this.f9266o.setOnClickListener(this.f9270s);
        this.f9266o.setVisibility(8);
        this.f9266o.setPadding(this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16), this.f9256e.b(16));
        this.f9259h.setId(K);
        Bitmap bitmapB = x5.b();
        if (bitmapB != null) {
            this.f9266o.setImageBitmap(bitmapB);
        }
        Bitmap bitmapA = x5.a();
        if (bitmapA != null) {
            this.f9265n.setImageBitmap(bitmapA);
        }
        d9.a(this.f9265n, -2013265920, -1, -1, this.f9256e.b(1), this.f9256e.b(4));
        d9.a(this.f9266o, -2013265920, -1, -1, this.f9256e.b(1), this.f9256e.b(4));
        d9.a(this.f9267p, -2013265920, -1, -1, this.f9256e.b(1), this.f9256e.b(4));
        this.f9254b.setId(L);
        this.f9254b.setStarSize(this.f9256e.b(12));
        this.f9262k.setId(F);
        this.f9262k.setVisibility(8);
        this.f9260i.addView(this.f9264m, new ViewGroup.LayoutParams(-1, -1));
        addView(this.f9260i);
        addView(this.f9259h);
        addView(this.f9263l);
        addView(this.d);
        addView(this.f9262k);
        addView(this.f9257f);
        addView(this.f9265n);
        addView(this.f9266o);
        addView(this.f9254b);
        addView(this.f9261j);
        addView(this.f9255c);
        addView(this.f9253a);
        this.f9257f.addView(this.f9267p);
        this.f9257f.addView(this.f9258g, layoutParams2);
        this.f9255c.setOnClickListener(this.f9270s);
        this.d.setOnClickListener(this.f9270s);
        this.f9263l.setOnClickListener(this.f9270s);
    }

    public final void c() {
        if (this.f9274y != 2) {
            this.f9274y = 2;
            this.f9260i.getImageView().setVisibility(8);
            this.f9260i.getProgressBarView().setVisibility(8);
            this.f9257f.setVisibility(8);
            this.f9266o.setVisibility(8);
            this.f9265n.setVisibility(0);
            this.f9259h.setVisibility(8);
        }
    }

    public void d() {
        if (this.f9274y != 3) {
            this.f9274y = 3;
            this.f9260i.getProgressBarView().setVisibility(0);
            this.f9257f.setVisibility(8);
            this.f9266o.setVisibility(8);
            this.f9265n.setVisibility(8);
            this.f9259h.setVisibility(8);
        }
    }

    public void e() {
        if (this.f9274y != 1) {
            this.f9274y = 1;
            this.f9260i.getImageView().setVisibility(0);
            this.f9260i.getProgressBarView().setVisibility(8);
            this.f9257f.setVisibility(8);
            this.f9266o.setVisibility(0);
            this.f9265n.setVisibility(8);
            this.f9259h.setVisibility(0);
        }
    }

    public void f() {
        int i10 = this.f9274y;
        if (i10 == 0 || i10 == 2) {
            return;
        }
        this.f9274y = 0;
        this.f9260i.getImageView().setVisibility(8);
        this.f9260i.getProgressBarView().setVisibility(8);
        this.f9257f.setVisibility(8);
        this.f9266o.setVisibility(8);
        if (this.f9274y != 2) {
            this.f9265n.setVisibility(8);
        }
    }

    public void g() {
        this.f9260i.getImageView().setVisibility(0);
    }

    public u getAdVideoView() {
        return this.f9264m;
    }

    public MediaAdView getMediaAdView() {
        return this.f9260i;
    }

    public void h() {
        if (this.f9274y != 4) {
            this.f9274y = 4;
            this.f9260i.getImageView().setVisibility(0);
            this.f9260i.getProgressBarView().setVisibility(8);
            if (this.f9275z) {
                this.f9257f.setVisibility(0);
                this.f9259h.setVisibility(0);
            }
            this.f9266o.setVisibility(8);
            this.f9265n.setVisibility(8);
            this.f9262k.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int measuredWidth = this.f9260i.getMeasuredWidth();
        int measuredHeight = this.f9260i.getMeasuredHeight();
        int i16 = (i14 - measuredWidth) >> 1;
        int i17 = (i15 - measuredHeight) >> 1;
        this.f9260i.layout(i16, i17, measuredWidth + i16, measuredHeight + i17);
        this.f9259h.layout(this.f9260i.getLeft(), this.f9260i.getTop(), this.f9260i.getRight(), this.f9260i.getBottom());
        int measuredWidth2 = this.f9266o.getMeasuredWidth();
        int i18 = i12 >> 1;
        int i19 = measuredWidth2 >> 1;
        int i20 = i13 >> 1;
        int measuredHeight2 = this.f9266o.getMeasuredHeight() >> 1;
        this.f9266o.layout(i18 - i19, i20 - measuredHeight2, i19 + i18, measuredHeight2 + i20);
        int measuredWidth3 = this.f9265n.getMeasuredWidth();
        int i21 = measuredWidth3 >> 1;
        int measuredHeight3 = this.f9265n.getMeasuredHeight() >> 1;
        this.f9265n.layout(i18 - i21, i20 - measuredHeight3, i21 + i18, measuredHeight3 + i20);
        int measuredWidth4 = this.f9257f.getMeasuredWidth();
        int i22 = measuredWidth4 >> 1;
        int measuredHeight4 = this.f9257f.getMeasuredHeight() >> 1;
        this.f9257f.layout(i18 - i22, i20 - measuredHeight4, i18 + i22, i20 + measuredHeight4);
        Button button = this.d;
        int i23 = this.f9272v;
        button.layout(i23, i23, button.getMeasuredWidth() + i23, this.d.getMeasuredHeight() + this.f9272v);
        if (i14 > i15) {
            int iMax = Math.max(this.f9255c.getMeasuredHeight(), Math.max(this.f9253a.getMeasuredHeight(), this.f9254b.getMeasuredHeight()));
            Button button2 = this.f9255c;
            int measuredWidth5 = (i14 - this.f9272v) - button2.getMeasuredWidth();
            int measuredHeight5 = ((i15 - this.f9272v) - this.f9255c.getMeasuredHeight()) - ((iMax - this.f9255c.getMeasuredHeight()) >> 1);
            int i24 = this.f9272v;
            button2.layout(measuredWidth5, measuredHeight5, i14 - i24, (i15 - i24) - ((iMax - this.f9255c.getMeasuredHeight()) >> 1));
            this.f9263l.layout(this.f9263l.getPadding() + (this.f9255c.getRight() - this.f9263l.getMeasuredWidth()), this.f9263l.getPadding() + (((this.f9260i.getBottom() - (this.f9272v << 1)) - this.f9263l.getMeasuredHeight()) - iMax), this.f9263l.getPadding() + this.f9255c.getRight(), this.f9263l.getPadding() + ((this.f9260i.getBottom() - (this.f9272v << 1)) - iMax));
            StarsRatingView starsRatingView = this.f9254b;
            int left = (this.f9255c.getLeft() - this.f9272v) - this.f9254b.getMeasuredWidth();
            int measuredHeight6 = ((i15 - this.f9272v) - this.f9254b.getMeasuredHeight()) - ((iMax - this.f9254b.getMeasuredHeight()) >> 1);
            int left2 = this.f9255c.getLeft();
            int i25 = this.f9272v;
            starsRatingView.layout(left, measuredHeight6, left2 - i25, (i15 - i25) - ((iMax - this.f9254b.getMeasuredHeight()) >> 1));
            TextView textView = this.f9261j;
            int left3 = (this.f9255c.getLeft() - this.f9272v) - this.f9261j.getMeasuredWidth();
            int measuredHeight7 = ((i15 - this.f9272v) - this.f9261j.getMeasuredHeight()) - ((iMax - this.f9261j.getMeasuredHeight()) >> 1);
            int left4 = this.f9255c.getLeft();
            int i26 = this.f9272v;
            textView.layout(left3, measuredHeight7, left4 - i26, (i15 - i26) - ((iMax - this.f9261j.getMeasuredHeight()) >> 1));
            int iMin = Math.min(this.f9254b.getLeft(), this.f9261j.getLeft());
            TextView textView2 = this.f9253a;
            int measuredWidth6 = (iMin - this.f9272v) - textView2.getMeasuredWidth();
            int measuredHeight8 = ((i15 - this.f9272v) - this.f9253a.getMeasuredHeight()) - ((iMax - this.f9253a.getMeasuredHeight()) >> 1);
            int i27 = this.f9272v;
            textView2.layout(measuredWidth6, measuredHeight8, iMin - i27, (i15 - i27) - ((iMax - this.f9253a.getMeasuredHeight()) >> 1));
            k9 k9Var = this.f9262k;
            int i28 = this.f9272v;
            k9Var.layout(i28, ((i15 - i28) - k9Var.getMeasuredHeight()) - ((iMax - this.f9262k.getMeasuredHeight()) >> 1), this.f9262k.getMeasuredWidth() + this.f9272v, (i15 - this.f9272v) - ((iMax - this.f9262k.getMeasuredHeight()) >> 1));
            return;
        }
        this.f9263l.layout(this.f9263l.getPadding() + ((this.f9260i.getRight() - this.f9272v) - this.f9263l.getMeasuredWidth()), this.f9263l.getPadding() + ((this.f9260i.getBottom() - this.f9272v) - this.f9263l.getMeasuredHeight()), this.f9263l.getPadding() + (this.f9260i.getRight() - this.f9272v), this.f9263l.getPadding() + (this.f9260i.getBottom() - this.f9272v));
        TextView textView3 = this.f9253a;
        int i29 = i14 >> 1;
        textView3.layout(i29 - (textView3.getMeasuredWidth() >> 1), this.f9260i.getBottom() + this.f9272v, (this.f9253a.getMeasuredWidth() >> 1) + i29, this.f9253a.getMeasuredHeight() + this.f9260i.getBottom() + this.f9272v);
        StarsRatingView starsRatingView2 = this.f9254b;
        starsRatingView2.layout(i29 - (starsRatingView2.getMeasuredWidth() >> 1), this.f9253a.getBottom() + this.f9272v, (this.f9254b.getMeasuredWidth() >> 1) + i29, this.f9254b.getMeasuredHeight() + this.f9253a.getBottom() + this.f9272v);
        TextView textView4 = this.f9261j;
        textView4.layout(i29 - (textView4.getMeasuredWidth() >> 1), this.f9253a.getBottom() + this.f9272v, (this.f9261j.getMeasuredWidth() >> 1) + i29, this.f9261j.getMeasuredHeight() + this.f9253a.getBottom() + this.f9272v);
        Button button3 = this.f9255c;
        button3.layout(i29 - (button3.getMeasuredWidth() >> 1), this.f9254b.getBottom() + this.f9272v, i29 + (this.f9255c.getMeasuredWidth() >> 1), this.f9255c.getMeasuredHeight() + this.f9254b.getBottom() + this.f9272v);
        this.f9262k.layout(this.f9272v, (this.f9260i.getBottom() - this.f9272v) - this.f9262k.getMeasuredHeight(), this.f9262k.getMeasuredWidth() + this.f9272v, this.f9260i.getBottom() - this.f9272v);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        this.f9263l.measure(View.MeasureSpec.makeMeasureSpec(this.f9273w, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9273w, 1073741824));
        this.f9262k.measure(View.MeasureSpec.makeMeasureSpec(this.f9273w, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9273w, 1073741824));
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.f9260i.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i12 = this.f9272v << 1;
        int i13 = size - i12;
        int i14 = size2 - i12;
        this.d.measure(View.MeasureSpec.makeMeasureSpec(i13 / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9265n.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9266o.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9257f.measure(View.MeasureSpec.makeMeasureSpec(i13 - (this.f9272v * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9254b.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9259h.measure(View.MeasureSpec.makeMeasureSpec(this.f9260i.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9260i.getMeasuredHeight(), 1073741824));
        this.f9255c.measure(View.MeasureSpec.makeMeasureSpec(i13 - (this.f9272v * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9253a.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        this.f9261j.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth = this.f9255c.getMeasuredWidth();
            int measuredWidth2 = this.f9253a.getMeasuredWidth();
            if ((this.f9272v * 3) + this.f9262k.getMeasuredWidth() + measuredWidth2 + Math.max(this.f9254b.getMeasuredWidth(), this.f9261j.getMeasuredWidth()) + measuredWidth > i13) {
                int measuredWidth3 = (i13 - this.f9262k.getMeasuredWidth()) - (this.f9272v * 3);
                int i15 = measuredWidth3 / 3;
                this.f9255c.measure(View.MeasureSpec.makeMeasureSpec(i15, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
                this.f9254b.measure(View.MeasureSpec.makeMeasureSpec(i15, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
                this.f9261j.measure(View.MeasureSpec.makeMeasureSpec(i15, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
                this.f9253a.measure(View.MeasureSpec.makeMeasureSpec(((measuredWidth3 - this.f9255c.getMeasuredWidth()) - this.f9261j.getMeasuredWidth()) - this.f9254b.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setVideoDialogViewListener(e eVar) {
        this.x = eVar;
    }
}
