package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.j0;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6067a = new a();

    public class a implements d {
        @Override // com.google.android.exoplayer2.drm.d
        public final /* synthetic */ void a() {
        }

        @Override // com.google.android.exoplayer2.drm.d
        public final int b(j0 j0Var) {
            return j0Var.f6186o != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.d
        public final DrmSession c(c.a aVar, j0 j0Var) {
            if (j0Var.f6186o == null) {
                return null;
            }
            return new f(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // com.google.android.exoplayer2.drm.d
        public final /* synthetic */ b d(c.a aVar, j0 j0Var) {
            return b.Q;
        }

        @Override // com.google.android.exoplayer2.drm.d
        public final void e(Looper looper, x xVar) {
        }

        @Override // com.google.android.exoplayer2.drm.d
        public final /* synthetic */ void release() {
        }
    }

    public interface b {
        public static final a5.a Q = new a5.a(7);

        void release();
    }

    void a();

    int b(j0 j0Var);

    DrmSession c(c.a aVar, j0 j0Var);

    b d(c.a aVar, j0 j0Var);

    void e(Looper looper, x xVar);

    void release();
}
