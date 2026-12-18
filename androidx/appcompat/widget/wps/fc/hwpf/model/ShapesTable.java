package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Shape;
import androidx.appcompat.widget.wps.fc.util.Internal;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
@Deprecated
public final class ShapesTable {
    private List<Shape> _shapes;
    private List<Shape> _shapesVisibili;

    public ShapesTable(byte[] bArr, FileInformationBlock fileInformationBlock) {
        PlexOfCps plexOfCps = new PlexOfCps(bArr, fileInformationBlock.getFcPlcspaMom(), fileInformationBlock.getLcbPlcspaMom(), 26);
        this._shapes = new ArrayList();
        this._shapesVisibili = new ArrayList();
        for (int i10 = 0; i10 < plexOfCps.length(); i10++) {
            Shape shape = new Shape(plexOfCps.getProperty(i10));
            this._shapes.add(shape);
            if (shape.isWithinDocument()) {
                this._shapesVisibili.add(shape);
            }
        }
    }

    public List<Shape> getAllShapes() {
        return this._shapes;
    }

    public List<Shape> getVisibleShapes() {
        return this._shapesVisibili;
    }
}
