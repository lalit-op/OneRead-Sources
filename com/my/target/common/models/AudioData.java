package com.my.target.common.models;

import com.my.target.l4;

/* JADX INFO: loaded from: classes2.dex */
public final class AudioData extends l4<String> {
    private int bitrate;

    private AudioData(String str) {
        super(str);
    }

    public static AudioData newAudioData(String str) {
        return new AudioData(str);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public void setBitrate(int i10) {
        this.bitrate = i10;
    }
}
