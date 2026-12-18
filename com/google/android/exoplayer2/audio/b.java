package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public long A;
    public long B;
    public long C;
    public boolean D;
    public long E;
    public long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f5810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f5811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AudioTrack f5812c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v8.j f5814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Method f5822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5823o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5824p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5825q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5826r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5827s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f5828u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5829v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5830w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f5831y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f5832z;

    public interface a {
        void a(long j10);

        void b(int i10, long j10);

        void c(long j10);

        void d(long j10, long j11, long j12, long j13);

        void e(long j10, long j11, long j12, long j13);
    }

    public b(e.j jVar) {
        this.f5810a = jVar;
        if (z.f13456a >= 18) {
            try {
                this.f5822n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f5811b = new long[10];
    }

    public final long a() {
        AudioTrack audioTrack = this.f5812c;
        audioTrack.getClass();
        if (this.x != -9223372036854775807L) {
            return Math.min(this.A, this.f5832z + ((((SystemClock.elapsedRealtime() * 1000) - this.x) * ((long) this.f5815g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f5816h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f5828u = this.f5827s;
            }
            playbackHeadPosition += this.f5828u;
        }
        if (z.f13456a <= 29) {
            if (playbackHeadPosition == 0 && this.f5827s > 0 && playState == 3) {
                if (this.f5831y == -9223372036854775807L) {
                    this.f5831y = SystemClock.elapsedRealtime();
                }
                return this.f5827s;
            }
            this.f5831y = -9223372036854775807L;
        }
        if (this.f5827s > playbackHeadPosition) {
            this.t++;
        }
        this.f5827s = playbackHeadPosition;
        return playbackHeadPosition + (this.t << 32);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    public final boolean b(long j10) {
        boolean z10;
        if (j10 > a()) {
            return true;
        }
        if (this.f5816h) {
            AudioTrack audioTrack = this.f5812c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2 && a() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public final void c(AudioTrack audioTrack, boolean z10, int i10, int i11, int i12) {
        boolean z11;
        this.f5812c = audioTrack;
        this.d = i11;
        this.f5813e = i12;
        this.f5814f = new v8.j(audioTrack);
        this.f5815g = audioTrack.getSampleRate();
        if (z10) {
            z11 = z.f13456a < 23 && (i10 == 5 || i10 == 6);
        }
        this.f5816h = z11;
        boolean zY = z.y(i10);
        this.f5825q = zY;
        this.f5817i = zY ? (((long) (i12 / i11)) * 1000000) / ((long) this.f5815g) : -9223372036854775807L;
        this.f5827s = 0L;
        this.t = 0L;
        this.f5828u = 0L;
        this.f5824p = false;
        this.x = -9223372036854775807L;
        this.f5831y = -9223372036854775807L;
        this.f5826r = 0L;
        this.f5823o = 0L;
        this.f5818j = 1.0f;
    }
}
