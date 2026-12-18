package f3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rectangle f10914c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AffineTransform f10921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Color f10922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10923m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f10924n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f10925o;

    public o() {
        super(76);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Bitmap bitmap = this.f10925o;
        if (bitmap != null) {
            AffineTransform affineTransform = this.f10921k;
            Matrix matrix = new Matrix();
            matrix.setValues(e3.d.c(affineTransform));
            dVar.f10541g.drawBitmap(bitmap, matrix, dVar.f10545k);
        } else if (!this.f10914c.isEmpty() && this.f10918h == 15728673) {
            Rectangle rectangle = this.f10914c;
            rectangle.x = this.d;
            rectangle.f2535y = this.f10915e;
            dVar.f(rectangle);
        }
        androidx.appcompat.widget.wps.java.awt.b bVar = dVar.f10536a;
        if (bVar != null) {
            Paint paint = dVar.f10544j;
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL);
            dVar.d(dVar.f10541g, bVar);
            paint.setStyle(style);
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        p pVar;
        o oVar = new o();
        oVar.f10914c = cVar.M();
        oVar.d = cVar.readInt();
        oVar.f10915e = cVar.readInt();
        oVar.f10916f = cVar.readInt();
        oVar.f10917g = cVar.readInt();
        oVar.f10918h = (int) cVar.m();
        oVar.f10919i = cVar.readInt();
        oVar.f10920j = cVar.readInt();
        oVar.f10921k = cVar.R();
        oVar.f10922l = cVar.D();
        oVar.f10923m = (int) cVar.m();
        cVar.m();
        int iM = (int) cVar.m();
        cVar.m();
        int iM2 = (int) cVar.m();
        if (iM > 0) {
            oVar.f10924n = new p(cVar);
        } else {
            oVar.f10924n = null;
        }
        if (iM2 <= 0 || (pVar = oVar.f10924n) == null) {
            oVar.f10925o = null;
        } else {
            oVar.f10925o = e3.b.a((q) pVar.f10931b, oVar.f10916f, oVar.f10917g, cVar, iM2, null);
        }
        return oVar;
    }

    @Override // e3.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("\n  bounds: ");
        sb2.append(this.f10914c);
        sb2.append("\n  x, y, w, h: ");
        sb2.append(this.d);
        sb2.append(" ");
        sb2.append(this.f10915e);
        sb2.append(" ");
        sb2.append(this.f10916f);
        sb2.append(" ");
        sb2.append(this.f10917g);
        sb2.append("\n  dwROP: 0x");
        sb2.append(Integer.toHexString(this.f10918h));
        sb2.append("\n  xSrc, ySrc: ");
        sb2.append(this.f10919i);
        sb2.append(" ");
        sb2.append(this.f10920j);
        sb2.append("\n  transform: ");
        sb2.append(this.f10921k);
        sb2.append("\n  bkg: ");
        sb2.append(this.f10922l);
        sb2.append("\n  usage: ");
        sb2.append(this.f10923m);
        sb2.append("\n");
        p pVar = this.f10924n;
        sb2.append(pVar != null ? pVar.toString() : "  bitmap: null");
        return sb2.toString();
    }
}
