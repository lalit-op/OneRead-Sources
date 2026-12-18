package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d6 implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o6 f8987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n5 f8988c;
    public final n9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f8989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n9.a f8990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q5 f8991g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8994j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c6 f8997m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Parcelable f8998n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p6 f8999o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f9000p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8992h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8995k = true;

    public class a extends n9.a {
        public a() {
        }

        @Override // com.my.target.n9.a
        public void a() {
            d6.this.c();
        }

        @Override // com.my.target.n9.a
        public void a(boolean z10) {
            d6.this.d(z10);
        }
    }

    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r5 f9002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f9003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s5 f9004c;

        public b(r5 r5Var, c cVar) {
            this.f9002a = r5Var;
            this.f9003b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s5 s5VarA = s5.a(this.f9002a);
            this.f9004c = s5VarA;
            s5VarA.a(this.f9003b);
            this.f9004c.a(view.getContext());
        }
    }

    public interface c extends c6.b, g7.a, View.OnClickListener, s5.a, d2.a {
        void a(Context context);

        void a(View view);

        void b();

        void f();
    }

    public d6(n5 n5Var, c cVar, o6 o6Var, MenuFactory menuFactory) {
        this.f8989e = cVar;
        this.f8988c = n5Var;
        this.f8986a = n5Var.getNativeAdCards().size() > 0;
        this.f8987b = o6Var;
        this.f8991g = q5.b(n5Var.getAdChoices(), menuFactory, cVar);
        k4<VideoData> videoBanner = n5Var.getVideoBanner();
        this.f8993i = (videoBanner == null || videoBanner.getMediaData() == null) ? false : true;
        this.d = n9.a(n5Var.getViewability(), n5Var.getStatHolder(), videoBanner == null);
        this.f8990f = new a();
    }

    public static d6 a(n5 n5Var, c cVar, o6 o6Var, MenuFactory menuFactory) {
        return new d6(n5Var, cVar, o6Var, menuFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f8997m.b(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z10) {
        if (z10) {
            this.f8989e.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z10) {
        if (z10) {
            this.f8989e.b();
        }
    }

    public final com.my.target.a a(MediaAdView mediaAdView) {
        int childCount = mediaAdView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = mediaAdView.getChildAt(i10);
            if (childAt instanceof com.my.target.a) {
                return (com.my.target.a) childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        MediaAdView mediaAdViewE;
        this.f8993i = false;
        this.f8992h = 0;
        c6 c6Var = this.f8997m;
        if (c6Var != null) {
            c6Var.y();
        }
        p6 p6Var = this.f8999o;
        if (p6Var == null || (mediaAdViewE = p6Var.e()) == null) {
            return;
        }
        mediaAdViewE.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        d7 d7VarB = b(mediaAdViewE);
        if (d7VarB != 0) {
            this.f8998n = d7VarB.getState();
            d7VarB.dispose();
            ((View) d7VarB).setVisibility(8);
        }
        a(mediaAdViewE, this.f8988c.getImage());
        mediaAdViewE.getImageView().setVisibility(0);
        mediaAdViewE.getProgressBarView().setVisibility(8);
        mediaAdViewE.getPlayButtonView().setVisibility(8);
        if (this.f8995k) {
            mediaAdViewE.setOnClickListener(this.f8989e);
        }
    }

    @Override // com.my.target.d.a
    public void a(Context context) {
        this.f8989e.a(context);
    }

    public void a(View view, List<View> list, int i10, MediaAdView mediaAdView) {
        if (!(view instanceof ViewGroup)) {
            c9.b("NativeAdViewController: Unable to register view for displaying NativeAd " + view + ", should be instance of ViewGroup");
            return;
        }
        if (this.f8996l) {
            c9.b("NativeAdViewController: Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) view;
        p6 p6VarA = p6.a(viewGroup, list, mediaAdView, this.f8989e);
        this.f8999o = p6VarA;
        g7 g7VarF = p6VarA.f();
        this.f8995k = this.f8999o.h();
        r5 content = this.f8988c.getContent();
        if (content != null) {
            this.f9000p = new b(content, this.f8989e);
        }
        IconAdView iconAdViewD = this.f8999o.d();
        if (iconAdViewD == null) {
            c9.b("NativeAdViewController: IconAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            d8.c();
        }
        MediaAdView mediaAdViewE = this.f8999o.e();
        if (mediaAdViewE == null) {
            c9.b("NativeAdViewController: MediaAdView component not found in ad view " + viewGroup.getClass().getName() + ". It will be required in future versions of sdk.");
        } else {
            d8.d();
        }
        this.d.a(this.f8990f);
        this.f8991g.a(viewGroup, this.f8999o.b(), this, i10);
        if (this.f8986a && g7VarF != null) {
            a(g7VarF);
        } else if (mediaAdViewE != null) {
            d(mediaAdViewE);
        }
        if (iconAdViewD != null) {
            a(iconAdViewD);
        }
        d8.b(viewGroup.getContext());
        this.d.b(viewGroup);
    }

    public final void a(g7 g7Var) {
        this.f8992h = 2;
        g7Var.setPromoCardSliderListener(this.f8989e);
        Parcelable parcelable = this.f8998n;
        if (parcelable != null) {
            g7Var.restoreState(parcelable);
        }
    }

    public final void a(IconAdView iconAdView) {
        ImageView imageView = iconAdView.getImageView();
        if (imageView instanceof k8) {
            k8 k8Var = (k8) imageView;
            ImageData icon = this.f8988c.getIcon();
            if (icon == null) {
                imageView.setImageBitmap(null);
                k8Var.setPlaceholderDimensions(0, 0);
                return;
            }
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (width <= 0 || height <= 0) {
                width = 100;
                height = 100;
            }
            k8Var.setPlaceholderDimensions(width, height);
            Bitmap bitmap = icon.getBitmap();
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                d2.a(icon, imageView, new q8.m(this, 6));
            }
        }
    }

    public final void a(MediaAdView mediaAdView, c6 c6Var) {
        c6Var.a((View.OnClickListener) this.f8989e);
        p6 p6Var = this.f8999o;
        if (p6Var == null) {
            return;
        }
        c6Var.a(mediaAdView, p6Var.c());
    }

    public final void a(MediaAdView mediaAdView, ImageData imageData) {
        if (imageData == null) {
            mediaAdView.setPlaceHolderDimension(0, 0);
            return;
        }
        int width = imageData.getWidth();
        int height = imageData.getHeight();
        if (!this.f8994j && width > 0 && height > 0) {
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(16, 9);
            this.f8994j = true;
        }
    }

    public final void a(MediaAdView mediaAdView, boolean z10, c6.b bVar) {
        VideoData videoData;
        this.f8992h = 1;
        k4<VideoData> videoBanner = this.f8988c.getVideoBanner();
        if (videoBanner != null) {
            mediaAdView.setPlaceHolderDimension(videoBanner.getWidth(), videoBanner.getHeight());
            videoData = (VideoData) videoBanner.getMediaData();
        } else {
            videoData = null;
        }
        if (videoData == null) {
            return;
        }
        if (this.f8997m == null) {
            this.f8997m = new c6(this.f8988c, videoBanner, videoData, this.f8987b);
        }
        View.OnClickListener fVar = this.f9000p;
        if (fVar == null) {
            fVar = new alldocumentreader.office.viewer.filereader.main.f(this, 19);
        }
        mediaAdView.setOnClickListener(fVar);
        this.f8997m.a(bVar);
        this.f8997m.c(z10);
        this.f8997m.a(z10);
        a(mediaAdView, this.f8997m);
    }

    public void a(boolean z10) {
        c6 c6Var = this.f8997m;
        if (c6Var == null) {
            return;
        }
        if (z10) {
            c6Var.v();
        } else {
            c6Var.u();
        }
    }

    public final d7 b(MediaAdView mediaAdView) {
        if (!this.f8986a) {
            return null;
        }
        for (int i10 = 0; i10 < mediaAdView.getChildCount(); i10++) {
            KeyEvent.Callback childAt = mediaAdView.getChildAt(i10);
            if (childAt instanceof g7) {
                return (d7) childAt;
            }
        }
        return null;
    }

    public void b(Context context) {
        y8.a(this.f8988c.getStatHolder().b("closedByUser"), context);
        this.d.h();
        this.d.a((n9.a) null);
        a(false);
        this.f8996l = true;
        p6 p6Var = this.f8999o;
        ViewGroup viewGroupG = p6Var != null ? p6Var.g() : null;
        if (viewGroupG != null) {
            viewGroupG.setVisibility(4);
        }
    }

    public final void b(IconAdView iconAdView) {
        iconAdView.setOnClickListener(null);
        ImageView imageView = iconAdView.getImageView();
        imageView.setImageBitmap(null);
        if (imageView instanceof k8) {
            ((k8) imageView).setPlaceholderDimensions(0, 0);
        }
        ImageData icon = this.f8988c.getIcon();
        if (icon != null) {
            d2.a(icon, imageView);
        }
    }

    public final void b(MediaAdView mediaAdView, ImageData imageData) {
        k8 k8Var = (k8) mediaAdView.getImageView();
        if (imageData == null) {
            k8Var.setImageBitmap(null);
            return;
        }
        Bitmap bitmap = imageData.getBitmap();
        if (bitmap != null) {
            k8Var.setImageBitmap(bitmap);
        } else {
            k8Var.setImageBitmap(null);
            d2.a(imageData, k8Var, new s6.b(this, 16));
        }
    }

    public int[] b() {
        g7 g7VarB;
        p6 p6Var = this.f8999o;
        if (p6Var == null) {
            return null;
        }
        int i10 = this.f8992h;
        if (i10 == 2) {
            g7VarB = p6Var.f();
        } else if (i10 == 3) {
            MediaAdView mediaAdViewE = p6Var.e();
            if (mediaAdViewE == null) {
                return null;
            }
            g7VarB = b(mediaAdViewE);
        } else {
            g7VarB = null;
        }
        if (g7VarB == null) {
            return null;
        }
        return g7VarB.getVisibleCardNumbers();
    }

    public final com.my.target.a c(MediaAdView mediaAdView) {
        com.my.target.a aVarA = a(mediaAdView);
        if (aVarA == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            com.my.target.a aVar = new com.my.target.a(mediaAdView.getContext());
            mediaAdView.addView(aVar, layoutParams);
            aVarA = aVar;
        }
        aVarA.a(this.f8988c.getCtcText(), this.f8988c.getCtcIcon());
        aVarA.setOnClickListener(this.f9000p);
        return aVarA;
    }

    public void c() {
        p6 p6Var = this.f8999o;
        ViewGroup viewGroupG = p6Var != null ? p6Var.g() : null;
        if (viewGroupG != null) {
            this.f8989e.a(viewGroupG);
        }
    }

    public void c(Context context) {
        this.f8991g.a(context);
    }

    public final void c(MediaAdView mediaAdView, ImageData imageData) {
        a(mediaAdView, imageData);
        if (this.f8992h == 2) {
            return;
        }
        this.f8992h = 3;
        Context context = mediaAdView.getContext();
        d7 d7VarB = b(mediaAdView);
        if (d7VarB == null) {
            d7VarB = new c7(context);
            mediaAdView.addView(d7VarB.getView(), new ViewGroup.LayoutParams(-1, -1));
        }
        Parcelable parcelable = this.f8998n;
        if (parcelable != null) {
            d7VarB.restoreState(parcelable);
        }
        d7VarB.getView().setClickable(this.f8995k);
        d7VarB.setupCards(this.f8988c.getNativeAdCards());
        d7VarB.setPromoCardSliderListener(this.f8989e);
        d7VarB.setVisibility(0);
        mediaAdView.setBackgroundColor(0);
    }

    public final void d(MediaAdView mediaAdView) {
        ImageData image = this.f8988c.getImage();
        if (this.f8986a) {
            c(mediaAdView, image);
            return;
        }
        b(mediaAdView, image);
        com.my.target.a aVarC = this.f9000p != null ? c(mediaAdView) : null;
        if (this.f8993i) {
            a(mediaAdView, aVarC != null, this.f8989e);
        } else {
            d(mediaAdView, image);
        }
    }

    public final void d(MediaAdView mediaAdView, ImageData imageData) {
        a(mediaAdView, imageData);
        this.f8992h = 0;
        mediaAdView.getImageView().setVisibility(0);
        mediaAdView.getPlayButtonView().setVisibility(8);
        mediaAdView.getProgressBarView().setVisibility(8);
        if (this.f8995k) {
            View.OnClickListener onClickListener = this.f9000p;
            if (onClickListener == null) {
                onClickListener = this.f8989e;
            }
            mediaAdView.setOnClickListener(onClickListener);
        }
    }

    public void d(boolean z10) {
        p6 p6Var = this.f8999o;
        if (p6Var == null || p6Var.g() == null) {
            g();
        } else if (this.f8992h == 1) {
            a(z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(MediaAdView mediaAdView) {
        ImageData image = this.f8988c.getImage();
        k8 k8Var = (k8) mediaAdView.getImageView();
        if (image != null) {
            d2.a(image, k8Var);
        }
        k8Var.setImageData(null);
        mediaAdView.getProgressBarView().setVisibility(8);
        mediaAdView.getPlayButtonView().setVisibility(8);
        mediaAdView.setPlaceHolderDimension(0, 0);
        mediaAdView.setOnClickListener(null);
        mediaAdView.setBackgroundColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        d7 d7VarB = b(mediaAdView);
        if (d7VarB != 0) {
            this.f8998n = d7VarB.getState();
            d7VarB.dispose();
            ((View) d7VarB).setVisibility(8);
        }
        com.my.target.a aVarA = a(mediaAdView);
        if (aVarA != null) {
            mediaAdView.removeView(aVarA);
        }
    }

    public final void f() {
        c6 c6Var = this.f8997m;
        if (c6Var == null) {
            return;
        }
        c6Var.y();
    }

    public void g() {
        this.d.h();
        this.d.a((n9.a) null);
        f();
        p6 p6Var = this.f8999o;
        if (p6Var == null) {
            return;
        }
        IconAdView iconAdViewD = p6Var.d();
        if (iconAdViewD != null) {
            b(iconAdViewD);
        }
        MediaAdView mediaAdViewE = this.f8999o.e();
        if (mediaAdViewE != null) {
            e(mediaAdViewE);
        }
        g7 g7VarF = this.f8999o.f();
        if (g7VarF != null) {
            g7VarF.setPromoCardSliderListener(null);
            this.f8998n = g7VarF.getState();
            g7VarF.dispose();
        }
        ViewGroup viewGroupG = this.f8999o.g();
        if (viewGroupG != null) {
            this.f8991g.b(viewGroupG);
            viewGroupG.setVisibility(0);
        }
        this.f8999o.a();
        this.f8999o = null;
        this.f9000p = null;
    }
}
