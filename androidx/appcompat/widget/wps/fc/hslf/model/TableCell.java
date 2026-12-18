package androidx.appcompat.widget.wps.fc.hslf.model;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.Rectangle2D;

/* JADX INFO: loaded from: classes.dex */
public final class TableCell extends TextBox {
    protected static final int DEFAULT_HEIGHT = 40;
    protected static final int DEFAULT_WIDTH = 100;
    private Line borderBottom;
    private Line borderLeft;
    private Line borderRight;
    private Line borderTop;

    public TableCell(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    public TableCell(Shape shape) {
        super(shape);
        setShapeType(1);
    }

    public void anchorBorder(int i10, Line line) {
        int i11;
        int i12;
        Rectangle anchor = getAnchor();
        Rectangle rectangle = new Rectangle();
        if (i10 != 1) {
            if (i10 == 2) {
                i12 = anchor.x + anchor.width;
            } else if (i10 == 3) {
                rectangle.x = anchor.x;
                i11 = anchor.f2535y + anchor.height;
            } else {
                if (i10 != 4) {
                    throw new IllegalArgumentException(d.b("Unknown border type: ", i10));
                }
                i12 = anchor.x;
            }
            rectangle.x = i12;
            rectangle.f2535y = anchor.f2535y;
            rectangle.width = 0;
            rectangle.height = anchor.height;
            line.setAnchor(rectangle);
        }
        rectangle.x = anchor.x;
        i11 = anchor.f2535y;
        rectangle.f2535y = i11;
        rectangle.width = anchor.width;
        rectangle.height = 0;
        line.setAnchor(rectangle);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.TextBox, androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z10) {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer(z10);
        this._escherContainer = escherContainerRecordCreateSpContainer;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(escherContainerRecordCreateSpContainer, -4085);
        Shape.setEscherProperty(escherOptRecord, (short) 128, 0);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.TEXT__SIZE_TEXT_TO_FIT_SHAPE, 131072);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.FILL__NOFILLHITTEST, 1376257);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.SHADOWSTYLE__SHADOWOBSURED, 131072);
        Shape.setEscherProperty(escherOptRecord, EscherProperties.PROTECTION__LOCKAGAINSTGROUPING, 262144);
        return this._escherContainer;
    }

    public Line getBorderBottom() {
        return this.borderBottom;
    }

    public Line getBorderLeft() {
        return this.borderLeft;
    }

    public Line getBorderRight() {
        return this.borderRight;
    }

    public Line getBorderTop() {
        return this.borderTop;
    }

    public void setAnchor(Rectangle rectangle) {
        super.setAnchor((Rectangle2D) rectangle);
        Line line = this.borderTop;
        if (line != null) {
            anchorBorder(1, line);
        }
        Line line2 = this.borderRight;
        if (line2 != null) {
            anchorBorder(2, line2);
        }
        Line line3 = this.borderBottom;
        if (line3 != null) {
            anchorBorder(3, line3);
        }
        Line line4 = this.borderLeft;
        if (line4 != null) {
            anchorBorder(4, line4);
        }
    }

    public void setBorderBottom(Line line) {
        if (line != null) {
            anchorBorder(3, line);
        }
        this.borderBottom = line;
    }

    public void setBorderLeft(Line line) {
        if (line != null) {
            anchorBorder(4, line);
        }
        this.borderLeft = line;
    }

    public void setBorderRight(Line line) {
        if (line != null) {
            anchorBorder(2, line);
        }
        this.borderRight = line;
    }

    public void setBorderTop(Line line) {
        if (line != null) {
            anchorBorder(1, line);
        }
        this.borderTop = line;
    }
}
