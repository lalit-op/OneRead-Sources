package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpgrRecord;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class HWPFShapeGroup extends HWPFShape {
    public HWPFShapeGroup(EscherContainerRecord escherContainerRecord, HWPFShape hWPFShape) {
        super(escherContainerRecord, hWPFShape);
    }

    public Rectangle getAnchor(float f10, float f11) {
        int row1;
        int flag;
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) getSpContainer().getChild(0);
        Rectangle rectangle = null;
        if (escherContainerRecord != null) {
            EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(escherContainerRecord, -4080);
            if (escherClientAnchorRecord == null) {
                EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(escherContainerRecord, -4081);
                if (escherChildAnchorRecord != null) {
                    rectangle = new Rectangle();
                    float dx1 = escherChildAnchorRecord.getDx1() * f10;
                    boolean z10 = a.f18666a;
                    rectangle.x = (int) ((dx1 * 96.0f) / 914400.0f);
                    rectangle.f2535y = (int) (((escherChildAnchorRecord.getDy1() * f11) * 96.0f) / 914400.0f);
                    rectangle.width = (int) ((((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * f10) * 96.0f) / 914400.0f);
                    row1 = escherChildAnchorRecord.getDy2();
                    flag = escherChildAnchorRecord.getDy1();
                }
            } else {
                rectangle = new Rectangle();
                float col1 = escherClientAnchorRecord.getCol1() * f10;
                boolean z11 = a.f18666a;
                rectangle.x = (int) ((col1 * 96.0f) / 914400.0f);
                rectangle.f2535y = (int) (((escherClientAnchorRecord.getFlag() * f11) * 96.0f) / 914400.0f);
                rectangle.width = (int) ((((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * f10) * 96.0f) / 914400.0f);
                row1 = escherClientAnchorRecord.getRow1();
                flag = escherClientAnchorRecord.getFlag();
            }
            rectangle.height = (int) ((((row1 - flag) * f11) * 96.0f) / 914400.0f);
        }
        return rectangle;
    }

    public Rectangle getCoordinates(float f10, float f11) {
        EscherSpgrRecord escherSpgrRecord;
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) getSpContainer().getChild(0);
        if (escherContainerRecord == null || (escherSpgrRecord = (EscherSpgrRecord) c.g(escherContainerRecord, -4087)) == null) {
            return null;
        }
        Rectangle rectangle = new Rectangle();
        float rectX1 = escherSpgrRecord.getRectX1() * f10;
        boolean z10 = a.f18666a;
        rectangle.x = (int) ((rectX1 * 96.0f) / 914400.0f);
        rectangle.f2535y = (int) (((escherSpgrRecord.getRectY1() * f11) * 96.0f) / 914400.0f);
        rectangle.width = (int) ((((escherSpgrRecord.getRectX2() - escherSpgrRecord.getRectX1()) * f10) * 96.0f) / 914400.0f);
        rectangle.height = (int) ((((escherSpgrRecord.getRectY2() - escherSpgrRecord.getRectY1()) * f11) * 96.0f) / 914400.0f);
        return rectangle;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.HWPFShape
    public boolean getFlipHorizontal() {
        return c.r(getSpContainer());
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.HWPFShape
    public boolean getFlipVertical() {
        return c.s(getSpContainer());
    }

    public int getGroupRotation() {
        EscherContainerRecord spContainer = getSpContainer();
        float f10 = c.f2501a;
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) spContainer.getChild(0);
        if (escherContainerRecord != null) {
            return (c.h(escherContainerRecord, (short) 4, 0) >> 16) % 360;
        }
        return 0;
    }

    public float[] getShapeAnchorFit(Rectangle rectangle, float f10, float f11) {
        EscherSpgrRecord escherSpgrRecord;
        float[] fArr = {1.0f, 1.0f};
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) getSpContainer().getChild(0);
        if (escherContainerRecord != null && (escherSpgrRecord = (EscherSpgrRecord) c.g(escherContainerRecord, -4087)) != null) {
            float rectX2 = escherSpgrRecord.getRectX2() - escherSpgrRecord.getRectX1();
            float rectY2 = escherSpgrRecord.getRectY2() - escherSpgrRecord.getRectY1();
            if (rectX2 != 0.0f && rectY2 != 0.0f) {
                float f12 = rectangle.width * 914400;
                boolean z10 = a.f18666a;
                fArr[0] = ((f12 / 96.0f) / f10) / rectX2;
                fArr[1] = (((rectangle.height * 914400) / 96.0f) / f11) / rectY2;
            }
        }
        return fArr;
    }

    public String getShapeName() {
        return c.y(this.escherContainer);
    }

    public HWPFShape[] getShapes() {
        Iterator<EscherRecord> childIterator = getSpContainer().getChildIterator();
        if (childIterator.hasNext()) {
            childIterator.next();
        }
        ArrayList arrayList = new ArrayList();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherContainerRecord) {
                arrayList.add(HWPFShapeFactory.createShape((EscherContainerRecord) next, this));
            }
        }
        return (HWPFShape[]) arrayList.toArray(new HWPFShape[arrayList.size()]);
    }
}
