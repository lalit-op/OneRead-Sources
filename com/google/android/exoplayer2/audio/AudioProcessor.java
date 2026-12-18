package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f5803a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(a aVar) {
            String strValueOf = String.valueOf(aVar);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18);
            sb2.append("Unhandled format: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f5804e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5807c;
        public final int d;

        public a(int i10, int i11, int i12) {
            this.f5805a = i10;
            this.f5806b = i11;
            this.f5807c = i12;
            this.d = z.y(i12) ? z.t(i12, i11) : -1;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(83);
            sb2.append("AudioFormat[sampleRate=");
            sb2.append(this.f5805a);
            sb2.append(", channelCount=");
            sb2.append(this.f5806b);
            sb2.append(", encoding=");
            sb2.append(this.f5807c);
            sb2.append(']');
            return sb2.toString();
        }
    }

    boolean a();

    ByteBuffer b();

    boolean c();

    void d(ByteBuffer byteBuffer);

    a e(a aVar);

    void f();

    void flush();

    void reset();
}
