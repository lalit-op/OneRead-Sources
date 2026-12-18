package f3;

import android.graphics.Matrix;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10842c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(int i10) {
        super(95);
        this.f10842c = i10;
        if (i10 != 1) {
        } else {
            super(36);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10842c;
        int i11 = this.d;
        Object obj = this.f10843e;
        switch (i10) {
            case 0:
                dVar.f10542h[i11] = (e0) obj;
                break;
            default:
                if (i11 != 1) {
                    if (i11 == 2) {
                        if (dVar.f10554u != null) {
                            dVar.f10555v.concatenate((AffineTransform) obj);
                        }
                        Matrix matrix = new Matrix();
                        matrix.setValues(e3.d.c((AffineTransform) obj));
                        dVar.f10541g.concat(matrix);
                    }
                } else if (dVar.f10554u == null) {
                    dVar.i(dVar.f10541g);
                } else {
                    dVar.f10555v = new AffineTransform();
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10842c) {
            case 0:
                int iM = (int) cVar.m();
                cVar.m();
                cVar.m();
                cVar.m();
                cVar.m();
                return new b0(iM, new e0(cVar, i10));
            default:
                return new b0(cVar.R(), (int) cVar.m());
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10842c;
        Object obj = this.f10843e;
        int i11 = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  index: 0x" + Integer.toHexString(i11) + "\n" + ((e0) obj).toString();
            default:
                return super.toString() + "\n  transform: " + ((AffineTransform) obj) + "\n  mode: " + i11;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(int i10, e0 e0Var) {
        this(0);
        this.f10842c = 0;
        this.d = i10;
        this.f10843e = e0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(AffineTransform affineTransform, int i10) {
        this(1);
        this.f10842c = 1;
        this.f10843e = affineTransform;
        this.d = i10;
    }
}
