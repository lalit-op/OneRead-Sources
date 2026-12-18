package x9;

import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {
    @Override // x9.d
    public final com.google.android.exoplayer2.upstream.c.a<c> a(com.google.android.exoplayer2.source.hls.playlist.d dVar, com.google.android.exoplayer2.source.hls.playlist.c cVar) {
        return new HlsPlaylistParser(dVar, cVar);
    }

    @Override // x9.d
    public final com.google.android.exoplayer2.upstream.c.a<c> b() {
        return new HlsPlaylistParser(com.google.android.exoplayer2.source.hls.playlist.d.f6743n, null);
    }
}
