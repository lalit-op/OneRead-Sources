package x9;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f18740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<t9.c> f18741b;

    public b(a aVar, List list) {
        this.f18740a = aVar;
        this.f18741b = list;
    }

    @Override // x9.d
    public final com.google.android.exoplayer2.upstream.c.a<c> a(com.google.android.exoplayer2.source.hls.playlist.d dVar, com.google.android.exoplayer2.source.hls.playlist.c cVar) {
        return new t9.b(this.f18740a.a(dVar, cVar), this.f18741b);
    }

    @Override // x9.d
    public final com.google.android.exoplayer2.upstream.c.a<c> b() {
        return new t9.b(this.f18740a.b(), this.f18741b);
    }
}
