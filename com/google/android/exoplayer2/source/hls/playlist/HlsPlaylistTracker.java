package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import java.io.IOException;
import u9.t;

/* JADX INFO: loaded from: classes.dex */
public interface HlsPlaylistTracker {

    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri uri) {
            this.url = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri uri) {
            this.url = uri;
        }
    }

    public interface a {
        void f();

        boolean h(Uri uri, com.google.android.exoplayer2.upstream.b.c cVar, boolean z10);
    }

    public interface b {
    }

    boolean a(Uri uri);

    void b(a aVar);

    void c(Uri uri);

    long d();

    void e(Uri uri, t.a aVar, b bVar);

    boolean f();

    d i();

    boolean j(Uri uri, long j10);

    void k();

    void l(Uri uri);

    void m(a aVar);

    c n(Uri uri, boolean z10);

    void stop();
}
