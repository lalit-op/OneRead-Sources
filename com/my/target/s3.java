package com.my.target;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.MediaAdView;

/* JADX INFO: loaded from: classes2.dex */
public class s3 extends RelativeLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f9789i = d9.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f9790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout.LayoutParams f9791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k8 f9792c;
    public final h0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d9 f9793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f9794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageData f9795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageData f9796h;

    public s3(Context context) {
        super(context);
        setBackgroundColor(0);
        d9 d9VarE = d9.e(context);
        this.f9793e = d9VarE;
        k8 k8Var = new k8(context);
        this.f9792c = k8Var;
        int i10 = f9789i;
        k8Var.setId(i10);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        k8Var.setLayoutParams(layoutParams);
        d9.b(k8Var, "image_view");
        addView(k8Var);
        c2 c2Var = new c2(context);
        this.f9790a = c2Var;
        c2Var.a(c0.a((int) TypedValue.applyDimension(1, 28.0f, context.getResources().getDisplayMetrics())), false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.f9791b = layoutParams2;
        layoutParams2.addRule(7, i10);
        layoutParams2.addRule(6, i10);
        c2Var.setLayoutParams(layoutParams2);
        h0 h0Var = new h0(context);
        this.d = h0Var;
        i iVar = new i(context);
        this.f9794f = iVar;
        iVar.setVisibility(8);
        int iB = d9VarE.b(10);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = iB;
        layoutParams3.gravity = 16;
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(iB, iB, iB, iB);
        layoutParams4.addRule(5, i10);
        layoutParams4.addRule(6, i10);
        linearLayout.setOrientation(0);
        linearLayout.addView(h0Var);
        linearLayout.addView(iVar, layoutParams3);
        d9.b(c2Var, "close_button");
        addView(c2Var);
        d9.b(h0Var, "age_bordering");
        addView(linearLayout, layoutParams4);
    }

    public final void a() {
        Point pointB = d9.b(getContext());
        int i10 = pointB.x;
        int i11 = pointB.y;
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        ImageData imageData = ((float) i10) / ((float) i11) > 1.0f ? this.f9796h : this.f9795g;
        if (imageData == null && (imageData = this.f9796h) == null) {
            imageData = this.f9795g;
        }
        if (imageData == null) {
            return;
        }
        this.f9792c.setImageData(imageData);
    }

    public void a(c cVar, View.OnClickListener onClickListener) {
        this.f9794f.setVisibility(0);
        this.f9794f.setImageBitmap(cVar.c().getBitmap());
        this.f9794f.setOnClickListener(onClickListener);
    }

    public void a(ImageData imageData, ImageData imageData2, ImageData imageData3) {
        this.f9796h = imageData;
        this.f9795g = imageData2;
        Bitmap bitmap = imageData3 != null ? imageData3.getBitmap() : null;
        if (bitmap != null) {
            this.f9790a.a(bitmap, true);
            RelativeLayout.LayoutParams layoutParams = this.f9791b;
            int i10 = -this.f9790a.getMeasuredWidth();
            layoutParams.leftMargin = i10;
            layoutParams.bottomMargin = i10;
        }
        a();
    }

    public c2 getCloseButton() {
        return this.f9790a;
    }

    public ImageView getImageView() {
        return this.f9792c;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a();
    }

    public void setAgeRestrictions(String str) {
        if (TextUtils.isEmpty(str)) {
            this.d.setVisibility(8);
            return;
        }
        this.d.a(1, -7829368);
        this.d.setPadding(this.f9793e.b(2), 0, 0, 0);
        this.d.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.d.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.f9793e.b(3));
        this.d.setBackgroundColor(1711276032);
        this.d.setText(str);
    }
}
