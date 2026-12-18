package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import qb.g;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdyd implements zzfcd {
    protected final Context zza;
    protected final String zzb;
    protected final zzbtz zzc;

    public zzdyd(Context context, String str, zzbtz zzbtzVar, int i10, byte[] bArr) {
        this.zza = context;
        this.zzb = str;
        this.zzc = zzbtzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfcd
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzdyc zza(zzdyb zzdybVar) throws zzdtf {
        HttpURLConnection httpURLConnection;
        InputStreamReader inputStreamReader;
        String str = zzdybVar.zza;
        int i10 = zzdybVar.zzb;
        Map map = zzdybVar.zzc;
        byte[] bArr = zzdybVar.zzd;
        String str2 = zzdybVar.zze;
        q.B.f17166j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = true;
        try {
            zzdyc zzdycVar = new zzdyc();
            zzbza.zzi("SDK version: " + this.zzb);
            zzbza.zze("AdRequestServiceImpl: Sending request: " + str);
            URL url = new URL(str);
            HashMap map2 = new HashMap();
            int i11 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    try {
                        q.B.f17160c.u(this.zza, this.zzb, httpURLConnection, i10);
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        int length = bArr.length;
                        BufferedOutputStream bufferedOutputStream = null;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(z10);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bArr);
                                    g.a(bufferedOutputStream2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    g.a(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        zzbyz zzbyzVar = new zzbyz(null);
                        zzbyzVar.zzc(httpURLConnection, bArr);
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                                str2 = str2;
                            }
                        }
                        String str3 = str2;
                        zzbyzVar.zze(httpURLConnection, responseCode);
                        zzdycVar.zza = responseCode;
                        zzdycVar.zzb = map2;
                        zzdycVar.zzc = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader2 = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    q qVar = q.B;
                                    h1 h1Var = qVar.f17160c;
                                    StringBuilder sb2 = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i12 = inputStreamReader2.read(cArr);
                                        if (i12 == -1) {
                                            break;
                                        }
                                        sb2.append(cArr, 0, i12);
                                    }
                                    String string = sb2.toString();
                                    g.a(inputStreamReader2);
                                    zzbyzVar.zzg(string);
                                    zzdycVar.zzc = string;
                                    if (TextUtils.isEmpty(string)) {
                                        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzeZ)).booleanValue()) {
                                            throw new zzdtf(3);
                                        }
                                    }
                                    qVar.f17166j.getClass();
                                    zzdycVar.zzd = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStreamReader = inputStreamReader2;
                                    g.a(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                zzbza.zzj("Received error HTTP response code: " + responseCode);
                                throw new zzdtf(1, "Received error HTTP response code: " + responseCode);
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                zzbza.zzj("No location header to follow redirect.");
                                throw new zzdtf(1, "No location header to follow redirect");
                            }
                            URL url2 = new URL(headerField);
                            i11++;
                            if (i11 > ((Integer) u.d.f17802c.zzb(zzbar.zzeB)).intValue()) {
                                zzbza.zzj("Too many redirects.");
                                throw new zzdtf(1, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            url = url2;
                            str2 = str3;
                            z10 = true;
                        }
                    } catch (zzdtf e4) {
                        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzhG)).booleanValue()) {
                            throw e4;
                        }
                        q.B.f17166j.getClass();
                        zzdycVar.zzd = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    }
                } catch (Throwable th6) {
                    httpURLConnection.disconnect();
                    throw th6;
                }
            }
            httpURLConnection.disconnect();
            return zzdycVar;
        } catch (IOException e10) {
            String strConcat = "Error while connecting to ad server: ".concat(String.valueOf(e10.getMessage()));
            zzbza.zzj(strConcat);
            throw new zzdtf(1, strConcat, e10);
        }
    }
}
