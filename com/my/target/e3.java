package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class e3 extends z2 {
    private boolean forceMediaPlayback;
    private String source;
    private float timeToReward;

    private e3() {
    }

    public static e3 fromCompanion(z0 z0Var) {
        e3 e3VarNewBanner = newBanner();
        e3VarNewBanner.setId(z0Var.getId());
        e3VarNewBanner.setSource(z0Var.getHtmlResource());
        e3VarNewBanner.getStatHolder().a(z0Var.getStatHolder(), 0.0f);
        e3VarNewBanner.trackingLink = z0Var.trackingLink;
        return e3VarNewBanner;
    }

    public static e3 newBanner() {
        return new e3();
    }

    public boolean getForceMediaPlayback() {
        return this.forceMediaPlayback;
    }

    public String getSource() {
        return this.source;
    }

    public float getTimeToReward() {
        return this.timeToReward;
    }

    public void setForceMediaPlayback(boolean z10) {
        this.forceMediaPlayback = z10;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimeToReward(float f10) {
        this.timeToReward = f10;
    }
}
