package com.iab.omid.library.corpmailru.walking;

import com.iab.omid.library.corpmailru.walking.a.d;
import com.iab.omid.library.corpmailru.walking.a.e;
import com.iab.omid.library.corpmailru.walking.a.f;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.iab.omid.library.corpmailru.walking.a.b.InterfaceC0095b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f8743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.iab.omid.library.corpmailru.walking.a.c f8744b;

    public b(com.iab.omid.library.corpmailru.walking.a.c cVar) {
        this.f8744b = cVar;
    }

    public void a() {
        this.f8744b.b(new d(this));
    }

    @Override // com.iab.omid.library.corpmailru.walking.a.b.InterfaceC0095b
    public void a(JSONObject jSONObject) {
        this.f8743a = jSONObject;
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f8744b.b(new f(this, hashSet, jSONObject, j10));
    }

    @Override // com.iab.omid.library.corpmailru.walking.a.b.InterfaceC0095b
    public JSONObject b() {
        return this.f8743a;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j10) {
        this.f8744b.b(new e(this, hashSet, jSONObject, j10));
    }
}
