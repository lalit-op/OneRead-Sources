package de;

import android.content.SharedPreferences;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;
import zb.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements zb.f<Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.a f10402a;

    public c(com.google.firebase.crashlytics.internal.settings.a aVar) {
        this.f10402a = aVar;
    }

    @Override // zb.f
    public final zb.g<Void> h(Void r12) throws Throwable {
        JSONObject jSONObjectD;
        FileWriter fileWriter;
        com.google.firebase.crashlytics.internal.settings.a aVar = this.f10402a;
        t2.c cVar = aVar.f8438f;
        f fVar = aVar.f8435b;
        cVar.getClass();
        FileWriter fileWriter2 = null;
        try {
            HashMap mapC = t2.c.c(fVar);
            a0.a aVar2 = (a0.a) cVar.f16159a;
            String str = (String) cVar.f16160b;
            aVar2.getClass();
            ae.a aVar3 = new ae.a(str, mapC);
            HashMap map = aVar3.f268c;
            map.put("User-Agent", "Crashlytics Android SDK/18.3.6");
            map.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
            t2.c.a(aVar3, fVar);
            ((a0.b) cVar.f16161c).h("Requesting settings from " + ((String) cVar.f16160b));
            ((a0.b) cVar.f16161c).w("Settings query params were: " + mapC);
            jSONObjectD = cVar.d(aVar3.b());
        } catch (IOException e4) {
            if (((a0.b) cVar.f16161c).g(6)) {
                Log.e("FirebaseCrashlytics", "Settings request failed.", e4);
            }
            jSONObjectD = null;
        }
        if (jSONObjectD != null) {
            b bVarA = aVar.f8436c.a(jSONObjectD);
            long j10 = bVarA.f10395c;
            c2.a aVar4 = aVar.f8437e;
            aVar4.getClass();
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObjectD.put("expires_at", j10);
                fileWriter = new FileWriter((File) aVar4.f4824a);
                try {
                    try {
                        fileWriter.write(jSONObjectD.toString());
                        fileWriter.flush();
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter2 = fileWriter;
                        CommonUtils.a(fileWriter2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                }
            } catch (Exception e11) {
                e = e11;
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
                CommonUtils.a(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            CommonUtils.a(fileWriter, "Failed to close settings writer.");
            com.google.firebase.crashlytics.internal.settings.a.d(jSONObjectD, "Loaded settings: ");
            String str2 = fVar.f10407f;
            SharedPreferences.Editor editorEdit = aVar.f8434a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str2);
            editorEdit.apply();
            aVar.f8440h.set(bVarA);
            aVar.f8441i.get().d(bVarA);
        }
        return j.e(null);
    }
}
