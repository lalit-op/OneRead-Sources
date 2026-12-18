package f3;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rectangle f10874c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f10878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AffineTransform f10881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Color f10882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f10884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f10885o;

    public i() {
        super(ShapeTypes.ACCENT_BORDER_CALLOUT_1);
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        Bitmap bitmap = this.f10885o;
        if (bitmap != null) {
            int i10 = this.d;
            int i11 = this.f10875e;
            dVar.f10541g.drawBitmap(bitmap, (Rect) null, new Rect(i10, i11, this.f10876f + i10, this.f10877g + i11), (Paint) null);
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        i iVar = new i();
        iVar.f10874c = cVar.M();
        iVar.d = cVar.readInt();
        iVar.f10875e = cVar.readInt();
        iVar.f10876f = cVar.readInt();
        iVar.f10877g = cVar.readInt();
        iVar.f10878h = new r(cVar);
        iVar.f10879i = cVar.readInt();
        iVar.f10880j = cVar.readInt();
        iVar.f10881k = cVar.R();
        iVar.f10882l = cVar.D();
        iVar.f10883m = (int) cVar.m();
        cVar.m();
        int iM = (int) cVar.m();
        cVar.m();
        cVar.m();
        cVar.readInt();
        cVar.readInt();
        p pVar = iM > 0 ? new p(cVar) : null;
        iVar.f10884n = pVar;
        iVar.f10885o = e3.b.a((q) pVar.f10931b, iVar.f10876f, iVar.f10877g, cVar, (i10 - 100) - 40, iVar.f10878h);
        return iVar;
    }

    @Override // e3.e
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("\n  bounds: ");
        sb2.append(this.f10874c);
        sb2.append("\n  x, y, w, h: ");
        sb2.append(this.d);
        sb2.append(" ");
        sb2.append(this.f10875e);
        sb2.append(" ");
        sb2.append(this.f10876f);
        sb2.append(" ");
        sb2.append(this.f10877g);
        sb2.append("\n  dwROP: ");
        sb2.append(this.f10878h);
        sb2.append("\n  xSrc, ySrc: ");
        sb2.append(this.f10879i);
        sb2.append(" ");
        sb2.append(this.f10880j);
        sb2.append("\n  transform: ");
        sb2.append(this.f10881k);
        sb2.append("\n  bkg: ");
        sb2.append(this.f10882l);
        sb2.append("\n  usage: ");
        sb2.append(this.f10883m);
        sb2.append("\n");
        p pVar = this.f10884n;
        sb2.append(pVar != null ? pVar.toString() : "  bitmap: null");
        return sb2.toString();
    }
}
