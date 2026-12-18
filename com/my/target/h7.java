package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class h7 extends RelativeLayout implements d4 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f9202u = d9.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k8 f9204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h9 f9205c;
    public final k7 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x6 f9206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c2 f9207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j9 f9208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d9 f9209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c2 f9210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f9211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bitmap f9212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bitmap f9213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f9216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f9217p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9218q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public e4.a f9219r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f9220s;
    public t3.a t;

    public final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e4.a aVar;
            if (!view.isEnabled() || (aVar = h7.this.f9219r) == null) {
                return;
            }
            aVar.e();
        }
    }

    public h7(Context context, i7 i7Var) {
        super(context);
        boolean z10 = (getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
        d9 d9VarE = d9.e(context);
        this.f9209h = d9VarE;
        k8 k8Var = new k8(context);
        this.f9204b = k8Var;
        h9 h9VarB = i7Var.b(d9VarE, z10);
        this.f9205c = h9VarB;
        k7 k7VarA = i7Var.a(d9VarE, z10);
        this.d = k7VarA;
        int i10 = f9202u;
        k7VarA.setId(i10);
        c2 c2Var = new c2(context);
        this.f9207f = c2Var;
        j9 j9Var = new j9(context);
        this.f9208g = j9Var;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, i10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14, -1);
        x6 x6Var = new x6(context, d9VarE);
        this.f9206e = x6Var;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12, -1);
        x6Var.setLayoutParams(layoutParams3);
        c2 c2Var2 = new c2(context);
        this.f9210i = c2Var2;
        this.f9212k = l3.f(context);
        this.f9213l = l3.e(context);
        this.f9203a = new a();
        this.f9214m = d9VarE.b(64);
        this.f9215n = d9VarE.b(20);
        i iVar = new i(context);
        this.f9211j = iVar;
        int iB = d9VarE.b(28);
        this.f9218q = iB;
        iVar.setFixedHeight(iB);
        d9.b(k8Var, "icon_image");
        d9.b(c2Var2, "sound_button");
        d9.b(h9VarB, "vertical_view");
        d9.b(k7VarA, "media_view");
        d9.b(x6Var, "panel_view");
        d9.b(c2Var, "close_button");
        d9.b(j9Var, "progress_wheel");
        addView(x6Var, 0);
        addView(k8Var, 0);
        addView(h9VarB, 0, layoutParams);
        addView(k7VarA, 0, layoutParams2);
        addView(c2Var2);
        addView(iVar);
        addView(c2Var);
        addView(j9Var);
        this.f9216o = d9VarE.b(28);
        this.f9217p = d9VarE.b(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        e4.a aVar = this.f9219r;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        t3.a aVar = this.t;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.f9206e.b(this.f9210i);
    }

    @Override // com.my.target.d4
    public void a() {
        this.f9206e.a(this.f9210i);
        this.d.g();
    }

    @Override // com.my.target.d4
    public void a(int i10) {
        this.d.a(i10);
    }

    public final void a(c cVar) {
        this.f9211j.setImageBitmap(cVar.c().getBitmap());
        this.f9211j.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 16));
    }

    @Override // com.my.target.d4
    public void a(j3 j3Var) {
        this.f9210i.setVisibility(8);
        this.f9207f.setVisibility(0);
        a(false);
        this.d.b(j3Var);
    }

    @Override // com.my.target.d4
    public void a(boolean z10) {
        this.f9208g.setVisibility(8);
        this.f9206e.e(this.f9210i);
        this.d.b(z10);
    }

    @Override // com.my.target.d4
    public void b() {
        this.f9206e.e(this.f9210i);
        this.d.f();
    }

    @Override // com.my.target.d4
    public final void b(boolean z10) {
        c2 c2Var;
        String str;
        if (z10) {
            this.f9210i.a(this.f9213l, false);
            c2Var = this.f9210i;
            str = "sound_off";
        } else {
            this.f9210i.a(this.f9212k, false);
            c2Var = this.f9210i;
            str = "sound_on";
        }
        c2Var.setContentDescription(str);
    }

    public final boolean b(j3 j3Var) {
        l4 image;
        int height;
        int width;
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner == null ? (image = j3Var.getImage()) == null : (image = (VideoData) videoBanner.getMediaData()) == null) {
            width = 0;
            height = 0;
        } else {
            height = image.getHeight();
            width = image.getWidth();
        }
        if (height <= 0 || width <= 0) {
            return false;
        }
        return height > width || ((float) width) / ((float) height) < 1.4f;
    }

    @Override // com.my.target.d4
    public void c() {
        this.d.i();
    }

    @Override // com.my.target.d4
    public void c(boolean z10) {
        this.f9206e.a(this.f9210i);
        this.d.a(z10);
    }

    @Override // com.my.target.e4
    public void d() {
        this.f9207f.setVisibility(0);
    }

    @Override // com.my.target.d4
    public void destroy() {
        this.d.a();
    }

    @Override // com.my.target.d4
    public void e() {
    }

    @Override // com.my.target.d4
    public boolean f() {
        return this.d.e();
    }

    @Override // com.my.target.e4
    public View getCloseButton() {
        return this.f9207f;
    }

    @Override // com.my.target.d4
    public k7 getPromoMediaView() {
        return this.d;
    }

    @Override // com.my.target.e4
    public View getView() {
        return this;
    }

    @Override // com.my.target.d4
    public boolean i() {
        return this.d.d();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c2 c2Var = this.f9207f;
        c2Var.layout(i12 - c2Var.getMeasuredWidth(), 0, i12, this.f9207f.getMeasuredHeight());
        j9 j9Var = this.f9208g;
        int i14 = this.f9217p;
        j9Var.layout(i14, i14, j9Var.getMeasuredWidth() + this.f9217p, this.f9208g.getMeasuredHeight() + this.f9217p);
        d9.a(this.f9211j, this.f9207f.getLeft() - this.f9211j.getMeasuredWidth(), this.f9207f.getTop(), this.f9207f.getLeft(), this.f9207f.getBottom());
        if (i13 <= i12) {
            setBackgroundColor(-16777216);
            int measuredWidth = (i12 - this.d.getMeasuredWidth()) / 2;
            int measuredHeight = (i13 - this.d.getMeasuredHeight()) / 2;
            k7 k7Var = this.d;
            k7Var.layout(measuredWidth, measuredHeight, k7Var.getMeasuredWidth() + measuredWidth, this.d.getMeasuredHeight() + measuredHeight);
            this.f9204b.layout(0, 0, 0, 0);
            this.f9205c.layout(0, 0, 0, 0);
            x6 x6Var = this.f9206e;
            x6Var.layout(0, i13 - x6Var.getMeasuredHeight(), i12, i13);
            c2 c2Var2 = this.f9210i;
            c2Var2.layout(i12 - c2Var2.getMeasuredWidth(), this.f9206e.getTop() - this.f9210i.getMeasuredHeight(), i12, this.f9206e.getTop());
            if (this.d.e()) {
                this.f9206e.b(this.f9210i);
                return;
            }
            return;
        }
        if (this.f9210i.getTranslationY() > 0.0f) {
            this.f9210i.setTranslationY(0.0f);
        }
        setBackgroundColor(-1);
        int measuredWidth2 = (i12 - this.d.getMeasuredWidth()) / 2;
        k7 k7Var2 = this.d;
        k7Var2.layout(measuredWidth2, 0, k7Var2.getMeasuredWidth() + measuredWidth2, this.d.getMeasuredHeight());
        this.f9205c.layout(0, this.d.getBottom(), i12, i13);
        int bottom = this.f9215n;
        if (this.d.getMeasuredHeight() != 0) {
            bottom = this.d.getBottom() - (this.f9204b.getMeasuredHeight() / 2);
        }
        k8 k8Var = this.f9204b;
        int i15 = this.f9215n;
        k8Var.layout(i15, bottom, k8Var.getMeasuredWidth() + i15, this.f9204b.getMeasuredHeight() + bottom);
        this.f9206e.layout(0, 0, 0, 0);
        c2 c2Var3 = this.f9210i;
        c2Var3.layout(i12 - c2Var3.getMeasuredWidth(), this.d.getBottom() - this.f9210i.getMeasuredHeight(), i12, this.d.getBottom());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        this.f9210i.measure(i10, i11);
        this.f9207f.measure(i10, i11);
        this.f9208g.measure(View.MeasureSpec.makeMeasureSpec(this.f9216o, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f9216o, 1073741824));
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        i iVar = this.f9211j;
        int i12 = this.f9218q;
        d9.a(iVar, i12, i12, 1073741824);
        if (size2 > size) {
            this.d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f9205c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - this.d.getMeasuredHeight(), Integer.MIN_VALUE));
            this.f9204b.measure(View.MeasureSpec.makeMeasureSpec(this.f9214m, Integer.MIN_VALUE), iMakeMeasureSpec2);
            this.f9206e.setVisibility(8);
        } else {
            this.f9206e.setVisibility(0);
            this.d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f9206e.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), iMakeMeasureSpec2);
        }
        setMeasuredDimension(i10, i11);
    }

    @Override // com.my.target.e4
    public void setBanner(j3 j3Var) {
        int width;
        int height;
        c2 c2Var;
        String str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f9216o, this.f9209h.b(28));
        layoutParams.addRule(9);
        layoutParams.topMargin = this.f9209h.b(10);
        layoutParams.leftMargin = this.f9209h.b(10);
        this.f9208g.setLayoutParams(layoutParams);
        this.f9208g.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.f9207f.setVisibility(8);
        this.f9207f.setLayoutParams(layoutParams2);
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner == null) {
            this.f9210i.setVisibility(8);
        }
        Point pointB = d9.b(getContext());
        boolean z10 = pointB.x + pointB.y < 1280 || b(j3Var);
        this.f9206e.a();
        this.f9206e.setBanner(j3Var);
        this.f9205c.a(pointB.x, pointB.y, z10);
        this.f9205c.setBanner(j3Var);
        this.d.c();
        this.d.b(j3Var, 0);
        ImageData closeIcon = j3Var.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapA = c0.a(this.f9218q);
            if (bitmapA != null) {
                this.f9207f.a(bitmapA, false);
            }
        } else {
            this.f9207f.a(closeIcon.getData(), true);
        }
        ImageData icon = j3Var.getIcon();
        if (icon != null) {
            width = icon.getWidth();
            height = icon.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = this.f9209h.b(4);
        if (width != 0 && height != 0) {
            int iB = (int) (this.f9209h.b(64) * (height / width));
            layoutParams3.width = this.f9214m;
            layoutParams3.height = iB;
            if (!z10) {
                layoutParams3.bottomMargin = (-iB) / 2;
            }
        }
        layoutParams3.addRule(8, f9202u);
        layoutParams3.setMarginStart(this.f9209h.b(20));
        this.f9204b.setLayoutParams(layoutParams3);
        if (icon != null) {
            this.f9204b.setImageBitmap(icon.getData());
        }
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            c(true);
            post(new a.d(this, 17));
        }
        if (videoBanner != null) {
            this.f9220s = videoBanner.getDuration();
            if (videoBanner.isAutoMute()) {
                this.f9210i.a(this.f9213l, false);
                c2Var = this.f9210i;
                str = "sound_off";
            } else {
                this.f9210i.a(this.f9212k, false);
                c2Var = this.f9210i;
                str = "sound_on";
            }
            c2Var.setContentDescription(str);
        }
        this.f9210i.setOnClickListener(new a.e(this, 21));
        c adChoices = j3Var.getAdChoices();
        if (adChoices != null) {
            a(adChoices);
        } else {
            this.f9211j.setVisibility(8);
        }
    }

    @Override // com.my.target.e4
    public void setClickArea(t0 t0Var) {
        c9.a("PromoDefaultStyleView: Apply click area " + t0Var.a() + " to view");
        this.f9204b.setOnClickListener((t0Var.f9852c || t0Var.f9861m) ? this.f9203a : null);
        this.d.getImageView().setOnClickListener((t0Var.f9861m || t0Var.d) ? this.f9203a : null);
        if (t0Var.f9861m || t0Var.f9862n) {
            this.d.getClickableLayout().setOnClickListener(this.f9203a);
        } else {
            this.d.b();
        }
        this.f9205c.a(t0Var, this.f9203a);
        this.f9206e.a(t0Var, this.f9203a);
    }

    @Override // com.my.target.e4
    public void setInterstitialPromoViewListener(e4.a aVar) {
        this.f9219r = aVar;
    }

    @Override // com.my.target.d4
    public void setMediaListener(t3.a aVar) {
        this.t = aVar;
        this.d.setInterstitialPromoViewListener(aVar);
        this.d.h();
    }

    @Override // com.my.target.d4
    public void setTimeChanged(float f10) {
        this.f9208g.setVisibility(0);
        float f11 = this.f9220s;
        if (f11 > 0.0f) {
            this.f9208g.setProgress(f10 / f11);
        }
        this.f9208g.setDigit((int) ((this.f9220s - f10) + 1.0f));
    }
}
