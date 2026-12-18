package f3;

import androidx.appcompat.widget.wps.java.awt.geom.GeneralPath;
import androidx.appcompat.widget.wps.java.awt.geom.IllegalPathStateException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10838c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i10) {
        super(68);
        this.f10838c = i10;
        if (i10 != 1) {
        } else {
            super(60);
        }
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
        switch (this.f10838c) {
            case 1:
                GeneralPath generalPath = dVar.f10536a;
                if (generalPath != null) {
                    try {
                        dVar.a(generalPath);
                        dVar.f10536a = null;
                    } catch (IllegalPathStateException unused) {
                        e3.d.A.warning("no figure to append");
                        return;
                    }
                    break;
                }
                break;
        }
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return this;
    }
}
