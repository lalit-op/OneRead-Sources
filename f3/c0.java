package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Color;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f10845c;
    public final Color d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10846e;

    public c0() {
        super(53);
    }

    public c0(Point point, Color color, int i10) {
        this();
        this.f10845c = point;
        this.d = color;
        this.f10846e = i10;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new c0(cVar.G(), cVar.D(), (int) cVar.m());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  start: " + this.f10845c + "\n  color: " + this.d + "\n  mode: " + this.f10846e;
    }
}
