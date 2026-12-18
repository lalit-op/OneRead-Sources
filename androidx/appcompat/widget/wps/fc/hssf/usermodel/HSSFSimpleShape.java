package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.java.awt.Color;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public class HSSFSimpleShape extends HSSFShape {
    public static final short OBJECT_TYPE_COMBO_BOX = 20;
    public static final short OBJECT_TYPE_COMMENT = 25;
    public static final short OBJECT_TYPE_LINE = 1;
    public static final short OBJECT_TYPE_OVAL = 3;
    public static final short OBJECT_TYPE_PICTURE = 8;
    public static final short OBJECT_TYPE_RECTANGLE = 2;

    public HSSFSimpleShape(EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        super(escherContainerRecord, hSSFShape, hSSFAnchor);
    }

    public void processArrow(EscherContainerRecord escherContainerRecord) {
        EscherSimpleProperty escherSimpleProperty;
        EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(escherContainerRecord, -4085);
        setStartArrow((byte) ((escherOptRecord == null || (escherSimpleProperty = (EscherSimpleProperty) c.i(escherOptRecord, 464)) == null) ? 0 : escherSimpleProperty.getPropertyValue()), c.B(escherContainerRecord), c.z(escherContainerRecord));
        setEndArrow((byte) c.e(escherContainerRecord), c.f(escherContainerRecord), c.c(escherContainerRecord));
    }

    public void processLine(EscherContainerRecord escherContainerRecord, e eVar) {
        if (!c.H(escherContainerRecord)) {
            setNoBorder(true);
            return;
        }
        Color colorT = c.t(escherContainerRecord, eVar, 1);
        if (colorT != null) {
            setLineStyleColor(colorT.getRGB());
        } else {
            setNoBorder(true);
        }
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) c.i((EscherOptRecord) c.g(escherContainerRecord, -4085), 462);
        setLineStyle(escherSimpleProperty == null ? 0 : escherSimpleProperty.getPropertyValue());
    }

    public void processRotationAndFlip(EscherContainerRecord escherContainerRecord) {
        setRotation((c.h(escherContainerRecord, (short) 4, 0) >> 16) % 360);
        setFilpH(c.n(escherContainerRecord));
        setFlipV(c.o(escherContainerRecord));
    }
}
