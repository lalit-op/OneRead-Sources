package androidx.appcompat.widget.wps.java.awt;

import a.j;
import androidx.appcompat.widget.wps.java.awt.geom.h;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Dimension extends h implements Serializable {
    private static final long serialVersionUID = 4723952579491349524L;
    public int height;
    public int width;

    public Dimension() {
        this(0, 0);
    }

    public Dimension(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public Dimension(Dimension dimension) {
        this(dimension.width, dimension.height);
    }

    private static native void initIDs();

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) obj;
        return this.width == dimension.width && this.height == dimension.height;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.h
    public double getHeight() {
        return this.height;
    }

    public Dimension getSize() {
        return new Dimension(this.width, this.height);
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.h
    public double getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i10 = this.width;
        int i11 = this.height + i10;
        return (((i11 + 1) * i11) / 2) + i10;
    }

    @Override // androidx.appcompat.widget.wps.java.awt.geom.h
    public void setSize(double d, double d10) {
        this.width = (int) Math.ceil(d);
        this.height = (int) Math.ceil(d10);
    }

    public void setSize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public void setSize(Dimension dimension) {
        setSize(dimension.width, dimension.height);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append("[width=");
        sb2.append(this.width);
        sb2.append(",height=");
        return j.j(sb2, this.height, "]");
    }
}
