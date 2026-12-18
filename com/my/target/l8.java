package com.my.target;

/* JADX INFO: loaded from: classes2.dex */
public class l8 extends b {
    private String mraidJs;
    private String source;
    private int timeout = 60;

    private l8() {
    }

    public static l8 newBanner() {
        return new l8();
    }

    public String getMraidJs() {
        return this.mraidJs;
    }

    public String getSource() {
        return this.source;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setMraidJs(String str) {
        this.mraidJs = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTimeout(int i10) {
        this.timeout = i10;
    }
}
