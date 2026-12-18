package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ue.e;
import ue.f;
import zb.g;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<te.c> f8549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpURLConnection f8550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConfigFetchHandler f8551c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final te.c f8552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f8553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Random f8554g = new Random();

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.a$a, reason: collision with other inner class name */
    public class RunnableC0091a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f8555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f8556b;

        public RunnableC0091a(int i10, long j10) {
            this.f8555a = i10;
            this.f8556b = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final a aVar = a.this;
            int i10 = this.f8555a;
            final long j10 = this.f8556b;
            synchronized (aVar) {
                final int i11 = i10 - 1;
                final g<ConfigFetchHandler.a> gVarC = aVar.f8551c.c(ConfigFetchHandler.FetchType.REALTIME, 3 - i11);
                final g<f> gVarB = aVar.d.b();
                j.g(gVarC, gVarB).j(aVar.f8553f, new zb.a() { // from class: ue.a
                    @Override // zb.a
                    public final Object then(zb.g gVar) throws JSONException {
                        JSONObject jSONObject;
                        String str;
                        String str2;
                        FirebaseRemoteConfigClientException firebaseRemoteConfigClientException;
                        com.google.firebase.remoteconfig.internal.a aVar2 = aVar;
                        zb.g gVar2 = gVarC;
                        zb.g gVar3 = gVarB;
                        long j11 = j10;
                        int i12 = i11;
                        aVar2.getClass();
                        if (!gVar2.o()) {
                            firebaseRemoteConfigClientException = new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", gVar2.k());
                        } else {
                            if (gVar3.o()) {
                                ConfigFetchHandler.a aVar3 = (ConfigFetchHandler.a) gVar2.l();
                                f fVar = (f) gVar3.l();
                                f fVar2 = aVar3.f8540b;
                                boolean z10 = true;
                                if (fVar2 == null ? aVar3.f8539a != 1 : fVar2.f16758f < j11) {
                                    z10 = false;
                                }
                                if (Boolean.valueOf(z10).booleanValue()) {
                                    if (aVar3.f8540b == null) {
                                        str = "FirebaseRemoteConfig";
                                        str2 = "The fetch succeeded, but the backend had no updates.";
                                    } else {
                                        if (fVar == null) {
                                            Date date = f.f16753g;
                                            fVar = new f(new JSONObject(), f.f16753g, new JSONArray(), new JSONObject(), 0L);
                                        }
                                        f fVar3 = aVar3.f8540b;
                                        f fVarA = f.a(new JSONObject(fVar3.f16754a.toString()));
                                        HashSet hashSet = new HashSet();
                                        JSONObject jSONObject2 = fVar.f16755b;
                                        Iterator<String> itKeys = jSONObject2.keys();
                                        while (true) {
                                            boolean zHasNext = itKeys.hasNext();
                                            jSONObject = fVarA.f16755b;
                                            if (!zHasNext) {
                                                break;
                                            }
                                            String next = itKeys.next();
                                            JSONObject jSONObject3 = fVar3.f16755b;
                                            if (jSONObject3.has(next) && jSONObject2.get(next).equals(jSONObject3.get(next))) {
                                                JSONObject jSONObject4 = fVar.f16757e;
                                                boolean zHas = jSONObject4.has(next);
                                                JSONObject jSONObject5 = fVar3.f16757e;
                                                if ((!zHas || jSONObject5.has(next)) && ((jSONObject4.has(next) || !jSONObject5.has(next)) && (!jSONObject4.has(next) || !jSONObject5.has(next) || jSONObject4.getJSONObject(next).toString().equals(jSONObject5.getJSONObject(next).toString())))) {
                                                    jSONObject.remove(next);
                                                }
                                            }
                                            hashSet.add(next);
                                        }
                                        Iterator<String> itKeys2 = jSONObject.keys();
                                        while (itKeys2.hasNext()) {
                                            hashSet.add(itKeys2.next());
                                        }
                                        if (hashSet.isEmpty()) {
                                            str = "FirebaseRemoteConfig";
                                            str2 = "Config was fetched, but no params changed.";
                                        } else {
                                            new te.a(hashSet);
                                            synchronized (aVar2) {
                                                Iterator<te.c> it = aVar2.f8549a.iterator();
                                                while (it.hasNext()) {
                                                    it.next().b();
                                                }
                                            }
                                        }
                                    }
                                    Log.d(str, str2);
                                } else {
                                    Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                                    aVar2.a(i12, j11);
                                }
                                return zb.j.e(null);
                            }
                            firebaseRemoteConfigClientException = new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", gVar3.k());
                        }
                        return zb.j.d(firebaseRemoteConfigClientException);
                    }
                });
            }
        }
    }

    public a(HttpURLConnection httpURLConnection, ConfigFetchHandler configFetchHandler, e eVar, Set set, c.b bVar, ScheduledExecutorService scheduledExecutorService) {
        this.f8550b = httpURLConnection;
        this.f8551c = configFetchHandler;
        this.d = eVar;
        this.f8549a = set;
        this.f8552e = bVar;
        this.f8553f = scheduledExecutorService;
    }

    public final void a(int i10, long j10) {
        if (i10 == 0) {
            d(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_NOT_FETCHED));
            return;
        }
        this.f8553f.schedule(new RunnableC0091a(i10, j10), this.f8554g.nextInt(4), TimeUnit.SECONDS);
    }

    public final void b(InputStream inputStream) throws IOException {
        boolean zIsEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        loop0: while (true) {
            String strH = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break loop0;
                }
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, line);
                if (line.contains("}")) {
                    int iIndexOf = strH.indexOf(ShapeTypes.RIBBON_2);
                    int iLastIndexOf = strH.lastIndexOf(ShapeTypes.ELLIPSE_RIBBON_2);
                    strH = (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : strH.substring(iIndexOf, iLastIndexOf + 1);
                    if (strH.isEmpty()) {
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(strH);
                if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                    this.f8552e.a(new FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_UNAVAILABLE));
                    break;
                }
                synchronized (this) {
                    zIsEmpty = this.f8549a.isEmpty();
                }
                if (zIsEmpty) {
                    break;
                }
                if (jSONObject.has("latestTemplateVersionNumber")) {
                    long j10 = this.f8551c.f8536g.f8560a.getLong("last_template_version", 0L);
                    long j11 = jSONObject.getLong("latestTemplateVersionNumber");
                    if (j11 > j10) {
                        a(3, j11);
                    }
                }
            } catch (JSONException e4) {
                d(new FirebaseRemoteConfigClientException("Unable to parse config update message.", e4.getCause(), FirebaseRemoteConfigException.Code.CONFIG_UPDATE_MESSAGE_INVALID));
                Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e4);
            }
        }
        bufferedReader.close();
        inputStream.close();
    }

    public final void c() {
        HttpURLConnection httpURLConnection = this.f8550b;
        try {
            if (httpURLConnection == null) {
                return;
            }
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                b(inputStream);
                inputStream.close();
            } catch (IOException e4) {
                Log.d("FirebaseRemoteConfig", "Stream was cancelled due to an exception. Retrying the connection...", e4);
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public final synchronized void d(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<te.c> it = this.f8549a.iterator();
        while (it.hasNext()) {
            it.next().a(firebaseRemoteConfigException);
        }
    }
}
