package aa;

import android.graphics.Path;
import e6.r;
import f6.i;
import i6.j;
import java.util.List;
import m6.g;
import y9.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f255a;

    @Override // y9.f
    public int a(long j10) {
        return -1;
    }

    @Override // y9.f
    public long b(int i10) {
        return 0L;
    }

    @Override // y9.f
    public List c(long j10) {
        return this.f255a;
    }

    @Override // y9.f
    public int d() {
        return 1;
    }

    @Override // i6.j
    public f6.a e() {
        List list = this.f255a;
        return ((n6.a) list.get(0)).c() ? new f6.j(list) : new i(list);
    }

    @Override // i6.j
    public List f() {
        return this.f255a;
    }

    @Override // i6.j
    public boolean g() {
        List list = this.f255a;
        return list.size() == 1 && ((n6.a) list.get(0)).c();
    }

    public void h(Path path) {
        List list = this.f255a;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            r rVar = (r) list.get(size);
            g.a aVar = g.f14383a;
            if (rVar != null && !rVar.f10696a) {
                g.a(path, rVar.d.k() / 100.0f, rVar.f10699e.k() / 100.0f, rVar.f10700f.k() / 360.0f);
            }
        }
    }
}
