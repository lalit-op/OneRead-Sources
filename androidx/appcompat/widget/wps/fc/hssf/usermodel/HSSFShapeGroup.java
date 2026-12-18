package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.ss.util.IEEEDouble;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HSSFShapeGroup extends HSSFShape implements HSSFShapeContainer {
    private List<HSSFShape> shapes;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f2519x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f2520x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f2521y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f2522y2;

    public HSSFShapeGroup(EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        super(escherContainerRecord, hSSFShape, hSSFAnchor);
        this.f2519x1 = 0;
        this.f2521y1 = 0;
        this.f2520x2 = IEEEDouble.EXPONENT_BIAS;
        this.f2522y2 = FunctionEval.FunctionID.EXTERNAL_FUNC;
        this.shapes = new ArrayList();
    }

    public void addChildShape(HSSFShape hSSFShape) {
        this.shapes.add(hSSFShape);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape
    public int countOfAllChildren() {
        int size = this.shapes.size();
        Iterator<HSSFShape> it = this.shapes.iterator();
        while (it.hasNext()) {
            size += it.next().countOfAllChildren();
        }
        return size;
    }

    public HSSFShapeGroup createGroup(HSSFChildAnchor hSSFChildAnchor) {
        HSSFShapeGroup hSSFShapeGroup = new HSSFShapeGroup(null, this, hSSFChildAnchor);
        hSSFShapeGroup.setAnchor(hSSFChildAnchor);
        this.shapes.add(hSSFShapeGroup);
        return hSSFShapeGroup;
    }

    public HSSFPicture createPicture(HSSFChildAnchor hSSFChildAnchor, int i10) {
        HSSFPicture hSSFPicture = new HSSFPicture(null, this, hSSFChildAnchor);
        hSSFPicture.setAnchor(hSSFChildAnchor);
        hSSFPicture.setPictureIndex(i10);
        this.shapes.add(hSSFPicture);
        return hSSFPicture;
    }

    public HSSFPolygon createPolygon(HSSFChildAnchor hSSFChildAnchor) {
        HSSFPolygon hSSFPolygon = new HSSFPolygon(null, this, hSSFChildAnchor);
        hSSFPolygon.setAnchor(hSSFChildAnchor);
        this.shapes.add(hSSFPolygon);
        return hSSFPolygon;
    }

    public HSSFSimpleShape createShape(HSSFChildAnchor hSSFChildAnchor) {
        HSSFSimpleShape hSSFSimpleShape = new HSSFSimpleShape(null, this, hSSFChildAnchor);
        hSSFSimpleShape.setAnchor(hSSFChildAnchor);
        this.shapes.add(hSSFSimpleShape);
        return hSSFSimpleShape;
    }

    public HSSFTextbox createTextbox(HSSFChildAnchor hSSFChildAnchor) {
        HSSFTextbox hSSFTextbox = new HSSFTextbox(null, this, hSSFChildAnchor);
        hSSFTextbox.setAnchor(hSSFChildAnchor);
        this.shapes.add(hSSFTextbox);
        return hSSFTextbox;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeContainer
    public List<HSSFShape> getChildren() {
        return this.shapes;
    }

    public int getX1() {
        return this.f2519x1;
    }

    public int getX2() {
        return this.f2520x2;
    }

    public int getY1() {
        return this.f2521y1;
    }

    public int getY2() {
        return this.f2522y2;
    }

    public void setCoordinates(int i10, int i11, int i12, int i13) {
        this.f2519x1 = i10;
        this.f2521y1 = i11;
        this.f2520x2 = i12;
        this.f2522y2 = i13;
    }
}
