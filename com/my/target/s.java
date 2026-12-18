package com.my.target;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class s extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f9770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f9771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9772c;
    public a d;

    public interface a {
        void a();
    }

    public s(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.f9770a = textView;
        textView.setTextColor(-1);
        textView.setTypeface(null, 1);
        textView.setTextSize(2, 20.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) TypedValue.applyDimension(1, 8.0f, getContext().getResources().getDisplayMetrics());
        layoutParams.addRule(15);
        layoutParams.addRule(1, 256);
        addView(textView, layoutParams);
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (d9.a() + 0.5f));
        layoutParams2.addRule(12);
        View view = new View(context);
        this.f9771b = view;
        view.setBackgroundColor(-10066330);
        addView(view, layoutParams2);
        c2 c2Var = new c2(context);
        c2Var.a(x.a(), false);
        c2Var.setId(256);
        c2Var.setOnClickListener(new a.e(this, 22));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = (int) TypedValue.applyDimension(1, 5.0f, getContext().getResources().getDisplayMetrics());
        layoutParams3.addRule(15);
        layoutParams3.addRule(9);
        c2Var.setLayoutParams(layoutParams3);
        addView(c2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public String getTitle() {
        return this.f9772c;
    }

    public void setMainColor(int i10) {
        setBackgroundColor(i10);
    }

    public void setOnCloseClickListener(a aVar) {
        this.d = aVar;
    }

    public void setStripeColor(int i10) {
        this.f9771b.setBackgroundColor(i10);
    }

    public void setTitle(String str) {
        this.f9772c = str;
        this.f9770a.setText(str);
    }

    public void setTitleColor(int i10) {
        this.f9770a.setTextColor(i10);
    }
}
