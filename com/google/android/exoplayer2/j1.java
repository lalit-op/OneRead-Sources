package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f6220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6221c;
    public final AudioManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f6222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6225h;

    public interface a {
    }

    public final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f6226b = 0;

        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            j1 j1Var = j1.this;
            j1Var.f6220b.post(new a.d(j1Var, 13));
        }
    }

    public j1(Context context, Handler handler, d0.b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f6219a = applicationContext;
        this.f6220b = handler;
        this.f6221c = bVar;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        ka.a.f(audioManager);
        this.d = audioManager;
        this.f6223f = 3;
        this.f6224g = a(audioManager, 3);
        int i10 = this.f6223f;
        this.f6225h = ka.z.f13456a >= 23 ? audioManager.isStreamMute(i10) : a(audioManager, i10) == 0;
        b bVar2 = new b();
        try {
            applicationContext.registerReceiver(bVar2, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f6222e = bVar2;
        } catch (RuntimeException e4) {
            ka.a.i("StreamVolumeManager", "Error registering stream volume receiver", e4);
        }
    }

    public static int a(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e4) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(i10);
            ka.a.i("StreamVolumeManager", sb2.toString(), e4);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public final void b(int i10) {
        if (this.f6223f == i10) {
            return;
        }
        this.f6223f = i10;
        c();
        d0 d0Var = d0.this;
        n nVarR = d0.r(d0Var.f5983z);
        if (nVarR.equals(d0Var.f5959b0)) {
            return;
        }
        d0Var.f5959b0 = nVarR;
        d0Var.f5971l.d(29, new q8.m(nVarR, 2));
    }

    public final void c() {
        final boolean zIsStreamMute;
        int i10 = this.f6223f;
        AudioManager audioManager = this.d;
        final int iA = a(audioManager, i10);
        int i11 = this.f6223f;
        if (ka.z.f13456a >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i11);
        } else {
            zIsStreamMute = a(audioManager, i11) == 0;
        }
        if (this.f6224g == iA && this.f6225h == zIsStreamMute) {
            return;
        }
        this.f6224g = iA;
        this.f6225h = zIsStreamMute;
        d0.this.f5971l.d(30, new ka.l.a() { // from class: com.google.android.exoplayer2.e0
            @Override // ka.l.a
            public final void invoke(Object obj) {
                ((z0.c) obj).onDeviceVolumeChanged(iA, zIsStreamMute);
            }
        });
    }
}
