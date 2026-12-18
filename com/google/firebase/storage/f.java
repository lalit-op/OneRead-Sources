package com.google.firebase.storage;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b<String> f8591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b<String> f8592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b<String> f8593c;
    public b<String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b<String> f8594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b<Map<String, String>> f8595f;

    public static class a {
        public static String a(JSONObject jSONObject, String str) {
            if (!jSONObject.has(str) || jSONObject.isNull(str)) {
                return null;
            }
            return jSONObject.getString(str);
        }
    }

    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f8596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f8597b;

        public b(T t, boolean z10) {
            this.f8596a = z10;
            this.f8597b = t;
        }

        public static <T> b<T> a(T t) {
            return new b<>(t, false);
        }

        public static b b(Serializable serializable) {
            return new b(serializable, true);
        }
    }

    public f() {
        this.f8591a = b.a("");
        this.f8592b = b.a("");
        this.f8593c = b.a("");
        this.d = b.a("");
        this.f8594e = b.a("");
        this.f8595f = b.a(Collections.emptyMap());
    }

    public f(f fVar, boolean z10) {
        this.f8591a = b.a("");
        this.f8592b = b.a("");
        this.f8593c = b.a("");
        this.d = b.a("");
        this.f8594e = b.a("");
        this.f8595f = b.a(Collections.emptyMap());
        com.google.android.gms.common.internal.l.h(fVar);
        this.f8591a = fVar.f8591a;
        this.f8592b = fVar.f8592b;
        this.f8593c = fVar.f8593c;
        this.d = fVar.d;
        this.f8594e = fVar.f8594e;
        this.f8595f = fVar.f8595f;
    }
}
