package te;

import a5.o;
import android.util.Log;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gd.b f16310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f16311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ue.e f16312c;
    public final ue.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConfigFetchHandler f16313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ue.h f16314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.b f16315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ne.d f16316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ue.i f16317i;

    public e(ne.d dVar, gd.b bVar, ScheduledExecutorService scheduledExecutorService, ue.e eVar, ue.e eVar2, ue.e eVar3, ConfigFetchHandler configFetchHandler, ue.h hVar, com.google.firebase.remoteconfig.internal.b bVar2, ue.i iVar) {
        this.f16316h = dVar;
        this.f16310a = bVar;
        this.f16311b = scheduledExecutorService;
        this.f16312c = eVar;
        this.d = eVar2;
        this.f16313e = configFetchHandler;
        this.f16314f = hVar;
        this.f16315g = bVar2;
        this.f16317i = iVar;
    }

    public static ArrayList d(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public final zb.g<Boolean> a() {
        ConfigFetchHandler configFetchHandler = this.f16313e;
        com.google.firebase.remoteconfig.internal.b bVar = configFetchHandler.f8536g;
        bVar.getClass();
        long j10 = bVar.f8560a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f8529i);
        HashMap map = new HashMap(configFetchHandler.f8537h);
        map.put("X-Firebase-RC-Fetch-Type", ConfigFetchHandler.FetchType.BASE.getValue() + "/1");
        return configFetchHandler.f8534e.b().j(configFetchHandler.f8533c, new l(configFetchHandler, j10, map)).p(FirebaseExecutors.a(), new a5.a(15)).p(this.f16311b, new alldocumentreader.office.viewer.filereader.viewer.pdf.h(this, 7));
    }

    public final ae.b b(String str) {
        String string;
        ue.h hVar = this.f16314f;
        ue.f fVarB = ue.h.b(hVar.f16766c);
        String string2 = null;
        if (fVarB == null) {
            string = null;
        } else {
            try {
                string = fVarB.f16755b.getString(str);
            } catch (JSONException unused) {
                string = null;
            }
        }
        if (string == null) {
            ue.f fVarB2 = ue.h.b(hVar.d);
            if (fVarB2 != null) {
                try {
                    string2 = fVarB2.f16755b.getString(str);
                } catch (JSONException unused2) {
                }
            }
            if (string2 != null) {
                return new ae.b(string2, 1);
            }
            Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", "FirebaseRemoteConfigValue", str));
            return new ae.b("", 0);
        }
        ue.f fVarB3 = ue.h.b(hVar.f16766c);
        if (fVarB3 != null) {
            synchronized (hVar.f16764a) {
                Iterator it = hVar.f16764a.iterator();
                while (it.hasNext()) {
                    hVar.f16765b.execute(new o(3, (qb.b) it.next(), str, fVarB3));
                }
            }
        }
        return new ae.b(string, 2);
    }

    public final void c(boolean z10) {
        ue.i iVar = this.f16317i;
        synchronized (iVar) {
            iVar.f16768b.f8572e = z10;
            if (!z10) {
                iVar.a();
            }
        }
    }
}
