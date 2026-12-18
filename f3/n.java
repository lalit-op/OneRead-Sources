package f3;

import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.IllegalPathStateException;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10912c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(int i10) {
        super(59);
        this.f10912c = i10;
        if (i10 == 1) {
            super(61);
            return;
        }
        if (i10 == 2) {
            super(14);
            return;
        }
        if (i10 == 3) {
            super(65);
            return;
        }
        if (i10 == 4) {
            super(52);
        } else if (i10 != 5) {
        } else {
            super(66);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        switch (this.f10912c) {
            case 0:
                dVar.f10554u = new GeneralPath(dVar.f10548n);
                dVar.f10555v = new AffineTransform();
                break;
            case 1:
                GeneralPath generalPath = dVar.f10536a;
                if (generalPath != null) {
                    try {
                        generalPath.closePath();
                        dVar.a(dVar.f10536a);
                        dVar.f10536a = null;
                    } catch (IllegalPathStateException unused) {
                        e3.d.A.warning("no figure to close");
                        return;
                    }
                    break;
                }
                break;
            case 5:
                GeneralPath generalPath2 = dVar.f10554u;
                androidx.appcompat.widget.wps.java.awt.c cVar = dVar.f10543i;
                if (generalPath2 != null && cVar != null) {
                    GeneralPath generalPath3 = new GeneralPath(dVar.f10548n);
                    cVar.a(generalPath2);
                    generalPath3.append((androidx.appcompat.widget.wps.java.awt.b) null, false);
                    dVar.f10554u = generalPath3;
                    break;
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        switch (this.f10912c) {
            case 2:
                cVar.h(i10);
                return new n(2);
            default:
                return this;
        }
    }
}
