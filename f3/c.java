package f3;

import android.graphics.Matrix;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10844c;

    public c(int i10, int i11) {
        super(i10);
        this.f10844c = i11;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    public final void d(e3.d dVar, androidx.appcompat.widget.wps.java.awt.b bVar) {
        androidx.appcompat.widget.wps.java.awt.geom.b bVar2;
        if (bVar != null) {
            int i10 = this.f10844c;
            if (i10 == 1) {
                dVar.b(bVar);
            } else if (i10 == 5) {
                Matrix matrix = dVar.f10541g.getMatrix();
                dVar.i(dVar.f10541g);
                dVar.k(dVar.f10540f);
                dVar.f10541g.setMatrix(matrix);
                dVar.b(bVar);
            } else if (i10 == 4) {
                androidx.appcompat.widget.wps.java.awt.geom.b bVar3 = dVar.f10557y;
                if (bVar3 != null) {
                    bVar2 = new androidx.appcompat.widget.wps.java.awt.geom.b(bVar);
                    bVar2.f2579a = new androidx.appcompat.widget.wps.java.awt.geom.d.e().b(bVar2.f2579a, new androidx.appcompat.widget.wps.java.awt.geom.b(bVar3).f2579a);
                    bVar2.f2580b = null;
                    dVar.k(bVar2);
                } else {
                    dVar.k(bVar);
                }
            } else if (i10 == 2) {
                GeneralPath generalPath = new GeneralPath(bVar);
                androidx.appcompat.widget.wps.java.awt.geom.b bVar4 = dVar.f10557y;
                if (bVar4 != null) {
                    generalPath.append((androidx.appcompat.widget.wps.java.awt.b) bVar4, false);
                }
                dVar.k(generalPath);
            } else if (i10 == 3) {
                androidx.appcompat.widget.wps.java.awt.geom.b bVar5 = dVar.f10557y;
                if (bVar5 != null) {
                    bVar2 = new androidx.appcompat.widget.wps.java.awt.geom.b(bVar);
                    bVar2.f2579a = new androidx.appcompat.widget.wps.java.awt.geom.d.f().b(bVar2.f2579a, new androidx.appcompat.widget.wps.java.awt.geom.b(bVar5).f2579a);
                    bVar2.f2580b = null;
                    dVar.k(bVar2);
                } else {
                    dVar.k(bVar);
                }
            }
        }
        dVar.f10554u = null;
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  mode: " + this.f10844c;
    }
}
