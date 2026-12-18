package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherPropertyFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.hslf.record.InteractiveInfo;
import androidx.appcompat.widget.wps.fc.hslf.record.OEShapeAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ShapeFactory {
    public static Shape createShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        return escherContainerRecord.getRecordId() == -4093 ? createShapeGroup(escherContainerRecord, shape) : createSimpeShape(escherContainerRecord, shape);
    }

    public static ShapeGroup createShapeGroup(EscherContainerRecord escherContainerRecord, Shape shape) {
        EscherRecord escherRecordG = c.g((EscherContainerRecord) escherContainerRecord.getChild(0), -3806);
        if (escherRecordG == null) {
            return new ShapeGroup(escherContainerRecord, shape);
        }
        try {
            EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) new EscherPropertyFactory().createProperties(escherRecordG.serialize(), 8, escherRecordG.getInstance()).get(0);
            return (escherSimpleProperty.getPropertyNumber() == 927 && escherSimpleProperty.getPropertyValue() == 1) ? new Table(escherContainerRecord, shape) : new ShapeGroup(escherContainerRecord, shape);
        } catch (Exception unused) {
            return new ShapeGroup(escherContainerRecord, shape);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    public static Shape createSimpeShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        EscherOptRecord escherOptRecord;
        InteractiveInfo interactiveInfo;
        EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
        int options = escherSpRecord.getOptions() >> 4;
        Shape freeform = null;
        if (options == 0) {
            escherOptRecord = (EscherOptRecord) c.g(escherContainerRecord, -4085);
            if (escherOptRecord != null && c.i(escherOptRecord, 325) != null) {
                freeform = new Freeform(escherContainerRecord, shape);
            }
        } else if (options == 20 || options == 38) {
            freeform = new Line(escherContainerRecord, shape);
        } else if (options == 75) {
            interactiveInfo = (InteractiveInfo) getClientDataRecord(escherContainerRecord, RecordTypes.InteractiveInfo.typeID);
            OEShapeAtom oEShapeAtom = (OEShapeAtom) getClientDataRecord(escherContainerRecord, RecordTypes.OEShapeAtom.typeID);
            if ((interactiveInfo != null || interactiveInfo.getInteractiveInfoAtom() == null) && oEShapeAtom != null) {
            }
            if (freeform == null) {
                freeform = new Picture(escherContainerRecord, shape);
            }
        } else if (options == 100) {
            escherOptRecord = (EscherOptRecord) c.g(escherContainerRecord, -4085);
            if (escherOptRecord != null) {
                freeform = new Freeform(escherContainerRecord, shape);
            }
        } else if (options == 201) {
            interactiveInfo = (InteractiveInfo) getClientDataRecord(escherContainerRecord, RecordTypes.InteractiveInfo.typeID);
            OEShapeAtom oEShapeAtom2 = (OEShapeAtom) getClientDataRecord(escherContainerRecord, RecordTypes.OEShapeAtom.typeID);
            freeform = interactiveInfo != null ? new OLEShape(escherContainerRecord, shape) : new OLEShape(escherContainerRecord, shape);
            if (freeform == null) {
                freeform = new Picture(escherContainerRecord, shape);
            }
        } else if (options != 202) {
            switch (options) {
                case 32:
                case 33:
                case 34:
                    freeform = new Line(escherContainerRecord, shape);
                    break;
                default:
                    freeform = new AutoShape(escherContainerRecord, shape);
                    break;
            }
        } else {
            freeform = new TextBox(escherContainerRecord, shape);
        }
        freeform.setShapeId(escherSpRecord.getShapeId());
        return freeform;
    }

    public static Record getClientDataRecord(EscherContainerRecord escherContainerRecord, int i10) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                byte[] bArrSerialize = next.serialize();
                Record[] recordArrFindChildRecords = Record.findChildRecords(bArrSerialize, 8, bArrSerialize.length - 8);
                for (int i11 = 0; i11 < recordArrFindChildRecords.length; i11++) {
                    if (recordArrFindChildRecords[i11].getRecordType() == i10) {
                        return recordArrFindChildRecords[i11];
                    }
                }
            }
        }
        return null;
    }
}
