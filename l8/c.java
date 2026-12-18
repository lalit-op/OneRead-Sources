package l8;

import android.util.Log;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.internal.ads.zzftp;
import com.google.android.gms.internal.ads.zzfut;
import de.d;
import de.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.u;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b, zzftp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13798a;

    public /* synthetic */ c(int i10) {
        if (i10 != 1) {
            this.f13798a = new LinkedHashMap();
        } else {
            this.f13798a = new HashMap();
        }
    }

    public de.b a(JSONObject jSONObject) throws JSONException {
        d gVar;
        int i10 = jSONObject.getInt("settings_version");
        if (i10 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.", null);
            gVar = new de.a();
        } else {
            gVar = new g();
        }
        return gVar.a((u) this.f13798a, jSONObject);
    }

    public void b() {
        Object obj = this.f13798a;
        Iterator it = ((LinkedHashMap) obj).keySet().iterator();
        while (it.hasNext()) {
            s1.a aVar = (s1.a) ((LinkedHashMap) obj).get((Integer) it.next());
            if (aVar != null) {
                aVar.f15952e = (byte) 0;
                s1.b[] bVarArr = aVar.f15951c;
                if (bVarArr != null) {
                    for (s1.b bVar : bVarArr) {
                        bVar.f15959h = 0;
                    }
                }
            }
        }
    }

    @Override // dh.a
    public Object get() {
        return this.f13798a;
    }

    @Override // com.google.android.gms.internal.ads.zzftp
    public zzfut zza() {
        com.google.android.gms.ads.nonagon.signalgeneration.c cVar = (com.google.android.gms.ads.nonagon.signalgeneration.c) this.f13798a;
        return cVar.I(cVar.f7101b, null, AdFormat.BANNER.name(), null, null).zzc();
    }

    public /* synthetic */ c(Object obj) {
        this.f13798a = obj;
    }
}
