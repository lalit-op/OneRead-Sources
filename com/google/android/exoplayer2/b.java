package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5931c;

    public final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0057b f5932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f5933b;

        public a(Handler handler, d0.b bVar) {
            this.f5933b = handler;
            this.f5932a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f5933b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.f5931c) {
                d0.this.O(-1, 3, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0057b {
    }

    public b(Context context, Handler handler, d0.b bVar) {
        this.f5929a = context.getApplicationContext();
        this.f5930b = new a(handler, bVar);
    }

    public final void a() {
        if (this.f5931c) {
            this.f5929a.unregisterReceiver(this.f5930b);
            this.f5931c = false;
        }
    }
}
