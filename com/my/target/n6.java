package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.IconAdView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n6 implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n5 f9496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n9 f9497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f9498c;
    public final n9.a d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q5 f9499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p6 f9500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9501g;

    public class a extends n9.a {
        public a() {
        }

        @Override // com.my.target.n9.a
        public void a() {
            n6.this.a();
        }
    }

    public interface b extends View.OnClickListener, d2.a {
        void a(View view);

        void b();

        void b(Context context);
    }

    public n6(n5 n5Var, b bVar, MenuFactory menuFactory) {
        this.f9498c = bVar;
        this.f9496a = n5Var;
        this.f9499e = q5.b(n5Var.getAdChoices(), menuFactory, bVar);
        this.f9497b = n9.a(n5Var.getViewability(), n5Var.getStatHolder(), true);
    }

    public static n6 a(n5 n5Var, b bVar, MenuFactory menuFactory) {
        return new n6(n5Var, bVar, menuFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z10) {
        if (z10) {
            this.f9498c.b();
        }
    }

    public void a() {
        p6 p6Var = this.f9500f;
        ViewGroup viewGroupG = p6Var != null ? p6Var.g() : null;
        if (viewGroupG != null) {
            this.f9498c.a(viewGroupG);
        }
    }

    @Override // com.my.target.d.a
    public void a(Context context) {
        this.f9498c.b(context);
    }

    public void a(View view, List<View> list, int i10) {
        if (this.f9501g) {
            c9.b("Registering ad was disabled by user");
            view.setVisibility(4);
            return;
        }
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            c9.b("unable to register view for displaying NativeBannerAd " + view + ", should be instance of ViewGroup");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        p6 p6VarA = p6.a(viewGroup, list, this.f9498c);
        this.f9500f = p6VarA;
        IconAdView iconAdViewD = p6VarA.d();
        if (iconAdViewD == null) {
            c9.b("IconAdView component not found in ad view  " + viewGroup + ". It's required");
            return;
        }
        d8.c();
        a(iconAdViewD);
        this.f9497b.a(this.d);
        this.f9499e.a(viewGroup, this.f9500f.b(), this, i10);
        d8.b(viewGroup.getContext());
        this.f9497b.b(viewGroup);
    }

    public final void a(IconAdView iconAdView) {
        ImageView imageView = iconAdView.getImageView();
        if (imageView instanceof k8) {
            ImageData icon = this.f9496a.getIcon();
            if (icon == null) {
                imageView.setImageBitmap(null);
                ((k8) imageView).setPlaceholderDimensions(0, 0);
                return;
            }
            Bitmap bitmap = icon.getBitmap();
            int width = icon.getWidth();
            int height = icon.getHeight();
            if (width <= 0 || height <= 0) {
                width = 100;
                height = 100;
            }
            ((k8) imageView).setPlaceholderDimensions(width, height);
            if (bitmap == null) {
                d2.a(icon, imageView, new s6.b(this, 18));
            } else {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    public void b() {
        this.f9497b.h();
        this.f9497b.a((n9.a) null);
        p6 p6Var = this.f9500f;
        if (p6Var == null) {
            return;
        }
        IconAdView iconAdViewD = p6Var.d();
        if (iconAdViewD != null) {
            b(iconAdViewD);
        }
        ViewGroup viewGroupG = this.f9500f.g();
        if (viewGroupG != null) {
            this.f9499e.b(viewGroupG);
            viewGroupG.setVisibility(0);
        }
        this.f9500f.a();
        this.f9500f = null;
    }

    public void b(Context context) {
        y8.a(this.f9496a.getStatHolder().b("closedByUser"), context);
        p6 p6Var = this.f9500f;
        ViewGroup viewGroupG = p6Var != null ? p6Var.g() : null;
        this.f9497b.h();
        this.f9497b.a((n9.a) null);
        this.f9501g = true;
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
        ImageData icon = this.f9496a.getIcon();
        if (icon != null) {
            d2.a(icon, imageView);
        }
    }

    public void c(Context context) {
        this.f9499e.a(context);
    }
}
