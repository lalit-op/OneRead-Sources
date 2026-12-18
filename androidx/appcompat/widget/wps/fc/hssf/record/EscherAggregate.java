package androidx.appcompat.widget.wps.fc.hssf.record;

import androidx.appcompat.widget.wps.fc.ddf.DefaultEscherRecordFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherBoolProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientAnchorRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientDataRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherDgRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherDggRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecordFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherSerializationListener;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpgrRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherTextboxRecord;
import androidx.appcompat.widget.wps.fc.hssf.model.AbstractShape;
import androidx.appcompat.widget.wps.fc.hssf.model.CommentShape;
import androidx.appcompat.widget.wps.fc.hssf.model.ConvertAnchor;
import androidx.appcompat.widget.wps.fc.hssf.model.DrawingManager2;
import androidx.appcompat.widget.wps.fc.hssf.model.TextboxShape;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFChart;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFClientAnchor;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFPatriarch;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShape;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeContainer;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeFactory;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFShapeGroup;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFTextbox;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public final class EscherAggregate extends AbstractEscherHolderRecord {
    private static POILogger log = POILogFactory.getLogger(EscherAggregate.class);
    public static final short sid = 9876;
    private short drawingGroupId;
    private DrawingManager2 drawingManager;
    protected HSSFPatriarch patriarch;
    private Map<EscherRecord, Record> shapeToObj = new HashMap();
    private Map<EscherRecord, List<Record>> chartToObj = new HashMap();
    private List tailRec = new ArrayList();

    public EscherAggregate(DrawingManager2 drawingManager2) {
        this.drawingManager = drawingManager2;
    }

    private void convertGroup(HSSFShapeGroup hSSFShapeGroup, EscherContainerRecord escherContainerRecord, Map map) {
        EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
        EscherContainerRecord escherContainerRecord3 = new EscherContainerRecord();
        EscherSpgrRecord escherSpgrRecord = new EscherSpgrRecord();
        EscherSpRecord escherSpRecord = new EscherSpRecord();
        EscherOptRecord escherOptRecord = new EscherOptRecord();
        EscherClientDataRecord escherClientDataRecord = new EscherClientDataRecord();
        escherContainerRecord2.setRecordId(EscherContainerRecord.SPGR_CONTAINER);
        escherContainerRecord2.setOptions((short) 15);
        escherContainerRecord3.setRecordId(EscherContainerRecord.SP_CONTAINER);
        escherContainerRecord3.setOptions((short) 15);
        escherSpgrRecord.setRecordId(EscherSpgrRecord.RECORD_ID);
        escherSpgrRecord.setOptions((short) 1);
        escherSpgrRecord.setRectX1(hSSFShapeGroup.getX1());
        escherSpgrRecord.setRectY1(hSSFShapeGroup.getY1());
        escherSpgrRecord.setRectX2(hSSFShapeGroup.getX2());
        escherSpgrRecord.setRectY2(hSSFShapeGroup.getY2());
        escherSpRecord.setRecordId(EscherSpRecord.RECORD_ID);
        escherSpRecord.setOptions((short) 2);
        int iAllocateShapeId = this.drawingManager.allocateShapeId(this.drawingGroupId);
        escherSpRecord.setShapeId(iAllocateShapeId);
        escherSpRecord.setFlags(hSSFShapeGroup.getAnchor() instanceof HSSFClientAnchor ? 513 : 515);
        escherOptRecord.setRecordId(EscherOptRecord.RECORD_ID);
        escherOptRecord.setOptions((short) 35);
        escherOptRecord.addEscherProperty(new EscherBoolProperty(EscherProperties.PROTECTION__LOCKAGAINSTGROUPING, 262148));
        escherOptRecord.addEscherProperty(new EscherBoolProperty((short) 959, 524288));
        EscherRecord escherRecordCreateAnchor = ConvertAnchor.createAnchor(hSSFShapeGroup.getAnchor());
        escherClientDataRecord.setRecordId(EscherClientDataRecord.RECORD_ID);
        escherClientDataRecord.setOptions((short) 0);
        escherContainerRecord2.addChildRecord(escherContainerRecord3);
        escherContainerRecord3.addChildRecord(escherSpgrRecord);
        escherContainerRecord3.addChildRecord(escherSpRecord);
        escherContainerRecord3.addChildRecord(escherOptRecord);
        escherContainerRecord3.addChildRecord(escherRecordCreateAnchor);
        escherContainerRecord3.addChildRecord(escherClientDataRecord);
        ObjRecord objRecord = new ObjRecord();
        CommonObjectDataSubRecord commonObjectDataSubRecord = new CommonObjectDataSubRecord();
        commonObjectDataSubRecord.setObjectType((short) 0);
        commonObjectDataSubRecord.setObjectId(iAllocateShapeId);
        commonObjectDataSubRecord.setLocked(true);
        commonObjectDataSubRecord.setPrintable(true);
        commonObjectDataSubRecord.setAutofill(true);
        commonObjectDataSubRecord.setAutoline(true);
        GroupMarkerSubRecord groupMarkerSubRecord = new GroupMarkerSubRecord();
        EndSubRecord endSubRecord = new EndSubRecord();
        objRecord.addSubRecord(commonObjectDataSubRecord);
        objRecord.addSubRecord(groupMarkerSubRecord);
        objRecord.addSubRecord(endSubRecord);
        map.put(escherClientDataRecord, objRecord);
        escherContainerRecord.addChildRecord(escherContainerRecord2);
        convertShapes(hSSFShapeGroup, escherContainerRecord2, map);
    }

    private void convertPatriarch(HSSFPatriarch hSSFPatriarch) {
        EscherContainerRecord escherContainerRecord = new EscherContainerRecord();
        EscherContainerRecord escherContainerRecord2 = new EscherContainerRecord();
        EscherContainerRecord escherContainerRecord3 = new EscherContainerRecord();
        EscherSpgrRecord escherSpgrRecord = new EscherSpgrRecord();
        EscherSpRecord escherSpRecord = new EscherSpRecord();
        escherContainerRecord.setRecordId(EscherContainerRecord.DG_CONTAINER);
        escherContainerRecord.setOptions((short) 15);
        EscherDgRecord escherDgRecordCreateDgRecord = this.drawingManager.createDgRecord();
        this.drawingGroupId = escherDgRecordCreateDgRecord.getDrawingGroupId();
        escherContainerRecord2.setRecordId(EscherContainerRecord.SPGR_CONTAINER);
        escherContainerRecord2.setOptions((short) 15);
        escherContainerRecord3.setRecordId(EscherContainerRecord.SP_CONTAINER);
        escherContainerRecord3.setOptions((short) 15);
        escherSpgrRecord.setRecordId(EscherSpgrRecord.RECORD_ID);
        escherSpgrRecord.setOptions((short) 1);
        escherSpgrRecord.setRectX1(hSSFPatriarch.getX1());
        escherSpgrRecord.setRectY1(hSSFPatriarch.getY1());
        escherSpgrRecord.setRectX2(hSSFPatriarch.getX2());
        escherSpgrRecord.setRectY2(hSSFPatriarch.getY2());
        escherSpRecord.setRecordId(EscherSpRecord.RECORD_ID);
        escherSpRecord.setOptions((short) 2);
        escherSpRecord.setShapeId(this.drawingManager.allocateShapeId(escherDgRecordCreateDgRecord.getDrawingGroupId()));
        escherSpRecord.setFlags(5);
        escherContainerRecord.addChildRecord(escherDgRecordCreateDgRecord);
        escherContainerRecord.addChildRecord(escherContainerRecord2);
        escherContainerRecord2.addChildRecord(escherContainerRecord3);
        escherContainerRecord3.addChildRecord(escherSpgrRecord);
        escherContainerRecord3.addChildRecord(escherSpRecord);
        addEscherRecord(escherContainerRecord);
    }

    private void convertRecordsToUserModel(EscherContainerRecord escherContainerRecord, Object obj) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next instanceof EscherSpgrRecord) {
                EscherSpgrRecord escherSpgrRecord = (EscherSpgrRecord) next;
                if (!(obj instanceof HSSFShapeGroup)) {
                    throw new IllegalStateException("Got top level anchor but not processing a group");
                }
                ((HSSFShapeGroup) obj).setCoordinates(escherSpgrRecord.getRectX1(), escherSpgrRecord.getRectY1(), escherSpgrRecord.getRectX2(), escherSpgrRecord.getRectY2());
            } else if (!(next instanceof EscherClientAnchorRecord)) {
                if (next instanceof EscherTextboxRecord) {
                    Record record = this.shapeToObj.get((EscherTextboxRecord) next);
                    if ((record instanceof TextObjectRecord) && (obj instanceof HSSFTextbox)) {
                        TextObjectRecord textObjectRecord = (TextObjectRecord) record;
                        HSSFTextbox hSSFTextbox = (HSSFTextbox) obj;
                        if (!hSSFTextbox.isWordArt()) {
                            hSSFTextbox.setString(textObjectRecord.getStr());
                        }
                        hSSFTextbox.setHorizontalAlignment((short) textObjectRecord.getHorizontalTextAlignment());
                        hSSFTextbox.setVerticalAlignment((short) textObjectRecord.getVerticalTextAlignment());
                    }
                } else if ((next instanceof EscherClientDataRecord) && (obj instanceof HSSFChart)) {
                    HSSFChart.convertRecordsToChart(this.chartToObj.get((EscherClientDataRecord) next), (HSSFChart) obj);
                } else if (!(next instanceof EscherSpRecord)) {
                    boolean z10 = next instanceof EscherOptRecord;
                }
            }
        }
    }

    private void convertShapes(HSSFShapeContainer hSSFShapeContainer, EscherContainerRecord escherContainerRecord, Map map) {
        if (escherContainerRecord == null) {
            throw new IllegalArgumentException("Parent record required");
        }
        for (HSSFShape hSSFShape : hSSFShapeContainer.getChildren()) {
            if (hSSFShape instanceof HSSFShapeGroup) {
                convertGroup((HSSFShapeGroup) hSSFShape, escherContainerRecord, map);
            } else {
                AbstractShape abstractShapeCreateShape = AbstractShape.createShape(hSSFShape, this.drawingManager.allocateShapeId(this.drawingGroupId));
                map.put(findClientData(abstractShapeCreateShape.getSpContainer()), abstractShapeCreateShape.getObjRecord());
                if (abstractShapeCreateShape instanceof TextboxShape) {
                    TextboxShape textboxShape = (TextboxShape) abstractShapeCreateShape;
                    map.put(textboxShape.getEscherTextbox(), textboxShape.getTextObjectRecord());
                    if (abstractShapeCreateShape instanceof CommentShape) {
                        this.tailRec.add(((CommentShape) abstractShapeCreateShape).getNoteRecord());
                    }
                }
                escherContainerRecord.addChildRecord(abstractShapeCreateShape.getSpContainer());
            }
        }
    }

    private void convertUserModelToRecords() {
        if (this.patriarch != null) {
            this.shapeToObj.clear();
            this.tailRec.clear();
            this.chartToObj.clear();
            clearEscherRecords();
            if (this.patriarch.getChildren().size() != 0) {
                convertPatriarch(this.patriarch);
                Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getEscherRecord(0)).getChildIterator();
                EscherContainerRecord escherContainerRecord = null;
                while (childIterator.hasNext()) {
                    EscherRecord next = childIterator.next();
                    if (next.getRecordId() == -4093) {
                        escherContainerRecord = (EscherContainerRecord) next;
                    }
                }
                convertShapes(this.patriarch, escherContainerRecord, this.shapeToObj);
                this.patriarch = null;
            }
        }
    }

    public static EscherAggregate createAggregate(List list, int i10, DrawingManager2 drawingManager2) {
        int i11;
        int i12;
        final ArrayList arrayList = new ArrayList();
        EscherRecordFactory escherRecordFactory = new DefaultEscherRecordFactory() { // from class: androidx.appcompat.widget.wps.fc.hssf.record.EscherAggregate.1
            @Override // androidx.appcompat.widget.wps.fc.ddf.DefaultEscherRecordFactory, androidx.appcompat.widget.wps.fc.ddf.EscherRecordFactory
            public EscherRecord createRecord(byte[] bArr, int i13) {
                EscherRecord escherRecordCreateRecord = super.createRecord(bArr, i13);
                if (escherRecordCreateRecord.getRecordId() == -4079 || escherRecordCreateRecord.getRecordId() == -4083) {
                    arrayList.add(escherRecordCreateRecord);
                }
                return escherRecordCreateRecord;
            }
        };
        EscherAggregate escherAggregate = new EscherAggregate(drawingManager2);
        int iNextDrawingRecord = i10;
        int dataSize = 0;
        while (iNextDrawingRecord > -1 && (i12 = iNextDrawingRecord + 1) < list.size() && (sid(list, iNextDrawingRecord) == 236 || sid(list, iNextDrawingRecord) == 60)) {
            if (isObjectRecord(list, i12)) {
                dataSize = sid(list, iNextDrawingRecord) == 60 ? dataSize + ((ContinueRecord) list.get(iNextDrawingRecord)).getDataSize() : dataSize + ((DrawingRecord) list.get(iNextDrawingRecord)).getData().length;
            }
            iNextDrawingRecord = nextDrawingRecord(list, iNextDrawingRecord);
        }
        byte[] bArr = new byte[dataSize];
        int iNextDrawingRecord2 = i10;
        int length = 0;
        while (iNextDrawingRecord2 > -1) {
            int i13 = iNextDrawingRecord2 + 1;
            if (i13 >= list.size() || !(sid(list, iNextDrawingRecord2) == 236 || sid(list, iNextDrawingRecord2) == 60)) {
                break;
            }
            if (isObjectRecord(list, i13)) {
                byte[] data = sid(list, iNextDrawingRecord2) == 60 ? ((ContinueRecord) list.get(iNextDrawingRecord2)).getData() : ((DrawingRecord) list.get(iNextDrawingRecord2)).getData();
                if (data != null) {
                    System.arraycopy(data, 0, bArr, length, data.length);
                    length += data.length;
                }
            }
            iNextDrawingRecord2 = nextDrawingRecord(list, iNextDrawingRecord2);
        }
        int i14 = 0;
        while (i14 < dataSize) {
            try {
                EscherRecord escherRecordCreateRecord = escherRecordFactory.createRecord(bArr, i14);
                int iFillFields = escherRecordCreateRecord.fillFields(bArr, i14, escherRecordFactory);
                escherAggregate.addEscherRecord(escherRecordCreateRecord);
                i14 += iFillFields;
            } catch (Exception unused) {
            }
        }
        escherAggregate.shapeToObj = new HashMap();
        int i15 = 0;
        while (i10 > -1) {
            int i16 = i10 + 1;
            if (i16 >= list.size() || !(sid(list, i10) == 236 || sid(list, i10) == 60)) {
                break;
            }
            if (isObjectRecord(list, i16)) {
                Record record = (Record) list.get(i16);
                try {
                    if ((record instanceof ObjRecord) && (((ObjRecord) record).getSubRecords().get(0) instanceof CommonObjectDataSubRecord) && ((CommonObjectDataSubRecord) ((ObjRecord) record).getSubRecords().get(0)).getObjectType() == 5) {
                        ArrayList arrayList2 = new ArrayList();
                        int i17 = i10 + 2;
                        Object obj = list.get(i17);
                        while (true) {
                            Record record2 = (Record) obj;
                            if (record2.getSid() == 10) {
                                break;
                            }
                            arrayList2.add(record2);
                            i17++;
                            obj = list.get(i17);
                        }
                        i11 = i15 + 1;
                        escherAggregate.chartToObj.put((EscherRecord) arrayList.get(i15), arrayList2);
                        i10 = i17 + 1;
                    } else {
                        i11 = i15 + 1;
                        escherAggregate.shapeToObj.put((EscherRecord) arrayList.get(i15), record);
                        i10 += 2;
                    }
                    i15 = i11;
                } catch (Exception unused2) {
                }
            } else {
                i10 = nextDrawingRecord(list, i10);
            }
        }
        return escherAggregate;
    }

    private EscherRecord findClientData(EscherContainerRecord escherContainerRecord) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                return next;
            }
        }
        throw new IllegalArgumentException("Can not find client data record");
    }

    private int getEscherRecordSize(List list) {
        Iterator it = list.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += ((EscherRecord) it.next()).getRecordSize();
        }
        return recordSize;
    }

    private static boolean isObjectRecord(List list, int i10) {
        return sid(list, i10) == 93 || sid(list, i10) == 438;
    }

    public static int nextDrawingRecord(List list, int i10) {
        int size = list.size();
        while (true) {
            i10++;
            if (i10 >= size) {
                return -1;
            }
            Object obj = list.get(i10);
            if (obj instanceof Record) {
                Record record = (Record) obj;
                if (record.getSid() == 236 || record.getSid() == 60) {
                    return i10;
                }
            }
        }
    }

    public static int shapeContainRecords(List list, int i10) {
        if (sid(list, i10) != 236 && sid(list, i10) != 60) {
            return 0;
        }
        int i11 = i10 + 1;
        if (!isObjectRecord(list, i11)) {
            return 0;
        }
        Record record = (Record) list.get(i11);
        int i12 = 2;
        if (record instanceof ObjRecord) {
            ObjRecord objRecord = (ObjRecord) record;
            if ((objRecord.getSubRecords().get(0) instanceof CommonObjectDataSubRecord) && ((CommonObjectDataSubRecord) objRecord.getSubRecords().get(0)).getObjectType() == 5) {
                ArrayList arrayList = new ArrayList();
                int i13 = i10 + 2;
                while (true) {
                    Record record2 = (Record) list.get(i13);
                    if (record2.getSid() == 10) {
                        return i12 + 1;
                    }
                    arrayList.add(record2);
                    i13++;
                    i12++;
                }
            }
        }
        return list.get(i10 + 2) instanceof NoteRecord ? 3 : 2;
    }

    private static short sid(List list, int i10) {
        return ((Record) list.get(i10)).getSid();
    }

    public Object associateShapeToObjRecord(EscherRecord escherRecord, ObjRecord objRecord) {
        return this.shapeToObj.put(escherRecord, objRecord);
    }

    public void clear() {
        clearEscherRecords();
        this.shapeToObj.clear();
        this.chartToObj.clear();
    }

    public void convertRecordsToUserModel(e eVar) {
        int i10;
        EscherSpgrRecord escherSpgrRecord;
        if (this.patriarch == null) {
            throw new IllegalStateException("Must call setPatriarch() first");
        }
        List<EscherContainerRecord> list = getgetEscherContainers();
        if (list.size() == 0) {
            return;
        }
        if (list.get(0).getChildContainers().size() > 0) {
            List<EscherContainerRecord> childContainers = list.get(0).getChildContainers().get(0).getChildContainers();
            if (childContainers.size() == 0) {
                throw new IllegalStateException("No child escher containers at the point that should hold the patriach data, and one container per top level shape!");
            }
            Iterator<EscherRecord> childIterator = childContainers.get(0).getChildIterator();
            while (true) {
                if (!childIterator.hasNext()) {
                    escherSpgrRecord = null;
                    break;
                }
                EscherRecord next = childIterator.next();
                if (next instanceof EscherSpgrRecord) {
                    escherSpgrRecord = (EscherSpgrRecord) next;
                    break;
                }
            }
            if (escherSpgrRecord != null) {
                this.patriarch.setCoordinates(escherSpgrRecord.getRectX1(), escherSpgrRecord.getRectY1(), escherSpgrRecord.getRectX2(), escherSpgrRecord.getRectY2());
            }
            i10 = 1;
            for (int i11 = 1; i11 < childContainers.size(); i11++) {
                EscherContainerRecord escherContainerRecord = childContainers.get(i11);
                HSSFShape hSSFShapeCreateShape = HSSFShapeFactory.createShape(eVar, this.shapeToObj, escherContainerRecord, null);
                if (hSSFShapeCreateShape != null) {
                    convertRecordsToUserModel(escherContainerRecord, hSSFShapeCreateShape);
                    this.patriarch.addShape(hSSFShapeCreateShape);
                }
            }
        } else {
            i10 = 0;
        }
        while (i10 < list.size()) {
            EscherContainerRecord escherContainerRecord2 = list.get(i10);
            HSSFShape hSSFShapeCreateShape2 = HSSFShapeFactory.createShape(eVar, this.shapeToObj, escherContainerRecord2, null);
            if (hSSFShapeCreateShape2 != null) {
                convertRecordsToUserModel(escherContainerRecord2, hSSFShapeCreateShape2);
                this.patriarch.addShape(hSSFShapeCreateShape2);
            }
            i10++;
        }
        this.drawingManager.getDgg().setFileIdClusters(new EscherDggRecord.FileIdCluster[0]);
    }

    public HSSFPatriarch getPatriarch() {
        return this.patriarch;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord
    public String getRecordName() {
        return "ESCHERAGGREGATE";
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public int getRecordSize() {
        convertUserModelToRecords();
        int size = (this.shapeToObj.size() * 4) + getEscherRecordSize(getEscherRecords());
        Iterator<Record> it = this.shapeToObj.values().iterator();
        int recordSize = 0;
        int recordSize2 = 0;
        while (it.hasNext()) {
            recordSize2 += it.next().getRecordSize();
        }
        Iterator it2 = this.tailRec.iterator();
        while (it2.hasNext()) {
            recordSize += ((Record) it2.next()).getRecordSize();
        }
        return size + recordSize2 + recordSize;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return sid;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public int serialize(int i10, byte[] bArr) {
        convertUserModelToRecords();
        List<EscherRecord> escherRecords = getEscherRecords();
        byte[] bArr2 = new byte[getEscherRecordSize(escherRecords)];
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator<EscherRecord> it = escherRecords.iterator();
        int iSerialize = 0;
        while (it.hasNext()) {
            iSerialize += it.next().serialize(iSerialize, bArr2, new EscherSerializationListener() { // from class: androidx.appcompat.widget.wps.fc.hssf.record.EscherAggregate.2
                @Override // androidx.appcompat.widget.wps.fc.ddf.EscherSerializationListener
                public void afterRecordSerialize(int i11, short s10, int i12, EscherRecord escherRecord) {
                    if (s10 == -4079 || s10 == -4083) {
                        arrayList.add(Integer.valueOf(i11));
                        arrayList2.add(escherRecord);
                    }
                }

                @Override // androidx.appcompat.widget.wps.fc.ddf.EscherSerializationListener
                public void beforeRecordSerialize(int i11, short s10, EscherRecord escherRecord) {
                }
            });
        }
        arrayList2.add(0, null);
        arrayList.add(0, null);
        int iSerialize2 = i10;
        int i11 = 1;
        while (i11 < arrayList2.size()) {
            int iIntValue = ((Integer) arrayList.get(i11)).intValue() - 1;
            int iIntValue2 = i11 == 1 ? 0 : ((Integer) arrayList.get(i11 - 1)).intValue();
            DrawingRecord drawingRecord = new DrawingRecord();
            int i12 = (iIntValue - iIntValue2) + 1;
            byte[] bArr3 = new byte[i12];
            System.arraycopy(bArr2, iIntValue2, bArr3, 0, i12);
            drawingRecord.setData(bArr3);
            int iSerialize3 = drawingRecord.serialize(iSerialize2, bArr) + iSerialize2;
            iSerialize2 = this.shapeToObj.get(arrayList2.get(i11)).serialize(iSerialize3, bArr) + iSerialize3;
            i11++;
        }
        for (int i13 = 0; i13 < this.tailRec.size(); i13++) {
            iSerialize2 += ((Record) this.tailRec.get(i13)).serialize(iSerialize2, bArr);
        }
        int i14 = iSerialize2 - i10;
        if (i14 == getRecordSize()) {
            return i14;
        }
        throw new RecordFormatException(i14 + " bytes written but getRecordSize() reports " + getRecordSize());
    }

    public void setPatriarch(HSSFPatriarch hSSFPatriarch) {
        this.patriarch = hSSFPatriarch;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.Record
    public String toString() {
        String property = System.getProperty("line.separtor");
        StringBuffer stringBuffer = new StringBuffer("[");
        stringBuffer.append(getRecordName());
        stringBuffer.append("]" + property);
        Iterator<EscherRecord> it = getEscherRecords().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().toString());
        }
        stringBuffer.append("[/");
        stringBuffer.append(getRecordName());
        stringBuffer.append("]" + property);
        return stringBuffer.toString();
    }
}
