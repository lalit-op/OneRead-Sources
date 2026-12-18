package com.my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9866c = -1;
    public T d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9867e;

    public final T a(String str, String str2, Context context) {
        return b(str, str2, null, context);
    }

    public abstract T a(String str, String str2, Map<String, String> map, Context context);

    public String a() {
        return this.f9867e;
    }

    public T b() {
        return this.d;
    }

    public final T b(String str, String str2, Map<String, String> map, Context context) {
        this.f9864a = true;
        this.f9865b = false;
        this.f9866c = -1;
        this.d = null;
        this.f9867e = null;
        return a(str, str2, map, context);
    }

    public boolean c() {
        return this.f9864a;
    }
}
