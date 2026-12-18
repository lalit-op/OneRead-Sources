package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ne.d;
import ue.e;
import ue.f;
import zb.g;
import zb.j;
import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final class ConfigFetchHandler {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f8529i = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f8530j = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final me.b<jd.a> f8532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8533c;
    public final Random d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConfigFetchHttpClient f8535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f8536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<String, String> f8537h;

    public enum FetchType {
        BASE("BASE"),
        REALTIME("REALTIME");

        private final String value;

        FetchType(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f8540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8541c;

        public a(int i10, f fVar, String str) {
            this.f8539a = i10;
            this.f8540b = fVar;
            this.f8541c = str;
        }
    }

    public ConfigFetchHandler(d dVar, me.b bVar, ScheduledExecutorService scheduledExecutorService, Random random, e eVar, ConfigFetchHttpClient configFetchHttpClient, b bVar2, HashMap map) {
        this.f8531a = dVar;
        this.f8532b = bVar;
        this.f8533c = scheduledExecutorService;
        this.d = random;
        this.f8534e = eVar;
        this.f8535f = configFetchHttpClient;
        this.f8536g = bVar2;
        this.f8537h = map;
    }

    public final a a(String str, String str2, Date date, Map<String, String> map) throws FirebaseRemoteConfigException {
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = this.f8535f.b();
            ConfigFetchHttpClient configFetchHttpClient = this.f8535f;
            HashMap mapD = d();
            String string = this.f8536g.f8560a.getString("last_fetch_etag", null);
            jd.a aVar = this.f8532b.get();
            a aVarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapD, string, map, aVar == null ? null : (Long) aVar.b(true).get("_fot"), date);
            f fVar = aVarFetch.f8540b;
            if (fVar != null) {
                b bVar = this.f8536g;
                long j10 = fVar.f16758f;
                synchronized (bVar.f8561b) {
                    bVar.f8560a.edit().putLong("last_template_version", j10).apply();
                }
            }
            String str4 = aVarFetch.f8541c;
            if (str4 != null) {
                this.f8536g.d(str4);
            }
            this.f8536g.c(0, b.f8559f);
            return aVarFetch;
        } catch (FirebaseRemoteConfigServerException e4) {
            int httpStatusCode = e4.getHttpStatusCode();
            boolean z10 = httpStatusCode == 429 || httpStatusCode == 502 || httpStatusCode == 503 || httpStatusCode == 504;
            b bVar2 = this.f8536g;
            if (z10) {
                int i10 = bVar2.a().f8563a + 1;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                int[] iArr = f8530j;
                long millis = timeUnit.toMillis(iArr[Math.min(i10, iArr.length) - 1]);
                bVar2.c(i10, new Date(date.getTime() + (millis / 2) + ((long) this.d.nextInt((int) millis))));
            }
            b.a aVarA = bVar2.a();
            if (aVarA.f8563a > 1 || e4.getHttpStatusCode() == 429) {
                throw new FirebaseRemoteConfigFetchThrottledException(aVarA.f8564b.getTime());
            }
            int httpStatusCode2 = e4.getHttpStatusCode();
            if (httpStatusCode2 == 401) {
                str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
            } else if (httpStatusCode2 == 403) {
                str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            } else {
                if (httpStatusCode2 == 429) {
                    throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
                if (httpStatusCode2 != 500) {
                    switch (httpStatusCode2) {
                        case 502:
                        case 503:
                        case 504:
                            str3 = "The server is unavailable. Please try again later.";
                            break;
                        default:
                            str3 = "The server returned an unexpected error.";
                            break;
                    }
                } else {
                    str3 = "There was an internal server error.";
                }
            }
            throw new FirebaseRemoteConfigServerException(e4.getHttpStatusCode(), "Fetch failed: ".concat(str3), e4);
        }
    }

    public final g b(long j10, g gVar, final Map map) {
        g gVarJ;
        final Date date = new Date(System.currentTimeMillis());
        boolean zO = gVar.o();
        b bVar = this.f8536g;
        if (zO) {
            bVar.getClass();
            Date date2 = new Date(bVar.f8560a.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(b.f8558e) ? false : date.before(new Date(TimeUnit.SECONDS.toMillis(j10) + date2.getTime()))) {
                return j.e(new a(2, null, null));
            }
        }
        Date date3 = bVar.a().f8564b;
        Date date4 = date.before(date3) ? date3 : null;
        Executor executor = this.f8533c;
        if (date4 != null) {
            gVarJ = j.d(new FirebaseRemoteConfigFetchThrottledException(String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(date4.getTime() - date.getTime()))), date4.getTime()));
        } else {
            d dVar = this.f8531a;
            final x id2 = dVar.getId();
            final x xVarA = dVar.a();
            gVarJ = j.g(id2, xVarA).j(executor, new zb.a() { // from class: ue.g
                @Override // zb.a
                public final Object then(zb.g gVar2) {
                    Object objP;
                    FirebaseRemoteConfigClientException firebaseRemoteConfigClientException;
                    Date date5 = date;
                    Map<String, String> map2 = map;
                    ConfigFetchHandler configFetchHandler = this.f16759a;
                    configFetchHandler.getClass();
                    zb.g gVar3 = id2;
                    if (gVar3.o()) {
                        zb.g gVar4 = xVarA;
                        if (gVar4.o()) {
                            try {
                                ConfigFetchHandler.a aVarA = configFetchHandler.a((String) gVar3.l(), ((ne.g) gVar4.l()).a(), date5, map2);
                                if (aVarA.f8539a != 0) {
                                    objP = zb.j.e(aVarA);
                                } else {
                                    e eVar = configFetchHandler.f8534e;
                                    f fVar = aVarA.f8540b;
                                    eVar.getClass();
                                    c cVar = new c(eVar, fVar);
                                    Executor executor2 = eVar.f16749a;
                                    objP = zb.j.c(cVar, executor2).p(executor2, new d(eVar, fVar)).p(configFetchHandler.f8533c, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(aVarA, 8));
                                }
                                return objP;
                            } catch (FirebaseRemoteConfigException e4) {
                                return zb.j.d(e4);
                            }
                        }
                        firebaseRemoteConfigClientException = new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", gVar4.k());
                    } else {
                        firebaseRemoteConfigClientException = new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", gVar3.k());
                    }
                    return zb.j.d(firebaseRemoteConfigClientException);
                }
            });
        }
        return gVarJ.j(executor, new u8.c(7, this, date));
    }

    public final g<a> c(FetchType fetchType, int i10) {
        HashMap map = new HashMap(this.f8537h);
        map.put("X-Firebase-RC-Fetch-Type", fetchType.getValue() + PackagingURIHelper.FORWARD_SLASH_STRING + i10);
        return this.f8534e.b().j(this.f8533c, new p8.e(4, this, map));
    }

    public final HashMap d() {
        HashMap map = new HashMap();
        jd.a aVar = this.f8532b.get();
        if (aVar == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : aVar.b(false).entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }
}
