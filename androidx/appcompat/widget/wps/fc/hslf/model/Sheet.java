package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherDgRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherDggRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.hslf.record.CString;
import androidx.appcompat.widget.wps.fc.hslf.record.ColorSchemeAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.EscherTextboxWrapper;
import androidx.appcompat.widget.wps.fc.hslf.record.ExtendedParagraphAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.OEPlaceholderAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.PPDrawing;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.hslf.record.RoundTripHFPlaceholder12;
import androidx.appcompat.widget.wps.fc.hslf.record.SheetContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.StyleTextPropAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.TextBytesAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.TextCharsAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.TextHeaderAtom;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.SlideShow;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class Sheet {
    private Background _background;
    private SheetContainer _container;
    private Shape[] _shapes;
    private int _sheetNo;
    private SlideShow _slideShow;

    public Sheet(SheetContainer sheetContainer, int i10) {
        this._container = sheetContainer;
        this._sheetNo = i10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    public static void findTextRuns(Record[] recordArr, Vector vector) {
        StyleTextPropAtom styleTextPropAtom;
        int i10 = 0;
        int i11 = 0;
        while (i10 < recordArr.length - 1) {
            Record record = recordArr[i10];
            if (record instanceof TextHeaderAtom) {
                TextHeaderAtom textHeaderAtom = (TextHeaderAtom) record;
                TextRun textRun = null;
                if (i10 < recordArr.length - 2) {
                    Record record2 = recordArr[i10 + 2];
                    if (record2 instanceof StyleTextPropAtom) {
                        styleTextPropAtom = (StyleTextPropAtom) record2;
                    } else {
                        styleTextPropAtom = null;
                    }
                } else {
                    styleTextPropAtom = null;
                }
                int i12 = i10 + 1;
                Record record3 = recordArr[i12];
                if (record3 instanceof TextCharsAtom) {
                    textRun = new TextRun(textHeaderAtom, (TextCharsAtom) record3, styleTextPropAtom);
                } else if (record3 instanceof TextBytesAtom) {
                    textRun = new TextRun(textHeaderAtom, (TextBytesAtom) record3, styleTextPropAtom);
                } else if (record3.getRecordType() != 4001 && recordArr[i12].getRecordType() != 4010) {
                    System.err.println("Found a TextHeaderAtom not followed by a TextBytesAtom or TextCharsAtom: Followed by " + recordArr[i12].getRecordType());
                }
                if (textRun != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i13 = i10; i13 < recordArr.length && (i13 <= i10 || !(recordArr[i13] instanceof TextHeaderAtom)); i13++) {
                        arrayList.add(recordArr[i13]);
                    }
                    Record[] recordArr2 = new Record[arrayList.size()];
                    arrayList.toArray(recordArr2);
                    textRun._records = recordArr2;
                    textRun.setIndex(i11);
                    vector.add(textRun);
                    i10 = i12;
                }
                i11++;
            }
            i10++;
        }
    }

    public static TextRun[] findTextRuns(PPDrawing pPDrawing) {
        Vector vector = new Vector();
        EscherTextboxWrapper[] textboxWrappers = pPDrawing.getTextboxWrappers();
        for (int i10 = 0; i10 < textboxWrappers.length; i10++) {
            int size = vector.size();
            RecordContainer.handleParentAwareRecords(textboxWrappers[i10]);
            findTextRuns(textboxWrappers[i10].getChildRecords(), vector);
            if (vector.size() != size) {
                TextRun textRun = (TextRun) vector.get(vector.size() - 1);
                textRun.setShapeId(textboxWrappers[i10].getShapeId());
                boolean z10 = false;
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    if (textboxWrappers[i11].getShapeId() == 5003) {
                        Record[] childRecords = textboxWrappers[i11].getChildRecords();
                        for (Record record : childRecords) {
                            if (childRecords[0] instanceof ExtendedParagraphAtom) {
                                textRun.setExtendedParagraphAtom((ExtendedParagraphAtom) record);
                                z10 = true;
                                break;
                            }
                        }
                    }
                    if (z10) {
                        break;
                    }
                }
            }
        }
        int size2 = vector.size();
        TextRun[] textRunArr = new TextRun[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            textRunArr[i12] = (TextRun) vector.get(i12);
        }
        return textRunArr;
    }

    public int _getSheetNumber() {
        return this._sheetNo;
    }

    public int _getSheetRefId() {
        return this._container.getSheetId();
    }

    public void addShape(Shape shape) {
        ((EscherContainerRecord) c.g((EscherContainerRecord) getPPDrawing().getEscherRecords()[0], -4093)).addChildRecord(shape.getSpContainer());
        shape.setSheet(this);
        shape.setShapeId(allocateShapeId());
        shape.afterInsert(this);
    }

    public int allocateShapeId() {
        EscherDggRecord escherDggRecord = this._slideShow.getDocumentRecord().getPPDrawingGroup().getEscherDggRecord();
        EscherDgRecord escherDgRecord = this._container.getPPDrawing().getEscherDgRecord();
        escherDggRecord.setNumShapesSaved(escherDggRecord.getNumShapesSaved() + 1);
        for (int i10 = 0; i10 < escherDggRecord.getFileIdClusters().length; i10++) {
            EscherDggRecord.FileIdCluster fileIdCluster = escherDggRecord.getFileIdClusters()[i10];
            if (fileIdCluster.getDrawingGroupId() == escherDgRecord.getDrawingGroupId() && fileIdCluster.getNumShapeIdsUsed() != 1024) {
                int numShapeIdsUsed = ((i10 + 1) * 1024) + fileIdCluster.getNumShapeIdsUsed();
                fileIdCluster.incrementShapeId();
                escherDgRecord.setNumShapes(escherDgRecord.getNumShapes() + 1);
                escherDgRecord.setLastMSOSPID(numShapeIdsUsed);
                if (numShapeIdsUsed >= escherDggRecord.getShapeIdMax()) {
                    escherDggRecord.setShapeIdMax(numShapeIdsUsed + 1);
                }
                return numShapeIdsUsed;
            }
        }
        escherDggRecord.addCluster(escherDgRecord.getDrawingGroupId(), 0, false);
        escherDggRecord.getFileIdClusters()[escherDggRecord.getFileIdClusters().length - 1].incrementShapeId();
        escherDgRecord.setNumShapes(escherDgRecord.getNumShapes() + 1);
        int length = escherDggRecord.getFileIdClusters().length * 1024;
        escherDgRecord.setLastMSOSPID(length);
        if (length >= escherDggRecord.getShapeIdMax()) {
            escherDggRecord.setShapeIdMax(length + 1);
        }
        return length;
    }

    public void dispose() {
        this._slideShow = null;
        Background background = this._background;
        if (background != null) {
            background.dispose();
            this._background = null;
        }
        Shape[] shapeArr = this._shapes;
        if (shapeArr != null) {
            for (Shape shape : shapeArr) {
                shape.dispose();
            }
            this._shapes = null;
        }
        SheetContainer sheetContainer = this._container;
        if (sheetContainer != null) {
            sheetContainer.dispose();
            this._container = null;
        }
    }

    public Background getBackground() {
        EscherContainerRecord escherContainerRecord;
        if (this._background == null) {
            Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
            while (true) {
                if (!childIterator.hasNext()) {
                    escherContainerRecord = null;
                    break;
                }
                EscherRecord next = childIterator.next();
                if (next.getRecordId() == -4092) {
                    escherContainerRecord = (EscherContainerRecord) next;
                    break;
                }
            }
            if (escherContainerRecord != null) {
                Background background = new Background(escherContainerRecord, null);
                this._background = background;
                background.setSheet(this);
            }
        }
        return this._background;
    }

    public ColorSchemeAtom getColorScheme() {
        return this._container.getColorScheme();
    }

    public abstract MasterSheet getMasterSheet();

    public PPDrawing getPPDrawing() {
        return this._container.getPPDrawing();
    }

    public TextShape getPlaceholder(int i10) {
        int placeholderId;
        for (Shape shape : getShapes()) {
            if (shape instanceof TextShape) {
                TextShape textShape = (TextShape) shape;
                OEPlaceholderAtom placeholderAtom = textShape.getPlaceholderAtom();
                if (placeholderAtom != null) {
                    placeholderId = placeholderAtom.getPlaceholderId();
                } else {
                    RoundTripHFPlaceholder12 roundTripHFPlaceholder12 = (RoundTripHFPlaceholder12) textShape.getClientDataRecord(RecordTypes.RoundTripHFPlaceholder12.typeID);
                    placeholderId = roundTripHFPlaceholder12 != null ? roundTripHFPlaceholder12.getPlaceholderId() : 0;
                }
                if (placeholderId == i10) {
                    return textShape;
                }
            }
        }
        return null;
    }

    public TextShape getPlaceholderByTextType(int i10) {
        TextShape textShape;
        TextRun textRun;
        for (Shape shape : getShapes()) {
            if ((shape instanceof TextShape) && (textRun = (textShape = (TextShape) shape).getTextRun()) != null && textRun.getRunType() == i10) {
                return textShape;
            }
        }
        return null;
    }

    public String getProgrammableTag() {
        RecordContainer recordContainer;
        CString cString;
        RecordContainer recordContainer2 = (RecordContainer) getSheetContainer().findFirstOfType(RecordTypes.SlideProgTagsContainer.typeID);
        if (recordContainer2 == null || (recordContainer = (RecordContainer) recordContainer2.findFirstOfType(RecordTypes.SlideProgBinaryTagContainer.typeID)) == null || (cString = (CString) recordContainer.findFirstOfType(RecordTypes.CString.typeID)) == null) {
            return null;
        }
        return cString.getText();
    }

    public Shape[] getShapes() {
        EscherContainerRecord escherContainerRecord;
        Shape[] shapeArr = this._shapes;
        if (shapeArr != null) {
            return shapeArr;
        }
        Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
        while (true) {
            if (!childIterator.hasNext()) {
                escherContainerRecord = null;
                break;
            }
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4093) {
                escherContainerRecord = (EscherContainerRecord) next;
                break;
            }
        }
        if (escherContainerRecord == null) {
            throw new IllegalStateException("spgr not found");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<EscherRecord> childIterator2 = escherContainerRecord.getChildIterator();
        if (childIterator2.hasNext()) {
            childIterator2.next();
        }
        while (childIterator2.hasNext()) {
            Shape shapeCreateShape = ShapeFactory.createShape((EscherContainerRecord) childIterator2.next(), null);
            shapeCreateShape.setSheet(this);
            arrayList.add(shapeCreateShape);
        }
        Shape[] shapeArr2 = new Shape[arrayList.size()];
        this._shapes = shapeArr2;
        arrayList.toArray(shapeArr2);
        return this._shapes;
    }

    public SheetContainer getSheetContainer() {
        return this._container;
    }

    public SlideShow getSlideShow() {
        return this._slideShow;
    }

    public abstract TextRun[] getTextRuns();

    public void onAddTextShape(TextShape textShape) {
    }

    public void onCreate() {
    }

    public boolean removeShape(Shape shape) {
        EscherContainerRecord escherContainerRecord;
        Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
        while (true) {
            if (!childIterator.hasNext()) {
                escherContainerRecord = null;
                break;
            }
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4093) {
                escherContainerRecord = (EscherContainerRecord) next;
                break;
            }
        }
        if (escherContainerRecord == null) {
            return false;
        }
        List<EscherRecord> childRecords = escherContainerRecord.getChildRecords();
        boolean zRemove = childRecords.remove(shape.getSpContainer());
        escherContainerRecord.setChildRecords(childRecords);
        return zRemove;
    }

    public void setSlideShow(SlideShow slideShow) {
        this._slideShow = slideShow;
        TextRun[] textRuns = getTextRuns();
        if (textRuns != null) {
            for (TextRun textRun : textRuns) {
                textRun.supplySlideShow(this._slideShow);
            }
        }
    }
}
