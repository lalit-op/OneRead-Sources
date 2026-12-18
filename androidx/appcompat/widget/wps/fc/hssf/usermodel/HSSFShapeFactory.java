package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherChildAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientDataRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherPropertyFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpgrRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CommonObjectDataSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.EmbeddedObjectRefSubRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.ObjRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.SubRecord;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFShapeFactory {
    public static HSSFShape createShape(e eVar, Map<EscherRecord, Record> map, EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape) {
        return escherContainerRecord.getRecordId() == -4093 ? createShapeGroup(eVar, map, escherContainerRecord, hSSFShape) : createSimpeShape(eVar, map, escherContainerRecord, hSSFShape);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static HSSFShapeGroup createShapeGroup(e eVar, Map<EscherRecord, Record> map, EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape) {
        HSSFAnchor childAnchor;
        List<EscherRecord> childRecords = escherContainerRecord.getChildRecords();
        HSSFShapeGroup hSSFShapeGroup = null;
        if (childRecords.size() > 0) {
            EscherContainerRecord escherContainerRecord2 = (EscherContainerRecord) childRecords.get(0);
            if (hSSFShape == null) {
                EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(escherContainerRecord2, -4080);
                if (escherClientAnchorRecord == null || escherClientAnchorRecord.getCol2() > 255 || escherClientAnchorRecord.getRow2() > 65535) {
                    childAnchor = null;
                } else {
                    childAnchor = HSSFShape.toClientAnchor(escherClientAnchorRecord);
                }
            } else {
                EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(escherContainerRecord2, -4081);
                if (escherChildAnchorRecord != null) {
                    childAnchor = HSSFShape.toChildAnchor(escherChildAnchorRecord);
                } else {
                    childAnchor = null;
                }
            }
            if (childAnchor == null) {
                childAnchor = new HSSFClientAnchor();
            }
            EscherRecord escherRecordG = c.g(escherContainerRecord2, -3806);
            if (escherRecordG != null) {
                EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) new EscherPropertyFactory().createProperties(escherRecordG.serialize(), 8, escherRecordG.getInstance()).get(0);
                if (escherSimpleProperty.getPropertyNumber() != 927 || escherSimpleProperty.getPropertyValue() != 1) {
                    hSSFShapeGroup = new HSSFShapeGroup(escherContainerRecord2, hSSFShape, childAnchor);
                }
            } else {
                hSSFShapeGroup = new HSSFShapeGroup(escherContainerRecord2, hSSFShape, childAnchor);
            }
            EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) c.g(escherContainerRecord2, -4087);
            if (escherSpgrRecord != null) {
                hSSFShapeGroup.setCoordinates(escherSpgrRecord.getRectX1(), escherSpgrRecord.getRectY1(), escherSpgrRecord.getRectX2(), escherSpgrRecord.getRectY2());
            }
            for (int i10 = 1; i10 < childRecords.size(); i10++) {
                hSSFShapeGroup.addChildShape(createShape(eVar, map, (EscherContainerRecord) childRecords.get(i10), hSSFShapeGroup));
            }
        }
        return hSSFShapeGroup;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static HSSFShape createSimpeShape(e eVar, Map<EscherRecord, Record> map, EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape) {
        HSSFAnchor hSSFAnchor;
        HSSFAnchor childAnchor;
        EscherSpRecord escherSpRecord;
        int options;
        EscherSimpleProperty escherSimpleProperty;
        HSSFPicture hSSFPicture;
        Record record;
        ObjRecord objRecord;
        if (hSSFShape != null) {
            EscherChildAnchorRecord escherChildAnchorRecord = (EscherChildAnchorRecord) c.g(escherContainerRecord, -4081);
            if (escherChildAnchorRecord != null) {
                childAnchor = HSSFShape.toChildAnchor(escherChildAnchorRecord);
            } else {
                hSSFAnchor = null;
            }
            escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
            if (escherSpRecord == null) {
                return null;
            }
            options = escherSpRecord.getOptions() >> 4;
            if (options != 0) {
                if (options != 20 && options != 38) {
                    if (options != 75) {
                        if (options != 100) {
                            if (options != 201) {
                                return new HSSFChart(eVar, escherContainerRecord, hSSFShape, hSSFAnchor);
                            }
                            if (options != 202) {
                                switch (options) {
                                    case 32:
                                    case 33:
                                    case 34:
                                        break;
                                    default:
                                        HSSFAutoShape hSSFAutoShape = new HSSFAutoShape(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
                                        hSSFAutoShape.setAdjustmentValue(escherContainerRecord);
                                        return hSSFAutoShape;
                                }
                            } else if (map != null && map.size() > 0) {
                                record = map.get((EscherClientDataRecord) c.g(escherContainerRecord, -4079));
                                if (record instanceof ObjRecord) {
                                    return null;
                                }
                                objRecord = (ObjRecord) record;
                                if (!(objRecord.getSubRecords().get(0) instanceof CommonObjectDataSubRecord) && ((CommonObjectDataSubRecord) objRecord.getSubRecords().get(0)).getObjectType() != 25) {
                                    return new HSSFAutoShape(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
                                }
                            }
                        }
                    }
                    EscherOptRecord escherOptRecord = (EscherOptRecord) c.g(escherContainerRecord, -4085);
                    escherSimpleProperty = (EscherSimpleProperty) escherOptRecord.lookup(260);
                    hSSFPicture = new HSSFPicture(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, escherOptRecord);
                    if (escherSimpleProperty != null) {
                        return hSSFPicture;
                    }
                    hSSFPicture.setPictureIndex(escherSimpleProperty.getPropertyValue());
                    return hSSFPicture;
                }
                return new HSSFLine(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
            }
            return new HSSFFreeform(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
        }
        EscherClientAnchorRecord escherClientAnchorRecord = (EscherClientAnchorRecord) c.g(escherContainerRecord, -4080);
        childAnchor = (escherClientAnchorRecord == null || escherClientAnchorRecord.getCol2() > 255 || escherClientAnchorRecord.getRow2() > 65535) ? null : HSSFShape.toClientAnchor(escherClientAnchorRecord);
        hSSFAnchor = childAnchor;
        escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
        if (escherSpRecord == null) {
            return null;
        }
        options = escherSpRecord.getOptions() >> 4;
        if (options != 0) {
            if (options != 20) {
                if (options != 75) {
                    if (options != 100) {
                        if (options != 201) {
                            return new HSSFChart(eVar, escherContainerRecord, hSSFShape, hSSFAnchor);
                        }
                        if (options != 202) {
                            switch (options) {
                                case 32:
                                case 33:
                                case 34:
                                    break;
                                default:
                                    HSSFAutoShape hSSFAutoShape2 = new HSSFAutoShape(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
                                    hSSFAutoShape2.setAdjustmentValue(escherContainerRecord);
                                    return hSSFAutoShape2;
                            }
                        } else if (map != null) {
                            record = map.get((EscherClientDataRecord) c.g(escherContainerRecord, -4079));
                            if (record instanceof ObjRecord) {
                                return null;
                            }
                            objRecord = (ObjRecord) record;
                            return !(objRecord.getSubRecords().get(0) instanceof CommonObjectDataSubRecord) ? null : null;
                        }
                    }
                }
                EscherOptRecord escherOptRecord2 = (EscherOptRecord) c.g(escherContainerRecord, -4085);
                escherSimpleProperty = (EscherSimpleProperty) escherOptRecord2.lookup(260);
                hSSFPicture = new HSSFPicture(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, escherOptRecord2);
                if (escherSimpleProperty != null) {
                    return hSSFPicture;
                }
                hSSFPicture.setPictureIndex(escherSimpleProperty.getPropertyValue());
                return hSSFPicture;
            }
            return new HSSFLine(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
        }
        return new HSSFFreeform(eVar, escherContainerRecord, hSSFShape, hSSFAnchor, options);
    }

    private static boolean isEmbeddedObject(ObjRecord objRecord) {
        Iterator<SubRecord> it = objRecord.getSubRecords().iterator();
        while (it.hasNext()) {
            if (it.next() instanceof EmbeddedObjectRefSubRecord) {
                return true;
            }
        }
        return false;
    }
}
