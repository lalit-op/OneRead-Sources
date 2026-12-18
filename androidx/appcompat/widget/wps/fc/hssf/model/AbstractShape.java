package androidx.appcompat.widget.wps.fc.hssf.model;

import androidx.appcompat.widget.wps.fc.ddf.EscherBoolProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherRGBProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFAnchor;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFComment;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFPolygon;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFSimpleShape;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFTextbox;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractShape {
    public static AbstractShape createShape(HSSFShape hSSFShape, int i10) {
        AbstractShape lineShape;
        AbstractShape polygonShape;
        if (hSSFShape instanceof HSSFComment) {
            polygonShape = new CommentShape((HSSFComment) hSSFShape, i10);
        } else if (hSSFShape instanceof HSSFTextbox) {
            polygonShape = new TextboxShape((HSSFTextbox) hSSFShape, i10);
        } else if (hSSFShape instanceof HSSFPolygon) {
            polygonShape = new PolygonShape((HSSFPolygon) hSSFShape, i10);
        } else {
            if (!(hSSFShape instanceof HSSFSimpleShape)) {
                throw new IllegalArgumentException("Unknown shape type");
            }
            HSSFSimpleShape hSSFSimpleShape = (HSSFSimpleShape) hSSFShape;
            int shapeType = hSSFSimpleShape.getShapeType();
            if (shapeType == 1) {
                lineShape = new LineShape(hSSFSimpleShape, i10);
            } else if (shapeType == 2 || shapeType == 3) {
                lineShape = new SimpleFilledShape(hSSFSimpleShape, i10);
            } else if (shapeType == 8) {
                lineShape = new PictureShape(hSSFSimpleShape, i10);
            } else {
                if (shapeType != 20) {
                    throw new IllegalArgumentException("Do not know how to handle this type of shape");
                }
                lineShape = new ComboboxShape(hSSFSimpleShape, i10);
            }
            polygonShape = lineShape;
        }
        EscherSpRecord escherSpRecord = (EscherSpRecord) polygonShape.getSpContainer().getChildById(EscherSpRecord.RECORD_ID);
        if (hSSFShape.getParent() != null) {
            escherSpRecord.setFlags(escherSpRecord.getFlags() | 2);
        }
        return polygonShape;
    }

    public int addStandardOptions(HSSFShape hSSFShape, EscherOptRecord escherOptRecord) {
        int i10;
        escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.TEXT__SIZE_TEXT_TO_FIT_SHAPE, 524288));
        escherOptRecord.addEscherProperty(hSSFShape.isNoFill() ? new EscherBoolProperty(EscherProperties.FILL__NOFILLHITTEST, 1114112) : new EscherBoolProperty(EscherProperties.FILL__NOFILLHITTEST, 65536));
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.FILL__FILLCOLOR, hSSFShape.getFillColor()));
        escherOptRecord.addEscherProperty(new EscherBoolProperty((short) 959, 524288));
        escherOptRecord.addEscherProperty(new EscherRGBProperty(EscherProperties.LINESTYLE__COLOR, hSSFShape.getLineStyleColor()));
        if (hSSFShape.getLineWidth() != 9525) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEWIDTH, hSSFShape.getLineWidth()));
            i10 = 6;
        } else {
            i10 = 5;
        }
        if (hSSFShape.getLineStyle() != 0) {
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEDASHING, hSSFShape.getLineStyle()));
            escherOptRecord.addEscherProperty(new EscherSimpleProperty(EscherProperties.LINESTYLE__LINEENDCAPSTYLE, 0));
            escherOptRecord.addEscherProperty(hSSFShape.getLineStyle() == -1 ? new EscherBoolProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524288) : new EscherBoolProperty(EscherProperties.LINESTYLE__NOLINEDRAWDASH, 524296));
            i10 += 3;
        }
        escherOptRecord.sortProperties();
        return i10;
    }

    public EscherRecord createAnchor(HSSFAnchor hSSFAnchor) {
        return ConvertAnchor.createAnchor(hSSFAnchor);
    }

    public int getCmoObjectId(int i10) {
        return i10 - 1024;
    }

    public abstract ObjRecord getObjRecord();

    public abstract EscherContainerRecord getSpContainer();
}
