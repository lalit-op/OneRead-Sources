package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ShareButtonData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a0 extends x0 {
    public a0(p pVar, j jVar, Context context) {
        super(pVar, jVar, context);
    }

    public static a0 a(p pVar, j jVar, Context context) {
        return new a0(pVar, jVar, context);
    }

    public final void e(JSONObject jSONObject, k4<? extends l4<String>> k4Var) {
        a(jSONObject, k4Var);
        Boolean boolH = this.f10008a.h();
        k4Var.setAllowSeek(boolH != null ? boolH.booleanValue() : jSONObject.optBoolean("allowSeek", k4Var.isAllowSeek()));
        Boolean boolI = this.f10008a.i();
        k4Var.setAllowSkip(boolI != null ? boolI.booleanValue() : jSONObject.optBoolean("allowSkip", k4Var.isAllowSkip()));
        Boolean boolJ = this.f10008a.j();
        k4Var.setAllowTrackChange(boolJ != null ? boolJ.booleanValue() : jSONObject.optBoolean("allowTrackChange", k4Var.isAllowTrackChange()));
    }

    public boolean f(JSONObject jSONObject, k4<AudioData> k4Var) {
        if (d(jSONObject, k4Var)) {
            return true;
        }
        float fOptDouble = (float) jSONObject.optDouble("duration", 0.0d);
        if (fOptDouble <= 0.0f) {
            a("Required field", "unable to set duration " + fOptDouble, k4Var.getId());
            return false;
        }
        k4Var.setAutoPlay(jSONObject.optBoolean("autoplay", k4Var.isAutoPlay()));
        k4Var.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", k4Var.isHasCtaButton()));
        k4Var.setAdText(jSONObject.optString("adText", k4Var.getAdText()));
        e(jSONObject, k4Var);
        c(jSONObject, k4Var);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("shareButtons");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    ShareButtonData shareButtonDataNewData = ShareButtonData.newData();
                    shareButtonDataNewData.setName(jSONObjectOptJSONObject.optString("name"));
                    shareButtonDataNewData.setUrl(jSONObjectOptJSONObject.optString("url"));
                    shareButtonDataNewData.setImageUrl(jSONObjectOptJSONObject.optString("imageUrl"));
                    k4Var.addShareButtonData(shareButtonDataNewData);
                }
            }
        }
        return g(jSONObject, k4Var);
    }

    public final boolean g(JSONObject jSONObject, k4<AudioData> k4Var) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            c9.a("AudioBannerParser: Mediafiles array is empty");
            return false;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("src");
                if (!TextUtils.isEmpty(strOptString)) {
                    AudioData audioDataNewAudioData = AudioData.newAudioData(strOptString);
                    audioDataNewAudioData.setBitrate(jSONObjectOptJSONObject.optInt("bitrate"));
                    k4Var.setMediaData(audioDataNewAudioData);
                    return true;
                }
                a("Bad value", a.a.d("bad mediafile object, src = ", strOptString), k4Var.getId());
            }
        }
        return false;
    }
}
