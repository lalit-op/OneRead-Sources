package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public final class GeneralPath extends Path2D.Float {
    private static final long serialVersionUID = -8327096662768731142L;

    public GeneralPath() {
        super(1, 20);
    }

    public GeneralPath(int i10) {
        super(i10, 20);
    }

    public GeneralPath(int i10, int i11) {
        super(i10, i11);
    }

    public GeneralPath(int i10, byte[] bArr, int i11, float[] fArr, int i12) {
        this.windingRule = i10;
        this.pointTypes = bArr;
        this.numTypes = i11;
        this.floatCoords = fArr;
        this.numCoords = i12;
    }

    public GeneralPath(androidx.appcompat.widget.wps.java.awt.b bVar) {
        super(bVar, (AffineTransform) null);
    }
}
