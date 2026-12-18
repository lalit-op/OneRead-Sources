package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.R;
import com.my.target.c9;
import com.my.target.common.NavigationType;
import com.my.target.common.views.StarsRatingView;
import com.my.target.d8;
import com.my.target.d9;
import com.my.target.h0;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.nativeads.constants.NativeAdColor;

/* JADX INFO: loaded from: classes2.dex */
public class NativeBannerAdView extends ViewGroup {
    private final int adChoicesHeight;
    private final TextView advertTextView;
    private final int advertisingLabelLeftMargin;
    private final TextView ageTextView;
    private final LinearLayout centerLayout;
    private final Button ctaButton;
    private final int ctaHeight;
    private final TextView disclaimerTextView;
    private final IconAdView iconAdView;
    private final int iconDimensions;
    private final int innerMargins;
    private final StarsRatingView ratingView;
    private final int smallMargin;
    private final TextView titleTextView;
    private final LinearLayout topLayout;
    private final TextView urlTextView;
    private final TextView votesTextView;

    public NativeBannerAdView(Context context) {
        this(context, null);
    }

    public NativeBannerAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NativeBannerAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        h0 h0Var = new h0(context);
        this.ageTextView = h0Var;
        TextView textView = new TextView(context);
        this.advertTextView = textView;
        IconAdView iconAdView = new IconAdView(context);
        this.iconAdView = iconAdView;
        TextView textView2 = new TextView(context);
        this.titleTextView = textView2;
        TextView textView3 = new TextView(context);
        this.urlTextView = textView3;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.ratingView = starsRatingView;
        TextView textView4 = new TextView(context);
        this.votesTextView = textView4;
        TextView textView5 = new TextView(context);
        this.disclaimerTextView = textView5;
        Button button = new Button(context);
        this.ctaButton = button;
        LinearLayout linearLayout = new LinearLayout(context);
        this.centerLayout = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.topLayout = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        d9 d9VarE = d9.e(context);
        setId(R.id.nativeads_ad_view);
        h0Var.setId(R.id.nativeads_age_restrictions);
        textView.setId(R.id.nativeads_advertising);
        iconAdView.setId(R.id.nativeads_icon);
        textView2.setId(R.id.nativeads_title);
        textView3.setId(R.id.nativeads_domain);
        starsRatingView.setId(R.id.nativeads_rating);
        textView4.setId(R.id.nativeads_votes);
        textView5.setId(R.id.nativeads_disclaimer);
        button.setId(R.id.nativeads_call_to_action);
        d9.b(textView4, "votes_text");
        int iB = d9VarE.b(4);
        setPadding(iB, iB, iB, iB);
        this.smallMargin = d9VarE.b(2);
        int iB2 = d9VarE.b(4);
        this.advertisingLabelLeftMargin = iB2;
        this.iconDimensions = d9VarE.b(54);
        this.adChoicesHeight = d9VarE.b(20);
        int iB3 = d9VarE.b(12);
        int iB4 = d9VarE.b(10);
        this.ctaHeight = d9VarE.b(40);
        this.innerMargins = d9VarE.b(4);
        button.setPadding(iB4, 0, iB4, 0);
        button.setTransformationMethod(null);
        button.setMaxEms(8);
        button.setLines(1);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setTextColor(NativeAdColor.STANDARD_BLUE);
        button.setTextSize(2, 16.0f);
        d9.a(this, -1, NativeAdColor.BACKGROUND_TOUCH);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 0});
        gradientDrawable.setStroke(d9VarE.a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable.setCornerRadius(d9VarE.b(2));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{NativeAdColor.BACKGROUND_TOUCH, NativeAdColor.BACKGROUND_TOUCH});
        gradientDrawable2.setStroke(d9VarE.a(1.5f), NativeAdColor.STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(d9VarE.b(2));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        button.setBackground(stateListDrawable);
        setClickable(true);
        h0Var.setTextColor(NativeAdColor.STANDARD_GREY);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(0);
        gradientDrawable3.setStroke(1, -13421773);
        int iB5 = d9VarE.b(2);
        h0Var.setBackgroundDrawable(gradientDrawable3);
        h0Var.setGravity(17);
        h0Var.setPadding(iB5, 0, 0, 0);
        h0Var.setBackgroundColor(0);
        h0Var.setMaxEms(10);
        h0Var.setLines(1);
        h0Var.setTextSize(2, 10.0f);
        textView.setTextSize(2, 10.0f);
        textView.setTextColor(NativeAdColor.STANDARD_GREY);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(iB2, 0, 0, 0);
        textView2.setTextColor(-16777216);
        textView2.setTextSize(2, 16.0f);
        textView2.setTypeface(null, 1);
        textView2.setMaxLines(2);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setTextColor(NativeAdColor.STANDARD_GREY);
        textView3.setTextSize(2, 14.0f);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setIncludeFontPadding(false);
        textView4.setTextColor(NativeAdColor.STANDARD_GREY);
        textView4.setTextSize(2, 12.0f);
        textView4.setLines(1);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        textView4.setPadding(d9VarE.b(4), 0, 0, 0);
        textView5.setTextColor(NativeAdColor.STANDARD_GREY);
        textView5.setTextSize(2, 12.0f);
        textView5.setMaxLines(2);
        textView5.setEllipsize(TextUtils.TruncateAt.END);
        starsRatingView.setStarSize(iB3);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        addView(iconAdView);
        addView(button);
        addView(linearLayout);
        addView(linearLayout2);
        linearLayout2.addView(h0Var);
        linearLayout2.addView(textView);
        linearLayout.addView(textView2);
        linearLayout.addView(linearLayout3);
        linearLayout.addView(textView5);
        linearLayout3.addView(textView3);
        linearLayout3.addView(starsRatingView);
        linearLayout3.addView(textView4);
        d8.f();
    }

    private void setText(String str, TextView textView) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            i10 = 8;
        } else {
            textView.setText(str);
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    public TextView getAdvertisingTextView() {
        return this.advertTextView;
    }

    public TextView getAgeRestrictionTextView() {
        return this.ageTextView;
    }

    public Button getCtaButtonView() {
        return this.ctaButton;
    }

    public TextView getDisclaimerTextView() {
        return this.disclaimerTextView;
    }

    public TextView getDomainTextView() {
        return this.urlTextView;
    }

    public IconAdView getIconImageView() {
        return this.iconAdView;
    }

    public StarsRatingView getStarsRatingView() {
        return this.ratingView;
    }

    public TextView getTitleTextView() {
        return this.titleTextView;
    }

    public TextView getVotesTextView() {
        return this.votesTextView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        d9.c(this.topLayout, paddingTop, paddingLeft);
        int iA = d9.a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight(), this.ctaButton.getMeasuredHeight());
        int bottom = this.topLayout.getBottom() + this.innerMargins;
        int measuredHeight = this.topLayout.getMeasuredHeight() + ((d9.a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2);
        int i14 = this.adChoicesHeight;
        if (measuredHeight < i14) {
            bottom = paddingTop + i14;
        }
        d9.c(this.iconAdView, ((iA - this.iconAdView.getMeasuredHeight()) / 2) + bottom, paddingLeft);
        d9.b(this.ctaButton, ((iA - this.ctaButton.getMeasuredHeight()) / 2) + bottom, getMeasuredWidth() - getPaddingRight());
        d9.c(this.centerLayout, ((iA - this.centerLayout.getMeasuredHeight()) / 2) + bottom, d9.a(this.iconAdView.getRight() + this.innerMargins, paddingLeft));
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        d9.a(this.topLayout, paddingLeft - this.advertisingLabelLeftMargin, paddingTop, Integer.MIN_VALUE);
        this.iconAdView.measure(View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.iconDimensions, Integer.MIN_VALUE));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.ctaHeight, 1073741824));
        d9.a(this.centerLayout, ((paddingLeft - this.iconAdView.getMeasuredWidth()) - this.ctaButton.getMeasuredWidth()) - (this.innerMargins * 2), (paddingTop - this.topLayout.getMeasuredHeight()) - this.smallMargin, Integer.MIN_VALUE);
        int measuredHeight = this.topLayout.getMeasuredHeight() + this.innerMargins;
        int measuredHeight2 = this.topLayout.getMeasuredHeight() + ((d9.a(this.iconAdView.getMeasuredHeight(), this.centerLayout.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) / 2);
        int i12 = this.adChoicesHeight;
        if (measuredHeight2 < i12) {
            measuredHeight = i12;
        }
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + d9.a(this.centerLayout.getMeasuredHeight(), this.iconAdView.getMeasuredHeight(), this.ctaButton.getMeasuredHeight()) + measuredHeight);
    }

    public void setupView(NativeBanner nativeBanner) {
        View view;
        if (nativeBanner == null) {
            return;
        }
        c9.a("NativeBannerAdView: Setup banner");
        if (nativeBanner.getIcon() != null) {
            this.iconAdView.setVisibility(0);
        } else {
            this.iconAdView.setVisibility(8);
        }
        if (!NavigationType.WEB.equals(nativeBanner.getNavigationType())) {
            if (NavigationType.STORE.equals(nativeBanner.getNavigationType())) {
                if (nativeBanner.getRating() <= 0.0f || nativeBanner.getRating() > 5.0f) {
                    view = this.ratingView;
                } else {
                    this.ratingView.setRating(nativeBanner.getRating());
                    this.ratingView.setVisibility(0);
                    setText(String.valueOf(nativeBanner.getVotes()), this.votesTextView);
                    this.urlTextView.setVisibility(8);
                    if (nativeBanner.getVotes() > 0) {
                        this.votesTextView.setVisibility(0);
                    } else {
                        this.votesTextView.setVisibility(8);
                    }
                    d9.b(this.votesTextView, "votes_text");
                }
            }
            setText(nativeBanner.getTitle(), this.titleTextView);
            setText(nativeBanner.getAdvertisingLabel(), this.advertTextView);
            setText(nativeBanner.getCtaText(), this.ctaButton);
            setText(nativeBanner.getAgeRestrictions(), this.ageTextView);
            setText(nativeBanner.getDisclaimer(), this.disclaimerTextView);
        }
        setText(nativeBanner.getDomain(), this.urlTextView);
        this.ratingView.setVisibility(8);
        view = this.votesTextView;
        view.setVisibility(8);
        setText(nativeBanner.getTitle(), this.titleTextView);
        setText(nativeBanner.getAdvertisingLabel(), this.advertTextView);
        setText(nativeBanner.getCtaText(), this.ctaButton);
        setText(nativeBanner.getAgeRestrictions(), this.ageTextView);
        setText(nativeBanner.getDisclaimer(), this.disclaimerTextView);
    }
}
