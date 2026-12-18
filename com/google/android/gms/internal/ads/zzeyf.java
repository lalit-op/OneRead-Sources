package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import wa.u;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyf {
    public final List zza;
    public final String zzb;
    public final int zzc;
    public final String zzd;
    public final int zze;
    public final long zzf;
    public final boolean zzg;
    public final String zzh;
    public final zzeye zzi;
    public final Bundle zzj;
    public final String zzk;
    public final String zzl;

    public zzeyf(JsonReader jsonReader) throws IOException {
        List listEmptyList = Collections.emptyList();
        Bundle bundle = new Bundle();
        jsonReader.beginObject();
        String strNextString = "";
        String strNextString2 = "";
        zzeye zzeyeVar = null;
        long jNextLong = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        boolean zNextBoolean = false;
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("nofill_urls".equals(strNextName)) {
                listEmptyList = i0.c(jsonReader);
            } else if ("refresh_interval".equals(strNextName)) {
                iNextInt = jsonReader.nextInt();
            } else if ("gws_query_id".equals(strNextName)) {
                strNextString4 = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(strNextName)) {
                strNextString5 = jsonReader.nextString();
            } else if ("is_idless".equals(strNextName)) {
                zNextBoolean = jsonReader.nextBoolean();
            } else if ("response_code".equals(strNextName)) {
                iNextInt2 = jsonReader.nextInt();
            } else if ("latency".equals(strNextName)) {
                jNextLong = jsonReader.nextLong();
            } else {
                zzbaj zzbajVar = zzbar.zzhF;
                String str = strNextString3;
                u uVar = u.d;
                String str2 = strNextString;
                if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && "public_error".equals(strNextName) && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                    zzeyeVar = new zzeye(jsonReader);
                } else if ("bidding_data".equals(strNextName)) {
                    strNextString2 = jsonReader.nextString();
                } else {
                    boolean zEquals = "response_info_extras".equals(strNextName);
                    zzbap zzbapVar = uVar.f17802c;
                    if (zEquals) {
                        if (((Boolean) zzbapVar.zzb(zzbar.zzgs)).booleanValue()) {
                            try {
                                Bundle bundleA = i0.a(i0.f(jsonReader));
                                if (bundleA != null) {
                                    bundle = bundleA;
                                }
                            } catch (IOException | JSONException unused) {
                            } catch (IllegalStateException unused2) {
                                jsonReader.skipValue();
                            }
                        }
                    } else if ("adRequestPostBody".equals(strNextName)) {
                        strNextString3 = ((Boolean) zzbapVar.zzb(zzbar.zziy)).booleanValue() ? jsonReader.nextString() : strNextString3;
                        strNextString = str2;
                    } else if ("adRequestUrl".equals(strNextName) && ((Boolean) zzbapVar.zzb(zzbar.zziy)).booleanValue()) {
                        strNextString = jsonReader.nextString();
                        strNextString3 = str;
                    }
                    jsonReader.skipValue();
                }
                strNextString3 = str;
                strNextString = str2;
            }
        }
        jsonReader.endObject();
        this.zza = listEmptyList;
        this.zzc = iNextInt;
        this.zzb = strNextString4;
        this.zzd = strNextString5;
        this.zze = iNextInt2;
        this.zzf = jNextLong;
        this.zzi = zzeyeVar;
        this.zzg = zNextBoolean;
        this.zzh = strNextString2;
        this.zzj = bundle;
        this.zzk = strNextString;
        this.zzl = strNextString3;
    }
}
