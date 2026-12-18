package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.y0;
import java.nio.ByteBuffer;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public interface AudioSink {

    public static final class ConfigurationException extends Exception {
        public final j0 format;

        public ConfigurationException(String str, j0 j0Var) {
            super(str);
            this.format = j0Var;
        }

        public ConfigurationException(Throwable th2, j0 j0Var) {
            super(th2);
            this.format = j0Var;
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final j0 format;
        public final boolean isRecoverable;

        public InitializationException(int i10, int i11, int i12, int i13, j0 j0Var, boolean z10, Exception exc) {
            String str = z10 ? " (recoverable)" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + 80);
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            super(alldocumentreader.office.viewer.filereader.utils.d.e(sb2, ")", str), exc);
            this.audioTrackState = i10;
            this.isRecoverable = z10;
            this.format = j0Var;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long j10, long j11) {
            StringBuilder sb2 = new StringBuilder(103);
            sb2.append("Unexpected audio track timestamp discontinuity: expected ");
            sb2.append(j11);
            sb2.append(", got ");
            sb2.append(j10);
            super(sb2.toString());
            this.actualPresentationTimeUs = j10;
            this.expectedPresentationTimeUs = j11;
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final j0 format;
        public final boolean isRecoverable;

        public WriteException(int i10, j0 j0Var, boolean z10) {
            super(alldocumentreader.office.viewer.filereader.utils.d.a(36, "AudioTrack write failed: ", i10));
            this.isRecoverable = z10;
            this.errorCode = i10;
            this.format = j0Var;
        }
    }

    public interface a {
    }

    boolean b(j0 j0Var);

    boolean c();

    void d();

    y0 f();

    void flush();

    void g(y0 y0Var);

    void h(v8.k kVar);

    void i();

    boolean j();

    void k(int i10);

    void l(j0 j0Var, int[] iArr);

    long m(boolean z10);

    void n();

    void o();

    void p(v8.d dVar);

    void q();

    void r(x xVar);

    void reset();

    void s();

    void setVolume(float f10);

    boolean t(ByteBuffer byteBuffer, long j10, int i10);

    int u(j0 j0Var);

    void v(boolean z10);
}
