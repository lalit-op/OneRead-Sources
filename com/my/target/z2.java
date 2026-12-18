package com.my.target;

import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z2 extends b {
    private float allowCloseDelay;
    private ImageData closeIcon;
    private boolean allowClose = true;
    private boolean allowBackButton = true;

    public z2() {
        this.clickArea = t0.f9849q;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public ImageData getCloseIcon() {
        return this.closeIcon;
    }

    public boolean isAllowBackButton() {
        return this.allowBackButton;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public void setAllowBackButton(boolean z10) {
        this.allowBackButton = z10;
    }

    public void setAllowClose(boolean z10) {
        this.allowClose = z10;
    }

    public void setAllowCloseDelay(float f10) {
        this.allowCloseDelay = f10;
    }

    public void setCloseIcon(ImageData imageData) {
        this.closeIcon = imageData;
    }
}
