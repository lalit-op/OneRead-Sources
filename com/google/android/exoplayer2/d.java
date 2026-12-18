package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f5949c;
    public v8.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5952g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f5953h;

    public class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f5954a;

        public a(Handler handler) {
            this.f5954a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i10) {
            this.f5954a.post(new c(this, i10, 0));
        }
    }

    public interface b {
    }

    public d(Context context, Handler handler, d0.b bVar) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f5947a = audioManager;
        this.f5949c = bVar;
        this.f5948b = new a(handler);
        this.f5950e = 0;
    }

    public final void a() {
        if (this.f5950e == 0) {
            return;
        }
        int i10 = ka.z.f13456a;
        AudioManager audioManager = this.f5947a;
        if (i10 >= 26) {
            AudioFocusRequest audioFocusRequest = this.f5953h;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            audioManager.abandonAudioFocus(this.f5948b);
        }
        d(0);
    }

    public final void b(int i10) {
        b bVar = this.f5949c;
        if (bVar != null) {
            d0 d0Var = d0.this;
            d0Var.R();
            boolean z10 = d0Var.f5961d0.f6913l;
            int i11 = 1;
            if (z10 && i10 != 1) {
                i11 = 2;
            }
            d0Var.O(i10, i11, z10);
        }
    }

    public final void c() {
        if (ka.z.a(this.d, null)) {
            return;
        }
        this.d = null;
        this.f5951f = 0;
    }

    public final void d(int i10) {
        if (this.f5950e == i10) {
            return;
        }
        this.f5950e = i10;
        float f10 = i10 == 3 ? 0.2f : 1.0f;
        if (this.f5952g == f10) {
            return;
        }
        this.f5952g = f10;
        b bVar = this.f5949c;
        if (bVar != null) {
            d0 d0Var = d0.this;
            d0Var.F(1, 2, Float.valueOf(d0Var.W * d0Var.f5982y.f5952g));
        }
    }

    public final int e(int i10, boolean z10) {
        int iRequestAudioFocus;
        int i11 = 1;
        if (i10 == 1 || this.f5951f != 1) {
            a();
            return z10 ? 1 : -1;
        }
        if (!z10) {
            return -1;
        }
        if (this.f5950e != 1) {
            int i12 = ka.z.f13456a;
            a aVar = this.f5948b;
            AudioManager audioManager = this.f5947a;
            if (i12 >= 26) {
                AudioFocusRequest audioFocusRequest = this.f5953h;
                if (audioFocusRequest == null) {
                    AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f5951f) : new AudioFocusRequest.Builder(this.f5953h);
                    v8.d dVar = this.d;
                    boolean z11 = dVar != null && dVar.f17028a == 1;
                    dVar.getClass();
                    this.f5953h = builder.setAudioAttributes(dVar.a()).setWillPauseWhenDucked(z11).setOnAudioFocusChangeListener(aVar).build();
                }
                iRequestAudioFocus = audioManager.requestAudioFocus(this.f5953h);
            } else {
                v8.d dVar2 = this.d;
                dVar2.getClass();
                iRequestAudioFocus = audioManager.requestAudioFocus(aVar, ka.z.v(dVar2.f17030c), this.f5951f);
            }
            if (iRequestAudioFocus == 1) {
                d(1);
            } else {
                d(0);
                i11 = -1;
            }
        }
        return i11;
    }
}
