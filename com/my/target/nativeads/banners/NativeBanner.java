package com.my.target.nativeads.banners;

import android.text.TextUtils;
import com.my.target.c;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.n5;

/* JADX INFO: loaded from: classes2.dex */
public class NativeBanner {
    public ImageData adChoicesIcon;
    public String advertisingLabel;
    public String ageRestrictions;
    public String ctaText;
    public String description;
    public String disclaimer;
    public String domain;
    public boolean hasAdChoices;
    public ImageData icon;
    public String navigationType;
    public float rating;
    public String title;
    public int votes;

    public static final class Builder {
        private final NativeBanner banner = new NativeBanner();

        private Builder() {
        }

        public static Builder createBuilder() {
            return new Builder();
        }

        public NativeBanner build() {
            return this.banner;
        }

        public Builder setAdChoicesIcon(ImageData imageData) {
            this.banner.adChoicesIcon = imageData;
            return this;
        }

        public Builder setAdvertisingLabel(String str) {
            this.banner.advertisingLabel = str;
            return this;
        }

        public Builder setAgeRestrictions(String str) {
            this.banner.ageRestrictions = str;
            return this;
        }

        public Builder setCtaText(String str) {
            this.banner.ctaText = str;
            return this;
        }

        public Builder setDescription(String str) {
            this.banner.description = str;
            return this;
        }

        public Builder setDisclaimer(String str) {
            this.banner.disclaimer = str;
            return this;
        }

        public Builder setDomain(String str) {
            this.banner.domain = str;
            return this;
        }

        public Builder setHasAdChoices(boolean z10) {
            this.banner.hasAdChoices = z10;
            return this;
        }

        public Builder setIcon(ImageData imageData) {
            this.banner.icon = imageData;
            return this;
        }

        public Builder setNavigationType(String str) {
            if (NavigationType.WEB.equals(str) || NavigationType.STORE.equals(str)) {
                this.banner.navigationType = str;
            }
            return this;
        }

        public Builder setRating(float f10) {
            this.banner.rating = f10;
            return this;
        }

        public Builder setTitle(String str) {
            this.banner.title = str;
            return this;
        }

        public Builder setVotes(int i10) {
            this.banner.votes = i10;
            return this;
        }
    }

    public NativeBanner() {
        this.navigationType = NavigationType.WEB;
    }

    public NativeBanner(n5 n5Var) {
        this.navigationType = NavigationType.WEB;
        this.navigationType = n5Var.getNavigationType();
        this.rating = n5Var.getRating();
        this.votes = n5Var.getVotes();
        String title = n5Var.getTitle();
        this.title = TextUtils.isEmpty(title) ? null : title;
        String ctaText = n5Var.getCtaText();
        this.ctaText = TextUtils.isEmpty(ctaText) ? null : ctaText;
        String description = n5Var.getDescription();
        this.description = TextUtils.isEmpty(description) ? null : description;
        String disclaimer = n5Var.getDisclaimer();
        this.disclaimer = TextUtils.isEmpty(disclaimer) ? null : disclaimer;
        String ageRestrictions = n5Var.getAgeRestrictions();
        this.ageRestrictions = TextUtils.isEmpty(ageRestrictions) ? null : ageRestrictions;
        String domain = n5Var.getDomain();
        this.domain = TextUtils.isEmpty(domain) ? null : domain;
        String advertisingLabel = n5Var.getAdvertisingLabel();
        this.advertisingLabel = TextUtils.isEmpty(advertisingLabel) ? null : advertisingLabel;
        this.icon = n5Var.getIcon();
        c adChoices = n5Var.getAdChoices();
        if (adChoices == null) {
            this.hasAdChoices = false;
            this.adChoicesIcon = null;
        } else {
            this.hasAdChoices = true;
            this.adChoicesIcon = adChoices.c();
        }
    }

    public NativeBanner(String str, String str2, String str3, String str4, String str5, ImageData imageData, float f10, String str6, String str7, int i10, String str8, boolean z10, ImageData imageData2) {
        this.title = str;
        this.ctaText = str2;
        this.description = str3;
        this.domain = str4;
        this.advertisingLabel = str5;
        this.icon = imageData;
        this.rating = f10;
        this.ageRestrictions = str6;
        this.disclaimer = str7;
        this.votes = i10;
        this.navigationType = str8;
        this.hasAdChoices = z10;
        this.adChoicesIcon = imageData2;
    }

    public static NativeBanner newBanner(n5 n5Var) {
        return new NativeBanner(n5Var);
    }

    public ImageData getAdChoicesIcon() {
        return this.adChoicesIcon;
    }

    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    public String getAgeRestrictions() {
        return this.ageRestrictions;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getDomain() {
        return this.domain;
    }

    public ImageData getIcon() {
        return this.icon;
    }

    public String getNavigationType() {
        return this.navigationType;
    }

    public float getRating() {
        return this.rating;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }

    public boolean hasAdChoices() {
        return this.hasAdChoices;
    }
}
