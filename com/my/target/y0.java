package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class y0 extends x0 {
    public y0(p pVar, j jVar, Context context) {
        super(pVar, jVar, context);
    }

    public static y0 a(p pVar, j jVar, Context context) {
        return new y0(pVar, jVar, context);
    }

    public final VideoData b(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("src");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (!TextUtils.isEmpty(strOptString) && iOptInt > 0 && iOptInt2 > 0) {
            VideoData videoDataNewVideoData = VideoData.newVideoData(strOptString, iOptInt, iOptInt2);
            videoDataNewVideoData.setBitrate(jSONObject.optInt("bitrate"));
            if (!videoDataNewVideoData.getUrl().endsWith(VideoData.M3U8) || n4.b()) {
                return videoDataNewVideoData;
            }
            c9.a("CommonVideoParser: HLS Video does not supported, add com.google.android.exoplayer:exoplayer-hls dependency to play HLS video ");
            return null;
        }
        a("Bad value", "bad mediafile object, src = " + strOptString + ", width = " + iOptInt + ", height = " + iOptInt2, str);
        return null;
    }

    public boolean e(JSONObject jSONObject, k4<VideoData> k4Var) {
        VideoData videoDataChooseBest;
        VideoData videoDataB;
        if (d(jSONObject, k4Var)) {
            return true;
        }
        float duration = k4Var.getDuration();
        if (duration <= 0.0f) {
            a("Bad value", "wrong videoBanner duration " + duration, k4Var.getId());
            return false;
        }
        k4Var.setCloseActionText(jSONObject.optString("closeActionText", "Close"));
        k4Var.setReplayActionText(jSONObject.optString("replayActionText", k4Var.getReplayActionText()));
        k4Var.setCloseDelayActionText(jSONObject.optString("closeDelayActionText", k4Var.getCloseDelayActionText()));
        Boolean boolK = this.f10008a.k();
        k4Var.setAutoMute(boolK != null ? boolK.booleanValue() : jSONObject.optBoolean("automute", k4Var.isAutoMute()));
        k4Var.setShowPlayerControls(jSONObject.optBoolean("showPlayerControls", k4Var.isShowPlayerControls()));
        Boolean boolL = this.f10008a.l();
        k4Var.setAutoPlay(boolL != null ? boolL.booleanValue() : jSONObject.optBoolean("autoplay", k4Var.isAutoPlay()));
        k4Var.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", k4Var.isHasCtaButton()));
        a(jSONObject, k4Var);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shoppable");
        if (jSONObjectOptJSONObject != null) {
            k4Var.setShoppableBanner(f(jSONObjectOptJSONObject, k4Var));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("shoppableAdsData");
        if (jSONObjectOptJSONObject2 != null) {
            k4Var.setShoppableAdsData(g8.a(this.f10008a, this.f10009b, this.f10010c).a(jSONObjectOptJSONObject2, k4Var.getId()));
        }
        c(jSONObject, k4Var);
        String strOptString = jSONObject.optString("previewLink");
        if (!TextUtils.isEmpty(strOptString)) {
            k4Var.setPreview(ImageData.newImageData(strOptString, jSONObject.optInt("previewWidth"), jSONObject.optInt("previewHeight")));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            c9.a("CommonVideoParser: Mediafiles array is empty");
            a("Required field", "unable to find mediaFiles in MediaBanner", k4Var.getId());
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject3 != null && (videoDataB = b(jSONObjectOptJSONObject3, k4Var.getId())) != null) {
                arrayList.add(videoDataB);
            }
        }
        if (arrayList.size() <= 0 || (videoDataChooseBest = VideoData.chooseBest(arrayList, this.f10009b.getVideoQuality())) == null) {
            return false;
        }
        k4Var.setMediaData(videoDataChooseBest);
        return true;
    }

    public final h8 f(JSONObject jSONObject, k4 k4Var) {
        int iOptInt;
        String strOptString = jSONObject.optString("src");
        if (TextUtils.isEmpty(strOptString)) {
            c9.a("CommonVideoParser: encoded shoppable source is empty or null");
            return null;
        }
        try {
            String str = new String(Base64.decode(strOptString, 0));
            int i10 = 2;
            if (jSONObject.has("interactionTimeout")) {
                iOptInt = jSONObject.optInt("interactionTimeout");
            } else {
                a("Bad value", "Shoppable banner hasn't interactionTimeout", k4Var.getId());
                iOptInt = 2;
            }
            if (iOptInt < 0) {
                a("Bad value", "Shoppable banner has invalid interactionTimeout", k4Var.getId());
            } else {
                i10 = iOptInt;
            }
            h8 h8VarNewBanner = h8.newBanner(str, (long) (Math.min(i10, k4Var.getDuration()) * 1000.0f));
            this.d.a(jSONObject, h8VarNewBanner);
            return h8VarNewBanner;
        } catch (Exception e4) {
            c9.a("CommonVideoParser: shoppable source parsing is ended with exception - " + e4);
            a("Bad value", "Shoppable banner has invalid or empty source", k4Var.getId());
            return null;
        }
    }
}
