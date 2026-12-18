package f3;

import androidx.appcompat.widget.wps.java.awt.Color;
import java.io.Serializable;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10928c;
    public Serializable d;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Object[]] */
    public o0() {
        this.f10926a = 1;
        this.d = new Object[16];
    }

    @Override // f3.j0
    public final void a(e3.d dVar) {
        Color color;
        int i10 = this.f10927b;
        if (i10 == 0) {
            color = (Color) this.d;
        } else if (i10 == 1) {
            color = new Color(0, 0, 0, 0);
        } else {
            Logger.getLogger("org.freehep.graphicsio.emf").warning("LogBrush32 style not supported: " + toString());
            color = (Color) this.d;
        }
        dVar.j(color);
    }

    public final String toString() {
        switch (this.f10926a) {
            case 0:
                return "  LogBrush32\n    style: " + this.f10927b + "\n    color: " + ((Color) this.d) + "\n    hatch: " + this.f10928c;
            default:
                return super.toString();
        }
    }

    public o0(int i10, Color color) {
        this.f10926a = 0;
        this.f10927b = i10;
        this.d = color;
        this.f10928c = 0;
    }

    public o0(e3.c cVar) {
        this.f10926a = 0;
        this.f10927b = (int) cVar.m();
        this.d = cVar.D();
        this.f10928c = (int) cVar.m();
    }
}
