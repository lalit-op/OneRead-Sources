package com.google.android.gms.ads.identifier;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.ads_identifier.zzi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f7029a;

    public a(HashMap map) {
        this.f7029a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String string;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Map map = this.f7029a;
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        String string2 = builderBuildUpon.build().toString();
        try {
            try {
                zzi.zzb(263);
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string2).openConnection();
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(string2).length() + 65);
                        sb2.append("Received non-success response code ");
                        sb2.append(responseCode);
                        sb2.append(" from pinging URL: ");
                        sb2.append(string2);
                        Log.w("HttpUrlPinger", sb2.toString());
                    }
                    httpURLConnection.disconnect();
                    zzi.zza();
                } catch (Throwable th2) {
                    httpURLConnection.disconnect();
                    throw th2;
                }
            } catch (IOException e4) {
                e = e4;
                String message = e.getMessage();
                StringBuilder sb3 = new StringBuilder(String.valueOf(string2).length() + 27 + String.valueOf(message).length());
                sb3.append("Error while pinging URL: ");
                sb3.append(string2);
                sb3.append(". ");
                sb3.append(message);
                string = sb3.toString();
                Log.w("HttpUrlPinger", string, e);
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                String message2 = e.getMessage();
                StringBuilder sb4 = new StringBuilder(String.valueOf(string2).length() + 32 + String.valueOf(message2).length());
                sb4.append("Error while parsing ping URL: ");
                sb4.append(string2);
                sb4.append(". ");
                sb4.append(message2);
                string = sb4.toString();
                Log.w("HttpUrlPinger", string, e);
            } catch (RuntimeException e11) {
                e = e11;
                String message3 = e.getMessage();
                StringBuilder sb5 = new StringBuilder(String.valueOf(string2).length() + 27 + String.valueOf(message3).length());
                sb5.append("Error while pinging URL: ");
                sb5.append(string2);
                sb5.append(". ");
                sb5.append(message3);
                string = sb5.toString();
                Log.w("HttpUrlPinger", string, e);
            }
        } catch (Throwable th3) {
            zzi.zza();
            throw th3;
        }
    }
}
