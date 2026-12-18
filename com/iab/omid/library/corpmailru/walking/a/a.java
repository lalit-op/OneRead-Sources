package com.iab.omid.library.corpmailru.walking.a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<String> f8736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f8737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8738c;

    public a(b.InterfaceC0095b interfaceC0095b, HashSet<String> hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0095b);
        this.f8736a = new HashSet<>(hashSet);
        this.f8737b = jSONObject;
        this.f8738c = j10;
    }
}
