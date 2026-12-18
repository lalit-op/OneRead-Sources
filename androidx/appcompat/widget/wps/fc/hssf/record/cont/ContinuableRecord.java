package androidx.appcompat.widget.wps.fc.hssf.record.cont;

import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.util.LittleEndianByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class ContinuableRecord extends Record {
    @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public final int getRecordSize() {
        ContinuableRecordOutput continuableRecordOutputCreateForCountingOnly = ContinuableRecordOutput.createForCountingOnly();
        serialize(continuableRecordOutputCreateForCountingOnly);
        continuableRecordOutputCreateForCountingOnly.terminate();
        return continuableRecordOutputCreateForCountingOnly.getTotalSize();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public final int serialize(int i10, byte[] bArr) {
        ContinuableRecordOutput continuableRecordOutput = new ContinuableRecordOutput(new LittleEndianByteArrayOutputStream(bArr, i10), getSid());
        serialize(continuableRecordOutput);
        continuableRecordOutput.terminate();
        return continuableRecordOutput.getTotalSize();
    }

    public abstract void serialize(ContinuableRecordOutput continuableRecordOutput);
}
