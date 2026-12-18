package com.my.target.ads;

/* JADX INFO: loaded from: classes2.dex */
public class Reward {
    public static final String DEFAULT = "default";
    public final String type;

    private Reward(String str) {
        this.type = str;
    }

    public static Reward getDefault() {
        return new Reward(DEFAULT);
    }
}
