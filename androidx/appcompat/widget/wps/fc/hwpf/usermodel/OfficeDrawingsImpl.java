package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import a0.a;
import androidx.appcompat.widget.wps.fc.ddf.DefaultEscherRecordFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherBSERecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherBlipRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherMetafileBlip;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherSimpleProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherSpRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherTertiaryOptRecord;
import androidx.appcompat.widget.wps.fc.hwpf.model.EscherRecordHolder;
import androidx.appcompat.widget.wps.fc.hwpf.model.FSPA;
import androidx.appcompat.widget.wps.fc.hwpf.model.FSPATable;
import androidx.appcompat.widget.wps.system.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import u1.e;
import v1.b;

/* JADX INFO: loaded from: classes.dex */
public class OfficeDrawingsImpl implements OfficeDrawings {
    private final EscherRecordHolder _escherRecordHolder;
    private final FSPATable _fspaTable;
    private final byte[] _mainStream;

    public static class OfficeDrawingImpl implements OfficeDrawing {
        private EscherBlipRecord blipRecord;
        private OfficeDrawingsImpl darwings;
        private FSPA fspa;

        public OfficeDrawingImpl(FSPA fspa, OfficeDrawingsImpl officeDrawingsImpl) {
            this.fspa = fspa;
            this.darwings = officeDrawingsImpl;
        }

        private int getTertiaryPropertyValue(int i10, int i11) {
            EscherTertiaryOptRecord escherTertiaryOptRecord;
            EscherSimpleProperty escherSimpleProperty;
            EscherContainerRecord escherShapeRecordContainer = this.darwings.getEscherShapeRecordContainer(getShapeId());
            return (escherShapeRecordContainer == null || (escherTertiaryOptRecord = (EscherTertiaryOptRecord) escherShapeRecordContainer.getChildById(EscherTertiaryOptRecord.RECORD_ID)) == null || (escherSimpleProperty = (EscherSimpleProperty) escherTertiaryOptRecord.lookup(i10)) == null) ? i11 : escherSimpleProperty.getPropertyValue();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public HWPFShape getAutoShape() {
            EscherContainerRecord escherShapeRecordContainer = this.darwings.getEscherShapeRecordContainer(getShapeId());
            if (escherShapeRecordContainer != null) {
                return HWPFShapeFactory.createShape(escherShapeRecordContainer, null);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte getHorizontalPositioning() {
            return (byte) getTertiaryPropertyValue(911, 0);
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte getHorizontalRelative() {
            return (byte) getTertiaryPropertyValue(912, 2);
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte[] getPictureData(g gVar) {
            EscherOptRecord escherOptRecord;
            EscherSimpleProperty escherSimpleProperty;
            EscherBlipRecord escherBlipRecord = this.blipRecord;
            if (escherBlipRecord != null) {
                return escherBlipRecord.getPicturedata();
            }
            EscherContainerRecord escherShapeRecordContainer = this.darwings.getEscherShapeRecordContainer(getShapeId());
            if (escherShapeRecordContainer == null || (escherOptRecord = (EscherOptRecord) escherShapeRecordContainer.getChildById(EscherOptRecord.RECORD_ID)) == null || (escherSimpleProperty = (EscherSimpleProperty) escherOptRecord.lookup(260)) == null) {
                return null;
            }
            EscherBlipRecord bitmapRecord = this.darwings.getBitmapRecord(gVar, escherSimpleProperty.getPropertyValue());
            this.blipRecord = bitmapRecord;
            if (bitmapRecord == null) {
                return null;
            }
            return bitmapRecord.getPicturedata();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte[] getPictureData(g gVar, int i10) {
            if (i10 <= 0) {
                return null;
            }
            EscherBlipRecord bitmapRecord = this.darwings.getBitmapRecord(gVar, i10);
            this.blipRecord = bitmapRecord;
            if (bitmapRecord != null) {
                return bitmapRecord.getPicturedata();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public b getPictureEffectInfor() {
            EscherContainerRecord escherShapeRecordContainer = this.darwings.getEscherShapeRecordContainer(getShapeId());
            if (escherShapeRecordContainer == null) {
                return null;
            }
            return a.z((EscherOptRecord) escherShapeRecordContainer.getChildById(EscherOptRecord.RECORD_ID));
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getRectangleBottom() {
            return this.fspa.getYaBottom();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getRectangleLeft() {
            return this.fspa.getXaLeft();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getRectangleRight() {
            return this.fspa.getXaRight();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getRectangleTop() {
            return this.fspa.getYaTop();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getShapeId() {
            return this.fspa.getSpid();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public String getTempFilePath(g gVar) {
            if (this.blipRecord == null) {
                getPictureData(gVar);
            }
            EscherBlipRecord escherBlipRecord = this.blipRecord;
            if (escherBlipRecord != null) {
                return escherBlipRecord.getTempFilePath();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte getVerticalPositioning() {
            return (byte) getTertiaryPropertyValue(913, 0);
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public byte getVerticalRelativeElement() {
            return (byte) getTertiaryPropertyValue(914, 2);
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public int getWrap() {
            return this.fspa.getWr();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public boolean isAnchorLock() {
            return this.fspa.isFAnchorLock();
        }

        @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawing
        public boolean isBelowText() {
            return this.fspa.isFBelowText();
        }

        public String toString() {
            return "OfficeDrawingImpl: " + this.fspa.toString();
        }
    }

    public OfficeDrawingsImpl(FSPATable fSPATable, EscherRecordHolder escherRecordHolder, byte[] bArr) {
        this._fspaTable = fSPATable;
        this._escherRecordHolder = escherRecordHolder;
        this._mainStream = bArr;
    }

    private boolean findEscherShapeRecordContainer(EscherContainerRecord escherContainerRecord, int i10) {
        if (escherContainerRecord.getRecordId() != -4093) {
            EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
            return escherSpRecord != null && escherSpRecord.getShapeId() == i10;
        }
        Iterator<EscherRecord> it = escherContainerRecord.getChildRecords().iterator();
        if (it.hasNext()) {
            return findEscherShapeRecordContainer((EscherContainerRecord) it.next(), i10);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EscherContainerRecord getEscherShapeRecordContainer(int i10) {
        for (EscherContainerRecord escherContainerRecord : this._escherRecordHolder.getSpContainers()) {
            if (escherContainerRecord.getRecordId() != -4093) {
                EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
                if (escherSpRecord != null && escherSpRecord.getShapeId() == i10) {
                    return escherContainerRecord;
                }
            } else if (findEscherShapeRecordContainer(escherContainerRecord, i10)) {
                return escherContainerRecord;
            }
        }
        return null;
    }

    private OfficeDrawing getOfficeDrawing(FSPA fspa) {
        return new OfficeDrawingImpl(fspa, this);
    }

    public EscherBlipRecord getBitmapRecord(g gVar, int i10) {
        List<? extends EscherContainerRecord> bStoreContainers = this._escherRecordHolder.getBStoreContainers();
        String strK = null;
        if (bStoreContainers != null && bStoreContainers.size() == 1) {
            List<EscherRecord> childRecords = bStoreContainers.get(0).getChildRecords();
            if (childRecords.size() < i10) {
                return null;
            }
            EscherRecord escherRecord = childRecords.get(i10 - 1);
            if (escherRecord instanceof EscherBlipRecord) {
                return (EscherBlipRecord) escherRecord;
            }
            if (escherRecord instanceof EscherBSERecord) {
                EscherBSERecord escherBSERecord = (EscherBSERecord) escherRecord;
                EscherBlipRecord blipRecord = escherBSERecord.getBlipRecord();
                if (blipRecord != null) {
                    return blipRecord;
                }
                if (escherBSERecord.getOffset() > 0) {
                    DefaultEscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
                    EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(this._mainStream, escherBSERecord.getOffset());
                    if (escherRecordCreateRecord instanceof EscherBlipRecord) {
                        EscherBlipRecord escherBlipRecord = (EscherBlipRecord) escherRecordCreateRecord;
                        if (escherBlipRecord instanceof EscherMetafileBlip) {
                            escherBlipRecord.fillFields(this._mainStream, escherBSERecord.getOffset(), defaultEscherRecordFactory);
                            e eVarG = gVar.c().g();
                            byte[] picturedata = escherBlipRecord.getPicturedata();
                            eVarG.getClass();
                            try {
                                strK = eVarG.k(picturedata, 0, picturedata.length);
                            } catch (Exception e4) {
                                eVarG.d.c().c().a(false, e4);
                            }
                        } else {
                            int header = escherBlipRecord.readHeader(this._mainStream, escherBSERecord.getOffset());
                            int offset = escherBSERecord.getOffset() + 8;
                            int iMin = Math.min(64, header);
                            byte[] bArr = new byte[iMin];
                            int i11 = offset + 17;
                            System.arraycopy(this._mainStream, i11, bArr, 0, iMin);
                            escherBlipRecord.setPictureData(bArr);
                            strK = gVar.c().g().k(this._mainStream, i11, header - 17);
                        }
                        escherBlipRecord.setTempFilePath(strK);
                        return escherBlipRecord;
                    }
                }
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawings
    public OfficeDrawing getOfficeDrawingAt(int i10) {
        FSPA fspaFromCp = this._fspaTable.getFspaFromCp(i10);
        if (fspaFromCp == null) {
            return null;
        }
        return getOfficeDrawing(fspaFromCp);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.OfficeDrawings
    public Collection<OfficeDrawing> getOfficeDrawings() {
        ArrayList arrayList = new ArrayList();
        for (FSPA fspa : this._fspaTable.getShapes()) {
            arrayList.add(getOfficeDrawing(fspa));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
