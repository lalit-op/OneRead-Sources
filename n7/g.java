package n7;

import android.graphics.Bitmap;
import c7.l;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a7.f<z6.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.c f14840a;

    public g(d7.c cVar) {
        this.f14840a = cVar;
    }

    @Override // a7.f
    public final /* bridge */ /* synthetic */ boolean a(z6.a aVar, a7.e eVar) {
        return true;
    }

    @Override // a7.f
    public final l<Bitmap> b(z6.a aVar, int i10, int i11, a7.e eVar) {
        return j7.d.a(aVar.a(), this.f14840a);
    }
}
