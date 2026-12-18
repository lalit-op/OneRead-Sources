package com.iab.omid.library.corpmailru.b;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static d f8678a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f8679b;

    private d() {
    }

    public static d a() {
        return f8678a;
    }

    public void a(Context context) {
        this.f8679b = context != null ? context.getApplicationContext() : null;
    }

    public Context b() {
        return this.f8679b;
    }
}
