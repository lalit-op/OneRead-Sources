package de;

import kotlinx.coroutines.u;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements d {
    public static b b(u uVar) {
        b.C0103b c0103b = new b.C0103b(8);
        b.a aVar = new b.a(true, false, false);
        uVar.getClass();
        return new b(System.currentTimeMillis() + ((long) 3600000), c0103b, aVar, 10.0d, 1.2d, 60);
    }

    @Override // de.d
    public final b a(u uVar, JSONObject jSONObject) {
        return b(uVar);
    }
}
