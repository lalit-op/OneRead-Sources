package androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord;

/* JADX INFO: loaded from: classes.dex */
public final class MissingRowDummyRecord extends DummyRecordBase {
    private int rowNumber;

    public MissingRowDummyRecord(int i10) {
        this.rowNumber = i10;
    }

    public int getRowNumber() {
        return this.rowNumber;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord.DummyRecordBase, androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public /* bridge */ /* synthetic */ int serialize(int i10, byte[] bArr) {
        return super.serialize(i10, bArr);
    }
}
