package com.iab.omid.library.corpmailru.adsession.media;

import com.iab.omid.library.corpmailru.d.c;
import com.iab.omid.library.corpmailru.d.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f8666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8667c;
    private final Position d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f8665a = z10;
        this.f8666b = f10;
        this.f8667c = z11;
        this.d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z10, Position position) {
        e.a(position, "Position is null");
        return new VastProperties(false, null, z10, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f10, boolean z10, Position position) {
        e.a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f10), z10, position);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f8665a);
            if (this.f8665a) {
                jSONObject.put("skipOffset", this.f8666b);
            }
            jSONObject.put("autoPlay", this.f8667c);
            jSONObject.put("position", this.d);
        } catch (JSONException e4) {
            c.a("VastProperties: JSON error", e4);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.d;
    }

    public Float getSkipOffset() {
        return this.f8666b;
    }

    public boolean isAutoPlay() {
        return this.f8667c;
    }

    public boolean isSkippable() {
        return this.f8665a;
    }
}
