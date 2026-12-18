package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class h8 extends b {
    private final long interactionTimeoutMillis;
    private final String source;

    private h8(String str, long j10) {
        this.interactionTimeoutMillis = j10;
        this.type = "shoppable";
        this.source = str;
    }

    public static h8 newBanner(String str, long j10) {
        return new h8(str, j10);
    }

    public long getInteractionTimeoutMillis() {
        return this.interactionTimeoutMillis;
    }

    public String getSource() {
        return this.source;
    }
}
