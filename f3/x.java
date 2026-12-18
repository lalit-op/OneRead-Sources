package f3;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes.dex */
public final class x extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10986c;
    public final Rectangle d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i10) {
        super(43);
        this.f10986c = i10;
        if (i10 == 1) {
            super(62);
        } else if (i10 != 2) {
        } else {
            super(30);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        int i10 = this.f10986c;
        Rectangle rectangle = this.d;
        switch (i10) {
            case 0:
                dVar.e(rectangle);
                break;
            case 1:
                GeneralPath generalPath = dVar.f10554u;
                if (generalPath != null) {
                    dVar.f(generalPath);
                    dVar.f10554u = null;
                }
                break;
            default:
                dVar.b(rectangle);
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        switch (this.f10986c) {
            case 0:
                return new x(cVar.M(), 0);
            case 1:
                return new x(cVar.M(), 1);
            default:
                return new x(cVar.M(), 2);
        }
    }

    @Override // e3.e
    public final String toString() {
        int i10 = this.f10986c;
        Rectangle rectangle = this.d;
        switch (i10) {
            case 0:
                return super.toString() + "\n  bounds: " + rectangle;
            case 1:
                return super.toString() + "\n  bounds: " + rectangle;
            default:
                return super.toString() + "\n  bounds: " + rectangle;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(Rectangle rectangle, int i10) {
        this(0);
        this.f10986c = i10;
        if (i10 == 1) {
            this(1);
            this.d = rectangle;
        } else if (i10 != 2) {
            this.d = rectangle;
        } else {
            this(2);
            this.d = rectangle;
        }
    }
}
