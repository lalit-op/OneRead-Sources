package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class k7 extends ViewGroup implements u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k8 f9349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d9 f9350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f9351c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f9352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f9353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProgressBar f9354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f9357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public VideoData f9358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f9359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f9363p;

    public interface a extends AudioManager.OnAudioFocusChangeListener, t.a {
        void b();

        void c();

        void l();

        void n();
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k7 k7Var = k7.this;
            if (k7Var.f9363p == null) {
                return;
            }
            if (!k7Var.e() && !k7.this.d()) {
                k7.this.f9363p.l();
            } else if (k7.this.d()) {
                k7.this.f9363p.n();
            } else {
                k7.this.f9363p.c();
            }
        }
    }

    public k7(Context context, d9 d9Var, boolean z10, boolean z11) {
        super(context);
        this.f9362o = true;
        this.f9350b = d9Var;
        this.f9355h = z10;
        this.f9356i = z11;
        this.f9349a = new k8(context);
        this.f9351c = new c2(context);
        this.f9354g = new ProgressBar(context, null, android.R.attr.progressBarStyleLarge);
        this.f9353f = new FrameLayout(context);
        u uVar = new u(context);
        this.f9352e = uVar;
        uVar.setAdVideoViewListener(this);
        this.d = new b();
    }

    public void a() {
        t tVar = this.f9357j;
        if (tVar != null) {
            tVar.destroy();
        }
        this.f9357j = null;
    }

    public void a(int i10) {
        t tVar = this.f9357j;
        if (tVar != null) {
            if (i10 == 0) {
                tVar.r();
            } else if (i10 != 1) {
                tVar.m();
            } else {
                tVar.o();
            }
        }
    }

    public final void a(j3 j3Var) {
        this.f9353f.setVisibility(8);
        this.f9351c.setVisibility(8);
        this.f9354g.setVisibility(8);
        this.f9352e.setVisibility(8);
        this.f9349a.setVisibility(0);
        ImageData image = j3Var.getImage();
        if (image == null || image.getData() == null) {
            return;
        }
        this.f9361n = image.getWidth();
        int height = image.getHeight();
        this.f9360m = height;
        if (this.f9361n == 0 || height == 0) {
            this.f9361n = image.getData().getWidth();
            this.f9360m = image.getData().getHeight();
        }
        this.f9349a.setImageBitmap(image.getData());
        this.f9349a.setClickable(false);
    }

    public final void a(j3 j3Var, int i10) {
        d9 d9Var;
        int i11;
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        this.f9358k = videoData;
        if (videoData == null) {
            return;
        }
        t tVarA = n4.a(this.f9356i, getContext());
        this.f9357j = tVarA;
        tVarA.a(this.f9363p);
        if (videoBanner.isAutoMute()) {
            this.f9357j.setVolume(0.0f);
        }
        this.f9361n = this.f9358k.getWidth();
        this.f9360m = this.f9358k.getHeight();
        ImageData preview = videoBanner.getPreview();
        if (preview != null) {
            this.f9359l = preview.getData();
            if (this.f9361n <= 0 || this.f9360m <= 0) {
                this.f9361n = preview.getWidth();
                this.f9360m = preview.getHeight();
            }
            this.f9349a.setImageBitmap(this.f9359l);
        } else {
            ImageData image = j3Var.getImage();
            if (image != null) {
                if (this.f9361n <= 0 || this.f9360m <= 0) {
                    this.f9361n = image.getWidth();
                    this.f9360m = image.getHeight();
                }
                Bitmap data = image.getData();
                this.f9359l = data;
                this.f9349a.setImageBitmap(data);
            }
        }
        if (i10 != 1) {
            if (this.f9355h) {
                d9Var = this.f9350b;
                i11 = ShapeTypes.FLOW_CHART_PREPARATION;
            } else {
                d9Var = this.f9350b;
                i11 = 96;
            }
            this.f9351c.a(l3.a(d9Var.b(i11)), false);
        }
    }

    public void a(boolean z10) {
        t tVar;
        t tVar2;
        this.f9351c.setVisibility(8);
        this.f9354g.setVisibility(0);
        if (this.f9358k == null || (tVar = this.f9357j) == null) {
            return;
        }
        tVar.a(this.f9363p);
        this.f9357j.a(this.f9352e);
        this.f9352e.a(this.f9358k.getWidth(), this.f9358k.getHeight());
        String data = this.f9358k.getData();
        if (!z10 || data == null) {
            tVar2 = this.f9357j;
            data = this.f9358k.getUrl();
        } else {
            tVar2 = this.f9357j;
        }
        tVar2.a(Uri.parse(data), this.f9352e.getContext());
    }

    public void b() {
        getClickableLayout().setOnClickListener(this.d);
    }

    public void b(j3 j3Var) {
        a();
        a(j3Var);
    }

    public void b(j3 j3Var, int i10) {
        if (j3Var.getVideoBanner() != null) {
            a(j3Var, i10);
        } else {
            a(j3Var);
        }
    }

    public void b(boolean z10) {
        t tVar = this.f9357j;
        if (tVar != null) {
            tVar.e();
        }
        this.f9354g.setVisibility(8);
        this.f9349a.setVisibility(0);
        this.f9349a.setImageBitmap(this.f9359l);
        this.f9362o = z10;
        if (z10) {
            this.f9351c.setVisibility(0);
            return;
        }
        this.f9349a.setOnClickListener(null);
        this.f9351c.setOnClickListener(null);
        setOnClickListener(null);
    }

    public void c() {
        d9.b(this.f9351c, "play_button");
        d9.b(this.f9349a, "media_image");
        d9.b(this.f9352e, "video_texture");
        d9.b(this.f9353f, "clickable_layout");
        this.f9349a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f9349a.setAdjustViewBounds(true);
        addView(this.f9352e);
        this.f9354g.setVisibility(8);
        addView(this.f9349a);
        addView(this.f9354g);
        addView(this.f9353f);
        addView(this.f9351c);
    }

    public boolean d() {
        t tVar = this.f9357j;
        return tVar != null && tVar.i();
    }

    public boolean e() {
        t tVar = this.f9357j;
        return tVar != null && tVar.f();
    }

    public void f() {
        t tVar = this.f9357j;
        if (tVar == null) {
            return;
        }
        tVar.b();
        this.f9349a.setVisibility(0);
        Bitmap screenShot = this.f9352e.getScreenShot();
        if (screenShot != null && this.f9357j.j()) {
            this.f9349a.setImageBitmap(screenShot);
        }
        if (this.f9362o) {
            this.f9351c.setVisibility(0);
        }
    }

    public void g() {
        this.f9351c.setVisibility(8);
        t tVar = this.f9357j;
        if (tVar == null || this.f9358k == null) {
            return;
        }
        tVar.a();
        this.f9349a.setVisibility(8);
    }

    public FrameLayout getClickableLayout() {
        return this.f9353f;
    }

    public k8 getImageView() {
        return this.f9349a;
    }

    public t getVideoPlayer() {
        return this.f9357j;
    }

    public void h() {
        this.f9351c.setOnClickListener(this.d);
    }

    public void i() {
        this.f9349a.setVisibility(8);
        this.f9354g.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((i12 - i10) - measuredWidth) / 2;
                int i16 = ((i13 - i11) - measuredHeight) / 2;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i13 = this.f9360m;
        if (i13 == 0 || (i12 = this.f9361n) == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            return;
        }
        if (mode2 == 0 && size2 == 0) {
            size2 = i13;
            size = i12;
            mode = Integer.MIN_VALUE;
            mode2 = Integer.MIN_VALUE;
        }
        if (size2 == 0 || mode2 == 0) {
            size2 = (int) ((size / i12) * i13);
        }
        if (size == 0 || mode == 0) {
            size = (int) ((size2 / i13) * i12);
        }
        float f10 = i12 / i13;
        float f11 = size / f10;
        float f12 = size2;
        if (f11 > f12) {
            size = (int) (f10 * f12);
        } else {
            size2 = (int) f11;
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                int i15 = (childAt == this.f9349a || childAt == this.f9353f || childAt == this.f9352e) ? 1073741824 : Integer.MIN_VALUE;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, i15), View.MeasureSpec.makeMeasureSpec(size2, i15));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.u.a
    public void p() {
        a aVar;
        if (!(this.f9357j instanceof h1)) {
            a aVar2 = this.f9363p;
            if (aVar2 != null) {
                aVar2.a("Playback within no hardware accelerated view is available only with ExoPlayer");
                return;
            }
            return;
        }
        this.f9352e.setViewMode(1);
        VideoData videoData = this.f9358k;
        if (videoData != null) {
            this.f9352e.a(videoData.getWidth(), this.f9358k.getHeight());
        }
        this.f9357j.a(this.f9352e);
        if (!this.f9357j.f() || (aVar = this.f9363p) == null) {
            return;
        }
        aVar.b();
    }

    public void setInterstitialPromoViewListener(a aVar) {
        this.f9363p = aVar;
        t tVar = this.f9357j;
        if (tVar != null) {
            tVar.a(aVar);
        }
    }
}
