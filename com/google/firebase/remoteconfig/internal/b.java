package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Date f8558e = new Date(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Date f8559f = new Date(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f8560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8561b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8562c = new Object();
    public final Object d = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Date f8564b;

        public a(int i10, Date date) {
            this.f8563a = i10;
            this.f8564b = date;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.b$b, reason: collision with other inner class name */
    public static class C0092b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Date f8566b;

        public C0092b(int i10, Date date) {
            this.f8565a = i10;
            this.f8566b = date;
        }
    }

    public b(SharedPreferences sharedPreferences) {
        this.f8560a = sharedPreferences;
    }

    public final a a() {
        a aVar;
        synchronized (this.f8562c) {
            aVar = new a(this.f8560a.getInt("num_failed_fetches", 0), new Date(this.f8560a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public final C0092b b() {
        C0092b c0092b;
        synchronized (this.d) {
            c0092b = new C0092b(this.f8560a.getInt("num_failed_realtime_streams", 0), new Date(this.f8560a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return c0092b;
    }

    public final void c(int i10, Date date) {
        synchronized (this.f8562c) {
            this.f8560a.edit().putInt("num_failed_fetches", i10).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final void d(String str) {
        synchronized (this.f8561b) {
            this.f8560a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    public final void e(int i10, Date date) {
        synchronized (this.d) {
            this.f8560a.edit().putInt("num_failed_realtime_streams", i10).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final void f() {
        synchronized (this.f8561b) {
            this.f8560a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    public final void g() {
        synchronized (this.f8561b) {
            this.f8560a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
