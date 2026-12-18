package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.a$a, reason: collision with other inner class name */
    public static final class C0055a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f5808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f5809b;

        public C0055a(Handler handler, d0.b bVar) {
            this.f5808a = handler;
            this.f5809b = bVar;
        }

        public final void a(w8.e eVar) {
            synchronized (eVar) {
            }
            Handler handler = this.f5808a;
            if (handler != null) {
                handler.post(new com.drojian.pdfedit.relation.ui.base.a(2, this, eVar));
            }
        }
    }

    void a(w8.e eVar);

    void d(w8.e eVar);

    void e(String str);

    void i(long j10, String str, long j11);

    void k(Exception exc);

    void l(long j10);

    void m(Exception exc);

    void o(j0 j0Var, w8.g gVar);

    void onSkipSilenceEnabledChanged(boolean z10);

    @Deprecated
    void q();

    void s(int i10, long j10, long j11);
}
