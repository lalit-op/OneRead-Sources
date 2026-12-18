package androidx.appcompat.widget.wps.java.awt;

import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import androidx.appcompat.widget.wps.java.awt.geom.q;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    boolean contains(double d, double d10);

    boolean contains(double d, double d10, double d11, double d12);

    Rectangle2D getBounds2D();

    q getPathIterator(AffineTransform affineTransform);

    boolean intersects(double d, double d10, double d11, double d12);
}
