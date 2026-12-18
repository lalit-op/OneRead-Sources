package com.my.target;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes2.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k8 f8749b;

    public a(Context context) {
        super(context);
        TextView textView = new TextView(context);
        this.f8748a = textView;
        k8 k8Var = new k8(context);
        this.f8749b = k8Var;
        d9 d9VarE = d9.e(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1157627904, -1157627904});
        gradientDrawable.setStroke(d9VarE.a(1.0f), -1157627904);
        gradientDrawable.setCornerRadius(d9VarE.a(10.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1157627904, -1157627904});
        gradientDrawable2.setStroke(d9VarE.a(1.0f), -1157627904);
        gradientDrawable2.setCornerRadius(d9VarE.a(10.0f));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        int iB = d9VarE.b(6);
        int iB2 = d9VarE.b(12);
        textView.setTextColor(-1);
        textView.setTextSize(18.0f);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int iA = d9.a(32, context);
        setPadding(iB2, iB, iB2, iB);
        setBackgroundDrawable(stateListDrawable);
        setGravity(16);
        setOrientation(0);
        d9.b(k8Var, "ctc_icon");
        addView(k8Var, iA, iA);
        d9.b(textView, "ctc_text");
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
    }

    public void a(String str, ImageData imageData) {
        this.f8748a.setText(str);
        this.f8749b.setImageData(imageData);
        ((LinearLayout.LayoutParams) this.f8748a.getLayoutParams()).leftMargin = imageData == null ? 0 : d9.a(4, getContext()) * 2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
