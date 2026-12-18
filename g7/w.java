package g7;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class w<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f11552b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<f, Data> f11553a;

    public static class a implements o<Uri, InputStream> {
        @Override // g7.o
        public final n<Uri, InputStream> b(r rVar) {
            return new w(rVar.c(f.class, InputStream.class));
        }
    }

    public w(n<f, Data> nVar) {
        this.f11553a = nVar;
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        return f11552b.contains(uri.getScheme());
    }

    @Override // g7.n
    public final n.a b(Uri uri, int i10, int i11, a7.e eVar) {
        return this.f11553a.b(new f(uri.toString()), i10, i11, eVar);
    }
}
