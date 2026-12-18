package com.my.target;

import com.my.target.common.models.AudioData;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.ShareButtonData;
import com.my.target.common.models.VideoData;
import com.my.target.l4;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class k4<T extends l4> extends b {
    private String adText;
    private T mediaData;
    private ImageData preview;
    private final ArrayList<z0> companionBanners = new ArrayList<>();
    private final ArrayList<ShareButtonData> shareButtonDatas = new ArrayList<>();
    private h8 shoppableBanner = null;
    private f8 shoppableAdsData = null;
    private String closeActionText = "Close";
    private String replayActionText = "Replay";
    private String closeDelayActionText = "Ad can be skipped after %ds";
    private boolean autoMute = false;
    private boolean autoPlay = true;
    private boolean hasCtaButton = true;
    private boolean allowReplay = true;
    private boolean showPlayerControls = true;
    private boolean allowClose = true;
    private boolean allowSeek = false;
    private boolean allowSkip = false;
    private boolean allowTrackChange = false;
    private boolean allowPause = true;
    private float allowCloseDelay = 0.0f;
    private float point = -1.0f;
    private float pointP = -1.0f;
    private int mediaSectionType = 0;

    private k4() {
    }

    public static k4<AudioData> newAudioBanner() {
        return newBanner();
    }

    public static <T extends l4> k4<T> newBanner() {
        return new k4<>();
    }

    public static k4<VideoData> newVideoBanner() {
        return newBanner();
    }

    public void addCompanion(z0 z0Var) {
        this.companionBanners.add(z0Var);
    }

    public void addShareButtonData(ShareButtonData shareButtonData) {
        this.shareButtonDatas.add(shareButtonData);
    }

    public String getAdText() {
        return this.adText;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public String getCloseActionText() {
        return this.closeActionText;
    }

    public String getCloseDelayActionText() {
        return this.closeDelayActionText;
    }

    public ArrayList<z0> getCompanionBanners() {
        return new ArrayList<>(this.companionBanners);
    }

    @Override // com.my.target.b
    public int getHeight() {
        T t = this.mediaData;
        if (t != null) {
            return t.getHeight();
        }
        return 0;
    }

    public T getMediaData() {
        return this.mediaData;
    }

    public int getMediaSectionType() {
        return this.mediaSectionType;
    }

    public float getPoint() {
        return this.point;
    }

    public float getPointP() {
        return this.pointP;
    }

    public ImageData getPreview() {
        return this.preview;
    }

    public String getReplayActionText() {
        return this.replayActionText;
    }

    public ArrayList<ShareButtonData> getShareButtonDatas() {
        return new ArrayList<>(this.shareButtonDatas);
    }

    public f8 getShoppableAdsData() {
        return this.shoppableAdsData;
    }

    public h8 getShoppableBanner() {
        return this.shoppableBanner;
    }

    @Override // com.my.target.b
    public int getWidth() {
        T t = this.mediaData;
        if (t != null) {
            return t.getWidth();
        }
        return 0;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public boolean isAllowPause() {
        return this.allowPause;
    }

    public boolean isAllowReplay() {
        return this.allowReplay;
    }

    public boolean isAllowSeek() {
        return this.allowSeek;
    }

    public boolean isAllowSkip() {
        return this.allowSkip;
    }

    public boolean isAllowTrackChange() {
        return this.allowTrackChange;
    }

    public boolean isAutoMute() {
        return this.autoMute;
    }

    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    public boolean isHasCtaButton() {
        return this.hasCtaButton;
    }

    public boolean isShowPlayerControls() {
        return this.showPlayerControls;
    }

    public void setAdText(String str) {
        this.adText = str;
    }

    public void setAllowClose(boolean z10) {
        this.allowClose = z10;
    }

    public void setAllowCloseDelay(float f10) {
        this.allowCloseDelay = f10;
    }

    public void setAllowPause(boolean z10) {
        this.allowPause = z10;
    }

    public void setAllowReplay(boolean z10) {
        this.allowReplay = z10;
    }

    public void setAllowSeek(boolean z10) {
        this.allowSeek = z10;
    }

    public void setAllowSkip(boolean z10) {
        this.allowSkip = z10;
    }

    public void setAllowTrackChange(boolean z10) {
        this.allowTrackChange = z10;
    }

    public void setAutoMute(boolean z10) {
        this.autoMute = z10;
    }

    public void setAutoPlay(boolean z10) {
        this.autoPlay = z10;
    }

    public void setCloseActionText(String str) {
        this.closeActionText = str;
    }

    public void setCloseDelayActionText(String str) {
        this.closeDelayActionText = str;
    }

    public void setHasCtaButton(boolean z10) {
        this.hasCtaButton = z10;
    }

    public void setMediaData(T t) {
        this.mediaData = t;
    }

    public void setMediaSectionType(int i10) {
        this.mediaSectionType = i10;
    }

    public void setPoint(float f10) {
        this.point = f10;
    }

    public void setPointP(float f10) {
        this.pointP = f10;
    }

    public void setPreview(ImageData imageData) {
        this.preview = imageData;
    }

    public void setReplayActionText(String str) {
        this.replayActionText = str;
    }

    public void setShoppableAdsData(f8 f8Var) {
        this.shoppableAdsData = f8Var;
    }

    public void setShoppableBanner(h8 h8Var) {
        this.shoppableBanner = h8Var;
    }

    public void setShowPlayerControls(boolean z10) {
        this.showPlayerControls = z10;
    }
}
