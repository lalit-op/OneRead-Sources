package com.my.target.common.models;

import com.my.target.c9;
import com.my.target.l4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoData extends l4<String> {
    public static final String M3U8 = ".m3u8";
    private int bitrate;
    private final boolean cacheable;

    private VideoData(String str, int i10, int i11) {
        super(str);
        this.width = i10;
        this.height = i11;
        this.cacheable = !this.url.endsWith(M3U8);
    }

    public static VideoData chooseBest(List<VideoData> list, int i10) {
        VideoData videoData = null;
        int i11 = 0;
        for (VideoData videoData2 : list) {
            int height = videoData2.getHeight();
            if (videoData == null || ((height <= i10 && i11 > i10) || ((height <= i10 && height > i11) || (height > i10 && height < i11)))) {
                videoData = videoData2;
                i11 = height;
            }
        }
        c9.a("VideoData: Accepted videoData quality = " + i11 + "p");
        return videoData;
    }

    public static VideoData newVideoData(String str, int i10, int i11) {
        return new VideoData(str, i10, i11);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public boolean isCacheable() {
        return this.cacheable;
    }

    public void setBitrate(int i10) {
        this.bitrate = i10;
    }
}
