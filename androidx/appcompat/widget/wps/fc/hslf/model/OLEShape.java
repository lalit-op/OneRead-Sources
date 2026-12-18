package androidx.appcompat.widget.wps.fc.hslf.model;

import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherProperties;
import androidx.appcompat.widget.wps.fc.hslf.record.ExEmbed;
import androidx.appcompat.widget.wps.fc.hslf.record.ExObjList;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.ObjectData;

/* JADX INFO: loaded from: classes.dex */
public final class OLEShape extends Picture {
    protected ExEmbed _exEmbed;

    public OLEShape(int i10) {
        super(i10);
    }

    public OLEShape(int i10, Shape shape) {
        super(i10, shape);
    }

    public OLEShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.model.SimpleShape, androidx.appcompat.widget.wps.fc.hslf.model.Shape
    public void dispose() {
        super.dispose();
        ExEmbed exEmbed = this._exEmbed;
        if (exEmbed != null) {
            exEmbed.dispose();
            this._exEmbed = null;
        }
    }

    public ExEmbed getExEmbed() {
        if (this._exEmbed == null) {
            ExObjList exObjList = getSheet().getSlideShow().getDocumentRecord().getExObjList();
            if (exObjList == null) {
                return null;
            }
            int objectID = getObjectID();
            for (Record record : exObjList.getChildRecords()) {
                if (record instanceof ExEmbed) {
                    ExEmbed exEmbed = (ExEmbed) record;
                    if (exEmbed.getExOleObjAtom().getObjID() == objectID) {
                        this._exEmbed = exEmbed;
                    }
                }
            }
        }
        return this._exEmbed;
    }

    public String getFullName() {
        return getExEmbed().getClipboardName();
    }

    public String getInstanceName() {
        return getExEmbed().getMenuName();
    }

    public ObjectData getObjectData() {
        ObjectData[] embeddedObjects = getSheet().getSlideShow().getEmbeddedObjects();
        int objStgDataRef = getExEmbed().getExOleObjAtom().getObjStgDataRef();
        ObjectData objectData = null;
        for (int i10 = 0; i10 < embeddedObjects.length; i10++) {
            if (embeddedObjects[i10].getExOleObjStg().getPersistId() == objStgDataRef) {
                objectData = embeddedObjects[i10];
            }
        }
        return objectData;
    }

    public int getObjectID() {
        return c.h(getSpContainer(), EscherProperties.BLIP__PICTUREID, 0);
    }

    public String getProgID() {
        return getExEmbed().getProgId();
    }
}
