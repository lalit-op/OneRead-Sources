package h7;

import g7.f;
import g7.n;
import g7.o;
import g7.r;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class e implements n<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<f, InputStream> f11839a;

    public static class a implements o<URL, InputStream> {
        @Override // g7.o
        public final n<URL, InputStream> b(r rVar) {
            return new e(rVar.c(f.class, InputStream.class));
        }
    }

    public e(n<f, InputStream> nVar) {
        this.f11839a = nVar;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(URL url) {
        return true;
    }

    @Override // g7.n
    public final n.a<InputStream> b(URL url, int i10, int i11, a7.e eVar) {
        return this.f11839a.b(new f(url), i10, i11, eVar);
    }
}
