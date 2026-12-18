package oa;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbza;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wa.e2;
import wa.i4;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2 f15064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f15065b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f15066c;

    public q(e2 e2Var) {
        this.f15064a = e2Var;
        if (e2Var != null) {
            try {
                List<i4> listZzj = e2Var.zzj();
                if (listZzj != null) {
                    for (i4 i4Var : listZzj) {
                        h hVar = i4Var != null ? new h(i4Var) : null;
                        if (hVar != null) {
                            this.f15065b.add(hVar);
                        }
                    }
                }
            } catch (RemoteException e4) {
                zzbza.zzh("Could not forward getAdapterResponseInfo to ResponseInfo.", e4);
            }
        }
        e2 e2Var2 = this.f15064a;
        if (e2Var2 == null) {
            return;
        }
        try {
            i4 i4VarZzf = e2Var2.zzf();
            if (i4VarZzf != null) {
                this.f15066c = new h(i4VarZzf);
            }
        } catch (RemoteException e10) {
            zzbza.zzh("Could not forward getLoadedAdapterResponse to ResponseInfo.", e10);
        }
    }

    public final String a() {
        try {
            e2 e2Var = this.f15064a;
            if (e2Var != null) {
                return e2Var.zzg();
            }
            return null;
        } catch (RemoteException e4) {
            zzbza.zzh("Could not forward getMediationAdapterClassName to ResponseInfo.", e4);
            return null;
        }
    }

    public final JSONObject b() throws JSONException {
        String strZzi;
        Bundle bundleZze;
        JSONObject jSONObject = new JSONObject();
        e2 e2Var = this.f15064a;
        if (e2Var != null) {
            try {
                strZzi = e2Var.zzi();
            } catch (RemoteException e4) {
                zzbza.zzh("Could not forward getResponseId to ResponseInfo.", e4);
                strZzi = null;
            }
        } else {
            strZzi = null;
        }
        if (strZzi == null) {
            jSONObject.put("Response ID", "null");
        } else {
            jSONObject.put("Response ID", strZzi);
        }
        String strA = a();
        if (strA == null) {
            jSONObject.put("Mediation Adapter Class Name", "null");
        } else {
            jSONObject.put("Mediation Adapter Class Name", strA);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f15065b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((h) it.next()).a());
        }
        jSONObject.put("Adapter Responses", jSONArray);
        h hVar = this.f15066c;
        if (hVar != null) {
            jSONObject.put("Loaded Adapter Response", hVar.a());
        }
        if (e2Var != null) {
            try {
                bundleZze = e2Var.zze();
            } catch (RemoteException e10) {
                zzbza.zzh("Could not forward getResponseExtras to ResponseInfo.", e10);
                bundleZze = new Bundle();
            }
        } else {
            bundleZze = new Bundle();
        }
        if (bundleZze != null) {
            jSONObject.put("Response Extras", wa.s.f17771f.f17772a.zzi(bundleZze));
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
