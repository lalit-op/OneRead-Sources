package e6;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p implements l, f6.a.InterfaceC0111a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c6.k f10688c;
    public final f6.a<?, Path> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10689e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10686a = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aa.c f10690f = new aa.c();

    public p(c6.k kVar, com.airbnb.lottie.model.layer.a aVar, j6.j jVar) {
        jVar.getClass();
        this.f10687b = jVar.d;
        this.f10688c = kVar;
        f6.a<?, Path> aVarE = jVar.f12884c.e();
        this.d = aVarE;
        aVar.d(aVarE);
        aVarE.a(this);
    }

    @Override // f6.a.InterfaceC0111a
    public final void a() {
        this.f10689e = false;
        this.f10688c.invalidateSelf();
    }

    @Override // e6.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            b bVar = (b) arrayList.get(i10);
            if (bVar instanceof r) {
                r rVar = (r) bVar;
                if (rVar.f10698c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f10690f.f255a.add(rVar);
                    rVar.d(this);
                }
            }
            i10++;
        }
    }

    @Override // e6.l
    public final Path getPath() {
        boolean z10 = this.f10689e;
        Path path = this.f10686a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f10687b) {
            this.f10689e = true;
            return path;
        }
        path.set(this.d.f());
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f10690f.h(path);
        this.f10689e = true;
        return path;
    }
}
