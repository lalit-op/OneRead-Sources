package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.constants.NativeAdColor;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class s0 extends ViewGroup implements View.OnTouchListener, e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f9774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f9775c;
    public final c2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d9 f9776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k8 f9777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r0 f9778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<View, Boolean> f9779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f9780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Button f9781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9783l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9784m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f9785n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f9786o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e4.a f9787p;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (s0.this.f9787p != null) {
                s0.this.f9787p.d();
            }
        }
    }

    public interface b {
        void a(b3 b3Var);

        void a(List<b3> list);
    }

    public s0(Context context) {
        super(context);
        d9.a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
        boolean z10 = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        this.f9785n = z10;
        this.f9786o = z10 ? 0.5d : 0.7d;
        c2 c2Var = new c2(context);
        this.d = c2Var;
        d9 d9VarE = d9.e(context);
        this.f9776e = d9VarE;
        TextView textView = new TextView(context);
        this.f9773a = textView;
        TextView textView2 = new TextView(context);
        this.f9774b = textView2;
        TextView textView3 = new TextView(context);
        this.f9775c = textView3;
        k8 k8Var = new k8(context);
        this.f9777f = k8Var;
        Button button = new Button(context);
        this.f9781j = button;
        r0 r0Var = new r0(context);
        this.f9778g = r0Var;
        c2Var.setContentDescription("close");
        c2Var.setVisibility(4);
        k8Var.setContentDescription("icon");
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setTextColor(-16777216);
        button.setPadding(d9VarE.b(15), d9VarE.b(10), d9VarE.b(15), d9VarE.b(10));
        button.setMinimumWidth(d9VarE.b(100));
        button.setMaxEms(12);
        button.setTransformationMethod(null);
        button.setSingleLine();
        button.setTextSize(18.0f);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setElevation(d9VarE.b(2));
        d9.b(button, -16733198, -16746839, d9VarE.b(2));
        button.setTextColor(-1);
        r0Var.setPadding(0, 0, 0, d9VarE.b(8));
        r0Var.setSideSlidesMargins(d9VarE.b(10));
        if (z10) {
            int iB = d9VarE.b(18);
            this.f9783l = iB;
            this.f9782k = iB;
            textView.setTextSize(d9VarE.d(24));
            textView3.setTextSize(d9VarE.d(20));
            textView2.setTextSize(d9VarE.d(20));
            this.f9784m = d9VarE.b(96);
            textView.setTypeface(null, 1);
        } else {
            this.f9782k = d9VarE.b(12);
            this.f9783l = d9VarE.b(10);
            textView.setTextSize(22.0f);
            textView3.setTextSize(18.0f);
            textView2.setTextSize(18.0f);
            this.f9784m = d9VarE.b(64);
        }
        i iVar = new i(context);
        this.f9780i = iVar;
        d9.b(this, "ad_view");
        d9.b(textView, "title_text");
        d9.b(textView3, "description_text");
        d9.b(k8Var, "icon_image");
        d9.b(c2Var, "close_button");
        d9.b(textView2, "category_text");
        addView(r0Var);
        addView(k8Var);
        addView(textView);
        addView(textView2);
        addView(iVar);
        addView(textView3);
        addView(c2Var);
        addView(button);
        this.f9779h = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        e4.a aVar = this.f9787p;
        if (aVar != null) {
            aVar.e();
        }
    }

    public final void a(c cVar) {
        this.f9780i.setImageBitmap(cVar.c().getBitmap());
        this.f9780i.setOnClickListener(new a());
    }

    @Override // com.my.target.e4
    public void d() {
        this.d.setVisibility(0);
    }

    @Override // com.my.target.e4
    public View getCloseButton() {
        return this.d;
    }

    public int[] getNumbersOfCurrentShowingCards() {
        int iFindFirstVisibleItemPosition = this.f9778g.getCardLayoutManager().findFirstVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.f9778g.getCardLayoutManager().findLastCompletelyVisibleItemPosition();
        int i10 = 0;
        if (iFindFirstVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
            return new int[0];
        }
        int i11 = (iFindLastCompletelyVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i11];
        while (i10 < i11) {
            iArr[i10] = iFindFirstVisibleItemPosition;
            i10++;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    @Override // com.my.target.e4
    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i12 - i10;
        int i16 = i13 - i11;
        c2 c2Var = this.d;
        c2Var.layout(i12 - c2Var.getMeasuredWidth(), i11, i12, this.d.getMeasuredHeight() + i11);
        d9.a(this.f9780i, this.d.getLeft() - this.f9780i.getMeasuredWidth(), this.d.getTop(), this.d.getLeft(), this.d.getBottom());
        if (i16 > i15 || this.f9785n) {
            int bottom = this.d.getBottom();
            int measuredHeight = this.f9775c.getMeasuredHeight() + Math.max(this.f9774b.getMeasuredHeight() + this.f9773a.getMeasuredHeight(), this.f9777f.getMeasuredHeight()) + this.f9778g.getMeasuredHeight();
            int i17 = this.f9783l;
            int i18 = (i17 * 2) + measuredHeight;
            if (i18 < i16 && (i14 = (i16 - i18) / 2) > bottom) {
                bottom = i14;
            }
            k8 k8Var = this.f9777f;
            k8Var.layout(i17 + i10, bottom, k8Var.getMeasuredWidth() + i10 + this.f9783l, this.f9777f.getMeasuredHeight() + i11 + bottom);
            this.f9773a.layout(this.f9777f.getRight(), bottom, this.f9773a.getMeasuredWidth() + this.f9777f.getRight(), this.f9773a.getMeasuredHeight() + bottom);
            this.f9774b.layout(this.f9777f.getRight(), this.f9773a.getBottom(), this.f9774b.getMeasuredWidth() + this.f9777f.getRight(), this.f9774b.getMeasuredHeight() + this.f9773a.getBottom());
            int iMax = Math.max(Math.max(this.f9777f.getBottom(), this.f9774b.getBottom()), this.f9773a.getBottom());
            TextView textView = this.f9775c;
            int i19 = this.f9783l + i10;
            textView.layout(i19, iMax, textView.getMeasuredWidth() + i19, this.f9775c.getMeasuredHeight() + iMax);
            int iMax2 = Math.max(iMax, this.f9775c.getBottom());
            int i20 = this.f9783l;
            int i21 = iMax2 + i20;
            r0 r0Var = this.f9778g;
            r0Var.layout(i10 + i20, i21, i12, r0Var.getMeasuredHeight() + i21);
            this.f9778g.a(!this.f9785n);
            return;
        }
        this.f9778g.a(false);
        k8 k8Var2 = this.f9777f;
        int i22 = this.f9783l;
        k8Var2.layout(i22, (i13 - i22) - k8Var2.getMeasuredHeight(), this.f9777f.getMeasuredWidth() + this.f9783l, i13 - this.f9783l);
        int iMax3 = ((Math.max(this.f9777f.getMeasuredHeight(), this.f9781j.getMeasuredHeight()) - this.f9773a.getMeasuredHeight()) - this.f9774b.getMeasuredHeight()) / 2;
        if (iMax3 < 0) {
            iMax3 = 0;
        }
        this.f9774b.layout(this.f9777f.getRight(), ((i13 - this.f9783l) - iMax3) - this.f9774b.getMeasuredHeight(), this.f9774b.getMeasuredWidth() + this.f9777f.getRight(), (i13 - this.f9783l) - iMax3);
        this.f9773a.layout(this.f9777f.getRight(), this.f9774b.getTop() - this.f9773a.getMeasuredHeight(), this.f9773a.getMeasuredWidth() + this.f9777f.getRight(), this.f9774b.getTop());
        int iMax4 = (Math.max(this.f9777f.getMeasuredHeight(), this.f9774b.getMeasuredHeight() + this.f9773a.getMeasuredHeight()) - this.f9781j.getMeasuredHeight()) / 2;
        if (iMax4 < 0) {
            iMax4 = 0;
        }
        Button button = this.f9781j;
        int measuredWidth = (i12 - this.f9783l) - button.getMeasuredWidth();
        int measuredHeight2 = ((i13 - this.f9783l) - iMax4) - this.f9781j.getMeasuredHeight();
        int i23 = this.f9783l;
        button.layout(measuredWidth, measuredHeight2, i12 - i23, (i13 - i23) - iMax4);
        r0 r0Var2 = this.f9778g;
        int i24 = this.f9783l;
        r0Var2.layout(i24, i24, i12, r0Var2.getMeasuredHeight() + i24);
        this.f9775c.layout(0, 0, 0, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        r0 r0Var;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.d.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        this.f9777f.measure(View.MeasureSpec.makeMeasureSpec(this.f9784m, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f9784m, Integer.MIN_VALUE));
        this.f9780i.measure(i10, i11);
        if (size2 > size || this.f9785n) {
            this.f9781j.setVisibility(8);
            int measuredHeight = this.d.getMeasuredHeight();
            if (this.f9785n) {
                measuredHeight = this.f9783l;
            }
            this.f9773a.measure(View.MeasureSpec.makeMeasureSpec((size - (this.f9783l * 2)) - this.f9777f.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f9774b.measure(View.MeasureSpec.makeMeasureSpec((size - (this.f9783l * 2)) - this.f9777f.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f9775c.measure(View.MeasureSpec.makeMeasureSpec(size - (this.f9783l * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            int iMax = ((size2 - measuredHeight) - Math.max(this.f9774b.getMeasuredHeight() + this.f9773a.getMeasuredHeight(), this.f9777f.getMeasuredHeight() - (this.f9783l * 2))) - this.f9775c.getMeasuredHeight();
            int i12 = size - this.f9783l;
            if (size2 > size) {
                double d = iMax / size2;
                double d10 = this.f9786o;
                if (d > d10) {
                    iMax = (int) (((double) size2) * d10);
                }
            }
            if (this.f9785n) {
                r0Var = this.f9778g;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax - (this.f9783l * 2), Integer.MIN_VALUE);
            } else {
                r0Var = this.f9778g;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax - (this.f9783l * 2), 1073741824);
            }
            r0Var.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        } else {
            this.f9781j.setVisibility(0);
            this.f9781j.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            int measuredWidth = this.f9781j.getMeasuredWidth();
            int i13 = (size / 2) - (this.f9783l * 2);
            if (measuredWidth > i13) {
                this.f9781j.measure(View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            }
            this.f9773a.measure(View.MeasureSpec.makeMeasureSpec((((size - this.f9777f.getMeasuredWidth()) - measuredWidth) - this.f9782k) - this.f9783l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f9774b.measure(View.MeasureSpec.makeMeasureSpec((((size - this.f9777f.getMeasuredWidth()) - measuredWidth) - this.f9782k) - this.f9783l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.f9778g.measure(View.MeasureSpec.makeMeasureSpec(size - this.f9783l, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec((((size2 - Math.max(this.f9777f.getMeasuredHeight(), Math.max(this.f9781j.getMeasuredHeight(), this.f9774b.getMeasuredHeight() + this.f9773a.getMeasuredHeight()))) - (this.f9783l * 2)) - this.f9778g.getPaddingBottom()) - this.f9778g.getPaddingTop(), Integer.MIN_VALUE));
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f9779h.containsKey(view)) {
            return false;
        }
        if (!this.f9779h.get(view).booleanValue()) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(NativeAdColor.BACKGROUND_TOUCH);
        } else if (action == 1) {
            setBackgroundColor(-1);
            e4.a aVar = this.f9787p;
            if (aVar != null) {
                aVar.e();
            }
        } else if (action == 3) {
            setBackgroundColor(-1);
        }
        return true;
    }

    @Override // com.my.target.e4
    public void setBanner(j3 j3Var) {
        ImageData closeIcon = j3Var.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapA = c0.a(this.f9776e.b(28));
            if (bitmapA != null) {
                this.d.a(bitmapA, false);
            }
        } else {
            this.d.a(closeIcon.getData(), true);
        }
        this.f9781j.setText(j3Var.getCtaText());
        ImageData icon = j3Var.getIcon();
        if (icon != null) {
            this.f9777f.setPlaceholderDimensions(icon.getWidth(), icon.getHeight());
            d2.b(icon, this.f9777f);
        }
        this.f9773a.setTextColor(-16777216);
        this.f9773a.setText(j3Var.getTitle());
        String category = j3Var.getCategory();
        String subCategory = j3Var.getSubCategory();
        String strD = TextUtils.isEmpty(category) ? "" : a.a.d("", category);
        if (!TextUtils.isEmpty(strD) && !TextUtils.isEmpty(subCategory)) {
            strD = androidx.appcompat.widget.wps.fc.codec.a.h(strD, ", ");
        }
        if (!TextUtils.isEmpty(subCategory)) {
            strD = androidx.appcompat.widget.wps.fc.codec.a.h(strD, subCategory);
        }
        if (TextUtils.isEmpty(strD)) {
            this.f9774b.setVisibility(8);
        } else {
            this.f9774b.setText(strD);
            this.f9774b.setVisibility(0);
        }
        this.f9775c.setText(j3Var.getDescription());
        this.f9778g.a(j3Var.getInterstitialAdCards());
        c adChoices = j3Var.getAdChoices();
        if (adChoices != null) {
            a(adChoices);
        } else {
            this.f9780i.setVisibility(8);
        }
    }

    public void setCarouselListener(b bVar) {
        this.f9778g.setCarouselListener(bVar);
    }

    @Override // com.my.target.e4
    @SuppressLint({"ClickableViewAccessibility"})
    public void setClickArea(t0 t0Var) {
        boolean z10 = true;
        if (t0Var.f9861m) {
            setOnClickListener(new a.f(this, 23));
            d9.a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
            setClickable(true);
            return;
        }
        this.f9773a.setOnTouchListener(this);
        this.f9774b.setOnTouchListener(this);
        this.f9777f.setOnTouchListener(this);
        this.f9775c.setOnTouchListener(this);
        this.f9781j.setOnTouchListener(this);
        setOnTouchListener(this);
        this.f9779h.put(this.f9773a, Boolean.valueOf(t0Var.f9850a));
        this.f9779h.put(this.f9774b, Boolean.valueOf(t0Var.f9859k));
        this.f9779h.put(this.f9777f, Boolean.valueOf(t0Var.f9852c));
        this.f9779h.put(this.f9775c, Boolean.valueOf(t0Var.f9851b));
        HashMap<View, Boolean> map = this.f9779h;
        Button button = this.f9781j;
        if (!t0Var.f9860l && !t0Var.f9855g) {
            z10 = false;
        }
        map.put(button, Boolean.valueOf(z10));
        this.f9779h.put(this, Boolean.valueOf(t0Var.f9860l));
    }

    @Override // com.my.target.e4
    public void setInterstitialPromoViewListener(e4.a aVar) {
        this.f9787p = aVar;
    }
}
