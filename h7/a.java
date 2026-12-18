package h7;

import com.bumptech.glide.load.data.j;
import g7.f;
import g7.l;
import g7.m;
import g7.n;
import g7.o;
import g7.r;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n<f, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a7.d<Integer> f11817b = a7.d.a(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<f, f> f11818a;

    /* JADX INFO: renamed from: h7.a$a, reason: collision with other inner class name */
    public static class C0127a implements o<f, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m<f, f> f11819a = new m<>();

        @Override // g7.o
        public final n<f, InputStream> b(r rVar) {
            return new a(this.f11819a);
        }
    }

    public a(m<f, f> mVar) {
        this.f11818a = mVar;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(f fVar) {
        return true;
    }

    @Override // g7.n
    public final n.a<InputStream> b(f fVar, int i10, int i11, a7.e eVar) {
        f fVar2 = fVar;
        m<f, f> mVar = this.f11818a;
        if (mVar != null) {
            m.a aVarA = m.a.a(fVar2);
            l lVar = mVar.f11510a;
            Object objA = lVar.a(aVarA);
            ArrayDeque arrayDeque = m.a.d;
            synchronized (arrayDeque) {
                arrayDeque.offer(aVarA);
            }
            f fVar3 = (f) objA;
            if (fVar3 == null) {
                lVar.d(m.a.a(fVar2), fVar2);
            } else {
                fVar2 = fVar3;
            }
        }
        return new n.a<>(fVar2, new j(fVar2, ((Integer) eVar.c(f11817b)).intValue()));
    }
}
