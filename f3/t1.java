package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Color;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f10979c;
    public final Color d;

    public t1() {
        super(15);
    }

    public t1(Point point, Color color) {
        this();
        this.f10979c = point;
        this.d = color;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new t1(cVar.G(), cVar.D());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  point: " + this.f10979c + "\n  color: " + this.d;
    }
}
