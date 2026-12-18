package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import wa.s;

/* JADX INFO: loaded from: classes2.dex */
public class zzbzf implements zzbys {
    private final String zza;

    public zzbzf() {
        this.zza = null;
    }

    public zzbzf(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public boolean zza(String str) {
        String str2;
        boolean z10 = false;
        try {
            zzbza.zze("Pinging URL: " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                zzbyt zzbytVar = s.f17771f.f17772a;
                String str3 = this.zza;
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setReadTimeout(60000);
                if (str3 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str3);
                }
                httpURLConnection.setUseCaches(false);
                zzbyz zzbyzVar = new zzbyz(null);
                zzbyzVar.zzc(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                zzbyzVar.zze(httpURLConnection, responseCode);
                if (responseCode < 200 || responseCode >= 300) {
                    zzbza.zzj("Received non-success response code " + responseCode + " from pinging URL: " + str);
                } else {
                    z10 = true;
                }
                return z10;
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e4) {
            e = e4;
            str2 = "Error while pinging URL: " + str + ". " + e.getMessage();
            zzbza.zzj(str2);
        } catch (IndexOutOfBoundsException e10) {
            str2 = "Error while parsing ping URL: " + str + ". " + e10.getMessage();
            zzbza.zzj(str2);
        } catch (RuntimeException e11) {
            e = e11;
            str2 = "Error while pinging URL: " + str + ". " + e.getMessage();
            zzbza.zzj(str2);
        }
    }
}
