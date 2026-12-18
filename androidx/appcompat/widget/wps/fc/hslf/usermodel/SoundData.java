package androidx.appcompat.widget.wps.fc.hslf.usermodel;

import androidx.appcompat.widget.wps.fc.hslf.record.Document;
import androidx.appcompat.widget.wps.fc.hslf.record.Record;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordContainer;
import androidx.appcompat.widget.wps.fc.hslf.record.RecordTypes;
import androidx.appcompat.widget.wps.fc.hslf.record.Sound;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SoundData {
    private Sound _container;

    public SoundData(Sound sound) {
        this._container = sound;
    }

    public static SoundData[] find(Document document) {
        ArrayList arrayList = new ArrayList();
        Record[] childRecords = document.getChildRecords();
        for (int i10 = 0; i10 < childRecords.length; i10++) {
            if (childRecords[i10].getRecordType() == RecordTypes.SoundCollection.typeID) {
                for (Record record : ((RecordContainer) childRecords[i10]).getChildRecords()) {
                    if (record instanceof Sound) {
                        arrayList.add(new SoundData((Sound) record));
                    }
                }
            }
        }
        return (SoundData[]) arrayList.toArray(new SoundData[arrayList.size()]);
    }

    public byte[] getData() {
        return this._container.getSoundData();
    }

    public String getSoundName() {
        return this._container.getSoundName();
    }

    public String getSoundType() {
        return this._container.getSoundType();
    }
}
