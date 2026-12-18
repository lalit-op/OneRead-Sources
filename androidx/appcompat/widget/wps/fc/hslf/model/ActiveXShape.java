package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.fc.ddf.EscherClientDataRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherComplexProperty;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherOptRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.hslf.exceptions.HSLFException;
import androidx.appcompat.widget.wps.fc.hslf.record.ExControl;
import androidx.appcompat.widget.wps.fc.hslf.record.ExObjList;
import androidx.appcompat.widget.wps.fc.hslf.record.OEShapeAtom;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ActiveXShape extends Picture {
    public static final int DEFAULT_ACTIVEX_THUMBNAIL = -1;

    public ActiveXShape(int i10, int i11) {
        super(i11, (Shape) null);
        setActiveXIndex(i10);
    }

    public ActiveXShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Picture, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public void afterInsert(Sheet sheet) {
        ExControl exControl = getExControl();
        exControl.getExControlAtom().setSlideId(sheet._getSheetNumber());
        try {
            ((EscherOptRecord) c.g(this._escherContainer, -4085)).addEscherProperty(new EscherComplexProperty(EscherProperties.GROUPSHAPE__SHAPENAME, false, ((exControl.getProgId() + "-" + getControlIndex()) + (char) 0).getBytes(CharEncoding.UTF_16LE)));
        } catch (UnsupportedEncodingException e4) {
            throw new HSLFException(e4);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.Picture
    public EscherContainerRecord createSpContainer(int i10, boolean z10) {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer(i10, z10);
        this._escherContainer = escherContainerRecordCreateSpContainer;
        return escherContainerRecordCreateSpContainer;
    }

    public int getControlIndex() {
        OEShapeAtom oEShapeAtom = (OEShapeAtom) getClientDataRecord(RecordTypes.OEShapeAtom.typeID);
        if (oEShapeAtom != null) {
            return oEShapeAtom.getOptions();
        }
        return -1;
    }

    public ExControl getExControl() {
        int controlIndex = getControlIndex();
        ExObjList exObjList = (ExObjList) getSheet().getSlideShow().getDocumentRecord().findFirstOfType(RecordTypes.ExObjList.typeID);
        if (exObjList != null) {
            for (Record record : exObjList.getChildRecords()) {
                if (record instanceof ExControl) {
                    ExControl exControl = (ExControl) record;
                    if (exControl.getExOleObjAtom().getObjID() == controlIndex) {
                        return exControl;
                    }
                }
            }
        }
        return null;
    }

    public void setActiveXIndex(int i10) {
        Iterator<EscherRecord> childIterator = getSpContainer().getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                LittleEndian.putInt(((EscherClientDataRecord) next).getRemainingData(), 8, i10);
            }
        }
    }

    public void setProperty(String str, String str2) {
    }
}
