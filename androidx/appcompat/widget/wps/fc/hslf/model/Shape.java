package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.hslf.record.ColorSchemeAtom;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.b;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;
import java.util.Iterator;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class Shape {
    protected EscherContainerRecord _escherContainer;
    protected Fill _fill;
    protected Shape _parent;
    protected Sheet _sheet;

    public Shape(EscherContainerRecord escherContainerRecord, Shape shape) {
        this._escherContainer = escherContainerRecord;
        this._parent = shape;
    }

    public static EscherRecord getEscherChild(EscherContainerRecord escherContainerRecord, int i10) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == i10) {
                return next;
            }
        }
        return null;
    }

    public static EscherProperty getEscherProperty(EscherOptRecord escherOptRecord, int i10) {
        if (escherOptRecord == null) {
            return null;
        }
        for (EscherProperty escherProperty : escherOptRecord.getEscherProperties()) {
            if (escherProperty.getPropertyNumber() == i10) {
                return escherProperty;
            }
        }
        return null;
    }

    public static void setEscherProperty(EscherOptRecord escherOptRecord, short s10, int i10) {
        Iterator<EscherProperty> it = escherOptRecord.getEscherProperties().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == s10) {
                it.remove();
            }
        }
        if (i10 != -1) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(s10, i10));
            escherOptRecord.sortProperties();
        }
    }

    public void afterInsert(Sheet sheet) {
    }

    public abstract EscherContainerRecord createSpContainer(boolean z10);

    public void dispose() {
        this._parent = null;
        this._sheet = null;
        EscherContainerRecord escherContainerRecord = this._escherContainer;
        if (escherContainerRecord != null) {
            escherContainerRecord.dispose();
            this._escherContainer = null;
        }
        Fill fill = this._fill;
        if (fill != null) {
            fill.dispose();
            this._fill = null;
        }
    }

    public Float[] getAdjustmentValue() {
        return c.a(this._escherContainer);
    }

    public Rectangle getAnchor() {
        return getAnchor2D().getBounds();
    }

    public Rectangle2D getAnchor2D() {
        if ((((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 2) == 0) {
            EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(this._escherContainer, -4080);
            float col1 = escherClientAnchorRecord.getCol1();
            boolean z10 = a.f18666a;
            return new Rectangle2D.Float((col1 * 72.0f) / 576.0f, (escherClientAnchorRecord.getFlag() * 72.0f) / 576.0f, ((escherClientAnchorRecord.getDx1() - escherClientAnchorRecord.getCol1()) * 72.0f) / 576.0f, ((escherClientAnchorRecord.getRow1() - escherClientAnchorRecord.getFlag()) * 72.0f) / 576.0f);
        }
        EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(this._escherContainer, -4081);
        if (escherChildAnchorRecord != null) {
            float dx1 = escherChildAnchorRecord.getDx1();
            boolean z11 = a.f18666a;
            return new Rectangle2D.Float((dx1 * 72.0f) / 576.0f, (escherChildAnchorRecord.getDy1() * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDx2() - escherChildAnchorRecord.getDx1()) * 72.0f) / 576.0f, ((escherChildAnchorRecord.getDy2() - escherChildAnchorRecord.getDy1()) * 72.0f) / 576.0f);
        }
        EscherClientAnchorRecord escherClientAnchorRecord2 = (EscherClientAnchorRecord) c.g(this._escherContainer, -4080);
        float col2 = escherClientAnchorRecord2.getCol1();
        boolean z12 = a.f18666a;
        return new Rectangle2D.Float((col2 * 72.0f) / 576.0f, (escherClientAnchorRecord2.getFlag() * 72.0f) / 576.0f, ((escherClientAnchorRecord2.getDx1() - escherClientAnchorRecord2.getCol1()) * 72.0f) / 576.0f, ((escherClientAnchorRecord2.getRow1() - escherClientAnchorRecord2.getFlag()) * 72.0f) / 576.0f);
    }

    public Color getColor(int i10, int i11) {
        if (i10 >= 134217728) {
            int i12 = i10 - 134217728;
            ColorSchemeAtom colorScheme = getSheet().getColorScheme();
            if (i12 >= 0 && i12 <= 7) {
                i10 = colorScheme.getColor(i12);
            }
        }
        Color color = new Color(i10, true);
        return new Color(color.getBlue(), color.getGreen(), color.getRed(), i11);
    }

    public int getEndArrowLength() {
        return c.c(this._escherContainer);
    }

    public int getEndArrowType() {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) getEscherChild(this._escherContainer, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) getEscherProperty(escherOptRecord, 465)) == null || escherSimpleProperty.getPropertyValue() <= 0) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public int getEndArrowWidth() {
        return c.f(this._escherContainer);
    }

    public int getEscherProperty(short s10) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s10);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public int getEscherProperty(short s10, int i10) {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) getEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s10);
        return escherSimpleProperty == null ? i10 : escherSimpleProperty.getPropertyValue();
    }

    public Fill getFill() {
        if (this._fill == null) {
            this._fill = new Fill(this);
        }
        return this._fill;
    }

    public Color getFillColor() {
        return getFill().getForegroundColor();
    }

    public boolean getFlipHorizontal() {
        return c.n(getSpContainer());
    }

    public boolean getFlipVertical() {
        return c.o(getSpContainer());
    }

    public Hyperlink getHyperlink() {
        return Hyperlink.find(this);
    }

    public Color getLineColor() {
        return c.t(getSpContainer(), getSheet(), 2);
    }

    public double getLineWidth() {
        return c.u(getSpContainer());
    }

    public Rectangle2D getLogicalAnchor2D() {
        return getAnchor2D();
    }

    public int getMasterShapeID() {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(this._escherContainer, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) c.i(escherOptRecord, 769)) == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public b getOutline() {
        return getLogicalAnchor2D();
    }

    public Shape getParent() {
        return this._parent;
    }

    public int getRotation() {
        return (c.h(getSpContainer(), (short) 4, 0) >> 16) % 360;
    }

    public int getShapeId() {
        EscherContainerRecord escherContainerRecord = this._escherContainer;
        float f10 = c.f2501a;
        EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord == null) {
            return 0;
        }
        return escherSpRecord.getShapeId();
    }

    public String getShapeName() {
        return ShapeTypes.typeName(getShapeType());
    }

    public int getShapeType() {
        EscherContainerRecord escherContainerRecord = this._escherContainer;
        float f10 = c.f2501a;
        EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord != null) {
            return escherSpRecord.getOptions() >> 4;
        }
        return -1;
    }

    public Sheet getSheet() {
        return this._sheet;
    }

    public EscherContainerRecord getSpContainer() {
        return this._escherContainer;
    }

    public int getStartArrowLength() {
        return c.z(this._escherContainer);
    }

    public int getStartArrowType() {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) getEscherChild(this._escherContainer, -4085);
        if (escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) getEscherProperty(escherOptRecord, 464)) == null || escherSimpleProperty.getPropertyValue() <= 0) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public int getStartArrowWidth() {
        return c.B(this._escherContainer);
    }

    public boolean hasLine() {
        return c.H(getSpContainer());
    }

    public boolean isHidden() {
        return c.I(this._escherContainer);
    }

    public void moveTo(float f10, float f11) {
        Rectangle2D anchor2D = getAnchor2D();
        anchor2D.setRect(f10, f11, anchor2D.getWidth(), anchor2D.getHeight());
        setAnchor(anchor2D);
    }

    public void setAnchor(Rectangle2D rectangle2D) {
        if ((((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getFlags() & 2) != 0) {
            EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(this._escherContainer, -4081);
            double x = rectangle2D.getX() * 576.0d;
            boolean z10 = a.f18666a;
            double d = 72.0f;
            escherChildAnchorRecord.setDx1((int) (x / d));
            escherChildAnchorRecord.setDy1((int) ((rectangle2D.getY() * 576.0d) / d));
            escherChildAnchorRecord.setDx2((int) (((rectangle2D.getX() + rectangle2D.getWidth()) * 576.0d) / d));
            escherChildAnchorRecord.setDy2((int) (((rectangle2D.getY() + rectangle2D.getHeight()) * 576.0d) / d));
            return;
        }
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(this._escherContainer, -4080);
        double y7 = rectangle2D.getY() * 576.0d;
        boolean z11 = a.f18666a;
        double d10 = 72.0f;
        escherClientAnchorRecord.setFlag((short) (y7 / d10));
        escherClientAnchorRecord.setCol1((short) ((rectangle2D.getX() * 576.0d) / d10));
        escherClientAnchorRecord.setDx1((short) (((rectangle2D.getX() + rectangle2D.getWidth()) * 576.0d) / d10));
        escherClientAnchorRecord.setRow1((short) (((rectangle2D.getY() + rectangle2D.getHeight()) * 576.0d) / d10));
    }

    public void setEscherProperty(short s10, int i10) {
        setEscherProperty((EscherOptRecord) getEscherChild(this._escherContainer, -4085), s10, i10);
    }

    public void setShapeId(int i10) {
        EscherSpRecord escherSpRecord = (EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord != null) {
            escherSpRecord.setShapeId(i10);
        }
    }

    public void setShapeType(int i10) {
        ((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).setOptions((short) ((i10 << 4) | 2));
    }

    public void setSheet(Sheet sheet) {
        this._sheet = sheet;
    }
}
