package f3;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rectangle f10991c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10996i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10997j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f11001n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f11002o;

    public y1() {
        super(81);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Bitmap bitmap = this.f11002o;
        if (bitmap != null) {
            int i10 = this.d;
            int i11 = this.f10992e;
            dVar.f10541g.drawBitmap(bitmap, (Rect) null, new Rect(i10, i11, this.f10997j + i10, this.f10998k + i11), (Paint) null);
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        y1 y1Var = new y1();
        y1Var.f10991c = cVar.M();
        y1Var.d = cVar.readInt();
        y1Var.f10992e = cVar.readInt();
        y1Var.f10995h = cVar.readInt();
        y1Var.f10996i = cVar.readInt();
        y1Var.f10993f = cVar.readInt();
        y1Var.f10994g = cVar.readInt();
        cVar.m();
        cVar.m();
        cVar.m();
        cVar.m();
        y1Var.f10999l = (int) cVar.m();
        y1Var.f11000m = (int) cVar.m();
        y1Var.f10997j = cVar.readInt();
        y1Var.f10998k = cVar.readInt();
        p pVar = new p(cVar);
        y1Var.f11001n = pVar;
        y1Var.f11002o = e3.b.a((q) pVar.f10931b, y1Var.f10993f, y1Var.f10994g, cVar, (i10 - 72) - 40, null);
        return y1Var;
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10991c + "\n  x, y, w, h: " + this.d + " " + this.f10992e + " " + this.f10993f + " " + this.f10994g + "\n  xSrc, ySrc, widthSrc, heightSrc: " + this.f10995h + " " + this.f10996i + " " + this.f10997j + " " + this.f10998k + "\n  usage: " + this.f10999l + "\n  dwROP: " + this.f11000m + "\n  bkg: null\n" + this.f11001n.toString();
    }
}
