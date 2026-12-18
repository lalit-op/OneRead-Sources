package androidx.appcompat.widget.wps.fc.hssf.eventusermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.Record;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbortableHSSFListener implements HSSFListener {
    public abstract short abortableProcessRecord(Record record);

    @Override // androidx.appcompat.widget.wps.fc.hssf.eventusermodel.HSSFListener
    public void processRecord(Record record) {
    }
}
