package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.AutoNumberTextProp;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class RecordAtom extends Record {
    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public Record[] getChildRecords() {
        return null;
    }

    public LinkedList<AutoNumberTextProp> getExtendedParagraphPropList() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public boolean isAnAtom() {
        return true;
    }
}
