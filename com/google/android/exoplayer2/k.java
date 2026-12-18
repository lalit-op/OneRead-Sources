package com.google.android.exoplayer2;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class k implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ja.k f6228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6230c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6235i;

    public k() {
        ja.k kVar = new ja.k();
        i(2500, 0, "bufferForPlaybackMs", "0");
        i(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        i(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        i(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        i(50000, 50000, "maxBufferMs", "minBufferMs");
        i(0, 0, "backBufferDurationMs", "0");
        this.f6228a = kVar;
        long j10 = 50000;
        this.f6229b = ka.z.A(j10);
        this.f6230c = ka.z.A(j10);
        this.d = ka.z.A(2500);
        this.f6231e = ka.z.A(5000);
        this.f6232f = -1;
        this.f6234h = 13107200;
        this.f6233g = ka.z.A(0);
    }

    public static void i(int i10, int i11, String str, String str2) {
        boolean z10 = i10 >= i11;
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 21);
        sb2.append(str);
        sb2.append(" cannot be less than ");
        sb2.append(str2);
        ka.a.b(sb2.toString(), z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.exoplayer2.m0
    public final void a(d1[] d1VarArr, ia.f[] fVarArr) {
        int iMax = this.f6232f;
        if (iMax == -1) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = 13107200;
                if (i10 < d1VarArr.length) {
                    if (fVarArr[i10] != null) {
                        switch (d1VarArr[i10].x()) {
                            case -2:
                                i12 = 0;
                                i11 += i12;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i12 = 144310272;
                                i11 += i12;
                                break;
                            case 1:
                                i11 += i12;
                                break;
                            case 2:
                                i12 = 131072000;
                                i11 += i12;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i12 = 131072;
                                i11 += i12;
                                break;
                        }
                    }
                    i10++;
                } else {
                    iMax = Math.max(13107200, i11);
                }
            }
        }
        this.f6234h = iMax;
        this.f6228a.a(iMax);
    }

    @Override // com.google.android.exoplayer2.m0
    public final boolean b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.m0
    public final long c() {
        return this.f6233g;
    }

    @Override // com.google.android.exoplayer2.m0
    public final boolean d(long j10, float f10) {
        int i10;
        ja.k kVar = this.f6228a;
        synchronized (kVar) {
            i10 = kVar.d * kVar.f13059b;
        }
        boolean z10 = i10 >= this.f6234h;
        long j11 = this.f6230c;
        long jMin = this.f6229b;
        if (f10 > 1.0f) {
            jMin = Math.min(ka.z.r(jMin, f10), j11);
        }
        if (j10 < Math.max(jMin, 500000L)) {
            boolean z11 = z10 ? false : true;
            this.f6235i = z11;
            if (!z11 && j10 < 500000) {
                Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= j11 || z10) {
            this.f6235i = false;
        }
        return this.f6235i;
    }

    @Override // com.google.android.exoplayer2.m0
    public final void e() {
        j(true);
    }

    @Override // com.google.android.exoplayer2.m0
    public final boolean f(long j10, float f10, boolean z10, long j11) {
        int i10;
        long jU = ka.z.u(j10, f10);
        long jMin = z10 ? this.f6231e : this.d;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        if (jMin > 0 && jU < jMin) {
            ja.k kVar = this.f6228a;
            synchronized (kVar) {
                i10 = kVar.d * kVar.f13059b;
            }
            if (i10 < this.f6234h) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.m0
    public final ja.k g() {
        return this.f6228a;
    }

    @Override // com.google.android.exoplayer2.m0
    public final void h() {
        j(true);
    }

    public final void j(boolean z10) {
        int i10 = this.f6232f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.f6234h = i10;
        this.f6235i = false;
        if (z10) {
            ja.k kVar = this.f6228a;
            synchronized (kVar) {
                if (kVar.f13058a) {
                    kVar.a(0);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.m0
    public final void onPrepared() {
        j(false);
    }
}
