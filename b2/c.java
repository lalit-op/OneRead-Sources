package b2;

import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.g;
import g2.f;
import j2.h;
import java.util.ArrayList;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f4697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Presentation f4699c;
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4698b = new f(this);

    public c(Presentation presentation) {
        this.f4699c = presentation;
    }

    @Override // g2.d
    public final a2.b a(int i10) {
        return null;
    }

    @Override // g2.d
    public final Rectangle b(long j10, Rectangle rectangle) {
        n nVar = this.f4697a;
        if (nVar != null) {
            h hVar = nVar.f17439m;
            if (hVar != null) {
                hVar.z(j10, rectangle, false);
            }
            int i10 = rectangle.x;
            Rectangle rectangle2 = this.f4697a.d;
            rectangle.x = i10 + rectangle2.x;
            rectangle.f2535y += rectangle2.f2535y;
        }
        return rectangle;
    }

    @Override // g2.d
    public final g getControl() {
        Presentation presentation = this.f4699c;
        if (presentation != null) {
            return presentation.getControl();
        }
        return null;
    }

    @Override // g2.d
    public final i2.f getDocument() {
        return null;
    }

    @Override // g2.d
    public final byte getEditType() {
        return (byte) 2;
    }

    @Override // g2.d
    public final g2.c getHighlight() {
        return this.f4698b;
    }

    @Override // g2.d
    public final w1.g getTextBox() {
        return this.f4697a;
    }
}
