package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f7172c = new Bundle();

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    public n(JsonReader jsonReader) throws IOException {
        byte b10;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            int iHashCode = strNextName.hashCode();
            if (iHashCode != -995427962) {
                if (iHashCode == -271442291 && strNextName.equals("signal_dictionary")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (strNextName.equals("params")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                strNextString = jsonReader.nextString();
            } else if (b10 != 1) {
                jsonReader.skipValue();
            } else {
                map = new HashMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    map.put(jsonReader.nextName(), jsonReader.nextString());
                }
                jsonReader.endObject();
            }
        }
        this.f7170a = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f7172c.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }
}
