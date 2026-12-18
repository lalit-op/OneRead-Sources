package com.my.target.nativeads.banners;

import com.my.target.common.models.ImageData;
import com.my.target.e6;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAppwallBanner {
    private final boolean appInstalled;
    private final ImageData bubbleIcon;
    private final String bubbleId;
    private final int coins;
    private final ImageData coinsIcon;
    private final int coinsIconBgColor;
    private final int coinsIconTextColor;
    private final ImageData crossNotifIcon;
    private final String description;
    private final ImageData gotoAppIcon;
    private boolean hasNotification;
    private final ImageData icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f9540id;
    private final boolean isBanner;
    private final boolean isItemHighlight;
    private final boolean isMain;
    private final boolean isRequireCategoryHighlight;
    private final boolean isRequireWifi;
    private final boolean isSubItem;
    private final ImageData itemHighlightIcon;
    private final ImageData labelIcon;
    private final String labelType;
    private final int mrgsId;
    private final String paidType;
    private final float rating;
    private final String status;
    private final ImageData statusIcon;
    private final String title;
    private final int votes;

    private NativeAppwallBanner(e6 e6Var) {
        this.f9540id = e6Var.getId();
        this.description = e6Var.getDescription();
        this.title = e6Var.getTitle();
        this.bubbleId = e6Var.getBubbleId();
        this.labelType = e6Var.getLabelType();
        this.status = e6Var.getStatus();
        this.paidType = e6Var.getPaidType();
        this.mrgsId = e6Var.getMrgsId();
        this.coins = e6Var.getCoins();
        this.coinsIconBgColor = e6Var.getCoinsIconBgColor();
        this.coinsIconTextColor = e6Var.getCoinsIconTextColor();
        this.votes = e6Var.getVotes();
        this.rating = e6Var.getRating();
        this.hasNotification = e6Var.isHasNotification();
        this.isMain = e6Var.isMain();
        this.isRequireCategoryHighlight = e6Var.isRequireCategoryHighlight();
        this.isItemHighlight = e6Var.isItemHighlight();
        this.isBanner = e6Var.isBanner();
        this.isRequireWifi = e6Var.isRequireWifi();
        this.isSubItem = e6Var.isSubItem();
        this.appInstalled = e6Var.isAppInstalled();
        this.icon = e6Var.getIcon();
        this.coinsIcon = e6Var.getCoinsIcon();
        this.labelIcon = e6Var.getLabelIcon();
        this.gotoAppIcon = e6Var.getGotoAppIcon();
        this.statusIcon = e6Var.getStatusIcon();
        this.bubbleIcon = e6Var.getBubbleIcon();
        this.itemHighlightIcon = e6Var.getItemHighlightIcon();
        this.crossNotifIcon = e6Var.getCrossNotifIcon();
    }

    public static NativeAppwallBanner newBanner(e6 e6Var) {
        return new NativeAppwallBanner(e6Var);
    }

    public ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    public String getBubbleId() {
        return this.bubbleId;
    }

    public int getCoins() {
        return this.coins;
    }

    public ImageData getCoinsIcon() {
        return this.coinsIcon;
    }

    public int getCoinsIconBgColor() {
        return this.coinsIconBgColor;
    }

    public int getCoinsIconTextColor() {
        return this.coinsIconTextColor;
    }

    public ImageData getCrossNotifIcon() {
        return this.crossNotifIcon;
    }

    public String getDescription() {
        return this.description;
    }

    public ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
    }

    public ImageData getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.f9540id;
    }

    public ImageData getItemHighlightIcon() {
        return this.itemHighlightIcon;
    }

    public ImageData getLabelIcon() {
        return this.labelIcon;
    }

    public String getLabelType() {
        return this.labelType;
    }

    public int getMrgsId() {
        return this.mrgsId;
    }

    public String getPaidType() {
        return this.paidType;
    }

    public float getRating() {
        return this.rating;
    }

    public String getStatus() {
        return this.status;
    }

    public ImageData getStatusIcon() {
        return this.statusIcon;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }

    public boolean isAppInstalled() {
        return this.appInstalled;
    }

    public boolean isBanner() {
        return this.isBanner;
    }

    public boolean isHasNotification() {
        return this.hasNotification;
    }

    public boolean isItemHighlight() {
        return this.isItemHighlight;
    }

    public boolean isMain() {
        return this.isMain;
    }

    public boolean isRequireCategoryHighlight() {
        return this.isRequireCategoryHighlight;
    }

    public boolean isRequireWifi() {
        return this.isRequireWifi;
    }

    public boolean isSubItem() {
        return this.isSubItem;
    }

    public void setHasNotification(boolean z10) {
        this.hasNotification = z10;
    }
}
