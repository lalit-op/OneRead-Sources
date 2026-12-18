package com.my.target;

import android.content.Context;
import android.net.Uri;
import com.my.target.common.models.AudioData;
import com.my.target.instreamads.InstreamAudioAdPlayer;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9018a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f9020c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InstreamAudioAdPlayer f9023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f9024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k4<AudioData> f9025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9027k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9029m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9022f = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9028l = 10;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9030n = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w7 f9019b = w7.a(200);
    public final Stack<a7> d = new Stack<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y6 f9021e = y6.b();

    public class b implements InstreamAudioAdPlayer.AdPlayerListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f9031a;

        public b() {
            this.f9031a = 1.0f;
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioCompleted() {
            if (e2.this.f9030n != 2) {
                if (e2.this.f9025i != null && e2.this.f9024h != null) {
                    e2.this.a();
                    k4 k4Var = e2.this.f9025i;
                    e2.this.f9025i = null;
                    if (k4Var != null) {
                        float duration = k4Var.getDuration();
                        e2.this.f9021e.a(duration, duration);
                        e2.this.f9024h.a(k4Var);
                    }
                }
                e2.this.f9030n = 2;
            }
            e2.this.f9019b.b(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioError(String str) {
            if (e2.this.f9023g != null) {
                e2.this.f9023g.stopAdAudio();
            }
            if (e2.this.f9025i != null && e2.this.f9024h != null) {
                e2.this.f9024h.a(str, e2.this.f9025i);
            }
            e2.this.f9021e.f();
            e2.this.f9019b.b(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioPaused() {
            Context contextD = e2.this.d();
            if (e2.this.f9025i != null && contextD != null) {
                e2.this.f9021e.e();
            }
            e2.this.f9019b.b(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioResumed() {
            Context contextD = e2.this.d();
            if (e2.this.f9025i != null && contextD != null) {
                e2.this.f9021e.h();
            }
            e2.this.f9019b.a(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStarted() {
            e2.this.f9030n = 1;
            if (!e2.this.f9029m && e2.this.f9023g != null) {
                e2 e2Var = e2.this;
                e2Var.b(e2Var.f9023g.getAdAudioDuration());
            }
            e2.this.f9019b.a(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onAdAudioStopped() {
            if (e2.this.f9030n == 1) {
                if (e2.this.f9025i != null && e2.this.f9024h != null) {
                    e2.this.f9021e.i();
                    e2.this.f9024h.b(e2.this.f9025i);
                }
                e2.this.f9030n = 0;
            }
            e2.this.f9019b.b(e2.this.f9020c);
        }

        @Override // com.my.target.instreamads.InstreamAudioAdPlayer.AdPlayerListener
        public void onVolumeChanged(float f10) {
            y6 y6Var;
            boolean z10;
            float f11 = this.f9031a;
            if (f10 == f11) {
                return;
            }
            if (f11 <= 0.0f || f10 > 0.0f) {
                if (f11 != 0.0f || f10 <= 0.0f || e2.this.d() == null || e2.this.f9025i == null) {
                    return;
                }
                y6Var = e2.this.f9021e;
                z10 = true;
            } else {
                if (e2.this.d() == null || e2.this.f9025i == null) {
                    return;
                }
                y6Var = e2.this.f9021e;
                z10 = false;
            }
            y6Var.b(z10);
            this.f9031a = f10;
            e2.this.f9022f = f10;
        }
    }

    public interface c {
        void a(float f10, float f11, k4 k4Var);

        void a(k4 k4Var);

        void a(String str, k4 k4Var);

        void b(k4 k4Var);

        void c(k4 k4Var);
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e2.this.a();
        }
    }

    public e2() {
        this.f9018a = new b();
        this.f9020c = new d();
    }

    public static e2 h() {
        return new e2();
    }

    public void a() {
        float adAudioDuration;
        float adAudioPosition;
        float f10;
        InstreamAudioAdPlayer instreamAudioAdPlayer;
        k4<AudioData> k4Var = this.f9025i;
        float duration = k4Var != null ? k4Var.getDuration() : 0.0f;
        if (this.f9025i == null) {
            this.f9019b.b(this.f9020c);
            return;
        }
        if (this.f9030n != 1 || (instreamAudioAdPlayer = this.f9023g) == null) {
            adAudioDuration = 0.0f;
            adAudioPosition = 0.0f;
            f10 = 0.0f;
        } else {
            adAudioDuration = instreamAudioAdPlayer.getAdAudioDuration();
            adAudioPosition = this.f9023g.getAdAudioPosition();
            f10 = duration - adAudioPosition;
        }
        if (this.f9030n != 1 || this.f9027k == adAudioPosition || adAudioDuration <= 0.0f) {
            this.f9026j++;
        } else {
            a(f10, adAudioPosition, duration);
        }
        if (this.f9026j >= (this.f9028l * 1000) / 200) {
            g();
        }
    }

    public final void a(float f10) {
        k4<AudioData> k4Var;
        this.f9021e.a(f10, f10);
        c cVar = this.f9024h;
        if (cVar != null && (k4Var = this.f9025i) != null) {
            cVar.a(0.0f, f10, k4Var);
        }
        b();
    }

    public final void a(float f10, float f11, float f12) {
        k4<AudioData> k4Var;
        this.f9026j = 0;
        this.f9027k = f11;
        if (f11 >= f12) {
            a(f12);
            return;
        }
        this.f9021e.a(f11, f12);
        c cVar = this.f9024h;
        if (cVar == null || (k4Var = this.f9025i) == null) {
            return;
        }
        cVar.a(f10, f12, k4Var);
    }

    public void a(int i10) {
        this.f9028l = i10;
    }

    public void a(c cVar) {
        this.f9024h = cVar;
    }

    public void a(InstreamAudioAdPlayer instreamAudioAdPlayer) {
        InstreamAudioAdPlayer instreamAudioAdPlayer2 = this.f9023g;
        if (instreamAudioAdPlayer2 != null) {
            instreamAudioAdPlayer2.setAdPlayerListener(null);
        }
        this.f9023g = instreamAudioAdPlayer;
        if (instreamAudioAdPlayer == null) {
            this.f9021e.a((Context) null);
        } else {
            instreamAudioAdPlayer.setAdPlayerListener(this.f9018a);
            this.f9021e.a(instreamAudioAdPlayer.getCurrentContext());
        }
    }

    public void a(k4<AudioData> k4Var) {
        this.f9025i = k4Var;
        this.f9021e.a(k4Var);
        this.f9029m = false;
        k4Var.getStatHolder().b(this.d);
        AudioData audioData = (AudioData) k4Var.getMediaData();
        if (audioData == null) {
            return;
        }
        Uri uri = Uri.parse(audioData.getUrl());
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(this.f9022f);
            this.f9023g.playAdAudio(uri);
        }
    }

    public final void b() {
        c cVar;
        this.f9019b.b(this.f9020c);
        if (this.f9030n != 2) {
            this.f9030n = 2;
            InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
            if (instreamAudioAdPlayer != null) {
                instreamAudioAdPlayer.stopAdAudio();
            }
            k4<AudioData> k4Var = this.f9025i;
            if (k4Var == null || (cVar = this.f9024h) == null) {
                return;
            }
            this.f9025i = null;
            cVar.a(k4Var);
        }
    }

    public final void b(float f10) {
        k4<AudioData> k4Var;
        c cVar;
        k4<AudioData> k4Var2 = this.f9025i;
        if (k4Var2 != null && (cVar = this.f9024h) != null) {
            cVar.c(k4Var2);
        }
        c cVar2 = this.f9024h;
        if (cVar2 != null && (k4Var = this.f9025i) != null) {
            cVar2.a(0.0f, f10, k4Var);
        }
        this.f9021e.a(0.0f, f10);
        this.f9029m = true;
    }

    public void c() {
        this.f9019b.close();
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.destroy();
        }
        this.f9023g = null;
    }

    public void c(float f10) {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.setVolume(f10);
        }
        this.f9022f = f10;
    }

    public Context d() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer == null) {
            return null;
        }
        return instreamAudioAdPlayer.getCurrentContext();
    }

    public InstreamAudioAdPlayer e() {
        return this.f9023g;
    }

    public float f() {
        return this.f9022f;
    }

    public final void g() {
        k4<AudioData> k4Var;
        c9.a("InstreamAdAudioController: Video freeze more then " + this.f9028l + " seconds, stopping");
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
        this.f9019b.b(this.f9020c);
        this.f9021e.g();
        c cVar = this.f9024h;
        if (cVar == null || (k4Var = this.f9025i) == null) {
            return;
        }
        cVar.a("Timeout", k4Var);
    }

    public void i() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.pauseAdAudio();
        }
    }

    public void j() {
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.resumeAdAudio();
        }
    }

    public void k() {
        if (this.f9030n == 1) {
            if (this.f9025i != null && this.f9024h != null) {
                this.f9021e.i();
                this.f9024h.b(this.f9025i);
            }
            this.f9030n = 0;
        }
        InstreamAudioAdPlayer instreamAudioAdPlayer = this.f9023g;
        if (instreamAudioAdPlayer != null) {
            instreamAudioAdPlayer.stopAdAudio();
        }
    }
}
