package com.my.target.common;

import com.my.target.j;
import com.my.target.mediation.AdNetworkConfig;
import com.my.target.y4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAd {
    public final j adConfig;
    private final AtomicBoolean isLoaded = new AtomicBoolean();
    public final y4.a metricFactory;

    public BaseAd(int i10, String str) {
        this.adConfig = j.newConfig(i10, str);
        this.metricFactory = y4.a(i10);
    }

    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    public boolean isLoadCalled() {
        return !this.isLoaded.compareAndSet(false, true);
    }

    public void setAdNetworkConfig(String str, AdNetworkConfig adNetworkConfig) {
        this.adConfig.setAdNetworkConfig(str, adNetworkConfig);
    }
}
