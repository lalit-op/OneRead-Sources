package ja;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<x> f13038b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13039c;
    public j d;

    public e(boolean z10) {
        this.f13037a = z10;
    }

    @Override // ja.h
    public final void b(x xVar) {
        xVar.getClass();
        ArrayList<x> arrayList = this.f13038b;
        if (arrayList.contains(xVar)) {
            return;
        }
        arrayList.add(xVar);
        this.f13039c++;
    }

    @Override // ja.h
    public Map h() {
        return Collections.emptyMap();
    }

    public final void o(int i10) {
        j jVar = this.d;
        int i11 = z.f13456a;
        for (int i12 = 0; i12 < this.f13039c; i12++) {
            this.f13038b.get(i12).e(jVar, this.f13037a, i10);
        }
    }

    public final void p() {
        j jVar = this.d;
        int i10 = z.f13456a;
        for (int i11 = 0; i11 < this.f13039c; i11++) {
            this.f13038b.get(i11).g(jVar, this.f13037a);
        }
        this.d = null;
    }

    public final void q(j jVar) {
        for (int i10 = 0; i10 < this.f13039c; i10++) {
            this.f13038b.get(i10).c();
        }
    }

    public final void r(j jVar) {
        this.d = jVar;
        for (int i10 = 0; i10 < this.f13039c; i10++) {
            this.f13038b.get(i10).i(jVar, this.f13037a);
        }
    }
}
