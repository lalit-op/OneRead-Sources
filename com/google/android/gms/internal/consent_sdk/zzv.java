package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import cd.c;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.Executor;
import sg.a;
import sg.b;
import sg.d;
import sg.e;
import sg.g;

/* JADX INFO: loaded from: classes2.dex */
final class zzv {
    private final Application zza;
    private final zzac zzb;
    private final Handler zzc;
    private final Executor zzd;
    private final zzam zze;
    private final zzba zzf;
    private final zzn zzg;
    private final zzz zzh;
    private final zzh zzi;

    public zzv(Application application, zzac zzacVar, Handler handler, Executor executor, zzam zzamVar, zzba zzbaVar, zzn zznVar, zzz zzzVar, zzh zzhVar) {
        this.zza = application;
        this.zzb = zzacVar;
        this.zzc = handler;
        this.zzd = executor;
        this.zze = zzamVar;
        this.zzf = zzbaVar;
        this.zzg = zznVar;
        this.zzh = zzzVar;
        this.zzi = zzhVar;
    }

    private final zzbw zzd(zzbu zzbuVar) throws zzj {
        String str;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://fundingchoicesmessages.google.com/a/consent").openConnection();
            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(this.zza));
            httpURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            try {
                JsonWriter jsonWriter = new JsonWriter(outputStreamWriter);
                try {
                    jsonWriter.beginObject();
                    String str2 = zzbuVar.zza;
                    if (str2 != null) {
                        jsonWriter.name("admob_app_id");
                        jsonWriter.value(str2);
                    }
                    Boolean bool = zzbuVar.zzb;
                    if (bool != null) {
                        jsonWriter.name("is_lat");
                        jsonWriter.value(bool.booleanValue());
                    }
                    String str3 = zzbuVar.zzc;
                    if (str3 != null) {
                        jsonWriter.name("adid");
                        jsonWriter.value(str3);
                    }
                    zzbq zzbqVar = zzbuVar.zzd;
                    if (zzbqVar != null) {
                        jsonWriter.name("device_info");
                        jsonWriter.beginObject();
                        int i10 = zzbqVar.zzc;
                        if (i10 != 1) {
                            jsonWriter.name("os_type");
                            if (i10 == 0) {
                                throw null;
                            }
                            zzbp zzbpVar = zzbp.DEBUG_PARAM_UNKNOWN;
                            jsonWriter.value(i10 + (-1) != 0 ? "ANDROID" : "UNKNOWN");
                        }
                        String str4 = zzbqVar.zza;
                        if (str4 != null) {
                            jsonWriter.name("model");
                            jsonWriter.value(str4);
                        }
                        Integer num = zzbqVar.zzb;
                        if (num != null) {
                            jsonWriter.name("android_api_level");
                            jsonWriter.value(num);
                        }
                        jsonWriter.endObject();
                    }
                    String str5 = zzbuVar.zze;
                    if (str5 != null) {
                        jsonWriter.name("language_code");
                        jsonWriter.value(str5);
                    }
                    Boolean bool2 = zzbuVar.zzf;
                    if (bool2 != null) {
                        jsonWriter.name("tag_for_under_age_of_consent");
                        jsonWriter.value(bool2.booleanValue());
                    }
                    Map<String, String> map = zzbuVar.zzg;
                    if (!map.isEmpty()) {
                        jsonWriter.name("stored_infos_map");
                        jsonWriter.beginObject();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            jsonWriter.name(entry.getKey());
                            jsonWriter.value(entry.getValue());
                        }
                        jsonWriter.endObject();
                    }
                    zzbs zzbsVar = zzbuVar.zzh;
                    if (zzbsVar != null) {
                        jsonWriter.name("screen_info");
                        jsonWriter.beginObject();
                        Integer num2 = zzbsVar.zza;
                        if (num2 != null) {
                            jsonWriter.name("width");
                            jsonWriter.value(num2);
                        }
                        Integer num3 = zzbsVar.zzb;
                        if (num3 != null) {
                            jsonWriter.name("height");
                            jsonWriter.value(num3);
                        }
                        Double d = zzbsVar.zzc;
                        if (d != null) {
                            jsonWriter.name("density");
                            jsonWriter.value(d);
                        }
                        List<zzbr> list = zzbsVar.zzd;
                        if (!list.isEmpty()) {
                            jsonWriter.name("screen_insets");
                            jsonWriter.beginArray();
                            for (zzbr zzbrVar : list) {
                                jsonWriter.beginObject();
                                Integer num4 = zzbrVar.zza;
                                if (num4 != null) {
                                    jsonWriter.name("top");
                                    jsonWriter.value(num4);
                                }
                                Integer num5 = zzbrVar.zzb;
                                if (num5 != null) {
                                    jsonWriter.name("left");
                                    jsonWriter.value(num5);
                                }
                                Integer num6 = zzbrVar.zzc;
                                if (num6 != null) {
                                    jsonWriter.name("right");
                                    jsonWriter.value(num6);
                                }
                                Integer num7 = zzbrVar.zzd;
                                if (num7 != null) {
                                    jsonWriter.name("bottom");
                                    jsonWriter.value(num7);
                                }
                                jsonWriter.endObject();
                            }
                            jsonWriter.endArray();
                        }
                        jsonWriter.endObject();
                    }
                    zzbo zzboVar = zzbuVar.zzi;
                    if (zzboVar != null) {
                        jsonWriter.name("app_info");
                        jsonWriter.beginObject();
                        String str6 = zzboVar.zza;
                        if (str6 != null) {
                            jsonWriter.name("package_name");
                            jsonWriter.value(str6);
                        }
                        String str7 = zzboVar.zzb;
                        if (str7 != null) {
                            jsonWriter.name("publisher_display_name");
                            jsonWriter.value(str7);
                        }
                        String str8 = zzboVar.zzc;
                        if (str8 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str8);
                        }
                        jsonWriter.endObject();
                    }
                    zzbt zzbtVar = zzbuVar.zzj;
                    if (zzbtVar != null) {
                        jsonWriter.name("sdk_info");
                        jsonWriter.beginObject();
                        String str9 = zzbtVar.zza;
                        if (str9 != null) {
                            jsonWriter.name("version");
                            jsonWriter.value(str9);
                        }
                        jsonWriter.endObject();
                    }
                    List<zzbp> list2 = zzbuVar.zzk;
                    if (!list2.isEmpty()) {
                        jsonWriter.name("debug_params");
                        jsonWriter.beginArray();
                        for (zzbp zzbpVar2 : list2) {
                            zzbp zzbpVar3 = zzbp.DEBUG_PARAM_UNKNOWN;
                            int iOrdinal = zzbpVar2.ordinal();
                            if (iOrdinal == 0) {
                                str = "DEBUG_PARAM_UNKNOWN";
                            } else if (iOrdinal == 1) {
                                str = "ALWAYS_SHOW";
                            } else if (iOrdinal == 2) {
                                str = "GEO_OVERRIDE_EEA";
                            } else if (iOrdinal == 3) {
                                str = "GEO_OVERRIDE_NON_EEA";
                            } else if (iOrdinal == 4) {
                                str = "PREVIEWING_DEBUG_MESSAGES";
                            }
                            jsonWriter.value(str);
                        }
                        jsonWriter.endArray();
                    }
                    jsonWriter.endObject();
                    jsonWriter.close();
                    outputStreamWriter.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 200) {
                        String next = new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(next).length() + 31);
                        sb2.append("Http error code - ");
                        sb2.append(responseCode);
                        sb2.append(".\n");
                        sb2.append(next);
                        throw new IOException(sb2.toString());
                    }
                    String headerField = httpURLConnection.getHeaderField("x-ump-using-header");
                    if (headerField != null) {
                        zzbw zzbwVarZza = zzbw.zza(new JsonReader(new StringReader(headerField)));
                        zzbwVarZza.zza = new Scanner(httpURLConnection.getInputStream()).useDelimiter("\\A").next();
                        return zzbwVarZza;
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader.readLine();
                        JsonReader jsonReader = new JsonReader(bufferedReader);
                        try {
                            zzbw zzbwVarZza2 = zzbw.zza(jsonReader);
                            jsonReader.close();
                            bufferedReader.close();
                            return zzbwVarZza2;
                        } catch (Throwable th2) {
                            try {
                                jsonReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    try {
                        jsonWriter.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                }
                throw th8;
            }
        } catch (SocketTimeoutException e4) {
            throw new zzj(4, "The server timed out.", e4);
        } catch (IOException e10) {
            throw new zzj(2, "Error making request.", e10);
        }
    }

    public final /* synthetic */ void zza(final c.b bVar) {
        Handler handler = this.zzc;
        bVar.getClass();
        handler.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzu
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                b bVar2 = (b) bVar;
                g gVar = bVar2.f16085c;
                if (gVar.f16091a != null) {
                    fd.b bVarC = fd.b.C();
                    int consentStatus = gVar.f16091a.getConsentStatus();
                    if (consentStatus == 1) {
                        str = "NOT_REQUIRED";
                    } else if (consentStatus != 2) {
                        str = consentStatus != 3 ? "UNKNOWN" : "OBTAINED";
                    } else {
                        str = "REQUIRED";
                    }
                    String strConcat = "ConsentManager ConsentStatus:".concat(str);
                    Context context = bVar2.f16083a;
                    bVarC.getClass();
                    fd.b.O(strConcat);
                    int consentStatus2 = gVar.f16091a.getConsentStatus();
                    a aVar = bVar2.f16084b;
                    if (consentStatus2 == 1 || gVar.f16091a.getConsentStatus() == 3) {
                        if (aVar != null) {
                            aVar.c();
                            return;
                        }
                        return;
                    }
                    fd.b bVarC2 = fd.b.C();
                    String str2 = "ConsentManager isFormAvailable:" + gVar.f16091a.isConsentFormAvailable();
                    bVarC2.getClass();
                    fd.b.O(str2);
                    if (gVar.f16091a.isConsentFormAvailable()) {
                        try {
                            zzd.zza(context).zzc().zza(new d(gVar, aVar), new e(context, aVar));
                        } catch (Throwable th2) {
                            fd.b.C().getClass();
                            fd.b.Q(th2);
                            if (aVar != null) {
                                th2.getMessage();
                                aVar.c();
                            }
                        }
                    }
                }
            }
        });
    }

    public final void zzb(Activity activity, cd.d dVar, final c.b bVar, final c.a aVar) {
        try {
            cd.a aVar2 = dVar.f5102b;
            if (aVar2 == null || !aVar2.f5098a) {
                String strZza = zzbx.zza(this.zza);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 95);
                sb2.append("Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"");
                sb2.append(strZza);
                sb2.append("\") to set this as a debug device.");
                Log.i("UserMessagingPlatform", sb2.toString());
            }
            zzaa zzaaVarZza = new zzy(this.zzh, zzd(this.zzg.zzd(activity, dVar))).zza();
            this.zze.zzf(zzaaVarZza.zza);
            this.zzf.zzb(zzaaVarZza.zzb);
            this.zzi.zza().execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzr
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(bVar);
                }
            });
        } catch (zzj e4) {
            this.zzc.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzs
                @Override // java.lang.Runnable
                public final void run() {
                    ((sg.c) aVar).a(e4.zza());
                }
            });
        } catch (RuntimeException e10) {
            String strValueOf = String.valueOf(Log.getStackTraceString(e10));
            final zzj zzjVar = new zzj(1, strValueOf.length() != 0 ? "Caught exception when trying to request consent info update: ".concat(strValueOf) : new String("Caught exception when trying to request consent info update: "));
            this.zzc.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzt
                @Override // java.lang.Runnable
                public final void run() {
                    ((sg.c) aVar).a(zzjVar.zza());
                }
            });
        }
    }

    public final void zzc(final Activity activity, final cd.d dVar, final c.b bVar, final c.a aVar) {
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.zzq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(activity, dVar, bVar, aVar);
            }
        });
    }
}
