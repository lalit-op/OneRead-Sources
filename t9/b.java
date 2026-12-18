package t9;

import android.net.Uri;
import ja.i;
import java.util.List;
import t9.a;

/* JADX INFO: loaded from: classes.dex */
public final class b<T extends a<T>> implements com.google.android.exoplayer2.upstream.c.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.c.a<? extends T> f16285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c> f16286b;

    public b(com.google.android.exoplayer2.upstream.c.a<? extends T> aVar, List<c> list) {
        this.f16285a = aVar;
        this.f16286b = list;
    }

    @Override // com.google.android.exoplayer2.upstream.c.a
    public final Object a(Uri uri, i iVar) {
        a aVar = (a) this.f16285a.a(uri, iVar);
        List<c> list = this.f16286b;
        return (list == null || list.isEmpty()) ? aVar : (a) aVar.a(list);
    }
}
