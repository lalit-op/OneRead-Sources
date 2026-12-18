package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.d9;
import com.my.target.k8;
import com.my.target.nativeads.banners.NativeAppwallBanner;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class AppwallAdTeaserView extends RelativeLayout {
    private NativeAppwallBanner banner;
    private final k8 bannerIcon;
    private final ShapeDrawable coinsBgShape;
    private final TextView coinsCountView;
    private final k8 coinsIconView;
    private final LinearLayout coinsLayout;
    private final TextView descrView;
    private final k8 notificationView;
    private final k8 openImageView;
    private final StarsRatingView starsRatingView;
    private final k8 statusIconView;
    private final int textColor;
    private final TextView titleView;
    private final d9 uiUtils;
    private boolean viewed;
    private final TextView votesCountView;

    public AppwallAdTeaserView(Context context) {
        super(context);
        this.textColor = Color.rgb(36, 36, 36);
        this.viewed = false;
        this.bannerIcon = new k8(context);
        this.coinsLayout = new LinearLayout(context);
        this.coinsCountView = new TextView(context);
        this.coinsIconView = new k8(context);
        this.openImageView = new k8(context);
        this.statusIconView = new k8(context);
        this.titleView = new TextView(context);
        this.descrView = new TextView(context);
        this.starsRatingView = new StarsRatingView(context);
        this.votesCountView = new TextView(context);
        this.notificationView = new k8(context);
        d9 d9VarE = d9.e(context);
        this.uiUtils = d9VarE;
        float fB = d9VarE.b(6);
        this.coinsBgShape = new ShapeDrawable(new RoundRectShape(new float[]{fB, fB, fB, fB, fB, fB, fB, fB}, null, null));
        initView();
    }

    private void initView() {
        int iB = this.uiUtils.b(18);
        int iB2 = this.uiUtils.b(14);
        int iB3 = this.uiUtils.b(53);
        int iC = d9.c();
        int iC2 = d9.c();
        int iC3 = d9.c();
        setBackgroundColor(-1);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB3 + iB2 + iB2, iB3 + iB + iB);
        this.bannerIcon.setPadding(iB2, iB, iB2, iB);
        addView(this.bannerIcon, layoutParams);
        int iB4 = this.uiUtils.b(20);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iB4, iB4);
        layoutParams2.leftMargin = this.uiUtils.b(57);
        layoutParams2.topMargin = this.uiUtils.b(10);
        this.notificationView.setLayoutParams(layoutParams2);
        addView(this.notificationView);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iB3, iB3);
        layoutParams3.addRule(11);
        layoutParams3.rightMargin = iB2;
        layoutParams3.topMargin = iB;
        this.coinsLayout.setBackgroundDrawable(this.coinsBgShape);
        this.coinsLayout.setOrientation(1);
        addView(this.coinsLayout, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        this.coinsCountView.setTypeface(Typeface.SANS_SERIF);
        this.coinsCountView.setPadding(0, this.uiUtils.b(10), 0, this.uiUtils.b(2));
        this.coinsCountView.setTextSize(2, 13.0f);
        this.coinsCountView.setGravity(49);
        this.coinsLayout.addView(this.coinsCountView, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(this.uiUtils.b(20), this.uiUtils.b(20));
        layoutParams5.gravity = 1;
        this.coinsLayout.addView(this.coinsIconView, layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(this.uiUtils.b(19), -2);
        layoutParams6.addRule(15);
        layoutParams6.addRule(11);
        layoutParams6.rightMargin = this.uiUtils.b(30);
        addView(this.openImageView, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(iB3, iB3);
        layoutParams7.addRule(10);
        layoutParams7.addRule(11);
        addView(this.statusIconView, layoutParams7);
        this.titleView.setTypeface(Typeface.SANS_SERIF);
        this.titleView.setTextSize(2, 18.0f);
        this.titleView.setTextColor(this.textColor);
        this.titleView.setPadding(0, 0, this.uiUtils.b(67), 0);
        this.titleView.setId(iC3);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams8.leftMargin = this.uiUtils.b(91);
        layoutParams8.rightMargin = this.uiUtils.b(15);
        layoutParams8.topMargin = this.uiUtils.b(13);
        this.titleView.setLayoutParams(layoutParams8);
        addView(this.titleView);
        this.descrView.setTypeface(Typeface.SANS_SERIF);
        this.descrView.setTextSize(2, 13.0f);
        this.descrView.setTextColor(this.textColor);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.leftMargin = this.uiUtils.b(91);
        layoutParams9.addRule(3, iC3);
        this.descrView.setId(iC);
        this.descrView.setLayoutParams(layoutParams9);
        addView(this.descrView);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(3, iC);
        layoutParams10.leftMargin = this.uiUtils.b(91);
        layoutParams10.topMargin = this.uiUtils.b(5);
        this.starsRatingView.setPadding(0, 0, 0, this.uiUtils.b(20));
        this.starsRatingView.setStarsPadding(this.uiUtils.b(2));
        this.starsRatingView.setStarSize(this.uiUtils.b(12));
        this.starsRatingView.setId(iC2);
        addView(this.starsRatingView, layoutParams10);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(1, iC2);
        layoutParams11.addRule(3, iC);
        layoutParams11.leftMargin = this.uiUtils.b(9);
        this.votesCountView.setTypeface(Typeface.SANS_SERIF);
        this.votesCountView.setPadding(0, this.uiUtils.b(2), 0, 0);
        this.votesCountView.setTextSize(2, 13.0f);
        this.votesCountView.setTextColor(this.textColor);
        this.votesCountView.setGravity(16);
        addView(this.votesCountView, layoutParams11);
    }

    public NativeAppwallBanner getBanner() {
        return this.banner;
    }

    public ImageView getBannerIconImageView() {
        return this.bannerIcon;
    }

    public TextView getCoinsCountTextView() {
        return this.coinsCountView;
    }

    public ImageView getCoinsIconImageView() {
        return this.coinsIconView;
    }

    public TextView getDescriptionTextView() {
        return this.descrView;
    }

    public ImageView getNotificationImageView() {
        return this.notificationView;
    }

    public ImageView getOpenImageView() {
        return this.openImageView;
    }

    public StarsRatingView getStarsRatingView() {
        return this.starsRatingView;
    }

    public ImageView getStatusIconImageView() {
        return this.statusIconView;
    }

    public TextView getTitleTextView() {
        return this.titleView;
    }

    public TextView getVotesCountTextView() {
        return this.votesCountView;
    }

    public boolean isViewed() {
        return this.viewed;
    }

    public void removeNotification() {
        removeView(this.notificationView);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:17:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122  */
    /* JADX WARN: Code duplicated, block: B:33:0x0128  */
    public void setNativeAppwallBanner(NativeAppwallBanner nativeAppwallBanner) {
        ImageData statusIcon;
        k8 k8Var;
        TextView textView;
        int iB;
        this.banner = nativeAppwallBanner;
        this.bannerIcon.setImageData(nativeAppwallBanner.getIcon());
        ImageData bubbleIcon = nativeAppwallBanner.getBubbleIcon();
        this.notificationView.setImageData(bubbleIcon);
        String description = nativeAppwallBanner.getDescription();
        this.titleView.setText(nativeAppwallBanner.getTitle());
        this.descrView.setText(description);
        if (nativeAppwallBanner.isHasNotification()) {
            this.notificationView.setVisibility(0);
            this.notificationView.setImageData(bubbleIcon);
        } else {
            this.notificationView.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() <= 0) {
            if (nativeAppwallBanner.isAppInstalled()) {
                this.coinsLayout.setVisibility(8);
                this.openImageView.setVisibility(0);
                this.openImageView.setImageData(nativeAppwallBanner.getGotoAppIcon());
            } else {
                this.coinsLayout.setVisibility(8);
            }
            statusIcon = nativeAppwallBanner.getStatusIcon();
            k8Var = this.statusIconView;
            if (statusIcon != null) {
                k8Var.setVisibility(0);
                this.statusIconView.setImageData(statusIcon);
            } else {
                k8Var.setVisibility(8);
            }
            if (nativeAppwallBanner.getCoins() != 0 && !nativeAppwallBanner.isAppInstalled()) {
                if (statusIcon != null) {
                    textView = this.descrView;
                    iB = this.uiUtils.b(20);
                }
                if (nativeAppwallBanner.getRating() <= 0.0f) {
                    this.starsRatingView.setVisibility(8);
                    this.votesCountView.setVisibility(8);
                    TextView textView2 = this.descrView;
                    textView2.setPadding(textView2.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.b(20));
                    return;
                }
                this.starsRatingView.setRating(nativeAppwallBanner.getRating());
                this.starsRatingView.setVisibility(0);
                if (nativeAppwallBanner.getVotes() <= 0) {
                    this.votesCountView.setVisibility(8);
                } else {
                    this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                    this.votesCountView.setVisibility(0);
                }
            }
            textView = this.descrView;
            iB = this.uiUtils.b(70);
            textView.setPadding(0, 0, iB, 0);
            if (nativeAppwallBanner.getRating() <= 0.0f) {
                this.starsRatingView.setVisibility(8);
                this.votesCountView.setVisibility(8);
                TextView textView3 = this.descrView;
                textView3.setPadding(textView3.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.b(20));
                return;
            }
            this.starsRatingView.setRating(nativeAppwallBanner.getRating());
            this.starsRatingView.setVisibility(0);
            if (nativeAppwallBanner.getVotes() <= 0) {
                this.votesCountView.setVisibility(8);
            } else {
                this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
                this.votesCountView.setVisibility(0);
            }
        }
        this.coinsLayout.setVisibility(0);
        this.coinsIconView.setImageData(nativeAppwallBanner.getCoinsIcon());
        this.coinsCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getCoins())));
        this.coinsCountView.setTextColor(nativeAppwallBanner.getCoinsIconTextColor());
        this.coinsBgShape.getPaint().setColor(nativeAppwallBanner.getCoinsIconBgColor());
        this.openImageView.setVisibility(8);
        statusIcon = nativeAppwallBanner.getStatusIcon();
        k8Var = this.statusIconView;
        if (statusIcon != null) {
            k8Var.setVisibility(0);
            this.statusIconView.setImageData(statusIcon);
        } else {
            k8Var.setVisibility(8);
        }
        if (nativeAppwallBanner.getCoins() != 0) {
            textView = this.descrView;
            iB = this.uiUtils.b(70);
            textView.setPadding(0, 0, iB, 0);
        } else {
            textView = this.descrView;
            iB = this.uiUtils.b(70);
            textView.setPadding(0, 0, iB, 0);
        }
        if (nativeAppwallBanner.getRating() <= 0.0f) {
            this.starsRatingView.setVisibility(8);
            this.votesCountView.setVisibility(8);
            TextView textView4 = this.descrView;
            textView4.setPadding(textView4.getPaddingLeft(), this.descrView.getPaddingTop(), this.descrView.getPaddingRight(), this.uiUtils.b(20));
            return;
        }
        this.starsRatingView.setRating(nativeAppwallBanner.getRating());
        this.starsRatingView.setVisibility(0);
        if (nativeAppwallBanner.getVotes() <= 0) {
            this.votesCountView.setVisibility(8);
        } else {
            this.votesCountView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(nativeAppwallBanner.getVotes())));
            this.votesCountView.setVisibility(0);
        }
    }

    public void setViewed(boolean z10) {
        this.viewed = z10;
    }
}
