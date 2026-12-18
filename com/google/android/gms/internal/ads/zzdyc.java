package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import qb.g;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdyc {
    public int zza = 0;
    public Map zzb = new HashMap();
    public String zzc = "";
    public long zzd = -1;

    public static zzdyc zza(Reader reader) {
        try {
            try {
                JsonReader jsonReader = new JsonReader(reader);
                HashMap map = new HashMap();
                String strNextString = "";
                jsonReader.beginObject();
                long jNextLong = -1;
                int iNextInt = 0;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    if ("response".equals(strNextName)) {
                        iNextInt = jsonReader.nextInt();
                    } else if ("body".equals(strNextName)) {
                        strNextString = jsonReader.nextString();
                    } else if ("latency".equals(strNextName)) {
                        jNextLong = jsonReader.nextLong();
                    } else if ("headers".equals(strNextName)) {
                        map = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            map.put(jsonReader.nextName(), i0.c(jsonReader));
                        }
                        jsonReader.endObject();
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                zzdyc zzdycVar = new zzdyc();
                zzdycVar.zza = iNextInt;
                if (strNextString != null) {
                    zzdycVar.zzc = strNextString;
                }
                zzdycVar.zzd = jNextLong;
                zzdycVar.zzb = map;
                g.a(reader);
                return zzdycVar;
            } catch (IOException | AssertionError | IllegalStateException | NumberFormatException e4) {
                throw new zzeyg("Unable to parse Response", e4);
            }
        } catch (Throwable th2) {
            g.a(reader);
            throw th2;
        }
    }
}
