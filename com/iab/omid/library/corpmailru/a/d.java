package com.iab.omid.library.corpmailru.a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f8652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8653c;
    private final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8654e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f8651a = context;
        this.f8652b = (AudioManager) context.getSystemService("audio");
        this.f8653c = aVar;
        this.d = cVar;
    }

    private boolean a(float f10) {
        return f10 != this.f8654e;
    }

    private float c() {
        return this.f8653c.a(this.f8652b.getStreamVolume(3), this.f8652b.getStreamMaxVolume(3));
    }

    private void d() {
        this.d.a(this.f8654e);
    }

    public void a() {
        this.f8654e = c();
        d();
        this.f8651a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void b() {
        this.f8651a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fC = c();
        if (a(fC)) {
            this.f8654e = fC;
            d();
        }
    }
}
