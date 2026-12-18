package t2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import org.json.JSONObject;
import q8.w;
import wd.f0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f16159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16161c;

    public /* synthetic */ c() {
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3) {
        this.f16159a = obj;
        this.f16160b = obj2;
        this.f16161c = obj3;
    }

    public /* synthetic */ c(String str, a0.a aVar) {
        a0.b bVar = a0.b.O;
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f16161c = bVar;
        this.f16159a = aVar;
        this.f16160b = str;
    }

    public static void a(ae.a aVar, de.f fVar) {
        b(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", fVar.f10403a);
        b(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        b(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", "18.3.6");
        b(aVar, "Accept", "application/json");
        b(aVar, "X-CRASHLYTICS-DEVICE-MODEL", fVar.f10404b);
        b(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", fVar.f10405c);
        b(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", fVar.d);
        b(aVar, "X-CRASHLYTICS-INSTALLATION-ID", ((f0) fVar.f10406e).c());
    }

    public static void b(ae.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.f268c.put(str, str2);
        }
    }

    public static HashMap c(de.f fVar) {
        HashMap map = new HashMap();
        map.put("build_version", fVar.f10409h);
        map.put("display_version", fVar.f10408g);
        map.put("source", Integer.toString(fVar.f10410i));
        String str = fVar.f10407f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public final JSONObject d(ae.b bVar) {
        a0.b bVar2 = (a0.b) this.f16161c;
        StringBuilder sb2 = new StringBuilder("Settings response code was: ");
        int i10 = bVar.f270b;
        sb2.append(i10);
        bVar2.w(sb2.toString());
        if (!(i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203)) {
            a0.b bVar3 = (a0.b) this.f16161c;
            StringBuilder sbI = a.a.i("Settings request failed; (status: ", i10, ") from ");
            sbI.append((String) this.f16160b);
            String string = sbI.toString();
            if (!bVar3.g(6)) {
                return null;
            }
            Log.e("FirebaseCrashlytics", string, null);
            return null;
        }
        String str = (String) bVar.f269a;
        try {
            return new JSONObject(str);
        } catch (Exception e4) {
            ((a0.b) this.f16161c).x("Failed to parse settings JSON from " + ((String) this.f16160b), e4);
            ((a0.b) this.f16161c).x("Settings response " + str, null);
            return null;
        }
    }

    @Override // dh.a
    public final Object get() {
        return new w((Context) ((dh.a) this.f16159a).get(), (String) ((dh.a) this.f16160b).get(), ((Integer) ((dh.a) this.f16161c).get()).intValue());
    }
}
