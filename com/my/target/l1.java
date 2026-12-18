package com.my.target;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class l1 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f9381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f9382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f9383c;
    public final d9 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View.OnClickListener f9385f;

    public static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f9386a;

        public b(Context context) {
            this.f9386a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://target.my.com/"));
                if (!(this.f9386a instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                this.f9386a.startActivity(intent);
            } catch (Throwable th2) {
                a.j.n(th2, new StringBuilder("FooterView$GoToMyTargetClickListener: Error - "));
            }
        }
    }

    public l1(Context context, d9 d9Var, boolean z10) {
        super(context);
        this.f9381a = new RelativeLayout(context);
        ImageView imageView = new ImageView(context);
        this.f9382b = imageView;
        d9.b(imageView, "logo_image");
        ImageView imageView2 = new ImageView(context);
        this.f9383c = imageView2;
        d9.b(imageView2, "store_image");
        this.d = d9Var;
        this.f9384e = z10;
        this.f9385f = new b(context);
    }

    public void a() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        this.f9381a.setLayoutParams(layoutParams);
        this.f9382b.setImageBitmap(l3.a(getContext()));
        this.f9381a.addView(this.f9382b);
        this.f9381a.addView(this.f9383c);
        addView(this.f9381a);
    }

    public void a(int i10, boolean z10) {
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int i11 = i10 / 3;
        if (this.f9384e) {
            i11 = i10 / 5;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, i11);
        int iB8 = this.d.b(24);
        d9 d9Var = this.d;
        if (z10) {
            iB = d9Var.b(4);
            iB2 = this.d.b(24);
            iB3 = this.d.b(8);
        } else {
            iB = d9Var.b(16);
            iB2 = this.d.b(24);
            iB3 = this.d.b(16);
        }
        layoutParams.setMargins(iB8, iB, iB2, iB3);
        layoutParams.addRule(15, -1);
        layoutParams.addRule(20);
        this.f9383c.setScaleType(ImageView.ScaleType.FIT_START);
        this.f9383c.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, i11);
        if (z10) {
            iB4 = this.d.b(8);
            iB5 = this.d.b(4);
            iB6 = this.d.b(8);
            iB7 = this.d.b(8);
        } else {
            iB4 = this.d.b(24);
            iB5 = this.d.b(16);
            iB6 = this.d.b(24);
            iB7 = this.d.b(16);
        }
        layoutParams2.setMargins(iB4, iB5, iB6, iB7);
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(21);
        this.f9382b.setScaleType(ImageView.ScaleType.FIT_END);
        this.f9382b.setLayoutParams(layoutParams2);
        this.f9382b.setOnClickListener(this.f9385f);
    }
}
