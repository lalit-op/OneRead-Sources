package com.google.android.exoplayer2;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface z0 {

    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ka.h f6929a;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.z0$a$a, reason: collision with other inner class name */
        public static final class C0066a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ka.h.a f6930a = new ka.h.a();

            public final void a(int i10, boolean z10) {
                ka.h.a aVar = this.f6930a;
                if (z10) {
                    aVar.a(i10);
                } else {
                    aVar.getClass();
                }
            }
        }

        static {
            new SparseBooleanArray();
            ka.a.e(!false);
        }

        public a(ka.h hVar) {
            this.f6929a = hVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f6929a.equals(((a) obj).f6929a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f6929a.hashCode();
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            int i10 = 0;
            while (true) {
                ka.h hVar = this.f6929a;
                if (i10 >= hVar.b()) {
                    bundle.putIntegerArrayList(Integer.toString(0, 36), arrayList);
                    return bundle;
                }
                arrayList.add(Integer.valueOf(hVar.a(i10)));
                i10++;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ka.h f6931a;

        public b(ka.h hVar) {
            this.f6931a = hVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f6931a.equals(((b) obj).f6931a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f6931a.hashCode();
        }
    }

    public interface c {
        void onAvailableCommandsChanged(a aVar);

        void onCues(List<y9.a> list);

        void onDeviceInfoChanged(n nVar);

        void onDeviceVolumeChanged(int i10, boolean z10);

        void onEvents(z0 z0Var, b bVar);

        void onIsLoadingChanged(boolean z10);

        void onIsPlayingChanged(boolean z10);

        @Deprecated
        void onLoadingChanged(boolean z10);

        void onMediaItemTransition(n0 n0Var, int i10);

        void onMediaMetadataChanged(o0 o0Var);

        void onMetadata(k9.a aVar);

        void onPlayWhenReadyChanged(boolean z10, int i10);

        void onPlaybackParametersChanged(y0 y0Var);

        void onPlaybackStateChanged(int i10);

        void onPlaybackSuppressionReasonChanged(int i10);

        void onPlayerError(PlaybackException playbackException);

        void onPlayerErrorChanged(PlaybackException playbackException);

        @Deprecated
        void onPlayerStateChanged(boolean z10, int i10);

        @Deprecated
        void onPositionDiscontinuity(int i10);

        void onPositionDiscontinuity(d dVar, d dVar2, int i10);

        void onRenderedFirstFrame();

        @Deprecated
        void onSeekProcessed();

        void onSkipSilenceEnabledChanged(boolean z10);

        void onSurfaceSizeChanged(int i10, int i11);

        void onTimelineChanged(l1 l1Var, int i10);

        @Deprecated
        void onTracksChanged(u9.f0 f0Var, ia.j jVar);

        void onTracksInfoChanged(m1 m1Var);

        void onVideoSizeChanged(la.p pVar);

        void onVolumeChanged(float f10);
    }

    public static final class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f6932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n0 f6934c;
        public final Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f6936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f6937g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f6938h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f6939i;

        public d(Object obj, int i10, n0 n0Var, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this.f6932a = obj;
            this.f6933b = i10;
            this.f6934c = n0Var;
            this.d = obj2;
            this.f6935e = i11;
            this.f6936f = j10;
            this.f6937g = j11;
            this.f6938h = i12;
            this.f6939i = i13;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f6933b == dVar.f6933b && this.f6935e == dVar.f6935e && this.f6936f == dVar.f6936f && this.f6937g == dVar.f6937g && this.f6938h == dVar.f6938h && this.f6939i == dVar.f6939i && com.google.common.base.e.a(this.f6932a, dVar.f6932a) && com.google.common.base.e.a(this.d, dVar.d) && com.google.common.base.e.a(this.f6934c, dVar.f6934c);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f6932a, Integer.valueOf(this.f6933b), this.f6934c, this.d, Integer.valueOf(this.f6935e), Long.valueOf(this.f6936f), Long.valueOf(this.f6937g), Integer.valueOf(this.f6938h), Integer.valueOf(this.f6939i)});
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(a(0), this.f6933b);
            bundle.putBundle(a(1), ka.b.e(this.f6934c));
            bundle.putInt(a(2), this.f6935e);
            bundle.putLong(a(3), this.f6936f);
            bundle.putLong(a(4), this.f6937g);
            bundle.putInt(a(5), this.f6938h);
            bundle.putInt(a(6), this.f6939i);
            return bundle;
        }
    }

    boolean a();

    long b();

    int c();

    boolean d();

    int e();

    long f();

    boolean g();

    boolean h();

    int i();

    int j();

    boolean k();

    l1 l();

    long m();

    boolean n();
}
