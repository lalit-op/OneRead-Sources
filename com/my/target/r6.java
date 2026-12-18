package com.my.target;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6 f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9752b;

    public r6(k6 k6Var, j jVar) {
        this.f9751a = k6Var;
        this.f9752b = jVar;
    }

    public static r6 a(k6 k6Var, j jVar) {
        return new r6(k6Var, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e6 e6Var, Context context) {
        String strA = a(e6Var);
        if (strA == null) {
            return;
        }
        e1 e1VarA = e1.a(context);
        if (e1VarA != null) {
            e1VarA.a(this.f9752b.getSlotId(), strA, true);
            return;
        }
        c9.a("NotificationHandler: Unable to open disk cache and save text data for slotId - " + this.f9752b.getSlotId());
    }

    public final String a(e6 e6Var) {
        String id2 = e6Var.getId();
        try {
            JSONObject jSONObjectJ = this.f9751a.j();
            if (jSONObjectJ == null) {
                c9.a("NotificationHandler: Unable to change cached notification for banner " + id2 + " - no raw data in section");
                return null;
            }
            JSONObject jSONObject = jSONObjectJ.getJSONObject(this.f9751a.i());
            if (jSONObject == null) {
                c9.a("NotificationHandler: Unable to change cached notification for banner " + id2 + " - no section object in raw data");
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("banners");
            if (jSONArray == null) {
                c9.a("NotificationHandler: Uunable to change cached notification for banner " + id2 + " - no banners array in section object");
                return null;
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i10);
                String string = jSONObject2.getString("bannerID");
                if (string != null && string.equals(id2)) {
                    jSONObject2.put("hasNotification", e6Var.isHasNotification());
                    c9.a("NotificationHandler: Notification changed in raw data for banner " + id2);
                    return jSONObjectJ.toString();
                }
            }
            return null;
        } catch (Throwable th2) {
            c9.a("NotificationHandler: Error updating cached notification for section " + this.f9751a.i() + " and banner " + id2 + " - " + th2);
        }
    }

    public void a(e6 e6Var, boolean z10, Context context) {
        if (e6Var.isHasNotification() != z10) {
            e6Var.setHasNotification(z10);
            z.a(new alldocumentreader.office.viewer.filereader.viewer.wps.search.b(2, this, e6Var, context.getApplicationContext()));
        }
    }
}
