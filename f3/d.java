package f3;

import android.graphics.Paint;
import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10850c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10852f;

    public d(int i10, Rectangle rectangle, int i11, float f10, float f11) {
        super(i10);
        this.f10850c = rectangle;
        this.d = i11;
        this.f10851e = f10;
        this.f10852f = f11;
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        z1 z1VarD = d();
        String str = z1VarD.f11005b;
        Point point = z1VarD.f11004a;
        float f10 = point.x;
        float textSize = point.y;
        Paint paint = dVar.f10545k;
        Paint.Style style = paint.getStyle();
        paint.setColor(dVar.f10547m.getRGB());
        paint.setStrokeWidth(0.0f);
        if (2700 == dVar.f10558z) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                dVar.f10541g.drawText(String.valueOf(str.charAt(i10)), f10, (paint.getTextSize() * i10) + textSize, paint);
            }
        } else {
            if (dVar.f10546l == 0) {
                textSize += paint.getTextSize() - 3.0f;
            }
            dVar.f10541g.drawText(str, f10, textSize, paint);
        }
        paint.setStyle(style);
    }

    public abstract z1 d();

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  bounds: " + this.f10850c + "\n  mode: " + this.d + "\n  xScale: " + this.f10851e + "\n  yScale: " + this.f10852f + "\n" + d().toString();
    }
}
