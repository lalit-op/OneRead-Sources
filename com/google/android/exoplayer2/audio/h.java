package com.google.android.exoplayer2.audio;

import alldocumentreader.office.viewer.filereader.viewer.pdf.h0;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.d1;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.y0;
import com.google.common.collect.ImmutableList;
import h.o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import ka.m;
import ka.z;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public final class h extends MediaCodecRenderer implements m {
    public final Context M0;
    public final com.google.android.exoplayer2.audio.a.C0055a N0;
    public final AudioSink O0;
    public int P0;
    public boolean Q0;
    public j0 R0;
    public long S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public d1.a W0;

    public final class a implements AudioSink.a {
        public a() {
        }

        public final void a(Exception exc) {
            ka.a.g("MediaCodecAudioRenderer", "Audio sink error", exc);
            com.google.android.exoplayer2.audio.a.C0055a c0055a = h.this.N0;
            Handler handler = c0055a.f5808a;
            if (handler != null) {
                handler.post(new o(3, c0055a, exc));
            }
        }
    }

    public h(Context context, com.google.android.exoplayer2.mediacodec.b bVar, Handler handler, d0.b bVar2, e eVar) {
        super(1, bVar, 44100.0f);
        this.M0 = context.getApplicationContext();
        this.O0 = eVar;
        this.N0 = new com.google.android.exoplayer2.audio.a.C0055a(handler, bVar2);
        eVar.f5859r = new a();
    }

    public static ImmutableList y0(com.google.android.exoplayer2.mediacodec.e eVar, j0 j0Var, boolean z10, AudioSink audioSink) {
        String str = j0Var.f6183l;
        if (str == null) {
            return ImmutableList.of();
        }
        if (audioSink.b(j0Var)) {
            List<com.google.android.exoplayer2.mediacodec.d> listE = MediaCodecUtil.e("audio/raw", false, false);
            com.google.android.exoplayer2.mediacodec.d dVar = listE.isEmpty() ? null : listE.get(0);
            if (dVar != null) {
                return ImmutableList.of(dVar);
            }
        }
        List<com.google.android.exoplayer2.mediacodec.d> listA = eVar.a(str, z10, false);
        String strB = MediaCodecUtil.b(j0Var);
        if (strB == null) {
            return ImmutableList.copyOf((Collection) listA);
        }
        List<com.google.android.exoplayer2.mediacodec.d> listA2 = eVar.a(strB, z10, false);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        aVarBuilder.d(listA);
        aVarBuilder.d(listA2);
        return aVarBuilder.f();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    public final void A() {
        com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        this.V0 = true;
        try {
            this.O0.flush();
            try {
                super.A();
            } finally {
                c0055a.a(this.H0);
            }
        } catch (Throwable th2) {
            try {
                super.A();
                throw th2;
            } finally {
                c0055a.a(this.H0);
            }
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void B(boolean z10, boolean z11) {
        w8.e eVar = new w8.e();
        this.H0 = eVar;
        com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        Handler handler = c0055a.f5808a;
        if (handler != null) {
            handler.post(new alldocumentreader.office.viewer.filereader.main.a(5, c0055a, eVar));
        }
        f1 f1Var = this.f6093c;
        f1Var.getClass();
        boolean z12 = f1Var.f6104a;
        AudioSink audioSink = this.O0;
        if (z12) {
            audioSink.q();
        } else {
            audioSink.n();
        }
        x xVar = this.f6094e;
        xVar.getClass();
        audioSink.r(xVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    public final void C(long j10, boolean z10) {
        super.C(j10, z10);
        this.O0.flush();
        this.S0 = j10;
        this.T0 = true;
        this.U0 = true;
    }

    @Override // com.google.android.exoplayer2.f
    public final void D() {
        AudioSink audioSink = this.O0;
        try {
            try {
                L();
                m0();
                DrmSession drmSession = this.D;
                if (drmSession != null) {
                    drmSession.c(null);
                }
                this.D = null;
                if (this.V0) {
                    this.V0 = false;
                    audioSink.reset();
                }
            } catch (Throwable th2) {
                DrmSession drmSession2 = this.D;
                if (drmSession2 != null) {
                    drmSession2.c(null);
                }
                this.D = null;
                throw th2;
            }
        } catch (Throwable th3) {
            if (this.V0) {
                this.V0 = false;
                audioSink.reset();
            }
            throw th3;
        }
    }

    @Override // com.google.android.exoplayer2.f
    public final void E() {
        this.O0.s();
    }

    @Override // com.google.android.exoplayer2.f
    public final void F() {
        z0();
        this.O0.d();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final w8.g J(com.google.android.exoplayer2.mediacodec.d dVar, j0 j0Var, j0 j0Var2) {
        w8.g gVarB = dVar.b(j0Var, j0Var2);
        int iX0 = x0(j0Var2, dVar);
        int i10 = this.P0;
        int i11 = gVarB.f17607e;
        if (iX0 > i10) {
            i11 |= 64;
        }
        int i12 = i11;
        return new w8.g(dVar.f6331a, j0Var, j0Var2, i12 != 0 ? 0 : gVarB.d, i12);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final float T(float f10, j0[] j0VarArr) {
        int iMax = -1;
        for (j0 j0Var : j0VarArr) {
            int i10 = j0Var.f6195z;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f10 * iMax;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final ArrayList U(com.google.android.exoplayer2.mediacodec.e eVar, j0 j0Var, boolean z10) {
        ImmutableList immutableListY0 = y0(eVar, j0Var, z10, this.O0);
        Pattern pattern = MediaCodecUtil.f6311a;
        ArrayList arrayList = new ArrayList(immutableListY0);
        Collections.sort(arrayList, new j9.j(new alldocumentreader.office.viewer.filereader.viewer.pdf.h(j0Var, 4)));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final com.google.android.exoplayer2.mediacodec.c.a W(com.google.android.exoplayer2.mediacodec.d dVar, j0 j0Var, MediaCrypto mediaCrypto, float f10) {
        boolean z10;
        boolean z11;
        j0[] j0VarArr = this.f6097h;
        j0VarArr.getClass();
        int iX0 = x0(j0Var, dVar);
        boolean z12 = false;
        if (j0VarArr.length != 1) {
            for (j0 j0Var2 : j0VarArr) {
                if (dVar.b(j0Var, j0Var2).d != 0) {
                    iX0 = Math.max(iX0, x0(j0Var2, dVar));
                }
            }
        }
        this.P0 = iX0;
        int i10 = z.f13456a;
        if (i10 < 24 && "OMX.SEC.aac.dec".equals(dVar.f6331a) && "samsung".equals(z.f13458c)) {
            String str = z.f13457b;
            if (str.startsWith("zeroflte") || str.startsWith("herolte") || str.startsWith("heroqlte")) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.Q0 = z10;
        int i11 = this.P0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", dVar.f6333c);
        mediaFormat.setInteger("channel-count", j0Var.f6194y);
        int i12 = j0Var.f6195z;
        mediaFormat.setInteger("sample-rate", i12);
        alldocumentreader.office.viewer.filereader.utils.o.o(mediaFormat, j0Var.f6185n);
        alldocumentreader.office.viewer.filereader.utils.o.j(mediaFormat, "max-input-size", i11);
        if (i10 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                if (i10 == 23) {
                    String str2 = z.d;
                    if ("ZTE B2017G".equals(str2) || "AXON 7 mini".equals(str2)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (!z11) {
                    mediaFormat.setFloat("operating-rate", f10);
                }
            }
        }
        String str3 = j0Var.f6183l;
        if (i10 <= 28 && "audio/ac4".equals(str3)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i10 >= 24) {
            j0.a aVar = new j0.a();
            aVar.f6205k = "audio/raw";
            aVar.x = j0Var.f6194y;
            aVar.f6217y = i12;
            aVar.f6218z = 4;
            if (this.O0.u(aVar.a()) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i10 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if ("audio/raw".equals(dVar.f6332b) && !"audio/raw".equals(str3)) {
            z12 = true;
        }
        this.R0 = z12 ? j0Var : null;
        return new com.google.android.exoplayer2.mediacodec.c.a(dVar, mediaFormat, j0Var, null, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.d1
    public final boolean a() {
        return this.O0.j() || super.a();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void b0(Exception exc) {
        ka.a.g("MediaCodecAudioRenderer", "Audio codec error", exc);
        com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        Handler handler = c0055a.f5808a;
        if (handler != null) {
            handler.post(new h0(4, c0055a, exc));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.d1
    public final boolean c() {
        return this.D0 && this.O0.c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void c0(final String str, final long j10, final long j11) {
        final com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        Handler handler = c0055a.f5808a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: v8.g
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    long j12 = j10;
                    long j13 = j11;
                    com.google.android.exoplayer2.audio.a aVar = c0055a.f5809b;
                    int i10 = z.f13456a;
                    aVar.i(j12, str2, j13);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void d0(String str) {
        com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        Handler handler = c0055a.f5808a;
        if (handler != null) {
            handler.post(new h0(3, c0055a, str));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final w8.g e0(t1.b bVar) {
        w8.g gVarE0 = super.e0(bVar);
        j0 j0Var = (j0) bVar.f16149c;
        com.google.android.exoplayer2.audio.a.C0055a c0055a = this.N0;
        Handler handler = c0055a.f5808a;
        if (handler != null) {
            handler.post(new r.a(1, c0055a, j0Var, gVarE0));
        }
        return gVarE0;
    }

    @Override // ka.m
    public final y0 f() {
        return this.O0.f();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void f0(j0 j0Var, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iS;
        int i10;
        j0 j0Var2 = this.R0;
        int[] iArr = null;
        if (j0Var2 != null) {
            j0Var = j0Var2;
        } else if (this.J != null) {
            if ("audio/raw".equals(j0Var.f6183l)) {
                iS = j0Var.A;
            } else if (z.f13456a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iS = mediaFormat.containsKey("v-bits-per-sample") ? z.s(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iS = mediaFormat.getInteger("pcm-encoding");
            }
            j0.a aVar = new j0.a();
            aVar.f6205k = "audio/raw";
            aVar.f6218z = iS;
            aVar.A = j0Var.B;
            aVar.B = j0Var.C;
            aVar.x = mediaFormat.getInteger("channel-count");
            aVar.f6217y = mediaFormat.getInteger("sample-rate");
            j0 j0Var3 = new j0(aVar);
            if (this.Q0 && j0Var3.f6194y == 6 && (i10 = j0Var.f6194y) < 6) {
                int[] iArr2 = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr2[i11] = i11;
                }
                iArr = iArr2;
            }
            j0Var = j0Var3;
        }
        try {
            this.O0.l(j0Var, iArr);
        } catch (AudioSink.ConfigurationException e4) {
            throw y(e4.format, e4, false, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        }
    }

    @Override // ka.m
    public final void g(y0 y0Var) {
        this.O0.g(y0Var);
    }

    @Override // com.google.android.exoplayer2.d1, com.google.android.exoplayer2.e1
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void h0() {
        this.O0.o();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void i0(DecoderInputBuffer decoderInputBuffer) {
        if (!this.T0 || decoderInputBuffer.g()) {
            return;
        }
        if (Math.abs(decoderInputBuffer.f5992e - this.S0) > 500000) {
            this.S0 = decoderInputBuffer.f5992e;
        }
        this.T0 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final boolean k0(long j10, long j11, com.google.android.exoplayer2.mediacodec.c cVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, j0 j0Var) throws ExoPlaybackException {
        byteBuffer.getClass();
        if (this.R0 != null && (i11 & 2) != 0) {
            cVar.getClass();
            cVar.h(i10, false);
            return true;
        }
        AudioSink audioSink = this.O0;
        if (z10) {
            if (cVar != null) {
                cVar.h(i10, false);
            }
            this.H0.f17596f += i12;
            audioSink.o();
            return true;
        }
        try {
            if (!audioSink.t(byteBuffer, j12, i12)) {
                return false;
            }
            if (cVar != null) {
                cVar.h(i10, false);
            }
            this.H0.f17595e += i12;
            return true;
        } catch (AudioSink.InitializationException e4) {
            throw y(e4.format, e4, e4.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        } catch (AudioSink.WriteException e10) {
            throw y(j0Var, e10, e10.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // ka.m
    public final long n() {
        if (this.f6095f == 2) {
            z0();
        }
        return this.S0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final void n0() throws ExoPlaybackException {
        try {
            this.O0.i();
        } catch (AudioSink.WriteException e4) {
            throw y(e4.format, e4, e4.isRecoverable, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.a1.b
    public final void r(int i10, Object obj) {
        AudioSink audioSink = this.O0;
        if (i10 == 2) {
            audioSink.setVolume(((Float) obj).floatValue());
        }
        if (i10 == 3) {
            audioSink.p((v8.d) obj);
            return;
        }
        if (i10 == 6) {
            audioSink.h((v8.k) obj);
            return;
        }
        switch (i10) {
            case 9:
                audioSink.v(((Boolean) obj).booleanValue());
                break;
            case 10:
                audioSink.k(((Integer) obj).intValue());
                break;
            case 11:
                this.W0 = (d1.a) obj;
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public final boolean s0(j0 j0Var) {
        return this.O0.b(j0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
    
        if ((r4.isEmpty() ? null : r4.get(0)) != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int t0(com.google.android.exoplayer2.mediacodec.e r12, com.google.android.exoplayer2.j0 r13) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.h.t0(com.google.android.exoplayer2.mediacodec.e, com.google.android.exoplayer2.j0):int");
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.d1
    public final m w() {
        return this;
    }

    public final int x0(j0 j0Var, com.google.android.exoplayer2.mediacodec.d dVar) {
        int i10;
        if (!"OMX.google.raw.decoder".equals(dVar.f6331a) || (i10 = z.f13456a) >= 24 || (i10 == 23 && z.z(this.M0))) {
            return j0Var.f6184m;
        }
        return -1;
    }

    public final void z0() {
        long jM = this.O0.m(c());
        if (jM != Long.MIN_VALUE) {
            if (!this.U0) {
                jM = Math.max(this.S0, jM);
            }
            this.S0 = jM;
            this.U0 = false;
        }
    }
}
