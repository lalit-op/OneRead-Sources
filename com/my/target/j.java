package com.my.target;

import com.my.target.common.CustomParams;
import com.my.target.mediation.AdNetworkConfig;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private int bannersCount;
    private String bidId;
    private volatile String format;
    private int slotId;
    private final CustomParams customParams = new CustomParams();
    private final Map<String, AdNetworkConfig> adNetworkConfigs = Collections.synchronizedMap(new HashMap());
    private long cachePeriod = 86400000;
    private boolean mediationEnabled = true;
    private boolean refreshAd = true;
    private int videoQuality = 360;
    private int cachePolicy = 0;

    private j(int i10, String str) {
        this.slotId = i10;
        this.format = str;
    }

    public static j newConfig(int i10, String str) {
        return new j(i10, str);
    }

    public AdNetworkConfig getAdNetworkConfig(String str) {
        return this.adNetworkConfigs.get(str.toLowerCase());
    }

    public Collection<AdNetworkConfig> getAdNetworkConfigs() {
        return this.adNetworkConfigs.values();
    }

    public int getBannersCount() {
        return this.bannersCount;
    }

    public String getBidId() {
        return this.bidId;
    }

    public long getCachePeriod() {
        return this.cachePeriod;
    }

    public int getCachePolicy() {
        return this.cachePolicy;
    }

    public CustomParams getCustomParams() {
        return this.customParams;
    }

    public String getFormat() {
        return this.format;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public int getVideoQuality() {
        return this.videoQuality;
    }

    public boolean isMediationEnabled() {
        return this.mediationEnabled;
    }

    public boolean isRefreshAd() {
        return this.refreshAd;
    }

    public void setAdNetworkConfig(String str, AdNetworkConfig adNetworkConfig) {
        this.adNetworkConfigs.put(str.toLowerCase(), adNetworkConfig);
    }

    public void setBannersCount(int i10) {
        this.bannersCount = i10;
    }

    public void setBidId(String str) {
        this.bidId = str;
    }

    public void setCachePeriod(long j10) {
        if (j10 < 0) {
            this.cachePeriod = 0L;
        } else {
            this.cachePeriod = j10;
        }
    }

    public void setCachePolicy(int i10) {
        this.cachePolicy = i10;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setMediationEnabled(boolean z10) {
        this.mediationEnabled = z10;
    }

    public void setRefreshAd(boolean z10) {
        this.refreshAd = z10;
    }

    public void setSlotId(int i10) {
        this.slotId = i10;
    }

    public void setVideoQuality(int i10) {
        this.videoQuality = i10;
    }
}
