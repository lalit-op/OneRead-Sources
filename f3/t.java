package f3;

import android.graphics.Bitmap;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class t extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10975c;
    public p d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f10976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10977f;

    public class a implements j0 {
        public a() {
        }

        @Override // f3.j0
        public final void a(e3.d dVar) {
            Bitmap bitmap = t.this.f10976e;
            if (bitmap != null) {
                dVar.f10541g.clipRect(0, 0, 16, 16);
                dVar.f10541g.setBitmap(bitmap);
            }
        }
    }

    public t() {
        super(94);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        dVar.f10542h[this.f10977f] = new a();
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        t tVar = new t();
        tVar.f10977f = (int) cVar.m();
        cVar.b(24);
        tVar.d = new p(cVar);
        tVar.f10975c = (int) cVar.m();
        q qVar = (q) tVar.d.f10931b;
        tVar.f10976e = e3.b.a(qVar, qVar.f10947a, qVar.f10948b, cVar, (((i10 - 4) - 24) - 40) - 4, null);
        return tVar;
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  usage: " + this.f10975c + "\n" + this.d.toString();
    }
}
