package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpgrRecord;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Iterator;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class ShapeGroup extends Shape {
    public ShapeGroup() {
        this(null, null);
        this._escherContainer = createSpContainer(false);
    }

    public ShapeGroup(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public void addShape(Shape shape) {
        this._escherContainer.addChildRecord(shape.getSpContainer());
        Sheet sheet = getSheet();
        shape.setSheet(sheet);
        shape.setShapeId(sheet.allocateShapeId());
        shape.afterInsert(sheet);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z10) {
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        escherContainerRecord.setRecordId(EscherContainerRecord.SPGR_CONTAINER);
        escherContainerRecord.setOptions((short) 15);
        EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
        escherContainerRecord2.setRecordId(EscherContainerRecord.SP_CONTAINER);
        escherContainerRecord2.setOptions((short) 15);
        EscherSpgrRecord escherSpgrRecord = new EscherSpgrRecord();
        escherSpgrRecord.setOptions((short) 1);
        escherContainerRecord2.addChildRecord(escherSpgrRecord);
        EscherSpRecord escherSpRecord = new EscherSpRecord();
        escherSpRecord.setOptions((short) 2);
        escherSpRecord.setFlags(513);
        escherContainerRecord2.addChildRecord(escherSpRecord);
        escherContainerRecord2.addChildRecord(new EscherClientAnchorRecord());
        escherContainerRecord.addChildRecord(escherContainerRecord2);
        return escherContainerRecord;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public void dispose() {
        super.dispose();
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public Rectangle2D getAnchor2D() {
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) this._escherContainer.getChild(0);
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(escherContainerRecord, -4080);
        Rectangle2D.Float r3 = new Rectangle2D.Float();
        if (escherClientAnchorRecord == null) {
            EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(escherContainerRecord, -4081);
            float dx1 = escherChildAnchorRecord.getDx1();
            boolean z10 = a.f18666a;
            return new Rectangle2D.Float((dx1 * 72.0f) / 576.0f, (escherChildAnchorRecord.getDy1() * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDy2() - escherChildAnchorRecord.getDy1()) * 72.0f) / 576.0f);
        }
        float col1 = escherClientAnchorRecord.getCol1();
        boolean z11 = a.f18666a;
        r3.x = (col1 * 72.0f) / 576.0f;
        r3.f2565y = (escherClientAnchorRecord.getFlag() * 72.0f) / 576.0f;
        r3.width = ((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * 72.0f) / 576.0f;
        r3.height = ((escherClientAnchorRecord.getRow1() - escherClientAnchorRecord.getFlag()) * 72.0f) / 576.0f;
        return r3;
    }

    public Rectangle2D getClientAnchor2D(Shape shape) {
        Rectangle2D anchor2D = shape.getAnchor2D();
        if (shape.getParent() == null) {
            return anchor2D;
        }
        Rectangle2D clientAnchor2D = ((ShapeGroup) shape.getParent()).getClientAnchor2D(shape.getParent());
        Rectangle2D coordinates = ((ShapeGroup) shape.getParent()).getCoordinates();
        double width = coordinates.getWidth() / clientAnchor2D.getWidth();
        double height = coordinates.getHeight() / clientAnchor2D.getHeight();
        return new Rectangle2D.Double(((anchor2D.getX() - coordinates.getX()) / width) + clientAnchor2D.getX(), ((anchor2D.getY() - coordinates.getY()) / height) + clientAnchor2D.getY(), anchor2D.getWidth() / width, anchor2D.getHeight() / height);
    }

    public Rectangle2D getCoordinates() {
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) c.g((EscherContainerRecord) this._escherContainer.getChild(0), -4087);
        Rectangle2D.Float r3 = new Rectangle2D.Float();
        float rectX1 = escherSpgrRecord.getRectX1();
        boolean z10 = a.f18666a;
        r3.x = (rectX1 * 72.0f) / 576.0f;
        r3.f2565y = (escherSpgrRecord.getRectY1() * 72.0f) / 576.0f;
        r3.width = ((escherSpgrRecord.getRectX2() - escherSpgrRecord.getRectX1()) * 72.0f) / 576.0f;
        r3.height = ((escherSpgrRecord.getRectY2() - escherSpgrRecord.getRectY1()) * 72.0f) / 576.0f;
        return r3;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public boolean getFlipHorizontal() {
        return c.r(getSpContainer());
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public boolean getFlipVertical() {
        return c.s(getSpContainer());
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public Hyperlink getHyperlink() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public int getRotation() {
        EscherContainerRecord spContainer = getSpContainer();
        float f10 = c.f2501a;
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) spContainer.getChild(0);
        if (escherContainerRecord != null) {
            return (c.h(escherContainerRecord, (short) 4, 0) >> 16) % 360;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public int getShapeId() {
        Iterator<EscherRecord> childIterator = this._escherContainer.getChildIterator();
        if (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherContainerRecord) {
                return ((EscherSpRecord) ((EscherContainerRecord) next).getChildById(EscherSpRecord.RECORD_ID)).getShapeId();
            }
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public int getShapeType() {
        return ((EscherSpRecord) ((EscherContainerRecord) this._escherContainer.getChild(0)).getChildById(EscherSpRecord.RECORD_ID)).getOptions() >> 4;
    }

    public Shape[] getShapes() {
        Iterator<EscherRecord> childIterator = this._escherContainer.getChildIterator();
        if (childIterator.hasNext()) {
            childIterator.next();
        }
        ArrayList arrayList = new ArrayList();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherContainerRecord) {
                Shape shapeCreateShape = ShapeFactory.createShape((EscherContainerRecord) next, this);
                shapeCreateShape.setSheet(getSheet());
                arrayList.add(shapeCreateShape);
            }
        }
        return (Shape[]) arrayList.toArray(new Shape[arrayList.size()]);
    }

    public void moveTo(int i10, int i11) {
        Rectangle anchor = getAnchor();
        int i12 = i10 - anchor.x;
        int i13 = i11 - anchor.f2535y;
        anchor.translate(i12, i13);
        setAnchor(anchor);
        Shape[] shapes = getShapes();
        for (int i14 = 0; i14 < shapes.length; i14++) {
            Rectangle anchor2 = shapes[i14].getAnchor();
            anchor2.translate(i12, i13);
            shapes[i14].setAnchor(anchor2);
        }
    }

    public void setAnchor(Rectangle rectangle) {
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) this._escherContainer.getChild(0);
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(escherContainerRecord, -4080);
        byte[] bArr = new byte[16];
        LittleEndian.putUShort(bArr, 0, 0);
        LittleEndian.putUShort(bArr, 2, 0);
        LittleEndian.putInt(bArr, 4, 8);
        escherClientAnchorRecord.fillFields(bArr, 0, null);
        float f10 = rectangle.f2535y * 576;
        boolean z10 = a.f18666a;
        escherClientAnchorRecord.setFlag((short) (f10 / 72.0f));
        escherClientAnchorRecord.setCol1((short) ((rectangle.x * 576) / 72.0f));
        escherClientAnchorRecord.setDx1((short) (((rectangle.width + rectangle.x) * 576) / 72.0f));
        escherClientAnchorRecord.setRow1((short) (((rectangle.height + rectangle.f2535y) * 576) / 72.0f));
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) c.g(escherContainerRecord, -4087);
        escherSpgrRecord.setRectX1((int) ((rectangle.x * 576) / 72.0f));
        escherSpgrRecord.setRectY1((int) ((rectangle.f2535y * 576) / 72.0f));
        escherSpgrRecord.setRectX2((int) (((rectangle.x + rectangle.width) * 576) / 72.0f));
        escherSpgrRecord.setRectY2((int) (((rectangle.f2535y + rectangle.height) * 576) / 72.0f));
    }

    public void setCoordinates(Rectangle2D rectangle2D) {
        EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) c.g((EscherContainerRecord) this._escherContainer.getChild(0), -4087);
        double x = rectangle2D.getX() * 576.0d;
        boolean z10 = a.f18666a;
        double d = 72.0f;
        int iRound = (int) Math.round(x / d);
        int iRound2 = (int) Math.round((rectangle2D.getY() * 576.0d) / d);
        int iRound3 = (int) Math.round(((rectangle2D.getWidth() + rectangle2D.getX()) * 576.0d) / d);
        int iRound4 = (int) Math.round(((rectangle2D.getHeight() + rectangle2D.getY()) * 576.0d) / d);
        escherSpgrRecord.setRectX1(iRound);
        escherSpgrRecord.setRectY1(iRound2);
        escherSpgrRecord.setRectX2(iRound3);
        escherSpgrRecord.setRectY2(iRound4);
    }
}
